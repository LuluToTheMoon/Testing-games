package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

// --- COLORS MATCHING MOCKUPS ---
val BrandLilacBg = Color(0xFFA390E4)
val BrandLilacLight = Color(0xFFC3B6F5)
val BrandPillOrange = Color(0xFFF9A825)
val BrandPillPeach = Color(0xFFDF7E5F)
val BrandPillTan = Color(0xFFD49C6A)
val BrandPillPinkBorder = Color(0xFFF2A3DF)
val BrandDeepPurple = Color(0xFF2A0845)
val BrandNeonPink = Color(0xFFFF2A9D)
val BrandNeonCyan = Color(0xFF00E5FF)
val BrandPaperBeige = Color(0xFFFFFDF5)
val BrandRuledLine = Color(0xFFB5D4E8)
val BrandMarginLine = Color(0xFFFF8A80)
val BrandStickyYellow = Color(0xFFFFF9C4)
val BrandStickyPaper = Color(0xFFFFF3E0)

@Composable
fun BubbleTitle(
    modifier: Modifier = Modifier,
    title: String = "weNetCon",
    fontSize: Int = 44,
    showCloudGraphic: Boolean = true
) {
    Column(
        modifier = modifier.testTag("app_bubble_title"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (showCloudGraphic) {
            // High fidelity fluffy cloud sticker logo
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(90.dp)
                    .padding(bottom = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_wenetcon_logo),
                    contentDescription = "weNetCon Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(10.dp, RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF9885E2))
                )
            }
        } else {
            Box(contentAlignment = Alignment.Center) {
                // Outline shadow layers to give the comic bubble cloud feel
                Text(
                    text = title,
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Cursive,
                    color = Color.Black,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.offset(x = 2.dp, y = 2.dp)
                )
                Text(
                    text = title,
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Cursive,
                    color = Color.White,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun OpeningDoodleArtDecor(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("✨ 🍰 🌸", fontSize = 18.sp)
        Text("〰️〰️ ☁️ 〰️〰️", fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f))
        Text("🧋 🎀 ⭐", fontSize = 18.sp)
    }
}

@Composable
fun MainMenuPillButton(
    title: String,
    imageRes: Int,
    containerColor: Color,
    borderColor: Color = BrandPillPinkBorder,
    textColor: Color = BrandDeepPurple,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(84.dp)
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(42.dp))
            .border(width = 4.dp, color = borderColor, shape = RoundedCornerShape(42.dp))
            .clip(RoundedCornerShape(42.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(42.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.SansSerif,
                color = textColor,
                modifier = Modifier.weight(1f)
            )

            Card(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(3.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun NotebookPaperCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(modifier = modifier) {
        // Washi tape on top center
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-10).dp)
                .width(110.dp)
                .height(24.dp)
                .background(Color(0xFFC7B1E6).copy(alpha = 0.8f), shape = RoundedCornerShape(3.dp))
                .shadow(2.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(10.dp, shape = RoundedCornerShape(6.dp)),
            colors = CardDefaults.cardColors(containerColor = BrandPaperBeige),
            shape = RoundedCornerShape(6.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                // Background ruled lines and binder holes
                Canvas(modifier = Modifier.matchParentSize()) {
                    val lineSpacing = 32.dp.toPx()
                    val marginX = 42.dp.toPx()

                    // Vertical Red Margin Lines
                    drawLine(
                        color = BrandMarginLine,
                        start = Offset(marginX, 0f),
                        end = Offset(marginX, size.height),
                        strokeWidth = 2f
                    )
                    drawLine(
                        color = BrandMarginLine.copy(alpha = 0.6f),
                        start = Offset(marginX + 6.dp.toPx(), 0f),
                        end = Offset(marginX + 6.dp.toPx(), size.height),
                        strokeWidth = 1f
                    )

                    // Horizontal Ruled Blue Lines
                    var currentY = 50.dp.toPx()
                    while (currentY < size.height) {
                        drawLine(
                            color = BrandRuledLine,
                            start = Offset(0f, currentY),
                            end = Offset(size.width, currentY),
                            strokeWidth = 1.2f
                        )
                        currentY += lineSpacing
                    }

                    // Binder punch holes on left edge
                    val holeRadius = 6.dp.toPx()
                    val holeCenterX = 16.dp.toPx()
                    var holeY = 40.dp.toPx()
                    while (holeY < size.height - 30.dp.toPx()) {
                        drawCircle(
                            color = Color(0xFFA390E4),
                            radius = holeRadius,
                            center = Offset(holeCenterX, holeY)
                        )
                        drawCircle(
                            color = Color.Black.copy(alpha = 0.15f),
                            radius = holeRadius,
                            center = Offset(holeCenterX, holeY),
                            style = Stroke(width = 1.5f)
                        )
                        holeY += 48.dp.toPx()
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 54.dp, end = 16.dp, top = 20.dp, bottom = 20.dp)
                ) {
                    content()
                }
            }
        }
    }
}

@Composable
fun WashiTapedReceipt(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(modifier = modifier) {
        // Angled Washi Tape strips at top left and top right
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 10.dp, y = (-8).dp)
                .rotate(-22f)
                .width(80.dp)
                .height(26.dp)
                .background(Color(0xFFDEC58D).copy(alpha = 0.85f), RoundedCornerShape(2.dp))
                .shadow(2.dp)
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-10).dp, y = (-8).dp)
                .rotate(22f)
                .width(80.dp)
                .height(26.dp)
                .background(Color(0xFFDEC58D).copy(alpha = 0.85f), RoundedCornerShape(2.dp))
                .shadow(2.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(12.dp, shape = RoundedCornerShape(4.dp)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF8)),
            shape = RoundedCornerShape(4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                content()
            }
        }
    }
}

@Composable
fun StickyNoteBadge(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    stampText: String? = null
) {
    Box(modifier = modifier) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(6.dp, shape = RoundedCornerShape(4.dp))
                .rotate(-1.5f),
            colors = CardDefaults.cardColors(containerColor = BrandStickyPaper),
            shape = RoundedCornerShape(4.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3E2723)
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Color(0xFF5D4037)
                    )
                }

                if (stampText != null) {
                    Box(
                        modifier = Modifier
                            .border(2.dp, Color(0xFFC2185B), CircleShape)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .rotate(8f)
                    ) {
                        Text(
                            text = stampText,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFC2185B),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        // Little green paperclip on top
        Icon(
            imageVector = Icons.Default.Attachment,
            contentDescription = "Pinned note",
            tint = Color(0xFF689F38),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-14).dp)
                .size(24.dp)
                .rotate(45f)
        )
    }
}

@Composable
fun RatingStickyNote(
    service: Float,
    quality: Float,
    vibes: Float
) {
    Card(
        modifier = Modifier
            .shadow(4.dp, RoundedCornerShape(2.dp))
            .rotate(1.5f),
        colors = CardDefaults.cardColors(containerColor = BrandStickyYellow),
        shape = RoundedCornerShape(2.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
            RatingRow("Service", service)
            RatingRow("Quality", quality)
            RatingRow("Vibes", vibes)
        }
    }
}

@Composable
private fun RatingRow(label: String, rating: Float) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.width(140.dp).padding(vertical = 1.dp)
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF424242)
        )
        Row {
            for (i in 1..5) {
                Text(
                    text = if (i <= rating.toInt()) "★" else "☆",
                    fontSize = 11.sp,
                    color = if (i <= rating.toInt()) Color(0xFFFFA000) else Color.Gray
                )
            }
        }
    }
}

@Composable
fun LaurelVendorBadge(
    text: String = "Top 0.1% Vendor"
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(Color(0xFFFFF8E1).copy(alpha = 0.9f), RoundedCornerShape(16.dp))
            .border(1.5.dp, Color(0xFFFFB300), RoundedCornerShape(16.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text("🌿", fontSize = 14.sp)
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFF57F17)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text("🌿", fontSize = 14.sp)
    }
}

@Composable
fun NeonOrderBadge(
    text: String = "ORDER HERE"
) {
    Box(
        modifier = Modifier
            .border(3.dp, BrandNeonCyan, RoundedCornerShape(8.dp))
            .background(Color(0xFF0F0826).copy(alpha = 0.85f), RoundedCornerShape(8.dp))
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .shadow(12.dp, spotColor = BrandNeonCyan)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Black,
            color = BrandNeonCyan,
            letterSpacing = 1.5.sp
        )
    }
}

@Composable
fun DietRoundBadge(
    title: String,
    sub: String,
    icon: String,
    borderColor: Color,
    bgColor: Color
) {
    Card(
        modifier = Modifier
            .size(88.dp)
            .border(3.dp, borderColor, CircleShape)
            .shadow(4.dp, CircleShape),
        shape = CircleShape,
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, fontSize = 24.sp)
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF2E1C40),
                textAlign = TextAlign.Center
            )
            if (sub.isNotEmpty()) {
                Text(
                    text = sub,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF5A4A6E),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun HomeNavButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(48.dp)
            .shadow(4.dp, CircleShape)
            .background(Color(0xFF5B2CD4), CircleShape)
            .testTag("nav_home_button")
    ) {
        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Go to Home Screen",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun BackNavArrow(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(48.dp)
            .background(Color(0xFF5B2CD4).copy(alpha = 0.2f), CircleShape)
            .testTag("nav_back_button")
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Go Back",
            tint = Color(0xFF4A148C),
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun UniversalTopNavBar(
    title: String = "weNetCon",
    onBack: (() -> Unit)? = null,
    onHome: (() -> Unit)? = null,
    badgeText: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (onBack != null) {
                BackNavArrow(onClick = onBack)
            }
            if (onHome != null) {
                HomeNavButton(onClick = onHome)
            }
        }

        if (badgeText != null) {
            LaurelVendorBadge(text = badgeText)
        } else {
            BubbleTitle(
                title = title,
                fontSize = 28,
                showCloudGraphic = false
            )
        }

        if (onHome != null && onBack == null) {
            HomeNavButton(onClick = onHome)
        } else if (onBack != null && onHome == null) {
            Spacer(modifier = Modifier.size(48.dp))
        } else {
            Spacer(modifier = Modifier.width(4.dp))
        }
    }
}

@Composable
fun ForwardNavCircle(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(56.dp)
            .shadow(8.dp, CircleShape)
            .background(Color(0xFF4A148C), CircleShape)
            .testTag("nav_forward_button")
    ) {
        Icon(
            imageVector = Icons.Default.KeyboardDoubleArrowRight,
            contentDescription = "Continue",
            tint = Color.White,
            modifier = Modifier.size(36.dp)
        )
    }
}

@Composable
fun TumblrMusicPlayerWidget(
    songTitle: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp)),
        color = Color(0xFF0F071D).copy(alpha = 0.85f),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Text("🎧", fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "NOW PLAYING",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = songTitle,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        maxLines = 1
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("❚❚", fontSize = 12.sp, color = Color.White, modifier = Modifier.padding(horizontal = 4.dp))
                Text("▶", fontSize = 12.sp, color = accentColor, modifier = Modifier.padding(horizontal = 4.dp))
                Text("🔊", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun TumblrTagsBar(
    tags: List<String>,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.lazy.LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(tags.size) { index ->
            val tag = tags[index]
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.White.copy(alpha = 0.15f),
                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.3f))
            ) {
                Text(
                    text = tag,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
fun StarRatingBar(
    rating: Int,
    onRatingChanged: (Int) -> Unit,
    maxStars: Int = 5,
    starSize: Dp = 32.dp,
    activeColor: Color = Color(0xFFFFB300),
    inactiveColor: Color = Color(0xFFD1C4E9),
    modifier: Modifier = Modifier,
    testTagPrefix: String = "star_rating"
) {
    Row(
        modifier = modifier.testTag(testTagPrefix),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        for (i in 1..maxStars) {
            val isSelected = i <= rating
            IconButton(
                onClick = { onRatingChanged(i) },
                modifier = Modifier
                    .size(44.dp)
                    .testTag("${testTagPrefix}_$i")
            ) {
                Icon(
                    imageVector = if (isSelected) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = "$i stars",
                    tint = if (isSelected) activeColor else inactiveColor,
                    modifier = Modifier.size(starSize)
                )
            }
        }
    }
}

@Composable
fun PostDeliveryRatingCard(
    runnerName: String?,
    vendorName: String,
    existingRating: com.example.data.model.OrderRating?,
    onSubmitRating: (runnerRating: Int, mealRating: Int, tags: List<String>, comment: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var runnerRating by remember(existingRating) { mutableIntStateOf(existingRating?.runnerRating ?: 5) }
    var mealRating by remember(existingRating) { mutableIntStateOf(existingRating?.mealRating ?: 5) }
    var selectedTags by remember(existingRating) { mutableStateOf(existingRating?.feedbackTags?.toSet() ?: emptySet()) }
    var reviewComment by remember(existingRating) { mutableStateOf(existingRating?.reviewComment ?: "") }
    var isSubmitted by remember(existingRating) { mutableStateOf(existingRating?.isSubmitted == true) }
    var isEditing by remember { mutableStateOf(false) }

    val runnerTagsList = listOf("⚡ Super Fast", "🤝 Polite & Friendly", "📍 Easy Dorm Drop-off", "🎒 Handled With Care")
    val mealTagsList = listOf("🔥 Piping Hot", "🍰 Delicious & Fresh", "🌱 Dietary Safe", "📦 Eco Packaging")

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .shadow(8.dp, RoundedCornerShape(20.dp))
            .testTag("post_delivery_rating_component"),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF5)),
        border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFFE1BEE7))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isSubmitted && !isEditing) {
                // Submitted view
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFE8F5E9),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF4CAF50)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("🌟", fontSize = 32.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Thank You for Your Feedback!",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF1B5E20),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Your rating directly supports student cooks and runners on campus.",
                            fontSize = 12.sp,
                            color = Color(0xFF2E7D32),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                        )

                        // Rating summary row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White, RoundedCornerShape(12.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "🏃 Runner",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF4A148C)
                                )
                                Text(
                                    text = "⭐ $runnerRating / 5",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFFF8F00)
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "🍽️ Meal Quality",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF4A148C)
                                )
                                Text(
                                    text = "⭐ $mealRating / 5",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFFF8F00)
                                )
                            }
                        }

                        if (selectedTags.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                selectedTags.forEach { tag ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFFC8E6C9),
                                        modifier = Modifier.padding(horizontal = 3.dp)
                                    ) {
                                        Text(
                                            text = tag,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF1B5E20),
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }

                        if (reviewComment.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "\"$reviewComment\"",
                                fontSize = 11.sp,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                color = Color(0xFF33691E),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedButton(
                            onClick = { isEditing = true },
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Text("Edit Review", fontSize = 12.sp, color = Color(0xFF2E7D32))
                        }
                    }
                }
            } else {
                // Interactive Rating Form
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("✨", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Rate Your Delivery & Food",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF381060),
                        textAlign = TextAlign.Center
                    )
                }

                Text(
                    text = "Help us keep campus meals delicious and runners reliable!",
                    fontSize = 11.sp,
                    color = Color(0xFF6A1B9A),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 2.dp, bottom = 14.dp)
                )

                // 1. Runner Star Rating Section
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("🏃", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Rate Student Runner (${runnerName ?: "Campus Runner"})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF4A148C)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        StarRatingBar(
                            rating = runnerRating,
                            onRatingChanged = { runnerRating = it },
                            testTagPrefix = "runner_star_rating"
                        )

                        Text(
                            text = when (runnerRating) {
                                1 -> "1★ Needs improvement 😕"
                                2 -> "2★ Okay 🙂"
                                3 -> "3★ Good service 😊"
                                4 -> "4★ Very fast & friendly! 🌟"
                                else -> "5★ Outstanding delivery! 💖⚡"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF6A1B9A),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 2. Meal Quality Star Rating Section
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("🍽️", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Rate Meal Quality ($vendorName)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        StarRatingBar(
                            rating = mealRating,
                            onRatingChanged = { mealRating = it },
                            activeColor = Color(0xFFFF6F00),
                            testTagPrefix = "meal_star_rating"
                        )

                        Text(
                            text = when (mealRating) {
                                1 -> "1★ Not great 😕"
                                2 -> "2★ Average 🙂"
                                3 -> "3★ Tasty & fresh 😊"
                                4 -> "4★ Super delicious! 🌟"
                                else -> "5★ Chef's kiss perfection! 🍰✨"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFE65100),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 3. Quick Feedback Tags
                Text(
                    text = "Quick Compliments & Tags",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF381060),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Tags chips
                val allTags = runnerTagsList + mealTagsList
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val chunked = allTags.chunked(2)
                    chunked.forEach { rowTags ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            rowTags.forEach { tag ->
                                val isTagSelected = selectedTags.contains(tag)
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isTagSelected) Color(0xFF6A1B9A) else Color(0xFFF3E5F5),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (isTagSelected) Color(0xFF4A148C) else Color(0xFFCE93D8)
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable {
                                            selectedTags = if (isTagSelected) {
                                                selectedTags - tag
                                            } else {
                                                selectedTags + tag
                                            }
                                        }
                                ) {
                                    Text(
                                        text = tag,
                                        fontSize = 10.sp,
                                        fontWeight = if (isTagSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isTagSelected) Color.White else Color(0xFF4A148C),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 4. Optional Review Note
                OutlinedTextField(
                    value = reviewComment,
                    onValueChange = { reviewComment = it },
                    label = { Text("Add a note for the student baker / runner (optional)", fontSize = 11.sp) },
                    placeholder = { Text("e.g. Loved the extra strawberry topping, arrived right to my desk!") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("rating_comment_input"),
                    shape = RoundedCornerShape(12.dp),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Submit Button
                Button(
                    onClick = {
                        isSubmitted = true
                        isEditing = false
                        onSubmitRating(runnerRating, mealRating, selectedTags.toList(), reviewComment)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("submit_rating_button"),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF381060)),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Text(
                        text = "Submit Rating ⭐",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

