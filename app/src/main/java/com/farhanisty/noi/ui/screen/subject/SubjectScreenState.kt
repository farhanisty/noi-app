package com.farhanisty.noi.ui.screen.subject

import androidx.compose.ui.graphics.Color
import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.SubjectModel
import com.farhanisty.noi.model.schedule.Day
import com.farhanisty.noi.model.schedule.ScheduleModel
import com.farhanisty.noi.model.schedule.TimeModel

data class SubjectState(
    val subject: SubjectModel,
)

data class SubjectScreenState(
    val subjects: List<SubjectState>
)

val subjectScreenState = SubjectScreenState(
    subjects = listOf(
        SubjectState(
            subject = SubjectModel(
                id = "1",
                name = "Bahasa Indonesia",
                credits = 3,
                classRoom = "Patt 3 3b",
                lecturer = LecturerModel("1", "Hermanto S.pd"),
                schedule = ScheduleModel(
                    day = Day.MONDAY,
                    startTime = TimeModel(7,0),
                    endTime = TimeModel(10,0)
                ),
                color = Color(0XFFF4C2E7),
                hintColor = Color(0xFFFFDDF6)
            ),
        )
    )
)