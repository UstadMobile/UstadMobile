package com.ustadmobile.lib.db.entities.xapi

import androidx.room.Entity
import androidx.room.Index
import com.ustadmobile.lib.db.entities.TRIGGER_CONDITION_WHERE_NEWER
import com.ustadmobile.lib.db.entities.TRIGGER_UPSERT
import kotlinx.serialization.Serializable

/**
 * See XapiGroup.toGroupEntities for further details on the mapping between the Xapi Spec and the
 * database entities.
 */
@Entity(
    primaryKeys = arrayOf("gmajGroupActorUid", "gmajMemberActorUid"),
    indices = arrayOf(
        //Queries that join from statement will join using the actor uid for the group
        Index("gmajGroupActorUid", name = "idx_groupmemberactorjoin_gmajgroupactoruid"),

        //Queries that join from the actor (e.g. person related) will join using the actor uid
        Index("gmajMemberActorUid", name = "idx_groupmemberactorjoin_gmajmemberactoruid")
    )
)
@Serializable
data class GroupMemberActorJoin(
    var gmajGroupActorUid: Long = 0,
    var gmajMemberActorUid: Long = 0,

    //Not automatically set so the api can ensure this is an exact match with the Group ActorEntity
    var gmajLastMod: Long = 0,
) {
    companion object {

        const val TABLE_ID = 4232

    }
}
