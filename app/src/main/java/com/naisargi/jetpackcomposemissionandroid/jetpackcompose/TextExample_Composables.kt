package com.naisargi.jetpackcomposemissionandroid.jetpackcompose

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun TextExample() {
    Text(
        text = "Mission Android 2026",
        color = Color.Blue,
        fontSize = 30.sp,
        fontWeight = FontWeight.W300,
        fontFamily = FontFamily.Monospace,
        letterSpacing = 2.sp,
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextFieldExample() {
    var name by remember { mutableStateOf("") }
    TextField(
        value = name,
        onValueChange = { name = it },
        //label = { Text(text = "Enter Your Name") },
        placeholder = { Text(text = "Enter Your Name") },
        leadingIcon = { Text(text = "*", fontSize = 20.sp, fontWeight = FontWeight.Black) },
        singleLine = true,
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Red,
            focusedLeadingIconColor = Color.Green,
            focusedIndicatorColor = Color.Green,
            unfocusedTextColor = Color.Black,
            unfocusedLeadingIconColor = Color.Blue,
            unfocusedIndicatorColor = Color.Blue,
        )
    )
}