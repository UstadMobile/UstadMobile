package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.DiscussionPost

fun DiscussionPost.shallowCopy(block: DiscussionPost.() -> Unit): DiscussionPost =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")