package com.farhanisty.noi.model.schedule

enum class Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

data class ScheduleModel(
    val day: Day,
    val startTime: TimeModel,
    val endTime: TimeModel
)
