package com.farhanisty.noi.ui.screen.task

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowUp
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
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
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.SearchBar
import com.farhanisty.noi.ui.components.SimpleSubjectCard
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.Danger
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.Pink
import com.farhanisty.noi.ui.theme.Yellow
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun TaskScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var text by remember { mutableStateOf("") }

    var taskScreenState by remember { mutableStateOf(taskScreenState) }

    var isNotDoneExpanded by remember { mutableStateOf(true)}
    var isDoneExpanded by remember { mutableStateOf(true) }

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
                        DarkOutlinedButton("Tambah Tugas") {
                            navHostController.navigate(Screen.CreateTask.route)
                        }
                    }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier=Modifier
                    .padding(innerPadding)
                    .padding(vertical = 12.dp)
            ) {
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    ) {
                        Text(
                            "Daftar Tugas",
                            fontFamily = FontFamily(Font(R.font.poppins_bold)),
                            letterSpacing = -(0.05.em),
                            fontSize = 48.sp,
                            color = dark
                        )

                        SearchBar(text, "Cari Tugas", { text = it })
                    }

                    Spacer(modifier.height(24.dp))

                    TaskLabel(
                        "Belum Selesai (3)",
                        modifier.padding(horizontal = 16.dp),
                        isExpanded = isNotDoneExpanded,
                        onExpand = {
                            isNotDoneExpanded = !isNotDoneExpanded
                        }
                    )

                    Spacer(modifier.height(12.dp))
                }

                if(isNotDoneExpanded) {
                    items(taskScreenState.undoneTasks) { taskState ->
                        TaskComponent(
                            taskState,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                        )
                    }
                }

                item {
                    TaskLabel(
                        "Sudah Selesai (4)",
                        modifier.padding(horizontal = 15.dp),
                        isDoneExpanded,
                        {
                            isDoneExpanded = !isDoneExpanded
                        }
                    )
                    Spacer(modifier.height(12.dp))
                }

                if(isDoneExpanded) {

                    items(taskScreenState.doneTasks) { taskState ->
                        TaskComponent(
                            taskState,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TaskComponent(taskState: TaskState, modifier: Modifier = Modifier) {
    Column{
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .fillMaxWidth()
        ) {
            Column {
                if(!taskState.isDone) {
                    Text(
                        "3 Hari 25 menit lagi",
                        fontFamily = FontFamily(Font(R.font.poppins_semibold)),
                        fontSize = 12.sp,
                        color = Danger
                    )
                }

                Text(
                    taskState.name,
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

                Spacer(modifier.height(12.dp))


            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, dark, RoundedCornerShape(8.dp))
                    .size(24.dp)
                    .background(
                        if (taskState.isDone) Yellow else Color.Transparent
                    )
            )
        }

        if(taskState.subject != null) {
            Spacer(modifier.height(12.dp))
            Row(
                modifier
            ) {
                SimpleSubjectCard(taskState.subject.subject)
            }
        }

        Spacer(modifier.height(24.dp))

        Divider(
            thickness = 1.dp,
            color = dark
        )
    }
}

@Composable
fun TaskLabel(
    label: String,
    modifier: Modifier = Modifier,
    isExpanded: Boolean,
    onExpand: () -> Unit = {}
) {
    Column {
        Row(
            modifier = modifier
                .padding(vertical = 8.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                label,
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
                fontSize = 12.sp,
                color = dark
            )

            Icon(
                Icons.Default.KeyboardArrowUp,
                contentDescription = null,
                modifier = Modifier
                    .rotate(
                        if (isExpanded) 0f else 180f
                    )
                    .clickable {
                        onExpand()
                    }
            )
        }

        Divider(
            thickness = 1.dp,
            color = dark
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        Scaffold { innerPadding ->
            TaskScreen(navHostController)
        }
    }
}