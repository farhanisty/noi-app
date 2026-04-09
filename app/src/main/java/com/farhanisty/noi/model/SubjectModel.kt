package com.farhanisty.noi.model

import androidx.compose.ui.graphics.Color
import com.farhanisty.noi.model.schedule.ScheduleModel

data class SubjectModel(
    val name: String,
    val credits: Int,
    val classRoom: String,
    val lecturer: LecturerModel,
    val schedule: ScheduleModel,
    val color: Color,
    val hintColor: Color
)
