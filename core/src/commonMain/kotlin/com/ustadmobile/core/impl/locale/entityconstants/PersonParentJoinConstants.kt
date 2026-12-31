package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.PersonParentJoin

object PersonParentJoinConstants {

    val RELATIONSHIP_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.mother, PersonParentJoin.RELATIONSHIP_MOTHER),
        MessageIdOption2(Res.string.father, PersonParentJoin.RELATIONSHIP_FATHER),
        MessageIdOption2(Res.string.other_legal_guardian, PersonParentJoin.RELATIONSHIP_OTHER_LEGAL_GUARDIAN),
        MessageIdOption2(Res.string.other, PersonParentJoin.RELATIONSHIP_OTHER),
    )
}