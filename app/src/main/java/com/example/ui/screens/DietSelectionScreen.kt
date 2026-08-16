package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.data.model.Allergen
import com.example.data.model.DietaryRestriction
import com.example.ui.components.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun DietSelectionScreen(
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
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Cloud comic bubble Title from 2.png
            BubbleTitle(
                title = "weNetCon",
                fontSize = 46,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Instruction Card from 2.png
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEA)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "choose a diet best for you",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E1C40),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Note: Restrictions filter the food outlets you may see",
                        fontSize = 12.sp,
                        color = Color(0xFF4A3E56),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3 Badge Circles Card from 2.png (Halal, Kosher, Vegan)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8DEF8).copy(alpha = 0.9f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Halal
                    Box(
                        modifier = Modifier.clickable {
                            viewModel.setDietaryRestriction(DietaryRestriction.HALAAL)
                        }
                    ) {
                        DietRoundBadge(
                            title = "HALAL",
                            sub = "حلال",
                            icon = "🌙",
                            borderColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.HALAAL) Color(0xFF7B1FA2) else Color(0xFFE0A96D),
                            bgColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.HALAAL) Color(0xFFF3E5F5) else Color(0xFFFFFDF7)
                        )
                    }

                    // Kosher
                    Box(
                        modifier = Modifier.clickable {
                            viewModel.setDietaryRestriction(DietaryRestriction.KOSHER)
                        }
                    ) {
                        DietRoundBadge(
                            title = "KOSHER",
                            sub = "כשר",
                            icon = "✡️",
                            borderColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.KOSHER) Color(0xFF7B1FA2) else Color(0xFFD4AF37),
                            bgColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.KOSHER) Color(0xFFF3E5F5) else Color(0xFFFFFDF7)
                        )
                    }

                    // Vegan
                    Box(
                        modifier = Modifier.clickable {
                            viewModel.setDietaryRestriction(DietaryRestriction.VEGAN)
                        }
                    ) {
                        DietRoundBadge(
                            title = "VEGAN",
                            sub = "Plant",
                            icon = "🌿",
                            borderColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.VEGAN) Color(0xFF7B1FA2) else Color(0xFF43A047),
                            bgColor = if (uiState.dietPreference.selectedDiet == DietaryRestriction.VEGAN) Color(0xFFE8F5E9) else Color(0xFFFFFDF7)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Yellow Header 1: Select Dietary restriction
            YellowHeaderPill(title = "Select Dietary restriction")

            Spacer(modifier = Modifier.height(8.dp))

            // Dietary Options Card (Radio Buttons from 2.png)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, Color(0xFF7B52BE), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    DietaryRestriction.values().forEachIndexed { index, diet ->
                        val isSelected = uiState.dietPreference.selectedDiet == diet

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.setDietaryRestriction(diet) }
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                                .testTag("diet_option_${diet.name}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.setDietaryRestriction(diet) },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = Color(0xFF381060),
                                    unselectedColor = Color(0xFF5D4037)
                                )
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = diet.label,
                                fontSize = 16.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = Color(0xFF1E0E35)
                            )
                        }

                        if (index < DietaryRestriction.values().size - 1) {
                            HorizontalDivider(
                                color = Color(0xFF7B52BE).copy(alpha = 0.4f),
                                thickness = 1.dp,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Yellow Header 2: Select Allergen/Intolerance
            YellowHeaderPill(title = "Select Allergen/Intolorance")

            Spacer(modifier = Modifier.height(8.dp))

            // Allergen Checkbox 2-Column Grid from 2.png
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, Color(0xFF7B52BE), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    val allergenPairs = listOf(
                        Pair(Allergen.DAIRY, Allergen.SHELLFISH),
                        Pair(Allergen.GLUTEN, Allergen.SOYA),
                        Pair(Allergen.TREE_NUTS, Allergen.EGGS),
                        Pair(Allergen.LEGUMES, Allergen.CAFFEINE)
                    )

                    allergenPairs.forEach { (first, second) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Column 1
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.toggleAllergen(first) }
                                    .testTag("allergen_${first.name}"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val isChecked = uiState.dietPreference.selectedAllergens.contains(first)
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { viewModel.toggleAllergen(first) },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFF381060),
                                        checkmarkColor = Color.White
                                    )
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = first.label,
                                    fontSize = 14.sp,
                                    fontWeight = if (isChecked) FontWeight.Bold else FontWeight.Normal,
                                    color = Color(0xFF1E0E35)
                                )
                            }

                            // Column 2
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { viewModel.toggleAllergen(second) }
                                    .testTag("allergen_${second.name}"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val isChecked = uiState.dietPreference.selectedAllergens.contains(second)
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { viewModel.toggleAllergen(second) },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFF381060),
                                        checkmarkColor = Color.White
                                    )
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = second.label,
                                    fontSize = 14.sp,
                                    fontWeight = if (isChecked) FontWeight.Bold else FontWeight.Normal,
                                    color = Color(0xFF1E0E35)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Bottom Navigation Row: Back, Home and Next buttons from 2.png
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BackNavArrow(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                    HomeNavButton(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                }

                ForwardNavCircle(onClick = { viewModel.navigateTo(AppScreen.VENDOR_SELECTION) })
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun YellowHeaderPill(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFFFF59D))
            .border(1.5.dp, Color(0xFFFBC02D), RoundedCornerShape(20.dp))
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF3E2723),
            textAlign = TextAlign.Center
        )
    }
}
