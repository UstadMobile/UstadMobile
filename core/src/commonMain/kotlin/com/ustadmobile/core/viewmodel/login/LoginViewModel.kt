package com.ustadmobile.core.viewmodel.login

import com.ustadmobile.core.account.AdultAccountRequiredException
import com.ustadmobile.core.account.ConsentNotGrantedException
import com.ustadmobile.core.account.UnauthorizedException
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.account.LearningSpace
import com.ustadmobile.core.domain.filterusername.FilterUsernameUseCase
import com.ustadmobile.core.domain.getversion.GetVersionUseCase
import com.ustadmobile.core.domain.language.SetLanguageUseCase
import com.ustadmobile.core.domain.credentials.GetCredentialUseCase
import com.ustadmobile.core.domain.credentials.password.SavePasswordUseCase
import com.ustadmobile.core.domain.credentials.username.ParseCredentialUsernameUseCase
import com.ustadmobile.core.domain.showpoweredby.GetShowPoweredByUseCase
import com.ustadmobile.core.domain.validateusername.ValidateUsernameUseCase
import com.ustadmobile.core.domain.validateusername.ValidationResult
import com.ustadmobile.core.impl.UstadMobileSystemCommon
import com.ustadmobile.core.impl.UstadMobileSystemImpl
import com.ustadmobile.core.impl.appstate.AppUiState
import com.ustadmobile.core.impl.appstate.LoadingUiState
import com.ustadmobile.core.impl.config.SystemUrlConfig
import com.ustadmobile.core.impl.config.SupportedLanguagesConfig
import com.ustadmobile.core.impl.nav.UstadSavedStateHandle
import com.ustadmobile.core.util.ext.appendSelectedAccount
import com.ustadmobile.core.util.ext.requirePostfix
import com.ustadmobile.core.util.ext.verifySite
import com.ustadmobile.core.view.*
import com.ustadmobile.core.viewmodel.UstadViewModel
import com.ustadmobile.core.viewmodel.clazz.list.ClazzListViewModel
import com.ustadmobile.core.viewmodel.contententry.list.ContentEntryListViewModel
import com.ustadmobile.core.viewmodel.signup.SignUpViewModel.Companion.ARG_IS_PERSONAL_ACCOUNT
import com.ustadmobile.lib.db.entities.Person
import com.ustadmobile.lib.db.entities.Site
import com.ustadmobile.core.domain.xapi.model.XapiAgent
import io.github.aakira.napier.Napier
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.kodein.di.DI
import org.kodein.di.direct
import org.kodein.di.instance
import org.kodein.di.instanceOrNull
import org.kodein.di.on

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val xapiUrl: String = "",
    val authorizationHeader: String = "",
    val actorJson: String = "",
    val fieldsEnabled: Boolean = true,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val xapiUrlError: String? = null,
    val authorizationHeaderError: String? = null,
    val actorJsonError: String? = null,
    val versionInfo: String = "v42",
    val connectAsGuestVisible: Boolean = false,
    val loginIntentMessage: String? = null,
    val errorMessage: String? = null,
    val currentLanguage: UstadMobileSystemCommon.UiLanguage =
        UstadMobileSystemCommon.UiLanguage("en", "English"),
    val languageList: List<UstadMobileSystemCommon.UiLanguage> = listOf(currentLanguage),
    val showWaitForRestart: Boolean = false,
    val showPoweredBy: Boolean = false,
    val isPersonalAccount: Boolean = false,
    val errorText: String? = null,
)

class LoginViewModel(
    di: DI,
    savedStateHandle: UstadSavedStateHandle,
) : UstadViewModel(di, savedStateHandle, DEST_NAME) {

    private val _uiState = MutableStateFlow(LoginUiState())

    val uiState: Flow<LoginUiState> = _uiState.asStateFlow()

    private var nextDestination: String = ""

    private var serverUrl: String = ""

    private val impl: UstadMobileSystemImpl by instance()

    private val httpClient: HttpClient by instance()

    private val apiUrlConfig: SystemUrlConfig by instance()

    private var verifiedSite: Site? = null

    private val setLanguageUseCase: SetLanguageUseCase by instance()

    private val languagesConfig: SupportedLanguagesConfig by instance()

    private val validateUsernameUseCase = ValidateUsernameUseCase()

    private val filterUsernameUseCase = FilterUsernameUseCase()

    private val getVersionUseCase: GetVersionUseCase? by instanceOrNull()

    private val getShowPoweredByUseCase: GetShowPoweredByUseCase? by instanceOrNull()

    private val dontSetCurrentSession: Boolean = savedStateHandle[ARG_DONT_SET_CURRENT_SESSION]
        ?.toBoolean() ?: false

    //Short-term internal variable used so that we can avoid showing a save password prompt if/when
    //the user just used their saved password
    private var usingSavedPassword = false

    private val getCredentialUseCase: GetCredentialUseCase? by instanceOrNull()

    private val parseCredentialUsernameUseCase: ParseCredentialUsernameUseCase by instance()

    init {
//        nextDestination = savedStateHandle[UstadView.ARG_NEXT] ?: ClazzListViewModel.DEST_NAME_HOME
//
//        serverUrl = savedStateHandle[UstadView.ARG_LEARNINGSPACE_URL]
//            ?: apiUrlConfig.presetLearningSpaceUrl ?: "http://localhost"
//        savedStateHandle[UstadView.ARG_LEARNINGSPACE_URL] = serverUrl
//
//        _uiState.update { prev ->
//            prev.copy(
//                versionInfo = "${systemImpl.getString(Res.string.version)}: " +
//                        getVersionUseCase?.invoke()?.versionString,
//                loginIntentMessage = savedStateHandle[UstadView.ARG_INTENT_MESSAGE],
//                currentLanguage = languagesConfig.getCurrentLanguage(systemImpl),
//                languageList = languagesConfig.supportedUiLanguagesAndSysDefault(systemImpl),
//                showPoweredBy = getShowPoweredByUseCase?.invoke() ?: false,
//            )
//        }
//
//        if (savedStateHandle[ARG_IS_PERSONAL_ACCOUNT] == "true") {
//            _uiState.update { prev ->
//                prev.copy(isPersonalAccount = true)
//            }
//        }
//
        val baseAppUiState = AppUiState(
            navigationVisible = false,
            userAccountIconVisible = false,
            title = impl.getString(Res.string.login),
        )
//
//        serverUrl = serverUrl.requirePostfix("/")
//        val siteJsonStr: String? = savedStateHandle[UstadView.ARG_SITE]
//        if (siteJsonStr != null) {
//            _appUiState.value = baseAppUiState
//            onSiteVerified(json.decodeFromString(siteJsonStr))
//        } else {
//            _uiState.update { prev ->
//                prev.copy(
//                    fieldsEnabled = false,
//                )
//            }
            _appUiState.value = baseAppUiState
//
//            viewModelScope.launch {
//                while (verifiedSite == null) {
//                    try {
//                        val site = httpClient.verifySite(serverUrl, 10000, json)
//                        onSiteVerified(site) // onSiteVerified will set the workspace var, and exit the loop
//                    } catch (e: Exception) {
//                        Napier.w("Could not load site object for $serverUrl", e)
//                        _uiState.update { prev ->
//                            prev.copy(
//                                errorMessage = impl.getString(Res.string.login_network_error)
//                            )
//                        }
//                        delay(10000)
//                    }
//                }
//            }
//        }
//
//        getCredentials()
    }

    private fun onSiteVerified(site: Site) {
        verifiedSite = site
        loadingState = LoadingUiState.NOT_LOADING
        _uiState.update { prev ->
            prev.copy(
                connectAsGuestVisible = site.guestLogin,
                fieldsEnabled = true,
                errorMessage = null,
            )
        }
    }

    fun onUsernameChanged(newValue: String) {
        usingSavedPassword = false
        val filteredValue = filterUsernameUseCase(
            username = newValue,
            invalidCharReplacement = ""
        )

        _uiState.update { it.copy(username = filteredValue) }
    }

    fun onPasswordChanged(password: String) {
        usingSavedPassword = false
        _uiState.update { prev ->
            prev.copy(password = password)
        }
    }

    fun onXapiUrlChanged(newValue: String) {
        _uiState.update { it.copy(xapiUrl = newValue, xapiUrlError = null) }
    }

    fun onAuthorizationHeaderChanged(newValue: String) {
        _uiState.update { it.copy(authorizationHeader = newValue, authorizationHeaderError = null) }
    }

    fun onActorJsonChanged(newValue: String) {
        _uiState.update { it.copy(actorJson = newValue, actorJsonError = null) }
    }

    /**
     * After the user has logged in successfully or selected to proceed as a guest, go to the next
     * destination as per the arguments. This includes popping off the stack (using ARG_POPUPTO_ON_FINISH
     * or at least removing the login screen itself from the stack).
     */
    private fun goToNextDestAfterLoginOrGuestSelected(person: Person) {
        val goOptions = UstadMobileSystemCommon.UstadGoOptions(clearStack = true)
        Napier.d { "LoginPresenter: go to next destination: $nextDestination" }
        if (person.isPersonalAccount) {
            nextDestination = ContentEntryListViewModel.DEST_NAME_HOME
        }
        navController.navigateToViewUri(
            nextDestination.appendSelectedAccount(person.personUid, LearningSpace(serverUrl)),
            goOptions
        )
    }

    fun onClickLogin() {
        _uiState.update { prev ->
            prev.copy(
                username = prev.username.trim(),
                password = prev.password.trim(),
                fieldsEnabled = false,
                passwordError = null,
                usernameError = null,
            )
        }

        val username = _uiState.value.username
        val password = _uiState.value.password

        if (username.isNotEmpty() && password.isNotEmpty()) {
            val validationResult = validateUsernameUseCase(username)
            if (validationResult != ValidationResult.Valid) {
                _uiState.update { prev ->
                    prev.copy(
                        fieldsEnabled = true,
                        usernameError = validationResult.errorMessage?.let { impl.getString(it) }
                    )
                }
                return
            }

            loadingState = LoadingUiState.INDETERMINATE
            viewModelScope.launch {
                var errorMessage: String? = null
                try {
                    val account = accountManager.login(
                        username = username.trim(),
                        password = password.trim(),
                        endpointUrl = serverUrl,
                        maxDateOfBirth = savedStateHandle[UstadView.ARG_MAX_DATE_OF_BIRTH]?.toLong()
                            ?: 0L,
                        dontSetCurrentSession = dontSetCurrentSession,
                    )

                    if(!usingSavedPassword) {
                        val savePasswordUseCase = di.on(LearningSpace(serverUrl)).direct
                            .instanceOrNull<SavePasswordUseCase>()
                        savePasswordUseCase?.invoke(
                            username = username.trim(), password = password.trim()
                        )
                    }

                    goToNextDestAfterLoginOrGuestSelected(account.toPerson())
                } catch (e: AdultAccountRequiredException) {
                    errorMessage = impl.getString(Res.string.adult_account_required)
                } catch (e: UnauthorizedException) {
                    errorMessage = impl.getString(Res.string.wrong_user_pass_combo)
                } catch (e: ConsentNotGrantedException) {
                    errorMessage = impl.getString(Res.string.your_account_needs_approved)
                } catch (e: Exception) {
                    errorMessage = impl.getString(Res.string.login_network_error)
                } finally {
                    loadingState = LoadingUiState.NOT_LOADING
                    _uiState.update { prev ->
                        prev.copy(
                            fieldsEnabled = true,
                            errorMessage = errorMessage,
                        )
                    }
                }
            }
        } else {
            loadingState = LoadingUiState.NOT_LOADING
            _uiState.update { prev ->
                prev.copy(
                    fieldsEnabled = true,
                    usernameError = if (prev.username.isEmpty()) {
                        impl.getString(Res.string.field_required_prompt)
                    } else {
                        null
                    },
                    passwordError = if (prev.password.isEmpty()) {
                        impl.getString(Res.string.field_required_prompt)
                    } else {
                        null
                    }
                )
            }
        }
    }


    fun onChangeLanguage(
        uiLanguage: UstadMobileSystemCommon.UiLanguage
    ) {
        if (uiLanguage != _uiState.value.currentLanguage) {
            val result = setLanguageUseCase(
                uiLanguage, DEST_NAME, navController,
                navArgs = buildMap {
                    putFromSavedStateIfPresent(UstadView.ARG_NEXT)
                    putFromSavedStateIfPresent(UstadView.ARG_LEARNINGSPACE_URL)
                    putFromSavedStateIfPresent(UstadView.ARG_SITE)
                }
            )

            _uiState.update { previous ->
                previous.copy(
                    currentLanguage = uiLanguage,
                    showWaitForRestart = result.waitForRestart
                )
            }
        }
    }

    fun onClickConnectAsGuest() {
        viewModelScope.launch {
            val guestPerson = accountManager.startGuestSession(serverUrl)
            goToNextDestAfterLoginOrGuestSelected(guestPerson.person)
        }
    }

    private fun getCredentials() {
        val getCredentialUseCaseVal = getCredentialUseCase ?: return

        viewModelScope.launch {
            try {
                when (val credentialResult = getCredentialUseCaseVal()) {
                    is GetCredentialUseCase.PasskeyCredentialResult -> {
                        val account = accountManager.loginWithPasskey(
                            credentialResult.passkeyWebAuthNResponse,
                            serverUrl
                        )
                        goToNextDestAfterLoginOrGuestSelected(account.toPerson())
                    }

                    is GetCredentialUseCase.PasswordCredentialResult -> {
                        val (learningSpace, username) = parseCredentialUsernameUseCase(
                            credentialResult.credentialUsername
                        )

                        onUsernameChanged(username)
                        onPasswordChanged(credentialResult.password)
                        usingSavedPassword = true

                        /* Edge case: the user might have selected an account where the account's
                         * learning space url does not match the url provided to the ViewModel as
                         * an argument.
                         */
                        serverUrl = learningSpace.url.also {
                            savedStateHandle[UstadView.ARG_LEARNINGSPACE_URL] = it
                        }
                        onClickLogin()
                    }

                    is GetCredentialUseCase.Error -> {
                        _uiState.update { prev ->
                            prev.copy(
                                errorText = (credentialResult.message),
                            )
                        }
                        Napier.e { "Error occurred: ${credentialResult.message}"}
                    }

                    is GetCredentialUseCase.NoCredentialAvailableResult,
                    is GetCredentialUseCase.UserCanceledResult-> {
                        //do nothing
                    }

                }
            } catch (e: Exception) {
                Napier.e { "Error occurred: ${e.message}"}
            }
        }
    }

    fun onClickXapianLogin() {
        val state = _uiState.value
        val xapiUrl = state.xapiUrl
        val authorizationHeader = state.authorizationHeader
        val actorJson = state.actorJson

        _uiState.update {
            it.copy(
                xapiUrlError = if (xapiUrl.isBlank()) "Required field" else null,
                authorizationHeaderError = if (authorizationHeader.isBlank()) "Required field" else null,
                actorJsonError = if (actorJson.isBlank()) "Required field" else null,
                errorText = null
            )
        }

        if (_uiState.value.xapiUrlError != null ||
            _uiState.value.authorizationHeaderError != null ||
            _uiState.value.actorJsonError != null) {
            return
        }

        launchWithLoadingIndicator({ enabled -> _uiState.update { it.copy(fieldsEnabled = enabled) } }) {
            try {
                val agent = json.decodeFromString(XapiAgent.serializer(), actorJson)

                val response = httpClient.get(xapiUrl) {
                    header(HttpHeaders.Authorization, authorizationHeader)
                    header("X-Experience-API-Version", "1.0.3")
                }

                if (response.status.isSuccess()) {
                    Napier.d("xAPI login successful for agent: ${agent.name}")
                    val person = Person(
                        personUid = 1L,
                        firstNames = agent.name ?: "xAPI User",
                        username = agent.mbox ?: agent.account?.name ?: "xapi_user"
                    )
                    goToNextDestAfterLoginOrGuestSelected(person)
                } else {
                    _uiState.update {
                        it.copy(
                            errorText = "xAPI Login failed with status: ${response.status}"
                        )
                    }
                }
            } catch (e: Exception) {
                Napier.e(e) { "xAPI Login error" }
                _uiState.update {
                    it.copy(
                        errorText = e.message ?: "xAPI Login failed"
                    )
                }
            }
        }
    }

    companion object {

        const val DEST_NAME = "Login"

    }
}
