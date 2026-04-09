package com.farhanisty.noi.ui.screen.subject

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
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.components.SearchBar
import com.farhanisty.noi.ui.components.SubjectCard
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun SubjectScreen(navHostController: NavHostController, subjectScreenState: SubjectScreenState) {
    var text by remember { mutableStateOf("") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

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
                        })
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
                        DarkOutlinedButton("Tambah Matkul") {
                            navHostController.navigate(Screen.CreateSubject.route)
                        }
                    }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier=Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            "Daftar Matkul",
                            fontFamily= FontFamily(Font(R.font.poppins_bold)),
                            letterSpacing = -(0.05.em),
                            fontSize = 48.sp,
                            color = dark
                        )

                        SearchBar(text, "Cari Matkul", { text = it })

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                        ) {
                            PrimaryButton("Jadwal Terdekat") { }

                            DarkOutlinedButton("Abjad") { }
                        }

                        Text(
                            "${subjectScreenState.subjects.size} Mata Kuliah",
                            fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                            letterSpacing = -(0.05.em),
                            fontSize = 12.sp
                        )
                    }

                }

                items(subjectScreenState.subjects) { subject ->
                    SubjectCard(subject.subject, onSubjectClick = {
                        navHostController.navigate("detail_subject_screen/1")
                    })
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun SubjectPreview() {
    val navHostController = rememberNavController()

    NoiTheme {
        Scaffold { innerPadding ->
            SubjectScreen(
                navHostController,
                SubjectScreenState(subjects = subjectScreenState.subjects)
            )
        }
    }
}