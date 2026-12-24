package com.ustadmobile.util.ext

import com.ustadmobile.core.impl.locale.StringProviderJs
import com.ustadmobile.core.generated.resources.*

fun StringProviderJs.yesOrNoString(yes: Boolean?): String {
    return this[ if(yes == true) Res.string.yes else Res.string.no ]
}
