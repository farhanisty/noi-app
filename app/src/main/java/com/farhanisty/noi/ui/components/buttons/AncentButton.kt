package com.farhanisty.noi.ui.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.theme.Pink
import com.farhanisty.noi.ui.theme.Yellow
import com.farhanisty.noi.ui.theme.dark
import com.farhanisty.noi.ui.theme.light

@Composable
fun AncentButton(text: String , modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(0.dp, dark),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(
            horizontal = 12.dp,
            vertical = 0.dp
        ),
        colors = ButtonColors(
            contentColor = Yellow,
            containerColor = Yellow,
            disabledContentColor = Yellow,
            disabledContainerColor = Yellow
        ),
        modifier = modifier
    ) {
        Text(
            text,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontSize = 12.sp,
            color = dark
        )
    }
}

@Preview
@Composable
private fun AncentButtonPreview() {
    AncentButton(
        "Coba"
    ) { }
}