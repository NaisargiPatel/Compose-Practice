package com.naisargi.jetpackcomposemissionandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.naisargi.jetpackcomposemissionandroid.jetpackcompose.TextButtonIconButtonExample
import com.naisargi.jetpackcomposemissionandroid.ui.theme.JetPackComposeMissionAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPackComposeMissionAndroidTheme {
                TextButtonIconButtonExample()
            }
        }
    }
}
