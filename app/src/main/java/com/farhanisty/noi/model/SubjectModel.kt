package com.farhanisty.noi.model

import com.farhanisty.noi.model.schedule.ScheduleModel

data class SubjectModel(
    val name: String,
    val credits: Int,
    val classRoom: String,
    val lecturer: LecturerModel,
    val schedule: ScheduleModel
)
