package com.farhanisty.noi.ui.route

sealed class Screen(
    val route: String
) {
    data object Home: Screen("home_screen")
    data object Subject: Screen("subject_screen")
    data object Task: Screen("task_screen")
    data object Lecturer: Screen("lecturer_screen")
    data object SubjectDetail: Screen("detail_subject_screen/{id}")
    data object CreateSubject: Screen("create_subject")
}