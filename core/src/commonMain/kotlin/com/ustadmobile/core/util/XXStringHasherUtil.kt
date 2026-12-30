package com.ustadmobile.core.util

import org.openeel.libxxhash.XXStringHasher

fun XXStringHasher.toLongOrHash(string: String): Long =
    string.toLongOrNull() ?: hash(string)
