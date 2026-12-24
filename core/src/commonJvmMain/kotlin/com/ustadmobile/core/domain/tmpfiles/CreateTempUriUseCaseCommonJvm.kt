package com.ustadmobile.core.domain.tmpfiles

import com.ustadmobile.core.io.ext.toUriString
import com.ustadmobile.lib.util.getSystemTimeInMillis
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class CreateTempUriUseCaseCommonJvm(
    private val rootTmpDir: File,
): CreateTempUriUseCase {

    override suspend fun invoke(prefix: String, postfix: String): String = withContext(Dispatchers.IO){
        File(rootTmpDir, "$prefix-tmp-${getSystemTimeInMillis()}$postfix").apply {
            parentFile?.takeIf { !it.exists() }?.mkdirs()
            createNewFile()
        }.toUriString()
    }
}