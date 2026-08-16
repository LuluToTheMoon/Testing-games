package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun AiFoodConciergeDialog(
    uiState: WenetconUiState,
    viewModel: WenetconViewModel
) {
    if (!uiState.isAiDialogOpen) return

    val samplePrompts = listOf(
        "I need 100% gluten-free sweet bakes near Education Campus under R100",
        "How do I use my catered dining hall meal swipe for a hot lunch box?",
        "What is the cheapest halal lunch combination delivered to the library?",
        "I'm allergic to dairy & nuts. What can I safely eat right now?"
    )

    Dialog(
        onDismissRequest = { viewModel.closeAiDialog() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.85f)
                .clip(RoundedCornerShape(24.dp))
                .testTag("ai_concierge_dialog"),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E0E38)),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Campus Food Concierge",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = "Powered by Gemini 3.1 Pro (High Thinking)",
                                fontSize = 11.sp,
                                color = Color(0xFFD1C4E9)
                            )
                        }
                    }

                    IconButton(onClick = { viewModel.closeAiDialog() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Suggestion chips
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(samplePrompts) { prompt ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFF381060),
                            modifier = Modifier.clickable {
                                viewModel.setAiQuery(prompt)
                                viewModel.askAiConcierge()
                            }
                        ) {
                            Text(
                                text = prompt,
                                fontSize = 11.sp,
                                color = Color(0xFFE1BEE7),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Output Display Box
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2B164E)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp)
                    ) {
                        if (uiState.isAiThinking) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                CircularProgressIndicator(color = Color(0xFFFFD54F))
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Deep-thinking dietary restrictions & campus menus...",
                                    fontSize = 12.sp,
                                    color = Color(0xFFD1C4E9)
                                )
                            }
                        } else if (uiState.aiResponse != null) {
                            Text(
                                text = uiState.aiResponse,
                                fontSize = 13.sp,
                                color = Color.White,
                                lineHeight = 18.sp
                            )
                        } else {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 30.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("🎓", fontSize = 34.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Ask anything about campus food, dietary safety, dining hall swipes, or student delivery runners!",
                                    fontSize = 13.sp,
                                    color = Color(0xFFD1C4E9),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Input Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = uiState.aiQuery,
                        onValueChange = { viewModel.setAiQuery(it) },
                        placeholder = { Text("Ask about campus food...", fontSize = 12.sp, color = Color.LightGray) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color(0xFFFFD54F),
                            unfocusedBorderColor = Color(0xFF7E57C2)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_query_input"),
                        shape = RoundedCornerShape(20.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = { viewModel.askAiConcierge() },
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color(0xFFFFD54F), RoundedCornerShape(24.dp))
                            .testTag("submit_ai_query_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send",
                            tint = Color(0xFF1E0E38)
                        )
                    }
                }
            }
        }
    }
}
