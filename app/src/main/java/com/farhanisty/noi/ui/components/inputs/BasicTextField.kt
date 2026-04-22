package com.farhanisty.noi.ui.components.inputs

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.screen.lecturer.create.CreateLecturerScreenEvent
import com.farhanisty.noi.ui.theme.dark

@Composable
fun BasicTextField(value: String, placeholder: String, enabled: Boolean = true, onValueChange: (String) -> Unit = {}, modifier: Modifier = Modifier) {
    TextField(
        value = value,
        placeholder = {
            Text(
                placeholder,
                color = Color(0x99676C72),
                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                fontSize = 12.sp
            )
        },
        onValueChange = onValueChange,
        colors = TextFieldDefaults.colors(
            focusedTextColor = dark,
            disabledTextColor = Color.Gray,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent
        ),
        textStyle = TextStyle(
            fontSize = 12.sp,
            color = dark,
            fontFamily = FontFamily(Font(R.font.poppins_medium))
        ),
        enabled = enabled,
        modifier = modifier
    )
}