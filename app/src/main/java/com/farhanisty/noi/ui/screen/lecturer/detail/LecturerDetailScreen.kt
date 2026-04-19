package com.farhanisty.noi.ui.screen.lecturer.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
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
import com.farhanisty.noi.ui.components.MediumSubjectCard
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.AncentButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun LecturerDetailScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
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
                        DarkOutlinedButton("Kelola") {
                            navHostController.navigate("edit_lecturer_screen/1")
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(top = 24.dp, start = 16.dp, end = 16.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .padding(bottom = 12.dp)
                ) {
                    Text(
                        "Bagus Lanang S.Kom",
                        fontFamily = FontFamily(Font(R.font.poppins_semibolditalic)),
                        fontSize = 32.sp,
                        color = dark
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "NIP: 88732183627412837",
                            fontFamily = FontFamily(Font(R.font.poppins_regular)),
                            fontSize = 12.sp,
                            color = dark
                        )
                        Icon(
                            Icons.Default.FavoriteBorder,
                            modifier = Modifier.size(16.dp),
                            contentDescription = null
                        )
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Divider(
                        thickness = 1.dp,
                        color = Color(0xFFDDDDDD)
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Default.Call,
                                    contentDescription = null
                                )
                                Text(
                                    "Hubungi Dosen",
                                    color = dark,
                                    fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                                    fontSize = 16.sp
                                )
                            }

                            DarkOutlinedButton(
                                text = "Tambah Kontak"
                            ) {
                                navHostController.navigate(Screen.AddLecturerContact.route)
                            }
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            listOf<String>("Whatsapp", "E-mail").forEach {
                                AncentButton(
                                    text = it,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) { }
                            }

                            DarkOutlinedButton(
                                text = "Edit",
                                modifier = Modifier
                                    .fillMaxWidth()
                            ) { }
                        }
                    }

                    Divider(
                        thickness = 1.dp,
                        color = Color(0xFFDDDDDD)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Call,
                            contentDescription = null
                        )
                        Text(
                            "Mata Kuliah",
                            color = dark,
                            fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                            fontSize = 16.sp
                        )
                    }

                    DarkOutlinedButton(
                        text = "Tambah Matkul"
                    ) {
                        navHostController.navigate(Screen.CreateSubject.route)
                    }
                }

                Text(
                    "1 Matkul",
                    fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                    fontSize = 12.sp
                )

                Column {
                    MediumSubjectCard(subjectScreenState.subjects[0].subject, modifier = Modifier.fillMaxWidth()) {
                        navHostController.navigate("detail_subject_screen/1")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LecturerDetailScreenPreview() {
    val navHostController = rememberNavController()

    NoiTheme {
        LecturerDetailScreen(navHostController)
    }
}