package com.example.data.model

data class DietPreference(
    val selectedDiet: DietaryRestriction = DietaryRestriction.NONE,
    val selectedAllergens: Set<Allergen> = emptySet()
)

enum class DietaryRestriction(val label: String, val badgeText: String, val iconRes: String) {
    NONE("No Specialised Diet", "All Food", "🍽️"),
    HALAAL("Islam- Halaal", "Halal Certified", "حلال"),
    KOSHER("Judaism - Kosher", "Kosher Certified", "✡️"),
    VEGAN("Vegan", "100% Plant Based", "🌱")
}

enum class Allergen(val label: String) {
    DAIRY("Dairy products"),
    SHELLFISH("Shellfish"),
    GLUTEN("Gluten"),
    SOYA("Soya"),
    TREE_NUTS("Tree Nuts"),
    EGGS("Eggs"),
    LEGUMES("Legumes"),
    CAFFEINE("Caffiene")
}

data class TumblrStoreTheme(
    val blogHandle: String,
    val aestheticTitle: String,
    val headerBannerDrawable: String,
    val primaryColorHex: Long,
    val secondaryColorHex: Long,
    val cardBgColorHex: Long,
    val accentColorHex: Long,
    val bio: String,
    val pronouns: String = "they/them",
    val playlistSong: String = "Lofi Campus Chill",
    val mood: String = "✨ baking with love",
    val tags: List<String> = emptyList(),
    val inclusivityNote: String = "",
    val aestheticEmojiStickers: List<String> = listOf("✨", "🌸", "💖")
)

data class Vendor(
    val id: String,
    val name: String,
    val isStudentRun: Boolean,
    val studentOwnerName: String? = null,
    val location: String,
    val tagLine: String,
    val badges: List<String> = emptyList(),
    val serviceRating: Float = 4.0f,
    val qualityRating: Float = 4.5f,
    val vibesRating: Float = 5.0f,
    val isTopVendor: Boolean = false,
    val isCateredDiningHall: Boolean = false,
    val catersFor: List<DietaryRestriction> = listOf(DietaryRestriction.NONE),
    val allergenFreeFrom: List<Allergen> = emptyList(),
    val avatarDrawableName: String = "img_store_front",
    val tumblrTheme: TumblrStoreTheme? = null,
    val menuItems: List<MenuItem> = emptyList()
)

data class MenuItem(
    val id: String,
    val vendorId: String,
    val name: String,
    val description: String,
    val price: Double, // in South African Rand (R)
    val isGlutenFree: Boolean = false,
    val isHalal: Boolean = true,
    val isKosher: Boolean = false,
    val isVegan: Boolean = false,
    val allergens: List<Allergen> = emptyList(),
    val imageEmoji: String = "🍰",
    val isMealPlanEligible: Boolean = false // for dining hall meal swipes
)

data class CartItem(
    val menuItem: MenuItem,
    val vendorName: String,
    val quantity: Int = 1,
    val specialNotes: String = ""
)

enum class DeliveryMethod(val title: String, val description: String, val baseFee: Double) {
    RUNNER_DELIVERY("Student Runner Delivery", "Delivered directly to your campus room or desk", 15.0),
    SELF_PICKUP("Self Collection", "Pick up directly from student vendor or dining counter", 0.0),
    DINING_HALL_SWIPE("Catered Meal Plan Swipe", "Use your student card meal credit", 0.0)
}

data class OrderRating(
    val runnerRating: Int = 5,
    val mealRating: Int = 5,
    val feedbackTags: List<String> = emptyList(),
    val reviewComment: String = "",
    val isSubmitted: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

data class Order(
    val orderId: String,
    val timestamp: Long = System.currentTimeMillis(),
    val items: List<CartItem>,
    val deliveryMethod: DeliveryMethod,
    val deliveryLocation: String,
    val runnerTip: Double = 5.0,
    val subtotal: Double,
    val totalAmount: Double,
    val status: OrderStatus = OrderStatus.PLACED,
    val assignedRunnerName: String? = null,
    val rating: OrderRating? = null
)

enum class OrderStatus(val label: String, val stepIndex: Int) {
    PLACED("Order Received", 0),
    PREPARING("Being Prepared by Student Cook", 1),
    RUNNER_ASSIGNED("Student Runner En Route", 2),
    PICKED_UP("Picked Up & Running to You", 3),
    DELIVERED("Delivered! Enjoy your meal", 4)
}

data class RunnerTask(
    val taskId: String,
    val orderId: String,
    val restaurantName: String,
    val pickupLocation: String,
    val dropoffLocation: String,
    val itemCount: Int,
    val estimatedEarnings: Double,
    val customerNotes: String,
    val isClaimed: Boolean = false,
    val claimedByMe: Boolean = false,
    val isCompleted: Boolean = false
)
