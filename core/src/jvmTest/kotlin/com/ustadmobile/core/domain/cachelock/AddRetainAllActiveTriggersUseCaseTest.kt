package com.ustadmobile.core.domain.cachelock

import com.ustadmobile.core.db.DummyDoorDbType
import kotlin.test.Test

class AddRetainAllActiveTriggersUseCaseTest {

    @Test
    fun test(){
        println("===SQLITE===")
        AddRetainAllActiveUriTriggersUseCase().invoke(
            dbType = DummyDoorDbType.SQLITE,
        ).forEach {
            println("add(\"\"\"$it\"\"\")")
            println()
        }
        println("===POSTGRES===")
        AddRetainAllActiveUriTriggersUseCase().invoke(
            dbType = DummyDoorDbType.POSTGRES,
        ).forEach {
            println("add(\"\"\"$it\"\"\")")
            println()
        }
    }
}