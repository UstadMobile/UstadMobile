package com.ustadmobile.view.clazz.edit

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.hooks.useStringProvider
import com.ustadmobile.lib.db.entities.CourseBlock
import mui.material.*
import mui.icons.material.Folder
import mui.icons.material.Article
import mui.icons.material.Collections
import mui.icons.material.Assignment
import mui.icons.material.Forum
import react.FC
import react.Props
import react.ReactNode


external interface AddCourseDialogProps: Props {
    var open: Boolean

    var onClose: ((event: dynamic, reason: String) -> Unit)?

    var onClickAddBlock: (Int) -> Unit
}


val AddCourseBlockDialog = FC<AddCourseDialogProps> { props ->
    val strings = useStringProvider()

    Dialog {
        open = props.open

        onClose = props.onClose

        List {
            ListItem {
                ListItemButton {
                    id = "add_module"
                    onClick = {
                        props.onClickAddBlock(CourseBlock.BLOCK_MODULE_TYPE)
                    }
                    ListItemIcon {
                        Folder()
                    }

                    ListItemText {
                        primary = ReactNode(strings[Res.string.module])
                        secondary = ReactNode(strings[Res.string.course_module])
                    }
                }
            }

            ListItem {
                ListItemButton {
                    id = "add_text_block"
                    onClick = {
                        props.onClickAddBlock(CourseBlock.BLOCK_TEXT_TYPE)
                    }
                    ListItemIcon {
                        Article()
                    }

                    ListItemText {
                        primary = ReactNode(strings[Res.string.text])
                        secondary = ReactNode(strings[Res.string.formatted_text_to_show_to_course_participants])
                    }
                }
            }

            ListItem {
                ListItemButton {
                    id = "add_content_block"
                    onClick = {
                        props.onClickAddBlock(CourseBlock.BLOCK_CONTENT_TYPE)
                    }
                    ListItemIcon {
                        Collections()
                    }

                    ListItemText {
                        primary = ReactNode(strings[Res.string.content])
                        secondary = ReactNode(strings[Res.string.add_course_block_content_desc])
                    }
                }
            }

            ListItem {
                ListItemButton {
                    id = "add_assignment_block"
                    onClick = {
                        props.onClickAddBlock(CourseBlock.BLOCK_ASSIGNMENT_TYPE)
                    }
                    ListItemIcon {
                        Assignment()
                    }

                    ListItemText {
                        primary = ReactNode(strings[Res.string.assignment])
                        secondary = ReactNode(strings[Res.string.add_assignment_block_content_desc])
                    }
                }
            }

            ListItem {
                ListItemButton {
                    id = "add_discussion_block"
                    onClick = {
                        props.onClickAddBlock(CourseBlock.BLOCK_DISCUSSION_TYPE)
                    }
                    ListItemIcon {
                        Forum()
                    }

                    ListItemText {
                        primary = ReactNode(strings[Res.string.discussion_board])
                        secondary = ReactNode(strings[Res.string.add_discussion_board_desc])
                    }
                }
            }
        }
    }
}
