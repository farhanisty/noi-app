package com.farhanisty.noi.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.theme.dark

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