package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.DietaryRestriction
import com.example.data.model.Vendor
import com.example.ui.components.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun RestaurantSelectionScreen(
    uiState: WenetconUiState,
    viewModel: WenetconViewModel
) {
    val focusManager = LocalFocusManager.current

    // Filter vendors by search, diet restrictions, and category
    val filteredVendors = uiState.vendors.filter { vendor ->
        val matchesSearch = uiState.searchQuery.isEmpty() ||
                vendor.name.contains(uiState.searchQuery, ignoreCase = true) ||
                vendor.location.contains(uiState.searchQuery, ignoreCase = true) ||
                vendor.tagLine.contains(uiState.searchQuery, ignoreCase = true)

        val matchesDiet = when (uiState.dietPreference.selectedDiet) {
            DietaryRestriction.NONE -> true
            DietaryRestriction.HALAAL -> vendor.catersFor.contains(DietaryRestriction.HALAAL)
            DietaryRestriction.KOSHER -> vendor.catersFor.contains(DietaryRestriction.KOSHER)
            DietaryRestriction.VEGAN -> vendor.catersFor.contains(DietaryRestriction.VEGAN)
        }

        val matchesCategory = when (uiState.selectedVendorCategoryFilter) {
            "All" -> true
            "Catered Dining" -> vendor.isCateredDiningHall
            "Student Bakes" -> vendor.isStudentRun
            "Gluten Free" -> vendor.badges.any { it.contains("GLUTEN", ignoreCase = true) }
            else -> true
        }

        matchesSearch && matchesDiet && matchesCategory
    }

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
                .padding(horizontal = 18.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Cloud comic bubble Title from 3.png
            BubbleTitle(
                title = "weNetCon",
                fontSize = 46
            )

            // Subtitle from 3.png: "Select restruant"
            Text(
                text = "Select restruant",
                fontSize = 24.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                modifier = Modifier.padding(top = 4.dp, bottom = 14.dp)
            )

            // Search Bar matching 3.png
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .border(2.5.dp, Color(0xFF9C27B0), RoundedCornerShape(26.dp))
                    .shadow(6.dp, RoundedCornerShape(26.dp)),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = uiState.searchQuery,
                        onValueChange = { viewModel.setSearchQuery(it) },
                        placeholder = {
                            Text(
                                "Search student food, dining hall, snacks...",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        },
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("vendor_search_input")
                    )

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(Color(0xFFE1BEE7), CircleShape)
                            .clickable { focusManager.clearFocus() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color(0xFF4A148C),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Quick Category Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val categories = listOf("All", "Catered Dining", "Student Bakes", "Gluten Free")
                items(categories) { cat ->
                    val isSelected = uiState.selectedVendorCategoryFilter == cat
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setCategoryFilter(cat) },
                        label = { Text(cat, fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF4A148C),
                            selectedLabelColor = Color.White,
                            containerColor = Color(0xFFEDE7F6).copy(alpha = 0.9f),
                            labelColor = Color(0xFF381460)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Notebook Paper Container from 3.png
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                NotebookPaperCard(modifier = Modifier.fillMaxSize()) {
                    if (filteredVendors.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🔍", fontSize = 32.sp)
                            Text(
                                "No outlets match this filter",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4E342E)
                            )
                            Text(
                                "Try switching your dietary filter or search query",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(filteredVendors) { vendor ->
                                VendorNotebookItem(
                                    vendor = vendor,
                                    onClick = { viewModel.selectVendor(vendor) }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bottom Nav Bar with Back Arrow, Home Button & AI button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BackNavArrow(onClick = { viewModel.navigateTo(AppScreen.DIET_SELECTION) })
                    HomeNavButton(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                }

                // Quick AI Food Recommendation button
                Button(
                    onClick = { viewModel.openAiDialog("What is the best food option for me on campus?") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A148C)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("✨ Ask AI Assistant", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun VendorNotebookItem(
    vendor: Vendor,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .border(1.dp, Color(0xFFD7CCC8), RoundedCornerShape(10.dp))
            .testTag("vendor_item_${vendor.id}"),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBF0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Vendor Icon
            val imageRes = when (vendor.avatarDrawableName) {
                "img_bontle_avatar" -> R.drawable.img_bontle_avatar
                "img_dining_hall" -> R.drawable.img_dining_hall
                "img_bento_box" -> R.drawable.img_bento_box
                else -> R.drawable.img_store_front
            }

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = vendor.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = vendor.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF2A153E),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (vendor.isTopVendor) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("⭐", fontSize = 11.sp)
                    }
                }

                if (vendor.studentOwnerName != null) {
                    Text(
                        text = "By Student: ${vendor.studentOwnerName}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF8E24AA)
                    )
                }

                Text(
                    text = "📍 ${vendor.location}",
                    fontSize = 11.sp,
                    color = Color(0xFF5D4037)
                )

                Text(
                    text = vendor.tagLine,
                    fontSize = 10.sp,
                    color = Color(0xFF757575),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    vendor.badges.take(2).forEach { badge ->
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (badge.contains("GLUTEN")) Color(0xFFFFCDD2) else Color(0xFFE1BEE7)
                        ) {
                            Text(
                                text = badge,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4A148C),
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "View Menu",
                tint = Color(0xFF7B1FA2)
            )
        }
    }
}
