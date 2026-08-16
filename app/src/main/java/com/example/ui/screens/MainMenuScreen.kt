package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun MainMenuScreen(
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
        // Food Doodle Background Pattern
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Fluffy Cloud Comic Title Logo from 1.png
            BubbleTitle(
                title = "weNetCon",
                fontSize = 50,
                showCloudGraphic = true,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            // Doodles & arts
            OpeningDoodleArtDecor(modifier = Modifier.padding(bottom = 8.dp))

            Text(
                text = "Hyperlocal Campus Food & Student Delivery",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF321B59),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // 3 Main Option Buttons from 1.png
            // 1. Start order
            MainMenuPillButton(
                title = "Start order",
                imageRes = R.drawable.img_bento_box,
                containerColor = BrandPillOrange,
                borderColor = BrandPillPinkBorder,
                textColor = Color(0xFF381060),
                testTag = "start_order_button",
                onClick = { viewModel.navigateTo(AppScreen.DIET_SELECTION) }
            )

            Spacer(modifier = Modifier.height(22.dp))

            // 2. View stores
            MainMenuPillButton(
                title = "View stores",
                imageRes = R.drawable.img_store_front,
                containerColor = BrandPillPeach,
                borderColor = BrandPillPinkBorder,
                textColor = Color(0xFF381060),
                testTag = "view_stores_button",
                onClick = { viewModel.navigateTo(AppScreen.VENDOR_SELECTION) }
            )

            Spacer(modifier = Modifier.height(22.dp))

            // 3. be a runner
            MainMenuPillButton(
                title = "be a runner",
                imageRes = R.drawable.img_student_runner,
                containerColor = BrandPillTan,
                borderColor = BrandPillPinkBorder,
                textColor = Color(0xFF381060),
                testTag = "be_runner_button",
                onClick = { viewModel.navigateTo(AppScreen.RUNNER_HUB) }
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Campus Dining Hall Catered Swaps Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable {
                        val diningHall = uiState.vendors.find { it.isCateredDiningHall }
                        if (diningHall != null) {
                            viewModel.selectVendor(diningHall)
                        } else {
                            viewModel.navigateTo(AppScreen.VENDOR_SELECTION)
                        }
                    }
                    .testTag("catered_dining_card"),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E7).copy(alpha = 0.95f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_dining_hall),
                        contentDescription = "Dining Hall",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "🍽️ Catered Students",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF5D4037)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Badge(containerColor = Color(0xFF4CAF50)) {
                                Text("Active", color = Color.White, fontSize = 10.sp)
                            }
                        }
                        Text(
                            text = "Pre-order Dining Hall meal box & get it delivered to your dorm room!",
                            fontSize = 11.sp,
                            color = Color(0xFF795548),
                            lineHeight = 14.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Open Dining Hall",
                        tint = Color(0xFF5D4037)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // AI Campus Food Concierge Button
            Button(
                onClick = { viewModel.openAiDialog() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("open_ai_concierge_button"),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF381460)),
                shape = RoundedCornerShape(26.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "✨", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AI Campus Food Concierge (Gemini 3.1 Pro)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // If an active order exists, show floating live tracker button
            if (uiState.currentOrder != null) {
                val order = uiState.currentOrder
                val isDelivered = order.status == com.example.data.model.OrderStatus.DELIVERED
                val isRated = order.rating?.isSubmitted == true

                Spacer(modifier = Modifier.height(14.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { viewModel.navigateTo(AppScreen.ORDER_SUMMARY) }
                        .testTag("active_order_tracker_card"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isDelivered && !isRated) Color(0xFFFFF9C4) else Color(0xFFE1BEE7)
                    ),
                    border = if (isDelivered && !isRated) androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFFBC02D)) else null
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(if (isDelivered && !isRated) "⭐" else "🛵", fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (isDelivered && !isRated) "Order #${order.orderId} Delivered!" else "Active Order: ${order.orderId}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = if (isDelivered && !isRated) Color(0xFF5D4037) else Color(0xFF4A148C)
                                )
                                Text(
                                    text = if (isDelivered && !isRated) "Tap to rate runner & food ⭐" else "Status: ${order.status.label}",
                                    fontSize = 11.sp,
                                    fontWeight = if (isDelivered && !isRated) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isDelivered && !isRated) Color(0xFFE65100) else Color(0xFF6A1B9A)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.ArrowForwardIos,
                            contentDescription = "View",
                            tint = if (isDelivered && !isRated) Color(0xFFE65100) else Color(0xFF4A148C),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
