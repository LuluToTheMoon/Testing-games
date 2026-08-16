package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: WenetconViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WenetconApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun WenetconApp(viewModel: WenetconViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    // Outer container: centered on wide screen/web browser with max width constraint for great UX on tablet & desktop
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF261042)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            when (uiState.currentScreen) {
                AppScreen.MAIN_MENU -> MainMenuScreen(uiState = uiState, viewModel = viewModel)
                AppScreen.DIET_SELECTION -> DietSelectionScreen(uiState = uiState, viewModel = viewModel)
                AppScreen.VENDOR_SELECTION -> RestaurantSelectionScreen(uiState = uiState, viewModel = viewModel)
                AppScreen.RESTAURANT_MENU -> RestaurantMenuScreen(uiState = uiState, viewModel = viewModel)
                AppScreen.ORDER_SUMMARY -> OrderSummaryScreen(uiState = uiState, viewModel = viewModel)
                AppScreen.RUNNER_HUB -> RunnerHubScreen(uiState = uiState, viewModel = viewModel)
            }

            // Floating AI Concierge Modal
            AiFoodConciergeDialog(uiState = uiState, viewModel = viewModel)
        }
    }
}

