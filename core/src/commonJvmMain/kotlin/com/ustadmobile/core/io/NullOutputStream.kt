package com.ustadmobile.core.io

import java.io.OutputStream

object NullOutputStream : OutputStream() {
    override fun write(b: Int) = Unit

    override fun write(b: ByteArray, off: Int, len: Int) = Unit
}
