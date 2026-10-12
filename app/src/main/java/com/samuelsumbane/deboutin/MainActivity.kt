package com.samuelsumbane.deboutin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cafe.adriel.voyager.navigator.Navigator
import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.presentation.debitspage.DebitPageScreen
import com.samuelsumbane.deboutin.presentation.debitspage.DebitViewModel
import com.samuelsumbane.deboutin.presentation.debitspage.DebitsPage
import com.samuelsumbane.deboutin.presentation.debitspage.SingleDebitScreen
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageScreen
import com.samuelsumbane.deboutin.ui.theme.DeboutinTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeboutinTheme {
                Navigator(DebitPageScreen())

            }
        }
    }
}