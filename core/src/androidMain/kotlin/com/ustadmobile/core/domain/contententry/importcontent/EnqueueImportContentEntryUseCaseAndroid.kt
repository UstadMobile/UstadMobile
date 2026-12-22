package com.ustadmobile.core.domain.contententry.importcontent

import android.content.Context
import android.net.Uri
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.ustadmobile.core.account.LearningSpace
import com.ustadmobile.core.db.UmAppDatabase
import com.ustadmobile.lib.db.entities.ContentEntryImportJob

/**
 * @param enqueueRemoteImport delegate used when the user is importing a remote link link eg http/https
 */
class EnqueueImportContentEntryUseCaseAndroid(
    private val db: UmAppDatabase,
    private val appContext: Context,
    private val learningSpace: LearningSpace,
    private val enqueueRemoteImport: EnqueueContentEntryImportUseCase,
) : EnqueueContentEntryImportUseCase {

    override suspend fun invoke(
        contentJobItem: ContentEntryImportJob,
    ) {
        val sourceUri = contentJobItem.sourceUri!!
        val sourceScheme = Uri.parse(sourceUri).scheme
        if(sourceScheme.equals("http", ignoreCase = true) ||
            sourceScheme.equals("https", ignoreCase = true)) {
            enqueueRemoteImport(contentJobItem)
        }else{
            val uid = db.contentEntryImportJobDao().insertJobItem(contentJobItem)

            val jobData = Data.Builder()
                .putString(EnqueueContentEntryImportUseCase.DATA_LEARNINGSPACE, learningSpace.url)
                .putLong(EnqueueContentEntryImportUseCase.DATA_JOB_UID, uid)
                .build()

            val workRequest = OneTimeWorkRequestBuilder<ImportContentEntryWorker>()
                .setInputData(jobData)
                .build()

            WorkManager.getInstance(appContext).enqueueUniqueWork(
                EnqueueContentEntryImportUseCase.uniqueNameFor(learningSpace, uid),
                ExistingWorkPolicy.REPLACE, workRequest)
        }
    }
}