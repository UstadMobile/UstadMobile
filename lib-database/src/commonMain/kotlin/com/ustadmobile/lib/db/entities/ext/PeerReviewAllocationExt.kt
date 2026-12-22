package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.PeerReviewerAllocation

fun PeerReviewerAllocation.shallowCopy(block: PeerReviewerAllocation.() -> Unit): PeerReviewerAllocation = copy().apply(block)
