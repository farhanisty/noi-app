package com.farhanisty.noi.ui.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.farhanisty.noi.ui.screen.home.HomeScreen
import com.farhanisty.noi.ui.screen.lecturer.LecturerScreen
import com.farhanisty.noi.ui.screen.lecturer.LecturerViewModel
import com.farhanisty.noi.ui.screen.lecturer.contact.AddLecturerContactScreen
import com.farhanisty.noi.ui.screen.lecturer.create.CreateLecturerScreen
import com.farhanisty.noi.ui.screen.lecturer.create.CreateLecturerViewModel
import com.farhanisty.noi.ui.screen.lecturer.detail.LecturerDetailScreen
import com.farhanisty.noi.ui.screen.lecturer.edit.EditLecturerScreen
import com.farhanisty.noi.ui.screen.subject.SubjectScreen
import com.farhanisty.noi.ui.screen.subject.SubjectViewModel
import com.farhanisty.noi.ui.screen.subject.create.CreateSubjectScreen
import com.farhanisty.noi.ui.screen.subject.detail.SubjectDetailScreen
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.screen.task.TaskScreen
import com.farhanisty.noi.ui.screen.task.create.CreateTaskScreen
import com.farhanisty.noi.ui.screen.task.detail.TaskDetailScreen
import com.farhanisty.noi.ui.screen.task.edit.EditTaskScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(
            route = Screen.Home.route
        ) {
            HomeScreen(navController)
        }

        composable(
            route = Screen.Task.route
        ) {
            TaskScreen(navController)
        }

        composable(
            route = Screen.CreateTask.route
        ) {
            CreateTaskScreen(navController)
        }

        composable(
            route = Screen.EditTask.route
        ) {
            EditTaskScreen(navController)
        }

        composable(
            route = Screen.TaskDetail.route
        ) {
            TaskDetailScreen(navController)
        }

        composable(
            route = Screen.Lecturer.route
        ) {
            val lecturerViewModel = koinViewModel<LecturerViewModel>()
            val state by lecturerViewModel.state.collectAsState()

            LecturerScreen(state, lecturerViewModel::onEvent, navController)
        }

        composable(
            route = Screen.CreateLecturer.route
        ) {
            val createLecturerViewModel = koinViewModel<CreateLecturerViewModel>()
            val state by createLecturerViewModel.state.collectAsState()
            CreateLecturerScreen(state, createLecturerViewModel::onEvent, navController)
        }

        composable(
            route = Screen.LecturerDetail.route
        ) { backStackEntry ->
            LecturerDetailScreen(navController)
        }

        composable(
            route = Screen.EditLecturer.route
        ) { backStackEntry ->
            EditLecturerScreen(navController)
        }

        composable(
            route = Screen.AddLecturerContact.route
        ) { backStackEntry ->
            AddLecturerContactScreen(navController)
        }

        composable(
            route = Screen.Subject.route
        ) {
            val subjectViewModel: SubjectViewModel = koinViewModel()
            val state by subjectViewModel.state.collectAsState()
            SubjectScreen(navController, state)
        }

        composable(
            route = Screen.CreateSubject.route
        ) {
            CreateSubjectScreen(navController)
        }

        composable(
            route = Screen.SubjectDetail.route
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            val subject = subjectScreenState.subjects[0]
            SubjectDetailScreen(
                navController,
                subject
            )
        }
    }
}