
package com.example.quicktask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.quicktask.ui.screens.QuickTaskScreen
import com.example.quicktask.ui.theme.QuickTaskTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            QuickTaskTheme {
                QuickTaskScreen()
            }
        }
    }
}
