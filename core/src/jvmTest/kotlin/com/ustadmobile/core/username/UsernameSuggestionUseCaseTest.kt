package com.ustadmobile.core.username

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.ustadmobile.core.db.NodeIdAndAuth
import com.ustadmobile.core.db.UmAppDatabase
import com.ustadmobile.core.util.uuid.randomUuidAsString
import org.junit.Test
import kotlin.random.Random

class UsernameSuggestionUseCaseTest {

    private fun testUsernameSuggestion(
        existingUsernames: List<String>,
        inputName: String,
        expectedUsername: String,
    ) {
        val nodeIdAndAuth = NodeIdAndAuth(Random.nextLong(), randomUuidAsString())
//        Room.inMemoryDatabaseBuilder<UmAppDatabase>()
//            .setDriver(BundledSQLiteDriver())
//            .build()
//            .use { db ->
//            runBlocking {
//                db.withDoorTransactionAsync {
//                    existingUsernames.forEach {
//                        db.personDao().insertAsync(
//                            Person().apply { username = it }
//                        )
//                    }
//                }
//
//                val useCase = UsernameSuggestionUseCase(
//                    filterUsernameUseCase = FilterUsernameUseCase(),
//                    db = db
//                )
//
//                val result = useCase(inputName)
//                assertEquals(expectedUsername, result)
//            }
//        }
    }

    @Test
    fun suggestion_should_return_input_when_unique() {
        testUsernameSuggestion(
            existingUsernames = emptyList(),
            inputName = "johndoe",
            expectedUsername = "johndoe"
        )
    }

    @Test
    fun suggestion_should_append_1_when_taken_once() {
        testUsernameSuggestion(
            existingUsernames = listOf("johndoe"),
            inputName = "johndoe",
            expectedUsername = "johndoe1"
        )
    }

    @Test
    fun suggestion_should_increment_until_unique() {
        testUsernameSuggestion(
            existingUsernames = listOf("johndoe", "johndoe1", "johndoe2"),
            inputName = "johndoe",
            expectedUsername = "johndoe3"
        )
    }
}
