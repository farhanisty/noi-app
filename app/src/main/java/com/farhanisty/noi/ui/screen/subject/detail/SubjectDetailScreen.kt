package com.farhanisty.noi.ui.screen.subject.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.BottomSubjectCard
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.screen.subject.SubjectState
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.Danger
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(navHostController: NavHostController,subjectState: SubjectState) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val sheetState = rememberBottomSheetScaffoldState()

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
        BottomSheetScaffold(
            scaffoldState = sheetState,
            sheetContent = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Aksi",
                        fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                        fontSize = 20.sp,
                        color = dark
                    )
                }
            },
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
                        DarkOutlinedButton("Kelola") { }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(topStart=12.dp, topEnd = 12.dp))
                        .background(subjectState.subject.color)
                        .padding(horizontal = 16.dp, vertical = 24.dp)
                ) {
                    Text(
                        "Bahasa Indonesia",
                        fontFamily= FontFamily(Font(R.font.poppins_bold)),
                        letterSpacing = -(0.05.em),
                        lineHeight = 1.em,
                        fontSize = 64.sp,
                        color = dark
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Heriyanto S.Kom",
                            fontFamily= FontFamily(Font(R.font.poppins_regular)),
                            fontSize = 16.sp,
                            color = dark
                        )

                        Text(
                            "Patt 3 3b",
                            fontFamily= FontFamily(Font(R.font.poppins_regular)),
                            fontSize = 16.sp,
                            color = dark
                        )
                    }

                    Divider(
                        color = dark
                    )
                        BottomSubjectCard(subjectState.subject)
                    Divider(
                        color = dark
                    )
                }

                Spacer(Modifier.height(36.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = null
                        )
                        Text(
                            "Tugas",
                            fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                            fontSize = 16.sp,
                            color = dark
                        )
                    }

                    DarkOutlinedButton("Tambah Tugas") { }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Column {
                            Text(
                                "3 Hari 25 Menit Lagi",
                                fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                                fontSize = 12.sp,
                                color = Danger
                            )

                            Text(
                                "Tugas 1 - Mencari Kecubung",
                                fontFamily = FontFamily(Font(R.font.poppins_regular)),
                                fontSize = 20.sp,
                                color = dark
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Default.DateRange,
                                    contentDescription = null
                                )

                                Text(
                                    "15:59 WIB",
                                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                                    fontSize = 12.sp,
                                    color = dark
                                )

                                Text(
                                    "12 Maret 2026",
                                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                                    fontSize = 12.sp,
                                    color = dark
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .border(1.dp, dark, RoundedCornerShape(8.dp))
                                .size(24.dp)
                        )
                    }

                    Divider(
                        thickness = 1.dp,
                        color = dark
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Column {
                            Text(
                                "3 Hari 25 Menit Lagi",
                                fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                                fontSize = 12.sp,
                                color = Danger
                            )

                            Text(
                                "Tugas 1 - Mencari Kecubung",
                                fontFamily = FontFamily(Font(R.font.poppins_regular)),
                                fontSize = 20.sp,
                                color = dark
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Default.DateRange,
                                    contentDescription = null
                                )

                                Text(
                                    "15:59 WIB",
                                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                                    fontSize = 12.sp,
                                    color = dark
                                )

                                Text(
                                    "12 Maret 2026",
                                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                                    fontSize = 12.sp,
                                    color = dark
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .border(1.dp, dark, RoundedCornerShape(8.dp))
                                .size(24.dp)
                        )
                    }

                    Divider(
                        thickness = 1.dp,
                        color = dark
                    )
                }

                Spacer(Modifier.height(100.dp))

                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        "Lihat semua tugas",
                        fontFamily = FontFamily(Font(R.font.poppins_light)),
                        fontSize = 12.sp,
                        color = dark,
                        style = TextStyle(
                            textDecoration = TextDecoration.Underline
                        )
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SubjectDetailScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        SubjectDetailScreen(navHostController, subjectScreenState.subjects[0])
    }
}