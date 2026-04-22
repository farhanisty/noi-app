package com.farhanisty.noi.ui.screen.lecturer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.SearchBar
import com.farhanisty.noi.ui.components.SimpleSubjectCard
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.core.UiState
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun LecturerScreen(
    state: LecturerScreenState,
    onEvent: (LecturerScreenEvent) -> Unit,
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        onEvent(LecturerScreenEvent.LoadLecturers)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NoiNavigationDrawer(
                    navHostController = navHostController,
                    onCloseNavigation =
                        {
                            scope.launch {
                                drawerState.close()
                            }
                        }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBarWithButton(
                    icon = {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = null,
                            modifier= Modifier
                                .size(24.dp)
                                .clickable {
                                    scope.launch {
                                        drawerState.open()
                                    }
                                },
                            tint = dark,
                        )
                    },
                    rightSide = {
                        DarkOutlinedButton("Tambah Dosen") {
                            navHostController.navigate(Screen.CreateLecturer.route)
                        }
                    }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
            ) {
                item {
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Daftar Dosen",
                            fontFamily = FontFamily(Font(R.font.poppins_bold)),
                            letterSpacing = -(0.05.em),
                            fontSize = 48.sp,
                            color = dark
                        )

                        SearchBar(state.searchQuery, "Cari Dosen", {
                            onEvent(LecturerScreenEvent.onSearchQueryChanged(it))
                        })
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            state.filterLecturerList.forEach { filter ->
                                if(filter == state.activeFilter) {
                                    PrimaryButton(filter.label) { }
                                } else {
                                    DarkOutlinedButton(filter.label) {
                                        onEvent(LecturerScreenEvent.onActiveFilterChanged(filter))
                                    }
                                }
                            }
                        }

                        Text(
                            "${state.visibleLecturers.size} Dosen",
                            fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                            letterSpacing = -(0.05.em),
                            fontSize = 12.sp
                        )

                        if(state.uiState is UiState.Loading) {
                            Text("Loading Dek")
                        } else if(state.uiState is UiState.Error) {
                            Text("Error dek")
                        }
                    }
                }

                if(state.uiState is UiState.Success) {
                    items(state.visibleLecturers) { lecturer ->
                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .clickable {
                                    navHostController.navigate("lecturer_detail_screen/1")
                                }
                                .padding(top = 24.dp)
                        ) {
                            Text(
                                lecturer.lecturer.name,
                                fontFamily = FontFamily(Font(R.font.poppins_semibolditalic)),
                                fontSize = 20.sp,
                                color = dark,
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
                            )

                            lecturer.subjects.forEach { subject ->
                                SimpleSubjectCard(
                                    subjectModel = subject,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }

                            Divider(
                                thickness = 1.dp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LecturerScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        LecturerScreen(lecturerScreenState, {}, navHostController)
    }
}