package com.farhanisty.noi.ui.screen.subject.create

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.AncentButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.Yellow
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun CreateSubjectScreen(navHostController: NavHostController) {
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
                        DarkOutlinedButton("Batal") {
                            navHostController.popBackStack()
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(32.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .border(2.dp, dark, RoundedCornerShape(1000.dp))
                                .size(24.dp)
                                .background(Color(0xFFCADBFF))
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .size(24.dp)
                                .background(Color(0xFFF4C2E7))
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .size(24.dp)
                                .background(Color(0xFFCAFFE0))
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TextField(
                            value = "",
                            placeholder = {
                                Text(
                                    "Mata Kuliah",
                                    color = Color(0x99676C72),
                                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                    fontSize = 12.sp
                                )
                            },
                            onValueChange = {},
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                        )

                        TextField(
                            value = "",
                            placeholder = {
                                Text(
                                    "Ruang",
                                    color = Color(0x99676C72),
                                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                    fontSize = 12.sp
                                )
                            },
                            onValueChange = {},
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            "Jumlah SKS",
                            color = dark,
                            fontFamily = FontFamily(Font(R.font.poppins_medium)),
                            fontSize = 12.sp
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),

                            ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ){
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, dark, RoundedCornerShape(12.dp))
                                        .size(32.dp)
                                ) {
                                    Text(
                                        "1",
                                        color = dark,
                                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                        fontSize = 12.sp
                                    )
                                }

                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, dark, RoundedCornerShape(12.dp))
                                        .size(32.dp)
                                ) {
                                    Text(
                                        "2",
                                        color = dark,
                                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                        fontSize = 12.sp
                                    )
                                }

                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, dark, RoundedCornerShape(12.dp))
                                        .size(32.dp)
                                        .background(Yellow)
                                ) {
                                    Text(
                                        "3",
                                        color = dark,
                                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                        fontSize = 12.sp
                                    )
                                }
                            }

                            TextField(
                                value = "",
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Number
                                ),
                                placeholder = {
                                    Text(
                                        "Custom",
                                        color = Color(0x99676C72),
                                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                        fontSize = 12.sp
                                    )
                                },
                                onValueChange = {},
                                colors = TextFieldDefaults.colors(
                                    focusedTextColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    disabledContainerColor = Color.Transparent
                                ),
                                modifier = Modifier
                                    .width(85.dp)
                            )
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                "Jam Mulai",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                fontSize = 12.sp
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                var hour by remember { mutableStateOf(0) }
                                var minute by remember { mutableStateOf(0) }

                                NumberPicker(
                                    range = 0..23,
                                    selected = hour,
                                    onSelectedChange = { hour = it }
                                )

                                NumberPicker(
                                    range = 0..59,
                                    selected = minute,
                                    onSelectedChange = { minute = it }
                                )
                            }
                        }

                        TextField(
                            value = "",
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            placeholder = {
                                Text(
                                    "Durasi(m)",
                                    color = Color(0x99676C72),
                                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                    fontSize = 12.sp
                                )
                            },
                            onValueChange = {},
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .width(100.dp)
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                "Jam Selesai",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                fontSize = 12.sp
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                var hour by remember { mutableStateOf(0) }
                                var minute by remember { mutableStateOf(0) }

                                NumberPicker(
                                    range = 0..23,
                                    selected = hour,
                                    onSelectedChange = { hour = it }
                                )

                                NumberPicker(
                                    range = 0..59,
                                    selected = minute,
                                    onSelectedChange = { minute = it }
                                )
                            }
                        }
                    }



                    FlowRow (
                        horizontalArrangement = Arrangement.spacedBy(12.dp),

                        ) {
                        val days = listOf<String>(
                            "Senin",
                            "Selasa",
                            "Rabu",
                            "Kamis",
                            "Jumat",
                            "Sabtu"
                        )

                        val selectedDay = "Rabu"

                        days.forEach {
                            if(it == selectedDay) {
                                AncentButton(it) { }
                            } else {
                                DarkOutlinedButton(it) { }
                            }
                        }
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null)

                            Text(
                                "Farhannivta Ramadhana S.Kom",
                                color = dark,
                                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                fontSize = 12.sp
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null)

                            Text(
                                "Ketuk untuk tambah dosen",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                                fontSize = 12.sp
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        PrimaryButton("Tambah Mata Kuliah",
                            modifier = Modifier.fillMaxWidth()) { }
                    }
                }
            }
        }
    }



}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NumberPicker(
    range: IntRange,
    selected: Int,
    onSelectedChange: (Int) -> Unit
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = selected)
    val flingBehavior = rememberSnapFlingBehavior(listState)

    var selectedIndex by remember { mutableStateOf(selected) }

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo }
            .collect { visibleItems ->
                val center = visibleItems.minByOrNull {
                    kotlin.math.abs(
                        (it.offset + it.size / 2) -
                                (listState.layoutInfo.viewportEndOffset / 2)
                    )
                }

                center?.let {
                    val value = range.elementAt(it.index)
                    selectedIndex = it.index
                    onSelectedChange(value)
                }
            }
    }

    Box(
        modifier = Modifier
            .height(30.dp)
            .width(30.dp)
    ) {
        LazyColumn(
            state = listState,
            flingBehavior = flingBehavior,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(range.toList()) { index, number ->
                Text(
                    text = number.toString().padStart(2, '0'),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    modifier = Modifier
                        .clickable {
                            onSelectedChange(number)
                        }
                )
            }
        }

        Column(
            modifier = Modifier.matchParentSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Divider(thickness = 1.dp, color = dark)
            Divider(thickness = 1.dp, color = dark)
        }
    }
}

@Preview
@Composable
private fun CreateSubjectScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        CreateSubjectScreen(navHostController)
    }
}