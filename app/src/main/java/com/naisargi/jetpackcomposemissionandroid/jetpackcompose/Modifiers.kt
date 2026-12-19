package com.naisargi.jetpackcomposemissionandroid.jetpackcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun ModifierExample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.Gray)
            .padding(all = 16.dp),

        ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.Yellow)
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(text = "Apple", fontSize = 16.sp)
            Text(text = "Banana", fontSize = 16.sp)
            Text(text = "Grapes", fontSize = 16.sp)
        }

        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(16.dp)
                .background(
                    color = Color.Magenta,
                    shape = RectangleShape
                )
                .size(150.dp)
                .clickable(onClick = {})
                .border(2.dp, Color.White, RectangleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Center", fontSize = 16.sp)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.Cyan)
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(text = "One", fontSize = 16.sp)
            Text(text = "Two", fontSize = 16.sp)
            Text(text = "Three", fontSize = 16.sp)
        }
    }
}