package com.example.data.repository

import com.example.data.model.*

object CampusFoodRepository {

    val sampleVendors: List<Vendor> = listOf(
        Vendor(
            id = "plush_pen",
            name = "Plush Pen",
            isStudentRun = true,
            studentOwnerName = "Bontle (Honours Fine Art)",
            location = "Education Campus, Baker Stall 3",
            tagLine = "Artisan sweet treats, boba clouds & lunch cakes baked with love",
            badges = listOf("100% GLUTEN FREE", "Halal Gelatin", "Top 0.1% Vendor", "Student Baker"),
            serviceRating = 3.8f,
            qualityRating = 4.7f,
            vibesRating = 5.0f,
            isTopVendor = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.HALAAL, DietaryRestriction.VEGAN),
            allergenFreeFrom = listOf(Allergen.GLUTEN),
            avatarDrawableName = "img_bontle_avatar",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@bontle-bakes-y2k",
                aestheticTitle = "Kawaii Y2K Strawberry Pastel Dream 🎀",
                headerBannerDrawable = "img_banner_kawaii",
                primaryColorHex = 0xFFFF4081,
                secondaryColorHex = 0xFFFF80AB,
                cardBgColorHex = 0xFF2A0A38,
                accentColorHex = 0xFFFFB2D9,
                bio = "🌸 baking sweet bento treats for lovely campus angels • she/her • aesthetic: strawberry shortcake & soft pastels • made in a dedicated gluten-free kitchen 🍰✨",
                pronouns = "she/her",
                playlistSong = "NewJeans - Super Shy (Lofi Edit)",
                mood = "🍓 whipping cloud marshmallow cream",
                tags = listOf("#kawaii", "#y2k", "#pastels", "#glutenfree", "#boba", "#studentbaker", "#campusfood"),
                inclusivityNote = "100% Dedicated Gluten-Free Facility • Halal-Certified Flavorings & Gelatin • Nut-Free Options Available",
                aestheticEmojiStickers = listOf("🌸", "🎀", "✨", "🍰", "🧋", "🍓")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "pp_1",
                    vendorId = "plush_pen",
                    name = "Traditional 20pc Vanilla + MarshCream Macarons",
                    description = "Delicate French almond shells stuffed with whipped marshmallow vanilla cream.",
                    price = 106.50,
                    isGlutenFree = true,
                    isHalal = true,
                    imageEmoji = "🍥"
                ),
                MenuItem(
                    id = "pp_2",
                    vendorId = "plush_pen",
                    name = "10cm Di STARBUST Gingerabi Lunch Cake",
                    description = "Aesthetic mini bento lunchbox cake with spiced ginger sponge and strawberry cream.",
                    price = 56.78,
                    isGlutenFree = true,
                    isHalal = true,
                    imageEmoji = "🎂"
                ),
                MenuItem(
                    id = "pp_3",
                    vendorId = "plush_pen",
                    name = "Giant Cookie with a Star (2x Pack)",
                    description = "Thick, chewy dark chocolate chunk cookies topped with a shimmering sugar star.",
                    price = 40.99,
                    isGlutenFree = true,
                    isHalal = true,
                    imageEmoji = "🍪"
                ),
                MenuItem(
                    id = "pp_4",
                    vendorId = "plush_pen",
                    name = "Matcha Cloud Tiramisu Cup",
                    description = "Uji ceremonial matcha layered with mascarpone fluff and gluten-free ladyfingers.",
                    price = 45.00,
                    isGlutenFree = true,
                    isHalal = true,
                    imageEmoji = "🍵"
                ),
                MenuItem(
                    id = "pp_5",
                    vendorId = "plush_pen",
                    name = "Strawberry Cloud Boba Milk",
                    description = "Fresh crushed strawberries, brown sugar boba pearls and sweet oat milk foam.",
                    price = 38.00,
                    isGlutenFree = true,
                    isHalal = true,
                    isVegan = true,
                    imageEmoji = "🧋"
                )
            )
        ),
        Vendor(
            id = "sols_botanical",
            name = "Sol's Botanical Kitchen",
            isStudentRun = true,
            studentOwnerName = "Solomon (Botany & Environmental Science)",
            location = "East Campus Greenhouse Lawn",
            tagLine = "100% plant-powered earth bowls, organic matcha & sourdough",
            badges = listOf("100% VEGAN", "Organic & Low GI", "Diabetic Friendly", "Eco-Packed"),
            serviceRating = 4.8f,
            qualityRating = 4.9f,
            vibesRating = 5.0f,
            isTopVendor = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.VEGAN, DietaryRestriction.HALAAL, DietaryRestriction.KOSHER),
            allergenFreeFrom = listOf(Allergen.DAIRY, Allergen.EGGS, Allergen.SHELLFISH),
            avatarDrawableName = "img_store_front",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@sols-earth-kitchen",
                aestheticTitle = "Cottagecore Botanical Herbarium 🌿🌼",
                headerBannerDrawable = "img_banner_cottagecore",
                primaryColorHex = 0xFF2E7D32,
                secondaryColorHex = 0xFF66BB6A,
                cardBgColorHex = 0xFF142918,
                accentColorHex = 0xFFA5D6A7,
                bio = "🌿 rooted in nature • plant-based earth bowls & slow-brewed herbal tonics • compostable packaging • they/them • aesthetic: pressed botanicals & moss green 🍃",
                pronouns = "they/them",
                playlistSong = "Clairo - Sofia (Acoustic Herb Garden)",
                mood = "🌱 harvesting fresh microgreens",
                tags = listOf("#cottagecore", "#botanical", "#plantbased", "#vegan", "#zerowaste", "#earthfood", "#herbs"),
                inclusivityNote = "100% Vegan & Dairy-Free • Diabetic Friendly (Low Glycemic & No Refined Sugar) • Nut-Free Station Available",
                aestheticEmojiStickers = listOf("🌿", "🍃", "🌼", "🥑", "🍵", "🌱")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "sb_1",
                    vendorId = "sols_botanical",
                    name = "Golden Turmeric & Roasted Chickpea Earth Bowl",
                    description = "Quinoa, turmeric roasted cauliflower, massaged kale, avocado and creamy tahini lemon drizzle.",
                    price = 54.00,
                    isGlutenFree = true,
                    isVegan = true,
                    isHalal = true,
                    isKosher = true,
                    imageEmoji = "🥗"
                ),
                MenuItem(
                    id = "sb_2",
                    vendorId = "sols_botanical",
                    name = "Artisan Sourdough Avocado Toast with Za'atar",
                    description = "Slow-fermented sourdough slice topped with chunky avocado, pomegranate jewels & herb dukkah.",
                    price = 42.00,
                    isGlutenFree = false,
                    isVegan = true,
                    isHalal = true,
                    isKosher = true,
                    imageEmoji = "🥑"
                ),
                MenuItem(
                    id = "sb_3",
                    vendorId = "sols_botanical",
                    name = "Ceremonial Uji Matcha Latte with Oat Cream",
                    description = "First-harvest ceremonial Japanese matcha whisked with warm creamy oat milk.",
                    price = 36.00,
                    isGlutenFree = true,
                    isVegan = true,
                    isHalal = true,
                    isKosher = true,
                    imageEmoji = "🍵"
                ),
                MenuItem(
                    id = "sb_4",
                    vendorId = "sols_botanical",
                    name = "Raw Cacao & Chia Seed Energy Bites (3x)",
                    description = "Medjool dates, raw cacao, flaxseeds and chia rolled in toasted coconut flakes. (Sugar-Free)",
                    price = 28.00,
                    isGlutenFree = true,
                    isVegan = true,
                    isHalal = true,
                    isKosher = true,
                    imageEmoji = "🍫"
                )
            )
        ),
        Vendor(
            id = "gwinyna_playc",
            name = "The Gwinyna PLAYC",
            isStudentRun = true,
            studentOwnerName = "Sipho & Kabelo (Commerce)",
            location = "Main Campus Matrix Student Mall",
            tagLine = "Fresh golden Magwinya (Vetkoek), minced curry & polony combos",
            badges = listOf("Student Budget Champion", "Campus Favorite", "Halal Certified Meat", "Meals Under R35"),
            serviceRating = 4.6f,
            qualityRating = 4.8f,
            vibesRating = 4.9f,
            isTopVendor = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.HALAAL),
            allergenFreeFrom = listOf(Allergen.SHELLFISH, Allergen.TREE_NUTS),
            avatarDrawableName = "img_bento_box",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@gwinya-matrix-boss",
                aestheticTitle = "90s Kasi Street Pop & Sticker Bomb 🔥📻",
                headerBannerDrawable = "img_banner_kasibraai",
                primaryColorHex = 0xFFFF6F00,
                secondaryColorHex = 0xFFFFB300,
                cardBgColorHex = 0xFF331500,
                accentColorHex = 0xFFFFD54F,
                bio = "🔥 keeping campus fueled on a student budget • freshest crispy golden magwinya in Joburg • he/him • vibe: 90s cassette tapes, good banter & spicy chakalaka 📻✨",
                pronouns = "he/him",
                playlistSong = "Mandoza - Nkalakatha (Kasi Nostalgia Remix)",
                mood = "⚡ frying batch #5 fresh from the oil",
                tags = listOf("#streetfood", "#kasi", "#studentbudget", "#vetkoek", "#halal", "#comfortfood", "#braai"),
                inclusivityNote = "Student Budget Friendly (Meals R11.99 - R32) • 100% Halal Certified Meats • Generous Student Portions",
                aestheticEmojiStickers = listOf("🔥", "📻", "🥯", "🌭", "🍛", "⚡")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "gp_1",
                    vendorId = "gwinyna_playc",
                    name = "12 pc Morning Fresh Magwinya (Vetkoek)",
                    description = "Batch of piping hot crispy golden vetkoek/magwinya made fresh every hour.",
                    price = 11.99,
                    isGlutenFree = false,
                    isHalal = true,
                    imageEmoji = "🥯"
                ),
                MenuItem(
                    id = "gp_2",
                    vendorId = "gwinyna_playc",
                    name = "Magwinya with Savoury Mince Curry & Chakalaka",
                    description = "Stuffed hot vetkoek with spicy minced beef curry, braised onions, and tangy chakalaka.",
                    price = 24.50,
                    isGlutenFree = false,
                    isHalal = true,
                    imageEmoji = "🍛"
                ),
                MenuItem(
                    id = "gp_3",
                    vendorId = "gwinyna_playc",
                    name = "Triple Cheese & Russian Sausage Gwinya",
                    description = "Smoked halal russian sausage sliced inside with melted cheddar & mozzarella.",
                    price = 32.00,
                    isGlutenFree = false,
                    isHalal = true,
                    imageEmoji = "🌭"
                ),
                MenuItem(
                    id = "gp_4",
                    vendorId = "gwinyna_playc",
                    name = "Campus Iced Rooibos Peach Lemonade (500ml)",
                    description = "Freshly brewed rooibos tea infused with peach syrup and mint leaves.",
                    price = 18.00,
                    isGlutenFree = true,
                    isHalal = true,
                    isVegan = true,
                    imageEmoji = "🧋"
                )
            )
        ),
        Vendor(
            id = "malkas_kosher_deli",
            name = "Malka's Kosher Deli & Bagels",
            isStudentRun = true,
            studentOwnerName = "Malka (Architecture)",
            location = "Library Law Concourse",
            tagLine = "Traditional Beth Din certified bagels, knishes & hot babka",
            badges = listOf("100% KOSHER CERTIFIED", "Beth Din Supervised", "Dairy & Parve", "Heritage Recipes"),
            serviceRating = 4.9f,
            qualityRating = 5.0f,
            vibesRating = 4.8f,
            isTopVendor = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.KOSHER, DietaryRestriction.HALAAL),
            allergenFreeFrom = listOf(Allergen.SHELLFISH),
            avatarDrawableName = "img_store_front",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@malkas-kosher-delicatessen",
                aestheticTitle = "Vintage Kosher Deli & Scrapbook Journal 🥯📜",
                headerBannerDrawable = "img_banner_cottagecore",
                primaryColorHex = 0xFF1565C0,
                secondaryColorHex = 0xFF42A5F5,
                cardBgColorHex = 0xFF0D1B2A,
                accentColorHex = 0xFF90CAF9,
                bio = "📜 handcrafted boiled & baked bagels according to bubbe's handwritten recipe journal • she/her • 100% Kosher supervised (Beth Din) • dairy & parve comfort 🥯✨",
                pronouns = "she/her",
                playlistSong = "Fiddler on the Roof (Lo-Fi Jazz Waltz)",
                mood = "🥯 proofing sourdough bagel dough",
                tags = listOf("#kosher", "#bagels", "#delicatessen", "#vintagedeli", "#bethdin", "#babka", "#parve"),
                inclusivityNote = "100% Kosher Certified (Beth Din Supervision) • Dairy (Chalav Yisrael) & Parve stations • Vegetarian & Fish Friendly",
                aestheticEmojiStickers = listOf("🥯", "📜", "☕", "🥧", "🥨", "✡️")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "mk_1",
                    vendorId = "malkas_kosher_deli",
                    name = "Hand-Rolled Sesame Bagel with Nova Lox & Schmear",
                    description = "Smoked salmon, whipped chive cream cheese, capers, pickled red onion on a freshly baked sesame bagel.",
                    price = 62.00,
                    isGlutenFree = false,
                    isKosher = true,
                    imageEmoji = "🥯"
                ),
                MenuItem(
                    id = "mk_2",
                    vendorId = "malkas_kosher_deli",
                    name = "Caramelized Onion & Potato Knish (Parve)",
                    description = "Flaky golden pastry filled with fluffy seasoned mashed potatoes and slow-browned sweet onions.",
                    price = 28.00,
                    isGlutenFree = false,
                    isKosher = true,
                    isVegan = true,
                    imageEmoji = "🥟"
                ),
                MenuItem(
                    id = "mk_3",
                    vendorId = "malkas_kosher_deli",
                    name = "Warm Chocolate Fudge Babka Slice",
                    description = "Braided sweet brioche ribboned with rich Valrhona dark chocolate and cinnamon streusel.",
                    price = 32.00,
                    isGlutenFree = false,
                    isKosher = true,
                    imageEmoji = "🍰"
                ),
                MenuItem(
                    id = "mk_4",
                    vendorId = "malkas_kosher_deli",
                    name = "Bubbe's Golden Vegetable Matzo Ball Soup",
                    description = "Rich dill and root vegetable broth with two fluffy, herb-infused matzo balls.",
                    price = 38.00,
                    isGlutenFree = false,
                    isKosher = true,
                    isVegan = true,
                    imageEmoji = "🍲"
                )
            )
        ),
        Vendor(
            id = "cyber_midnight_dorm",
            name = "CyberMidnight Lo-Fi Dorm Bites",
            isStudentRun = true,
            studentOwnerName = "Dev & Tumi (Computer Science)",
            location = "West Campus Engineering Quad / Knockando Res",
            tagLine = "Late-night vegan ramen, keto power bites & midnight study fuel",
            badges = listOf("Open Till 3 AM", "Allergen Matrix Clear", "Keto & Vegan", "Late Night Dorm Hub"),
            serviceRating = 4.9f,
            qualityRating = 4.9f,
            vibesRating = 5.0f,
            isTopVendor = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.VEGAN, DietaryRestriction.HALAAL),
            allergenFreeFrom = listOf(Allergen.SHELLFISH, Allergen.TREE_NUTS),
            avatarDrawableName = "img_bento_box",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@cyber-dorm-3am",
                aestheticTitle = "Cyberpunk Vaporwave & Late Night Lo-Fi Dorm 🎮🍜⚡",
                headerBannerDrawable = "img_banner_cyberdorm",
                primaryColorHex = 0xFF7C4DFF,
                secondaryColorHex = 0xFF00E5FF,
                cardBgColorHex = 0xFF120524,
                accentColorHex = 0xFFE040FB,
                bio = "⚡ serving the 2am study squad • steaming ramen, crispy gyoza & matcha caffeine boosts • they/he • aesthetic: purple neon, terminal code & lofi synth 🎮🍜",
                pronouns = "they/he",
                playlistSong = "Lofi Boy - 3 AM Coding in the Dorm",
                mood = "⚡ simmering rich umami broth",
                tags = listOf("#cyberpunk", "#vaporwave", "#latenight", "#ramen", "#lofi", "#vegan", "#allergenclear"),
                inclusivityNote = "Clear Allergen Matrix on all boxes • 100% Vegan & Gluten-Free choices • Keto Low-Carb study options • Open till 3 AM",
                aestheticEmojiStickers = listOf("🎮", "🍜", "⚡", "🕹️", "👾", "✨")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "cd_1",
                    vendorId = "cyber_midnight_dorm",
                    name = "Midnight Cyber Shoyu Mushroom Ramen",
                    description = "Rich slow-simmered shiitake and kombu broth, springy ramen noodles, charred corn, nori and bok choy.",
                    price = 52.00,
                    isGlutenFree = false,
                    isVegan = true,
                    isHalal = true,
                    imageEmoji = "🍜"
                ),
                MenuItem(
                    id = "cd_2",
                    vendorId = "cyber_midnight_dorm",
                    name = "Crispy Air-Fried Veggie Gyoza (6pc)",
                    description = "Pan-seared vegetable dumplings served with spicy garlic chili crisp and sweet black vinegar.",
                    price = 36.00,
                    isGlutenFree = false,
                    isVegan = true,
                    isHalal = true,
                    imageEmoji = "🥟"
                ),
                MenuItem(
                    id = "cd_3",
                    vendorId = "cyber_midnight_dorm",
                    name = "Warm Fudgy Belgian Chocolate Brownie Slab",
                    description = "Deep fudge dark chocolate brownie topped with Lotus Biscoff swirl and sea salt flakes.",
                    price = 28.50,
                    isGlutenFree = false,
                    isHalal = true,
                    imageEmoji = "🍫"
                ),
                MenuItem(
                    id = "cd_4",
                    vendorId = "cyber_midnight_dorm",
                    name = "Overclocked Matcha Energy Tonic (Zero Sugar)",
                    description = "Cold-whisked Uji matcha with sparkling coconut water, lime juice and monkfruit sweetener.",
                    price = 30.00,
                    isGlutenFree = true,
                    isVegan = true,
                    isHalal = true,
                    imageEmoji = "⚡"
                )
            )
        ),
        Vendor(
            id = "dining_hall_catered",
            name = "Main Campus Dining Hall (Catered Students)",
            isStudentRun = false,
            studentOwnerName = "Campus Catering Service",
            location = "Central Dining Hall & East Res Hub",
            tagLine = "Official university dining hall for catered meal plans, res swaps & hot takeaway",
            badges = listOf("Catered Students", "Meal Plan Swipe", "Halal & Kosher Stations", "Balanced Nutrition"),
            serviceRating = 4.2f,
            qualityRating = 4.1f,
            vibesRating = 4.0f,
            isTopVendor = false,
            isCateredDiningHall = true,
            catersFor = listOf(DietaryRestriction.NONE, DietaryRestriction.HALAAL, DietaryRestriction.KOSHER, DietaryRestriction.VEGAN),
            allergenFreeFrom = listOf(Allergen.SHELLFISH, Allergen.TREE_NUTS),
            avatarDrawableName = "img_dining_hall",
            tumblrTheme = TumblrStoreTheme(
                blogHandle = "@wits-catered-hall",
                aestheticTitle = "University Res Food Hall & Daily Blackboard Menu 🏫🥗",
                headerBannerDrawable = "img_dining_hall",
                primaryColorHex = 0xFF3F51B5,
                secondaryColorHex = 0xFF5C6BC0,
                cardBgColorHex = 0xFF101B36,
                accentColorHex = 0xFF9FA8DA,
                bio = "🏫 official university residential dining hall • swipe your student card for hot balanced lunches, halal counter & kosher supervised boxes 🍗🥗",
                pronouns = "campus dining",
                playlistSong = "Campus Dining Ambience & Coffee Buzz",
                mood = "🍽️ hot lunch service active",
                tags = listOf("#catered", "#mealplans", "#dininghall", "#reslife", "#halal", "#kosher", "#balanceddiet"),
                inclusivityNote = "Accepts University Meal Plan Swipes (R0 Cash) • Dedicated Certified Halal Counter • Kosher Supervised Trays • Vegan Salad Bar",
                aestheticEmojiStickers = listOf("🏫", "🍽️", "🥗", "🍗", "🍲", "🥪")
            ),
            menuItems = listOf(
                MenuItem(
                    id = "dh_1",
                    vendorId = "dining_hall_catered",
                    name = "Catered Hot Lunch Box: Roasted Lemon Herb Chicken",
                    description = "Includes yellow spiced rice, roasted pumpkin, steamed greens and gravy. (1 Meal Swipe or R48)",
                    price = 48.00,
                    isGlutenFree = true,
                    isHalal = true,
                    isMealPlanEligible = true,
                    imageEmoji = "🍗"
                ),
                MenuItem(
                    id = "dh_2",
                    vendorId = "dining_hall_catered",
                    name = "Catered Vegan Station: Butternut Lentil Curry",
                    description = "Served with aromatic basmati rice, sambals, roti and fresh seasonal fruit. (1 Meal Swipe or R42)",
                    price = 42.00,
                    isGlutenFree = true,
                    isHalal = true,
                    isVegan = true,
                    isMealPlanEligible = true,
                    imageEmoji = "🍲"
                ),
                MenuItem(
                    id = "dh_3",
                    vendorId = "dining_hall_catered",
                    name = "Catered Kosher Supervised Lunch Box",
                    description = "Kosher certified roast beef slices with potato kugel and garden salad pack.",
                    price = 55.00,
                    isGlutenFree = true,
                    isKosher = true,
                    isMealPlanEligible = true,
                    imageEmoji = "🥩"
                ),
                MenuItem(
                    id = "dh_4",
                    vendorId = "dining_hall_catered",
                    name = "Dorm Late-Night Study Snack Pack",
                    description = "Fresh apple, yogurt pot, whole-wheat ham/cheese sandwich and 100% juice box.",
                    price = 35.00,
                    isGlutenFree = false,
                    isHalal = true,
                    isMealPlanEligible = true,
                    imageEmoji = "🥪"
                )
            )
        )
    )

    val sampleRunnerTasks: List<RunnerTask> = listOf(
        RunnerTask(
            taskId = "task_101",
            orderId = "ORD-8492",
            restaurantName = "Plush Pen (Bontle)",
            pickupLocation = "Education Campus, Baker Stall 3",
            dropoffLocation = "Jubilee Hall Dorm, Room 304",
            itemCount = 2,
            estimatedEarnings = 25.00,
            customerNotes = "Please buzz room 304 upon arrival, student in online tutorial.",
            isClaimed = false
        ),
        RunnerTask(
            taskId = "task_102",
            orderId = "ORD-8493",
            restaurantName = "The Gwinyna PLAYC",
            pickupLocation = "Matrix Student Mall Ground Floor",
            dropoffLocation = "William Cullen Law Library 2nd Floor",
            itemCount = 3,
            estimatedEarnings = 20.00,
            customerNotes = "Deliver to Desk 14 near the silent reading section.",
            isClaimed = false
        ),
        RunnerTask(
            taskId = "task_103",
            orderId = "ORD-8494",
            restaurantName = "Sol's Botanical Kitchen",
            pickupLocation = "Greenhouse Lawn Stall 1",
            dropoffLocation = "Science Building Room 208",
            itemCount = 2,
            estimatedEarnings = 22.00,
            customerNotes = "Careful with the matcha latte lid please!",
            isClaimed = false
        ),
        RunnerTask(
            taskId = "task_104",
            orderId = "ORD-8495",
            restaurantName = "CyberMidnight Lo-Fi Dorm Bites",
            pickupLocation = "Knockando Res Block C Hub",
            dropoffLocation = "Engineering Computer Lab B",
            itemCount = 2,
            estimatedEarnings = 24.00,
            customerNotes = "Exam cramming snack delivery!",
            isClaimed = false
        ),
        RunnerTask(
            taskId = "task_105",
            orderId = "ORD-8496",
            restaurantName = "Main Campus Dining Hall",
            pickupLocation = "Dining Hall Catered Takeaway Window",
            dropoffLocation = "Sunnyside Res, Block B Room 112",
            itemCount = 1,
            estimatedEarnings = 18.00,
            customerNotes = "Catered hot lunch delivery for exam-studying student.",
            isClaimed = false
        )
    )
}
