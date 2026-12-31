package com.ustadmobile.core.io.ext

import kotlinx.io.files.Path
import java.io.File

fun File.toUriString(): String = toURI().toString()

fun Path.toUriString(): String = File(toString()).toUriString()
