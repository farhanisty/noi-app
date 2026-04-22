package com.farhanisty.noi.ui.components.buttons

import android.hardware.lights.Light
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.theme.LightPink
import com.farhanisty.noi.ui.theme.Pink
import com.farhanisty.noi.ui.theme.dark
import com.farhanisty.noi.ui.theme.light

@Composable
fun PrimaryButton(text: String, isEnable: Boolean = true, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(0.dp, dark),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(
            horizontal = 12.dp,
            vertical = 0.dp
        ),
        colors = ButtonColors(
            contentColor = Pink,
            containerColor = Pink,
            disabledContentColor = LightPink,
            disabledContainerColor = LightPink
        ),
        enabled = isEnable,
        modifier = modifier
    ) {
        Text(
            text,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontSize = 12.sp,
            color = light
        )
    }
}