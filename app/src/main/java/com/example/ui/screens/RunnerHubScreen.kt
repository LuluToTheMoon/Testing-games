package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.RunnerTask
import com.example.ui.components.BackNavArrow
import com.example.ui.components.BubbleTitle
import com.example.ui.components.HomeNavButton
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun RunnerHubScreen(
    uiState: WenetconUiState,
    viewModel: WenetconViewModel
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF9E8EE0), Color(0xFFB3A4EA), Color(0xFF8B79D8))
                )
            )
    ) {
        // Background Doodle
        Image(
            painter = painterResource(id = R.drawable.img_food_doodle_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.18f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Header Row with Title, Home and Back Arrow
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BubbleTitle(
                    title = "weNetCon",
                    fontSize = 34
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BackNavArrow(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                    HomeNavButton(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "🏃 Student Runner Gig Hub",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
            Text(
                text = "Deliver food between your lectures & earn pocket cash!",
                fontSize = 12.sp,
                color = Color(0xFF381060),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Runner Stats & Wallet Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, RoundedCornerShape(18.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2E1052)),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Today's Runner Earnings",
                                fontSize = 12.sp,
                                color = Color(0xFFD1C4E9)
                            )
                            Text(
                                text = "R${"%.2f".format(uiState.runnerEarnings)}",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFFFFD54F)
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (uiState.isRunnerAvailable) "ONLINE" else "OFFLINE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (uiState.isRunnerAvailable) Color(0xFF69F0AE) else Color.LightGray
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Switch(
                                checked = uiState.isRunnerAvailable,
                                onCheckedChange = { viewModel.toggleRunnerStatus() },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color(0xFF4CAF50)
                                ),
                                modifier = Modifier.testTag("runner_status_switch")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Completed runs: ${uiState.runnerCompletedCount}",
                            fontSize = 12.sp,
                            color = Color(0xFFE1BEE7)
                        )
                        Text(
                            text = "Campus Rating: 4.95 ★",
                            fontSize = 12.sp,
                            color = Color(0xFFFFD54F)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Available Campus Runs (${uiState.runnerTasks.count { !it.isCompleted }})",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E1052)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // List of Runner Tasks
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val activeTasks = uiState.runnerTasks.filter { !it.isCompleted }
                if (activeTasks.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f))
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("🎉", fontSize = 32.sp)
                                Text("All campus orders delivered!", fontWeight = FontWeight.Bold, color = Color(0xFF381060))
                                Text("Check back soon or place a new order!", fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                    }
                } else {
                    items(activeTasks) { task ->
                        RunnerTaskCard(
                            task = task,
                            onClaim = { viewModel.claimRunnerTask(task.taskId) },
                            onComplete = { viewModel.completeRunnerTask(task.taskId) }
                        )
                    }
                }
            }

            // Notification Snackbar
            if (uiState.userNotification != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF43A047)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = uiState.userNotification,
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { viewModel.dismissNotification() }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RunnerTaskCard(
    task: RunnerTask,
    onClaim: () -> Unit,
    onComplete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(14.dp))
            .border(
                1.dp,
                if (task.claimedByMe) Color(0xFF4CAF50) else Color(0xFFB39DDB),
                RoundedCornerShape(14.dp)
            )
            .testTag("runner_task_${task.taskId}"),
        colors = CardDefaults.cardColors(
            containerColor = if (task.claimedByMe) Color(0xFFF1F8E9) else Color(0xFFFFFDF8)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🛍️", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = task.restaurantName,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E0E35)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFF381060)
                ) {
                    Text(
                        text = "+R${"%.2f".format(task.estimatedEarnings)}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFFFD54F),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "📍 Pickup: ${task.pickupLocation}",
                fontSize = 11.sp,
                color = Color(0xFF4E342E)
            )
            Text(
                text = "🎯 Drop-off: ${task.dropoffLocation}",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF4A148C)
            )
            Text(
                text = "📝 Note: ${task.customerNotes}",
                fontSize = 10.sp,
                color = Color(0xFF757575),
                modifier = Modifier.padding(top = 2.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (!task.claimedByMe) {
                Button(
                    onClick = onClaim,
                    modifier = Modifier.fillMaxWidth().height(42.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Accept Run (+R${"%.2f".format(task.estimatedEarnings)})", fontWeight = FontWeight.Bold)
                }
            } else {
                Button(
                    onClick = onComplete,
                    modifier = Modifier.fillMaxWidth().height(42.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("✅ Confirm Delivery (Collect Payout)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
