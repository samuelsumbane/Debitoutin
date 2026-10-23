package com.samuelsumbane.deboutin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import cafe.adriel.voyager.navigator.Navigator
import com.samuelsumbane.deboutin.presentation.debitspage.DebitPageScreen
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageScreen
import com.samuelsumbane.deboutin.ui.theme.DeboutinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeboutinTheme {
                Navigator(HomePageScreen())
            }
        }
    }
}