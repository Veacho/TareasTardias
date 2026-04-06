package com.example.logronocityguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.logronocityguide.ui.LogronoCityGuideApp
import com.example.logronocityguide.ui.theme.LogronoCityGuideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LogronoCityGuideTheme {
                Surface(modifier = Modifier) {
                    LogronoCityGuideApp()
                }
            }
        }
    }
}
