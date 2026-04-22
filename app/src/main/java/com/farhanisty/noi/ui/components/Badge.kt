package com.farhanisty.noi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.ui.theme.light
import com.farhanisty.noi.R

@Composable
fun SuccessBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(1000.dp))
            .background(Color.Green)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = light,
            fontFamily = FontFamily(Font(R.font.poppins_semibold)),
            fontSize = 12.sp
        )
    }
}

@Composable
fun DangerBadge(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(1000.dp))
            .background(Color.Red)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = light,
            fontFamily = FontFamily(Font(R.font.poppins_semibold)),
            fontSize = 12.sp
        )
    }
}

@Preview
@Composable
private fun SuccessBadgePreview() {
    SuccessBadge("Selesai")
}

@Preview
@Composable
private fun DangerBadgePreview() {
    DangerBadge("3 Hari 2 Jam Lagi")
}