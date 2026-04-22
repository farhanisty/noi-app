package com.farhanisty.noi.ui.screen.task.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.DangerBadge
import com.farhanisty.noi.ui.components.MediumSubjectCard
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun TaskDetailScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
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
                            modifier = Modifier
                                .size(24.dp),
                            tint = dark,
                        )
                    },
                    rightSide = {
                        DarkOutlinedButton("Kelola") {
                            navHostController.navigate(Screen.EditTask.route)
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .padding(top = 10.dp)
            ) {
                DangerBadge("3 Hari 2 Jam Lagi")

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Tugas 1 - Mencari Kecubung",
                        fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                        fontSize = 20.sp,
                        color = dark
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Default.Send,
                            contentDescription = null,
                            tint = Color.Blue,
                            modifier = Modifier
                                .size(15.dp)
                        )

                        Text(
                            "Link Pengumpulan",
                            fontFamily = FontFamily(Font(R.font.poppins_medium)),
                            fontSize = 12.sp,
                            color = Color.Blue
                        )
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Divider(
                        thickness = 1.dp,
                        color = Color.Gray
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.DateRange,
                                contentDescription = null,
                                modifier = Modifier
                                    .size(16.dp)
                            )

                            Text(
                                "Deadline",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                                fontSize = 12.sp
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Text(
                                "Kamis, 3 Maret 2026",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                fontSize = 12.sp
                            )

                            Text(
                                "23:59 WIB",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                                fontSize = 12.sp
                            )
                        }
                    }

                    Divider(
                        thickness = 1.dp,
                        color = Color.Gray
                    )
                }

                MediumSubjectCard(
                    subjectModel = subjectScreenState.subjects[0].subject,
                    modifier = Modifier
                        .fillMaxWidth()
                )

                PrimaryButton(
                    "Tandai Selesai",
                    modifier = Modifier
                        .fillMaxWidth()
                ) { }
            }
        }
    }
}

@Preview
@Composable
private fun TaskDetailScreenPreview() {
    val navHostController = rememberNavController()

    NoiTheme {
        TaskDetailScreen(navHostController)
    }
}