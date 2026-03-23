package com.farhanisty.noi.ui.screen.subject.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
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
import com.farhanisty.noi.ui.screen.subject.SubjectState
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun SubjectDetailScreen(navHostController: NavHostController,subjectState: SubjectState) {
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
                TopAppBarWithButton(onDrawerButtonClick = {
                    scope.launch {
                        drawerState.open()
                    }
                })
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
                        .background(subjectState.color)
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
                        BottomSubjectCard(subjectState)
                    Divider(
                        color = dark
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
        Scaffold { innerPadding ->
            SubjectDetailScreen(navHostController, subjectScreenState.subjects[0])
        }
    }
}