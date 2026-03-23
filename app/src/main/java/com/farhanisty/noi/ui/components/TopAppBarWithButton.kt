package com.farhanisty.noi.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.theme.dark

@Composable
fun TopAppBarWithButton(onDrawerButtonClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        Icon(
            Icons.Default.Menu,
            contentDescription = null,
            modifier= Modifier
                .size(24.dp)
                .clickable {
                    onDrawerButtonClick()
                },
            tint = dark,
        )

        DarkOutlinedButton("Tambah Matkul") { }
    }
}