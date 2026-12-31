package com.ustadmobile.core.db

import com.ustadmobile.core.db.dao.*
import com.ustadmobile.core.db.dao.xapi.ActivityEntityDao
import com.ustadmobile.core.db.dao.xapi.ActivityExtensionDao
import com.ustadmobile.core.db.dao.xapi.ActivityInteractionDao
import com.ustadmobile.core.db.dao.xapi.ActivityLangMapEntryDao
import com.ustadmobile.core.db.dao.xapi.ActorDao
import com.ustadmobile.core.db.dao.xapi.GroupMemberActorJoinDao
import com.ustadmobile.core.db.dao.xapi.StateDeleteCommandDao
import com.ustadmobile.core.db.dao.xapi.StateEntityDao
import com.ustadmobile.core.db.dao.xapi.StatementContextActivityJoinDao
import com.ustadmobile.core.db.dao.xapi.StatementDao
import com.ustadmobile.core.db.dao.xapi.StatementEntityJsonDao
import com.ustadmobile.core.db.dao.xapi.VerbDao
import com.ustadmobile.core.db.dao.xapi.VerbLangMapEntryDao
import com.ustadmobile.core.db.dao.xapi.XapiSessionEntityDao

abstract class UmAppDatabase {

    abstract val databaseDialect: DatabaseDialect

    abstract fun personDao(): PersonDao

    abstract fun clazzDao(): ClazzDao

    abstract fun courseBlockDao(): CourseBlockDao

    abstract fun courseTerminologyDao(): CourseTerminologyDao

    abstract fun courseGroupSetDao(): CourseGroupSetDao

    abstract fun courseGroupMemberDao(): CourseGroupMemberDao

    abstract fun clazzEnrolmentDao(): ClazzEnrolmentDao

    abstract fun leavingReasonDao(): LeavingReasonDao

    abstract fun contentEntryDao(): ContentEntryDao

    abstract fun contentEntryContentCategoryJoinDao(): ContentEntryContentCategoryJoinDao

    abstract fun contentEntryParentChildJoinDao(): ContentEntryParentChildJoinDao

    abstract fun contentEntryRelatedEntryJoinDao(): ContentEntryRelatedEntryJoinDao

    abstract fun contentCategorySchemaDao(): ContentCategorySchemaDao

    abstract fun contentCategoryDao(): ContentCategoryDao

    abstract fun languageDao(): LanguageDao

    abstract fun languageVariantDao(): LanguageVariantDao

    abstract fun personAuthDao(): PersonAuthDao

    abstract fun personGroupDao(): PersonGroupDao

    abstract fun personGroupMemberDao(): PersonGroupMemberDao

    abstract fun personPictureDao(): PersonPictureDao

    abstract fun verbDao(): VerbDao

    abstract fun activityEntityDao(): ActivityEntityDao

    abstract fun reportDao(): ReportDao

    abstract fun statementDao(): StatementDao

    abstract fun actorDao(): ActorDao

    abstract fun clazzLogAttendanceRecordDao(): ClazzLogAttendanceRecordDao
    abstract fun clazzLogDao(): ClazzLogDao

    abstract fun scheduleDao(): ScheduleDao

    abstract fun holidayCalendarDao(): HolidayCalendarDao
    abstract fun holidayDao(): HolidayDao

    abstract fun clazzAssignmentDao(): ClazzAssignmentDao

    abstract fun courseAssignmentSubmissionDao(): CourseAssignmentSubmissionDao

    abstract fun courseAssignmentSubmissionFileDao(): CourseAssignmentSubmissionFileDao

    abstract fun courseAssignmentMarkDao(): CourseAssignmentMarkDao

    abstract fun commentsDao(): CommentsDao

    abstract fun siteDao(): SiteDao

    abstract fun siteTermsDao(): SiteTermsDao

    abstract fun personParentJoinDao(): PersonParentJoinDao

    abstract fun scopedGrantDao(): ScopedGrantDao

    abstract fun errorReportDao(): ErrorReportDao

    abstract fun personAuth2Dao(): PersonAuth2Dao

    abstract fun userSessionDao(): UserSessionDao

    abstract fun contentEntryImportJobDao(): ContentEntryImportJobDao

    abstract fun coursePictureDao(): CoursePictureDao

    abstract fun contentEntryPictureDao(): ContentEntryPictureDao

    abstract fun messageDao(): MessageDao

    abstract fun peerReviewerAllocationDao(): PeerReviewerAllocationDao

    abstract fun discussionPostDao(): DiscussionPostDao

    abstract fun externalAppPermissionDao(): ExternalAppPermissionDao

    abstract fun contentEntryVersionDao(): ContentEntryVersionDao

    abstract fun transferJobDao(): TransferJobDao

    abstract fun transferJobItemDao(): TransferJobItemDao

    abstract fun cacheLockJoinDao(): CacheLockJoinDao

    abstract fun offlineItemDao(): OfflineItemDao

    abstract fun deletedItemDao(): DeletedItemDao

    abstract fun enrolmentRequestDao(): EnrolmentRequestDao

    abstract fun coursePermissionDao(): CoursePermissionDao

    abstract fun systemPermissionDao(): SystemPermissionDao

    abstract fun courseBlockPictureDao(): CourseBlockPictureDao

    abstract fun contentEntryPicture2Dao(): ContentEntryPicture2Dao

    abstract fun transferJobErrorDao(): TransferJobErrorDao

    abstract fun studentResultDao(): StudentResultDao

    abstract fun verbLangMapEntryDao(): VerbLangMapEntryDao

    abstract fun groupMemberActorJoinDao(): GroupMemberActorJoinDao

    abstract fun activityLangMapEntryDao(): ActivityLangMapEntryDao

    abstract fun activityInteractionDao(): ActivityInteractionDao

    abstract fun activityExtensionDao(): ActivityExtensionDao

    abstract fun statementContextActivityJoinDao(): StatementContextActivityJoinDao

    abstract fun xapiSessionEntityDao(): XapiSessionEntityDao

    abstract fun statementEntityJsonDao(): StatementEntityJsonDao

    abstract fun personPasskeyDao():PersonPasskeyDao

    abstract fun stateEntityDao(): StateEntityDao

    abstract fun stateDeleteCommandDao(): StateDeleteCommandDao

    abstract fun clazzInviteDao() : ClazzInviteDao

}
