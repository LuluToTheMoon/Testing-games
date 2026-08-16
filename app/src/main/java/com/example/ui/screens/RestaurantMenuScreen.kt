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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.MenuItem
import com.example.data.model.TumblrStoreTheme
import com.example.data.model.Vendor
import com.example.ui.components.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.WenetconUiState
import com.example.ui.viewmodel.WenetconViewModel

@Composable
fun RestaurantMenuScreen(
    uiState: WenetconUiState,
    viewModel: WenetconViewModel
) {
    val vendor = uiState.selectedVendor ?: uiState.vendors.first()
    val theme = vendor.tumblrTheme

    val primaryColor = theme?.let { Color(it.primaryColorHex) } ?: Color(0xFF7C4DFF)
    val accentColor = theme?.let { Color(it.accentColorHex) } ?: Color(0xFFFF80AB)
    val cardBgColor = theme?.let { Color(it.cardBgColorHex) } ?: Color(0xFF160838)

    val subtotal = uiState.cartItems.sumOf { it.menuItem.price * it.quantity }
    val totalItemCount = uiState.cartItems.sumOf { it.quantity }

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
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Spacer(modifier = Modifier.height(6.dp))

            // Top Bar with weNetCon title, Laurel Badge, Home and Back Arrow
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    BackNavArrow(onClick = { viewModel.navigateTo(AppScreen.VENDOR_SELECTION) })
                    HomeNavButton(onClick = { viewModel.navigateTo(AppScreen.MAIN_MENU) })
                }

                if (vendor.isTopVendor) {
                    LaurelVendorBadge(text = "Top 0.1% Vendor")
                } else if (vendor.isCateredDiningHall) {
                    LaurelVendorBadge(text = "Catered Meal Swaps")
                } else {
                    BubbleTitle(
                        title = "weNetCon",
                        fontSize = 26,
                        showCloudGraphic = false
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // LazyColumn containing both the Tumblr Blog Header & Menu Items
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // 1. Tumblr Blog Profile Header
                item {
                    TumblrBlogHeaderSection(
                        vendor = vendor,
                        theme = theme,
                        primaryColor = primaryColor,
                        accentColor = accentColor
                    )
                }

                // 2. Tumblr Mood & Music Widget
                if (theme != null) {
                    item {
                        TumblrMusicPlayerWidget(
                            songTitle = theme.playlistSong,
                            accentColor = accentColor
                        )
                    }
                }

                // 3. Inclusivity & Dietary Callout Box
                if (theme?.inclusivityNote?.isNotEmpty() == true) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp)),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFFBC02D))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("✨", fontSize = 18.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "INCLUSIVITY & ALLERGEN SAFETY",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color(0xFF5D4037),
                                        letterSpacing = 1.sp
                                    )
                                    Text(
                                        text = theme.inclusivityNote,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF3E2723),
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // 4. Glowing Neon Section Title: "Menu" & Blog Name
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "Menu",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Cursive,
                            color = Color.White
                        )

                        Text(
                            text = vendor.name.lowercase(),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.Cursive,
                            color = accentColor,
                            textAlign = TextAlign.End
                        )
                    }
                }

                // 5. Menu Items in Tumblr Styled Card Container
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, primaryColor, RoundedCornerShape(16.dp))
                            .shadow(10.dp, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBgColor)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            vendor.menuItems.forEach { menuItem ->
                                val inCart = uiState.cartItems.find { it.menuItem.id == menuItem.id }
                                val qty = inCart?.quantity ?: 0

                                MenuItemCard(
                                    item = menuItem,
                                    currentQuantity = qty,
                                    accentColor = accentColor,
                                    onAdd = { viewModel.addToCart(menuItem, vendor.name, 1) },
                                    onRemove = { viewModel.addToCart(menuItem, vendor.name, -1) }
                                )
                            }

                            // Order here badge
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                NeonOrderBadge(text = "ORDER HERE")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Bar: Items Subtotal & Large ORDER Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "[$totalItemCount] Items: R${"%.2f".format(subtotal)}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFF1E0938)
                    )
                    Text(
                        text = "*Campus delivery & VAT included",
                        fontSize = 11.sp,
                        color = Color(0xFF381060)
                    )
                }

                Button(
                    onClick = { viewModel.navigateTo(AppScreen.ORDER_SUMMARY) },
                    enabled = totalItemCount > 0,
                    modifier = Modifier
                        .height(48.dp)
                        .width(130.dp)
                        .testTag("checkout_order_button"),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF310A5A),
                        disabledContainerColor = Color(0xFF310A5A).copy(alpha = 0.5f)
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
                ) {
                    Text(
                        text = "ORDER",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        letterSpacing = 1.sp
                    )
                }
            }
        }
    }
}

@Composable
fun TumblrBlogHeaderSection(
    vendor: Vendor,
    theme: TumblrStoreTheme?,
    primaryColor: Color,
    accentColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .shadow(8.dp, RoundedCornerShape(18.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A0C2E)),
        border = androidx.compose.foundation.BorderStroke(2.dp, primaryColor)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header Banner Art
            val bannerRes = when (theme?.headerBannerDrawable) {
                "img_banner_kawaii" -> R.drawable.img_banner_kawaii
                "img_banner_cottagecore" -> R.drawable.img_banner_cottagecore
                "img_banner_kasibraai" -> R.drawable.img_banner_kasibraai
                "img_banner_cyberdorm" -> R.drawable.img_banner_cyberdorm
                "img_dining_hall" -> R.drawable.img_dining_hall
                else -> R.drawable.img_store_front
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            ) {
                Image(
                    painter = painterResource(id = bannerRes),
                    contentDescription = "Blog Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Mood badge in top right corner of banner
                if (theme != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.Black.copy(alpha = 0.65f),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = theme.mood,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Profile info row overlapping bottom of banner
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar
                    val avatarRes = when (vendor.avatarDrawableName) {
                        "img_bontle_avatar" -> R.drawable.img_bontle_avatar
                        "img_dining_hall" -> R.drawable.img_dining_hall
                        "img_bento_box" -> R.drawable.img_bento_box
                        else -> R.drawable.img_store_front
                    }

                    Image(
                        painter = painterResource(id = avatarRes),
                        contentDescription = vendor.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .shadow(6.dp, CircleShape)
                            .clip(CircleShape)
                            .border(2.5.dp, accentColor, CircleShape)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = theme?.blogHandle ?: "@${vendor.id}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = accentColor
                            )
                            if (theme != null) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color.White.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = theme.pronouns,
                                        fontSize = 9.sp,
                                        color = Color(0xFFE0E0E0),
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = theme?.aestheticTitle ?: vendor.tagLine,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            lineHeight = 14.sp
                        )
                    }
                }

                // Bio
                if (theme != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = theme.bio,
                        fontSize = 11.sp,
                        color = Color(0xFFE1BEE7),
                        lineHeight = 15.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    TumblrTagsBar(tags = theme.tags, accentColor = accentColor)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Ratings & Student Note
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📍 ${vendor.location}",
                        fontSize = 10.sp,
                        color = Color(0xFFB39DDB)
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating",
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "${vendor.qualityRating} / 5.0 (Vibes: ${vendor.vibesRating})",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFD54F)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    currentQuantity: Int,
    accentColor: Color,
    onAdd: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF4A148C), RoundedCornerShape(12.dp))
            .testTag("menu_item_${item.id}"),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF24104B)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.imageEmoji,
                fontSize = 28.sp,
                modifier = Modifier.padding(end = 8.dp)
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = item.description,
                    fontSize = 11.sp,
                    color = Color(0xFFD1C4E9),
                    lineHeight = 14.sp,
                    modifier = Modifier.padding(vertical = 2.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "R${"%.2f".format(item.price)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFFFD54F)
                    )

                    if (item.isGlutenFree) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFE91E63).copy(alpha = 0.3f)
                        ) {
                            Text(
                                "Gluten-Free",
                                fontSize = 9.sp,
                                color = Color(0xFFFF80AB),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }

                    if (item.isVegan) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF4CAF50).copy(alpha = 0.3f)
                        ) {
                            Text(
                                "100% Vegan",
                                fontSize = 9.sp,
                                color = Color(0xFF81C784),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }

                    if (item.isKosher) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF2196F3).copy(alpha = 0.3f)
                        ) {
                            Text(
                                "Kosher",
                                fontSize = 9.sp,
                                color = Color(0xFF90CAF9),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }

                    if (item.isMealPlanEligible) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF4CAF50).copy(alpha = 0.3f)
                        ) {
                            Text(
                                "1 Meal Swipe",
                                fontSize = 9.sp,
                                color = Color(0xFF81C784),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Quantity Increment/Decrement Controls
            if (currentQuantity == 0) {
                IconButton(
                    onClick = onAdd,
                    modifier = Modifier
                        .size(36.dp)
                        .background(accentColor, CircleShape)
                        .testTag("add_item_${item.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add to cart",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(Color(0xFF381060), RoundedCornerShape(20.dp))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    IconButton(
                        onClick = onRemove,
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "Remove",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Text(
                        text = "$currentQuantity",
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )

                    IconButton(
                        onClick = onAdd,
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add more",
                            tint = accentColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
