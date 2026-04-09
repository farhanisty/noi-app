package com.farhanisty.noi.ui.screen.task

import com.farhanisty.noi.ui.screen.subject.SubjectState
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import java.time.LocalDateTime


data class TaskScreenState(
    val doneTasks: List<TaskState>,
    val undoneTasks: List<TaskState>
)

data class TaskState(
    val isDone: Boolean = false,
    val name: String = "",
    val subject: SubjectState? = null,
    val deadline: LocalDateTime? = null
)

val taskScreenState = TaskScreenState(
    doneTasks = listOf(
        TaskState(
            true,
            "Tugas Adalah Pokoknya",
            subjectScreenState.subjects[0],
            LocalDateTime.now()
        )
    ),
    undoneTasks = listOf(
        TaskState(
            false,
            "Tugas 1 - Mencari Kecubung",
            subjectScreenState.subjects[0],
            LocalDateTime.now()
        ),
        TaskState(
            false,
            "Tugas Sosialisasi",
            subjectScreenState.subjects[0],
            LocalDateTime.now()
        ),
    )
)