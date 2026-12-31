package com.ustadmobile.core.domain.htmlcontentdisplayengine
import com.ustadmobile.core.generated.resources.*

const val HTML_ENGINE_USE_CHROMETAB = 1

const val HTML_ENGINE_USE_WEBVIEW = 2

val HTML_CONTENT_OPTIONS_ANDROID = listOf(
    HtmlContentDisplayEngineOption(HTML_ENGINE_USE_CHROMETAB, Res.string.chrome_recommended, Res.string.chrome_recommended_info),
    HtmlContentDisplayEngineOption(HTML_ENGINE_USE_WEBVIEW, Res.string.internal_webview, Res.string.internal_webview_info),
)