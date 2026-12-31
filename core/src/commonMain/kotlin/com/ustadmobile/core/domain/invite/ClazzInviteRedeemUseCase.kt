package com.ustadmobile.core.domain.invite

import com.ustadmobile.core.db.UmAppDatabase
import com.ustadmobile.core.domain.clazzenrolment.pendingenrolment.EnrolIntoCourseUseCase
import com.ustadmobile.core.impl.UstadMobileSystemImpl
import com.ustadmobile.lib.util.getSystemTimeInMillis
import com.ustadmobile.lib.db.entities.ClazzEnrolment
import com.ustadmobile.lib.db.entities.ClazzInvite
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.db.withDoorTransactionAsync

data class ClazzRedeemResult(
    val message: String
)

class ClazzInviteRedeemUseCase(
    private val enrolIntoCourseUseCase: EnrolIntoCourseUseCase,
    private val db: UmAppDatabase,
    private val repo: UmAppDatabase?,
    private val systemImpl: UstadMobileSystemImpl,
) {

    suspend operator fun invoke(
        inviteCode: String,
        isAccepting: Boolean,
        personUid: Long
    ): ClazzRedeemResult {
        val effectiveDb = (repo ?: db)
        val clazzInviteWithTimeZone = effectiveDb.clazzInviteDao()
            .findClazzInviteEntityForInviteToken(inviteCode)
        val clazzInvite = clazzInviteWithTimeZone?.clazzInvite ?:
            throw ClazzInviteRedeemException("Invite not found", Res.string.invalid_invite_code)

        if(clazzInvite.inviteStatus==ClazzInvite.STATUS_REVOKED){
            throw ClazzInviteRedeemException("Invite code is revoked",Res.string.invitation_is_revoked)
        }

        if(clazzInvite.inviteStatus != ClazzInvite.STATUS_PENDING) {
            throw ClazzInviteRedeemException("Invite already used", Res.string.invite_has_been_used)
        }

        if (clazzInvite.inviteExpire < getSystemTimeInMillis()){
            throw ClazzInviteRedeemException("Invite code is expired",Res.string.invite_code_expired)
        }
        if (isAccepting) {
            val enrolmentUid = enrolIntoCourseUseCase(
                enrolment = ClazzEnrolment(
                    clazzUid = clazzInvite.ciClazzUid,
                    personUid = personUid,
                    role = clazzInvite.ciRoleId.toInt()
                ),
                timeZoneId = clazzInviteWithTimeZone.timeZone ?: "UTC",
            )

            effectiveDb.withDoorTransactionAsync {
                effectiveDb.clazzEnrolmentDao().updateClazzEnrolmentInviteUid(
                    clazzEnrolmentInviteUid = clazzInvite.ciUid,
                    clazzEnrolmentUid = enrolmentUid,
                    updateTime = getSystemTimeInMillis()
                )

                effectiveDb.clazzInviteDao().updateInviteStatus(
                    status = ClazzInvite.STATUS_ACCEPTED,
                    ciUid = clazzInvite.ciUid,
                    updateTime = getSystemTimeInMillis(),
                )
            }

            return ClazzRedeemResult(systemImpl.getString(Res.string.invite_code_redeemed))
        }else{
            //Update the status of clazz invite that invite code is declined
            effectiveDb.clazzInviteDao().updateInviteStatus(
                status = ClazzInvite.STATUS_DECLINED,
                ciUid = clazzInvite.ciUid,
                updateTime = getSystemTimeInMillis(),
            )

            return ClazzRedeemResult(systemImpl.getString(Res.string.invite_declined))
        }
    }
}
