package com.example.dermaviz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.dermaviz.ui.navigation.DermavizNavGraph
import com.example.dermaviz.ui.theme.DermavizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DermavizTheme {
                DermavizNavGraph()
            }
        }
    }
}