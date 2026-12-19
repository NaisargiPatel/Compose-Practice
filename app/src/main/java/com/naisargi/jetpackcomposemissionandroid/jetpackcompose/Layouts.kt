package com.naisargi.jetpackcomposemissionandroid.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Label
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun RowExample() {
    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Absolute.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Apple", fontSize = 30.sp)
        Text(text = "Banana", fontSize = 30.sp)
        Text(text = "Orange", fontSize = 30.sp)
    }
}

@Composable
fun ColumnExample() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var loginName by remember { mutableStateOf("") }
        var loginEmail by remember { mutableStateOf("") }

        Text(text = "Login Here", fontSize = 20.sp)

        OutlinedTextField(
            value = loginName,
            onValueChange = { loginName = it },
            label = { Text("Enter Your Name") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.DarkGray,
                unfocusedLabelColor = Color.Green,
                unfocusedBorderColor = Color.Green,
                focusedLabelColor = Color.Blue,
                focusedBorderColor = Color.Blue,
                focusedTextColor = Color.Black
            )
        )
        OutlinedTextField(
            value = loginEmail,
            onValueChange = { loginEmail = it },
            label = { Text("Enter Your Email") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.DarkGray,
                unfocusedLabelColor = Color.Green,
                unfocusedBorderColor = Color.Green,
                focusedLabelColor = Color.Blue,
                focusedBorderColor = Color.Blue,
                focusedTextColor = Color.Black
            )
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BoxExample() {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Text(text = "Note 1", fontSize = 30.sp, modifier = Modifier.align(Alignment.TopEnd))
        Text(text = "Note 2", fontSize = 30.sp, modifier = Modifier.align(Alignment.Center))
        Text(text = "Note 3", fontSize = 30.sp, modifier = Modifier.align(Alignment.BottomEnd))
    }
}
