package com.ustadmobile.core.domain.share

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.ustadmobile.core.generated.resources.Res
import com.ustadmobile.core.generated.resources.share_app
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.getString
import java.io.File


class ShareAppUseCaseAndroid(
    private val activityContext: Context
) : ShareAppUseCase {
    override suspend operator fun invoke(shareLink: Boolean) {
        val shareAppTitle = getString(Res.string.share_app)
        withContext(Dispatchers.Main) {
            if (shareLink) {
                shareAppLink(shareAppTitle)
            } else {
                shareApkFile(shareAppTitle)
            }
        }
    }

    @OptIn(InternalResourceApi::class)
    private fun shareApkFile(shareAppTitle: String) {
        val apkFile = File(activityContext.applicationInfo.sourceDir)
        val apkUri = FileProvider.getUriForFile(
            activityContext,
            "${activityContext.packageName}.provider",
            apkFile
        )

        // Split name check
        val splitNames = activityContext.packageManager.getPackageInfo(activityContext.packageName, 0).splitNames
        if (splitNames != null && splitNames.isNotEmpty()) {
            throw IllegalArgumentException("APK has splits and cannot be shared as a single file.")
        }

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/vnd.android.package-archive"
            putExtra(Intent.EXTRA_STREAM, apkUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        val chooserIntent = Intent.createChooser(intent, shareAppTitle)
        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        activityContext.startActivity(chooserIntent)
    }

    private fun shareAppLink(shareAppTitle: String) {
        val appPackageName = activityContext.packageName
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "https://play.google.com/store/apps/details?id=$appPackageName"
            )
        }

        val chooserIntent = Intent.createChooser(intent, shareAppTitle)
        chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        activityContext.startActivity(chooserIntent)
    }
}
