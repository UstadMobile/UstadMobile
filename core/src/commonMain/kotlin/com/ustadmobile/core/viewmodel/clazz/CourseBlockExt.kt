package com.ustadmobile.core.viewmodel.clazz

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.CourseBlock
import org.jetbrains.compose.resources.StringResource

val CourseBlock.blockTypeStringResource: StringResource
    get() = when(cbType) {
        CourseBlock.BLOCK_TEXT_TYPE -> Res.string.text
        CourseBlock.BLOCK_CONTENT_TYPE -> Res.string.content
        CourseBlock.BLOCK_MODULE_TYPE -> Res.string.module
        CourseBlock.BLOCK_ASSIGNMENT_TYPE -> Res.string.assignment
        CourseBlock.BLOCK_DISCUSSION_TYPE -> Res.string.discussion_board
        else -> Res.string.blank
    }

