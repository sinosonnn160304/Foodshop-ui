package com.example.foodshop.data

object DataRepository {

    fun getCategories(): List<Category> {
        return listOf(
            Category(1, "Vegetables", 43, "vegetables"),
            Category(2, "Fruits", 32, "fruits"),
            Category(3, "Bread", 22, "bread"),
            Category(4, "Sweets", 56, "sweets"),
            Category(5, "Pasta", 25, "pasta"),
            Category(6, "Drinks", 48, "drinks")
        )
    }

    fun getProducts(categoryId: Int): List<Product> {
        return when (categoryId) {
            1 -> getVegetables()
            2 -> getFruits()
            3 -> getBread()
            4 -> getSweets()
            5 -> getPasta()
            6 -> getDrinks()
            else -> emptyList()
        }
    }

    private fun getVegetables(): List<Product> {
        return listOf(
            Product(
                id = 1,
                name = "Boston Lettuce",
                price = "1.10",
                unit = "/kg",
                imageUrl = "lettuce",
                categoryId = 1,
                description = "Fresh, crisp Boston lettuce with tender, buttery leaves. Perfect for salads and sandwiches. Grown organically without pesticides.",
                rating = 4.5f,
                reviewCount = 128,
                origin = "Local Farm, California",
                nutritionInfo = NutritionInfo(
                    calories = 15,
                    protein = "1.4g",
                    carbs = "2.9g",
                    fat = "0.2g",
                    fiber = "1.3g",
                    vitamins = listOf("Vitamin A", "Vitamin K", "Folate")
                ),
                stock = 85
            ),
            Product(
                id = 2,
                name = "Purple Cauliflower",
                price = "1.85",
                unit = "/kg",
                imageUrl = "cauliflower",
                categoryId = 1,
                description = "Stunning purple cauliflower packed with antioxidants. Mild, sweet flavor. Great roasted or steamed.",
                rating = 4.3f,
                reviewCount = 94,
                origin = "Oregon Organic Farm",
                nutritionInfo = NutritionInfo(
                    calories = 25,
                    protein = "2g",
                    carbs = "5g",
                    fat = "0.3g",
                    fiber = "2.5g",
                    vitamins = listOf("Vitamin C", "Vitamin K", "B6")
                ),
                stock = 42
            ),
            Product(
                id = 3,
                name = "Savoy Cabbage",
                price = "1.45",
                unit = "/kg",
                imageUrl = "cabbage",
                categoryId = 1,
                description = "Tender savoy cabbage with crinkled leaves. Sweeter and more delicate than regular cabbage. Ideal for coleslaw and stir-fries.",
                rating = 4.2f,
                reviewCount = 76,
                origin = "Washington State",
                nutritionInfo = NutritionInfo(
                    calories = 27,
                    protein = "2g",
                    carbs = "6g",
                    fat = "0.1g",
                    fiber = "3.1g",
                    vitamins = listOf("Vitamin C", "Vitamin K", "B6")
                ),
                stock = 120
            ),
            Product(
                id = 4,
                name = "Fresh Tomatoes",
                price = "2.30",
                unit = "/kg",
                imageUrl = "tomatoes",
                categoryId = 1,
                description = "Vine-ripened tomatoes bursting with flavor. Rich in lycopene and perfect for salads, sauces, and cooking.",
                rating = 4.7f,
                reviewCount = 203,
                origin = "Mexico",
                nutritionInfo = NutritionInfo(
                    calories = 18,
                    protein = "0.9g",
                    carbs = "3.9g",
                    fat = "0.2g",
                    fiber = "1.2g",
                    vitamins = listOf("Vitamin C", "Vitamin A", "Lycopene")
                ),
                stock = 156
            ),
            Product(
                id = 5,
                name = "Red Onion",
                price = "0.95",
                unit = "/kg",
                imageUrl = "onion",
                categoryId = 1,
                description = "Sweet and mild red onions with beautiful purple-red skin. Perfect raw in salads or caramelized for toppings.",
                rating = 4.4f,
                reviewCount = 145,
                origin = "California",
                nutritionInfo = NutritionInfo(
                    calories = 40,
                    protein = "1.1g",
                    carbs = "9.3g",
                    fat = "0.1g",
                    fiber = "1.7g",
                    vitamins = listOf("Vitamin C", "B6", "Folate")
                ),
                stock = 200
            ),
            Product(
                id = 6,
                name = "Bell Pepper",
                price = "2.10",
                unit = "/kg",
                imageUrl = "pepper",
                categoryId = 1,
                description = "Crisp, colorful bell peppers. Sweet flavor and crunchy texture. Perfect for grilling, stuffing, or eating raw.",
                rating = 4.6f,
                reviewCount = 167,
                origin = "Netherlands",
                nutritionInfo = NutritionInfo(
                    calories = 31,
                    protein = "1g",
                    carbs = "6g",
                    fat = "0.3g",
                    fiber = "2.1g",
                    vitamins = listOf("Vitamin C", "Vitamin A", "B6")
                ),
                stock = 98
            ),
            Product(
                id = 7,
                name = "Cucumber",
                price = "1.25",
                unit = "/kg",
                imageUrl = "cucumber",
                categoryId = 1,
                description = "Fresh, crisp cucumbers with thin skin. Hydrating and refreshing. Great for salads, pickles, or as a healthy snack.",
                rating = 4.3f,
                reviewCount = 112,
                origin = "Local Greenhouse",
                nutritionInfo = NutritionInfo(
                    calories = 16,
                    protein = "0.7g",
                    carbs = "3.6g",
                    fat = "0.1g",
                    fiber = "0.5g",
                    vitamins = listOf("Vitamin K", "Vitamin C", "Potassium")
                ),
                stock = 134
            ),
            Product(
                id = 8,
                name = "Garlic",
                price = "3.50",
                unit = "/kg",
                imageUrl = "garlic",
                categoryId = 1,
                description = "Premium quality garlic bulbs with strong, pungent flavor. Essential for cooking. Known for health benefits and immune support.",
                rating = 4.8f,
                reviewCount = 189,
                origin = "Gilroy, California",
                nutritionInfo = NutritionInfo(
                    calories = 149,
                    protein = "6.4g",
                    carbs = "33g",
                    fat = "0.5g",
                    fiber = "2.1g",
                    vitamins = listOf("Vitamin C", "B6", "Manganese")
                ),
                stock = 175
            )
        )
    }

    private fun getFruits(): List<Product> {
        return listOf(
            Product(
                id = 9,
                name = "Apple",
                price = "2.50",
                unit = "/kg",
                imageUrl = "apple",
                categoryId = 2,
                description = "Crisp, sweet Honeycrisp apples. Perfect balance of sweet and tart. Great for snacking or baking.",
                rating = 4.6f,
                reviewCount = 215,
                origin = "Washington State",
                nutritionInfo = NutritionInfo(
                    calories = 52,
                    protein = "0.3g",
                    carbs = "14g",
                    fat = "0.2g",
                    fiber = "2.4g",
                    vitamins = listOf("Vitamin C", "Potassium", "Vitamin K")
                ),
                stock = 180,
                harvestDate = "November 10, 2025",
                expiryDate = "December 15, 2025",
                supplier = "Green Valley Orchards",
                certifications = listOf("USDA Organic", "Non-GMO", "Fair Trade"),
                storageInstructions = "Store in a cool, dry place or refrigerate to extend freshness. Best consumed within 2 weeks.",
                isOrganic = true
            ),
            Product(
                id = 10,
                name = "Banana",
                price = "1.80",
                unit = "/kg",
                imageUrl = "banana",
                categoryId = 2,
                description = "Fresh, ripe bananas packed with energy. Rich in potassium and fiber. Perfect for smoothies or snacking.",
                rating = 4.5f,
                reviewCount = 298,
                origin = "Ecuador",
                nutritionInfo = NutritionInfo(
                    calories = 89,
                    protein = "1.1g",
                    carbs = "23g",
                    fat = "0.3g",
                    fiber = "2.6g",
                    vitamins = listOf("Vitamin B6", "Vitamin C", "Potassium")
                ),
                stock = 250,
                harvestDate = "November 5, 2025",
                expiryDate = "November 25, 2025",
                supplier = "Tropical Fruits Co.",
                certifications = listOf("Rainforest Alliance", "Fair Trade"),
                storageInstructions = "Keep at room temperature until ripe. Refrigerate once fully ripe to slow ripening process.",
                isOrganic = false
            ),
            Product(
                id = 11,
                name = "Orange",
                price = "2.20",
                unit = "/kg",
                imageUrl = "orange",
                categoryId = 2,
                description = "Juicy Valencia oranges bursting with vitamin C. Sweet and tangy. Perfect for fresh juice or snacking.",
                rating = 4.7f,
                reviewCount = 187,
                origin = "Florida, USA",
                nutritionInfo = NutritionInfo(
                    calories = 47,
                    protein = "0.9g",
                    carbs = "12g",
                    fat = "0.1g",
                    fiber = "2.4g",
                    vitamins = listOf("Vitamin C", "Folate", "Potassium")
                ),
                stock = 145
            ),
            Product(
                id = 12,
                name = "Strawberry",
                price = "4.50",
                unit = "/kg",
                imageUrl = "strawberry",
                categoryId = 2,
                description = "Fresh, sweet strawberries. Bright red, juicy berries loaded with antioxidants. Perfect for desserts and snacks.",
                rating = 4.8f,
                reviewCount = 342,
                origin = "California",
                nutritionInfo = NutritionInfo(
                    calories = 32,
                    protein = "0.7g",
                    carbs = "7.7g",
                    fat = "0.3g",
                    fiber = "2g",
                    vitamins = listOf("Vitamin C", "Manganese", "Folate")
                ),
                stock = 95
            ),
            Product(
                id = 13,
                name = "Mango",
                price = "3.20",
                unit = "/kg",
                imageUrl = "mango",
                categoryId = 2,
                description = "Sweet, tropical mangoes with smooth, creamy texture. Rich in vitamins and flavor. Perfect for smoothies and salads.",
                rating = 4.7f,
                reviewCount = 156,
                origin = "Mexico",
                nutritionInfo = NutritionInfo(
                    calories = 60,
                    protein = "0.8g",
                    carbs = "15g",
                    fat = "0.4g",
                    fiber = "1.6g",
                    vitamins = listOf("Vitamin A", "Vitamin C", "Folate")
                ),
                stock = 78
            ),
            Product(
                id = 14,
                name = "Blueberry",
                price = "5.50",
                unit = "/kg",
                imageUrl = "blueberry",
                categoryId = 2,
                description = "Premium blueberries packed with antioxidants. Sweet and slightly tart. Great for breakfast and baking.",
                rating = 4.9f,
                reviewCount = 423,
                origin = "Oregon",
                nutritionInfo = NutritionInfo(
                    calories = 57,
                    protein = "0.7g",
                    carbs = "14g",
                    fat = "0.3g",
                    fiber = "2.4g",
                    vitamins = listOf("Vitamin C", "Vitamin K", "Manganese")
                ),
                stock = 62
            )
        )
    }

    private fun getBread(): List<Product> {
        return listOf(
            Product(
                id = 15,
                name = "Sourdough Bread",
                price = "4.50",
                unit = "/loaf",
                imageUrl = "sourdough",
                categoryId = 3,
                description = "Artisan sourdough bread with crispy crust and chewy interior. Made with traditional fermentation for better digestion.",
                rating = 4.8f,
                reviewCount = 267,
                origin = "Local Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 260,
                    protein = "9g",
                    carbs = "51g",
                    fat = "2g",
                    fiber = "3g",
                    vitamins = listOf("Iron", "B Vitamins", "Selenium")
                ),
                stock = 45
            ),
            Product(
                id = 16,
                name = "Whole Wheat Bread",
                price = "3.80",
                unit = "/loaf",
                imageUrl = "wheat_bread",
                categoryId = 3,
                description = "100% whole wheat bread rich in fiber. Soft texture, nutty flavor. Perfect for healthy sandwiches.",
                rating = 4.5f,
                reviewCount = 189,
                origin = "Local Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 247,
                    protein = "12g",
                    carbs = "46g",
                    fat = "3g",
                    fiber = "6g",
                    vitamins = listOf("B Vitamins", "Iron", "Magnesium")
                ),
                stock = 58
            ),
            Product(
                id = 17,
                name = "Baguette",
                price = "2.90",
                unit = "/piece",
                imageUrl = "baguette",
                categoryId = 3,
                description = "Classic French baguette with golden, crispy crust. Light and airy inside. Perfect for sandwiches or with cheese.",
                rating = 4.6f,
                reviewCount = 145,
                origin = "French Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 274,
                    protein = "9g",
                    carbs = "56g",
                    fat = "2g",
                    fiber = "2g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 72
            ),
            Product(
                id = 18,
                name = "Ciabatta",
                price = "3.50",
                unit = "/loaf",
                imageUrl = "ciabatta",
                categoryId = 3,
                description = "Italian ciabatta with rustic texture and olive oil richness. Open, airy crumb. Great for panini and bruschetta.",
                rating = 4.7f,
                reviewCount = 134,
                origin = "Italian Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 271,
                    protein = "9g",
                    carbs = "52g",
                    fat = "4g",
                    fiber = "2g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 41
            ),
            Product(
                id = 19,
                name = "Multigrain Bread",
                price = "4.20",
                unit = "/loaf",
                imageUrl = "multigrain",
                categoryId = 3,
                description = "Hearty multigrain bread packed with seeds and grains. High in fiber and protein. Perfect for toast.",
                rating = 4.6f,
                reviewCount = 178,
                origin = "Local Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 265,
                    protein = "11g",
                    carbs = "48g",
                    fat = "5g",
                    fiber = "7g",
                    vitamins = listOf("B Vitamins", "Iron", "Zinc", "Magnesium")
                ),
                stock = 53
            )
        )
    }

    private fun getSweets(): List<Product> {
        return listOf(
            Product(
                id = 20,
                name = "Dark Chocolate Bar",
                price = "3.99",
                unit = "/100g",
                imageUrl = "dark_chocolate",
                categoryId = 4,
                description = "Premium 70% dark chocolate. Rich, intense cocoa flavor with antioxidants. Made from ethically sourced cacao.",
                rating = 4.8f,
                reviewCount = 412,
                origin = "Belgium",
                nutritionInfo = NutritionInfo(
                    calories = 598,
                    protein = "8g",
                    carbs = "46g",
                    fat = "43g",
                    fiber = "11g",
                    vitamins = listOf("Iron", "Magnesium", "Copper")
                ),
                stock = 125
            ),
            Product(
                id = 21,
                name = "Honey",
                price = "8.50",
                unit = "/500g",
                imageUrl = "honey",
                categoryId = 4,
                description = "Pure, raw wildflower honey. Natural sweetener with antibacterial properties. No processing or additives.",
                rating = 4.9f,
                reviewCount = 523,
                origin = "Local Beekeepers",
                nutritionInfo = NutritionInfo(
                    calories = 304,
                    protein = "0.3g",
                    carbs = "82g",
                    fat = "0g",
                    fiber = "0.2g",
                    vitamins = listOf("B Vitamins", "Vitamin C", "Minerals")
                ),
                stock = 87
            ),
            Product(
                id = 22,
                name = "Chocolate Chip Cookies",
                price = "5.99",
                unit = "/pack",
                imageUrl = "cookies",
                categoryId = 4,
                description = "Homestyle chocolate chip cookies. Crispy edges, chewy center. Made with real butter and premium chocolate.",
                rating = 4.7f,
                reviewCount = 356,
                origin = "Local Bakery",
                nutritionInfo = NutritionInfo(
                    calories = 488,
                    protein = "6g",
                    carbs = "67g",
                    fat = "23g",
                    fiber = "2g",
                    vitamins = listOf("Iron", "Calcium")
                ),
                stock = 94
            ),
            Product(
                id = 23,
                name = "Organic Maple Syrup",
                price = "12.99",
                unit = "/500ml",
                imageUrl = "maple_syrup",
                categoryId = 4,
                description = "100% pure organic maple syrup. Grade A, amber color. Rich, complex flavor perfect for pancakes and baking.",
                rating = 4.8f,
                reviewCount = 289,
                origin = "Vermont, USA",
                nutritionInfo = NutritionInfo(
                    calories = 260,
                    protein = "0g",
                    carbs = "67g",
                    fat = "0.2g",
                    fiber = "0g",
                    vitamins = listOf("Manganese", "Zinc", "Calcium")
                ),
                stock = 68
            ),
            Product(
                id = 24,
                name = "Vanilla Ice Cream",
                price = "6.50",
                unit = "/1L",
                imageUrl = "ice_cream",
                categoryId = 4,
                description = "Premium vanilla ice cream made with real vanilla beans. Creamy, rich texture. No artificial flavors.",
                rating = 4.6f,
                reviewCount = 445,
                origin = "Local Creamery",
                nutritionInfo = NutritionInfo(
                    calories = 207,
                    protein = "4g",
                    carbs = "24g",
                    fat = "11g",
                    fiber = "0g",
                    vitamins = listOf("Calcium", "Vitamin A", "Phosphorus")
                ),
                stock = 56
            )
        )
    }

    private fun getPasta(): List<Product> {
        return listOf(
            Product(
                id = 25,
                name = "Spaghetti",
                price = "2.50",
                unit = "/500g",
                imageUrl = "spaghetti",
                categoryId = 5,
                description = "Premium durum wheat spaghetti. Traditional Italian pasta with perfect al dente texture. Great for all sauces.",
                rating = 4.6f,
                reviewCount = 234,
                origin = "Italy",
                nutritionInfo = NutritionInfo(
                    calories = 371,
                    protein = "13g",
                    carbs = "75g",
                    fat = "2g",
                    fiber = "3g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 156
            ),
            Product(
                id = 26,
                name = "Penne Rigate",
                price = "2.80",
                unit = "/500g",
                imageUrl = "penne",
                categoryId = 5,
                description = "Classic penne rigate pasta. Ridged surface holds sauce perfectly. Versatile for baked dishes and pasta salads.",
                rating = 4.5f,
                reviewCount = 198,
                origin = "Italy",
                nutritionInfo = NutritionInfo(
                    calories = 371,
                    protein = "13g",
                    carbs = "75g",
                    fat = "2g",
                    fiber = "3g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 142
            ),
            Product(
                id = 27,
                name = "Whole Wheat Fusilli",
                price = "3.20",
                unit = "/500g",
                imageUrl = "fusilli",
                categoryId = 5,
                description = "100% whole wheat fusilli pasta. High in fiber and nutrients. Spiral shape perfect for chunky sauces.",
                rating = 4.4f,
                reviewCount = 167,
                origin = "Italy",
                nutritionInfo = NutritionInfo(
                    calories = 348,
                    protein = "14g",
                    carbs = "71g",
                    fat = "2.5g",
                    fiber = "9g",
                    vitamins = listOf("Iron", "B Vitamins", "Magnesium")
                ),
                stock = 98
            ),
            Product(
                id = 28,
                name = "Lasagna Sheets",
                price = "3.50",
                unit = "/pack",
                imageUrl = "lasagna",
                categoryId = 5,
                description = "Fresh lasagna sheets for homemade lasagna. No pre-cooking required. Authentic Italian quality.",
                rating = 4.7f,
                reviewCount = 145,
                origin = "Italy",
                nutritionInfo = NutritionInfo(
                    calories = 371,
                    protein = "13g",
                    carbs = "75g",
                    fat = "2g",
                    fiber = "3g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 76
            ),
            Product(
                id = 29,
                name = "Linguine",
                price = "2.90",
                unit = "/500g",
                imageUrl = "linguine",
                categoryId = 5,
                description = "Elegant linguine pasta. Flat, narrow shape ideal for seafood and light sauces. Premium Italian quality.",
                rating = 4.6f,
                reviewCount = 189,
                origin = "Italy",
                nutritionInfo = NutritionInfo(
                    calories = 371,
                    protein = "13g",
                    carbs = "75g",
                    fat = "2g",
                    fiber = "3g",
                    vitamins = listOf("Iron", "B Vitamins")
                ),
                stock = 124
            )
        )
    }

    private fun getDrinks(): List<Product> {
        return listOf(
            Product(
                id = 30,
                name = "Orange Juice",
                price = "4.50",
                unit = "/1L",
                imageUrl = "orange_juice",
                categoryId = 6,
                description = "100% pure squeezed orange juice. No added sugar or preservatives. Packed with vitamin C and fresh flavor.",
                rating = 4.7f,
                reviewCount = 312,
                origin = "Florida, USA",
                nutritionInfo = NutritionInfo(
                    calories = 45,
                    protein = "0.7g",
                    carbs = "10g",
                    fat = "0.2g",
                    fiber = "0.2g",
                    vitamins = listOf("Vitamin C", "Folate", "Potassium")
                ),
                stock = 145
            ),
            Product(
                id = 31,
                name = "Sparkling Water",
                price = "2.50",
                unit = "/1L",
                imageUrl = "sparkling_water",
                categoryId = 6,
                description = "Premium sparkling mineral water. Naturally carbonated. Refreshing and calorie-free hydration.",
                rating = 4.5f,
                reviewCount = 267,
                origin = "France",
                nutritionInfo = NutritionInfo(
                    calories = 0,
                    protein = "0g",
                    carbs = "0g",
                    fat = "0g",
                    fiber = "0g",
                    vitamins = listOf("Calcium", "Magnesium", "Minerals")
                ),
                stock = 234
            ),
            Product(
                id = 32,
                name = "Green Tea",
                price = "6.99",
                unit = "/100 bags",
                imageUrl = "green_tea",
                categoryId = 6,
                description = "Organic green tea bags. Rich in antioxidants. Smooth, refreshing taste. Perfect hot or iced.",
                rating = 4.8f,
                reviewCount = 456,
                origin = "Japan",
                nutritionInfo = NutritionInfo(
                    calories = 2,
                    protein = "0g",
                    carbs = "0g",
                    fat = "0g",
                    fiber = "0g",
                    vitamins = listOf("Antioxidants", "Polyphenols")
                ),
                stock = 187
            ),
            Product(
                id = 33,
                name = "Almond Milk",
                price = "3.99",
                unit = "/1L",
                imageUrl = "almond_milk",
                categoryId = 6,
                description = "Unsweetened almond milk. Dairy-free, low calorie. Fortified with vitamins. Great for cereal and smoothies.",
                rating = 4.6f,
                reviewCount = 389,
                origin = "California, USA",
                nutritionInfo = NutritionInfo(
                    calories = 30,
                    protein = "1g",
                    carbs = "1g",
                    fat = "2.5g",
                    fiber = "0.5g",
                    vitamins = listOf("Vitamin E", "Calcium", "Vitamin D")
                ),
                stock = 167
            ),
            Product(
                id = 34,
                name = "Cold Brew Coffee",
                price = "5.99",
                unit = "/1L",
                imageUrl = "cold_brew",
                categoryId = 6,
                description = "Premium cold brew coffee. Smooth, less acidic. Rich, bold flavor. Ready to drink or pour over ice.",
                rating = 4.7f,
                reviewCount = 423,
                origin = "Colombia",
                nutritionInfo = NutritionInfo(
                    calories = 5,
                    protein = "0g",
                    carbs = "0g",
                    fat = "0g",
                    fiber = "0g",
                    vitamins = listOf("Antioxidants", "Caffeine")
                ),
                stock = 98
            ),
            Product(
                id = 35,
                name = "Coconut Water",
                price = "3.50",
                unit = "/1L",
                imageUrl = "coconut_water",
                categoryId = 6,
                description = "Pure coconut water. Natural electrolytes for hydration. No added sugar. Refreshing tropical taste.",
                rating = 4.6f,
                reviewCount = 298,
                origin = "Thailand",
                nutritionInfo = NutritionInfo(
                    calories = 19,
                    protein = "0.7g",
                    carbs = "3.7g",
                    fat = "0.2g",
                    fiber = "1.1g",
                    vitamins = listOf("Potassium", "Magnesium", "Vitamin C")
                ),
                stock = 134
            )
        )
    }

    fun getVegetableFilters(): List<FilterChip> {
        return listOf(
            FilterChip(1, "Cabbage and lettuce", true),
            FilterChip(2, "Cucumbers and tomatoes", false),
            FilterChip(3, "Onions and garlic", false),
            FilterChip(4, "Peppers", false),
            FilterChip(5, "Potatoes and carrots", false)
        )
    }

    // Reviews storage
    private val reviews = mutableListOf<Review>(
        // Reviews for Boston Lettuce (Product ID 1)
        Review(
            id = "r1",
            productId = 1,
            rating = 5,
            title = "Freshest lettuce I've ever bought!",
            comment = "The Boston lettuce was incredibly fresh and crisp. The leaves were perfect for our salad, and it stayed fresh for over a week in the fridge. Will definitely buy again!",
            userName = "Sarah Johnson",
            date = "Nov 18, 2025",
            helpfulCount = 12,
            verified = true
        ),
        Review(
            id = "r2",
            productId = 1,
            rating = 4,
            title = "Great quality, slightly pricey",
            comment = "Very good quality lettuce with tender leaves. The taste is excellent and it's clearly organic. Just wish it was a bit more affordable.",
            userName = "Michael Chen",
            date = "Nov 15, 2025",
            helpfulCount = 8,
            verified = true
        ),
        Review(
            id = "r3",
            productId = 1,
            rating = 5,
            title = "Perfect for my sandwich shop",
            comment = "I use this for my small sandwich business. Customers love the quality and freshness. The buttery texture makes our sandwiches stand out.",
            userName = "Emily Rodriguez",
            date = "Nov 10, 2025",
            helpfulCount = 15,
            verified = true
        ),
        Review(
            id = "r4",
            productId = 1,
            rating = 4,
            title = "Good lettuce",
            comment = "Nice and fresh, good flavor. No complaints, would recommend to anyone looking for quality produce.",
            userName = "David Kim",
            date = "Nov 8, 2025",
            helpfulCount = 5,
            verified = false
        ),

        // Reviews for Fresh Tomatoes (Product ID 4)
        Review(
            id = "r5",
            productId = 4,
            rating = 5,
            title = "Best tomatoes ever!",
            comment = "These vine-ripened tomatoes are incredible! So flavorful and juicy. I made the best pasta sauce with them. Worth every penny!",
            userName = "Jessica Martinez",
            date = "Nov 20, 2025",
            helpfulCount = 18,
            verified = true
        ),
        Review(
            id = "r6",
            productId = 4,
            rating = 5,
            title = "Amazing flavor",
            comment = "Finally found tomatoes that actually taste like tomatoes! Perfect for salads and sandwiches.",
            userName = "Robert Taylor",
            date = "Nov 17, 2025",
            helpfulCount = 10,
            verified = true
        ),
        Review(
            id = "r7",
            productId = 4,
            rating = 4,
            title = "Very good quality",
            comment = "Great tomatoes, very fresh and flavorful. Only giving 4 stars because they were slightly softer than expected.",
            userName = "Amanda White",
            date = "Nov 12, 2025",
            helpfulCount = 6,
            verified = true
        ),

        // Reviews for Apple (Product ID 9)
        Review(
            id = "r8",
            productId = 9,
            rating = 5,
            title = "Crisp and delicious!",
            comment = "These Honeycrisp apples are perfect! Sweet, crunchy, and juicy. My kids love them as a healthy snack.",
            userName = "Lisa Anderson",
            date = "Nov 19, 2025",
            helpfulCount = 14,
            verified = true
        ),
        Review(
            id = "r9",
            productId = 9,
            rating = 5,
            title = "Best apples in town",
            comment = "I've tried apples from several stores, and these are by far the best. Great for eating fresh or baking.",
            userName = "James Wilson",
            date = "Nov 14, 2025",
            helpfulCount = 9,
            verified = true
        ),

        // Reviews for Sourdough Bread (Product ID 15)
        Review(
            id = "r10",
            productId = 15,
            rating = 5,
            title = "Authentic sourdough perfection",
            comment = "This is real sourdough bread! Amazing crust, perfect tang, and great texture. Best I've had outside of a bakery.",
            userName = "Daniel Brown",
            date = "Nov 21, 2025",
            helpfulCount = 22,
            verified = true
        ),
        Review(
            id = "r11",
            productId = 15,
            rating = 5,
            title = "Absolutely delicious",
            comment = "The flavor is outstanding! Perfect for toast or sandwiches. The crust is crispy and the inside is soft and chewy.",
            userName = "Rachel Green",
            date = "Nov 16, 2025",
            helpfulCount = 11,
            verified = true
        ),
        Review(
            id = "r12",
            productId = 15,
            rating = 4,
            title = "Great bread, wish it was bigger",
            comment = "Excellent sourdough with authentic flavor. Only complaint is the loaf could be larger for the price.",
            userName = "Christopher Lee",
            date = "Nov 11, 2025",
            helpfulCount = 7,
            verified = false
        )
    )

    fun getReviews(productId: Int): List<Review> {
        return reviews.filter { it.productId == productId }
            .sortedByDescending { it.date }
    }

    fun addReview(review: Review) {
        reviews.add(0, review)
    }

    // User authentication storage
    private val users = mutableListOf<Pair<String, User>>(
        // Email to User mapping with password stored separately
        "demo@foodshop.com" to User(
            id = "user1",
            name = "Demo User",
            email = "demo@foodshop.com",
            phoneNumber = "+1234567890",
            address = "123 Main St, San Francisco, CA",
            createdAt = "Jan 1, 2025"
        )
    )

    private val passwords = mutableMapOf(
        "demo@foodshop.com" to "password123"
    )

    private var currentUser: User? = null

    fun getCurrentUser(): User? {
        return currentUser
    }

    fun loginUser(email: String, password: String): User? {
        val storedPassword = passwords[email.lowercase()]
        if (storedPassword != null && storedPassword == password) {
            val user = users.find { it.first.equals(email, ignoreCase = true) }?.second
            currentUser = user
            return user
        }
        return null
    }

    fun registerUser(name: String, email: String, password: String, phoneNumber: String): User? {
        val emailLower = email.lowercase()

        // Check if email already exists
        if (users.any { it.first.equals(emailLower, ignoreCase = true) }) {
            return null
        }

        val newUser = User(
            id = "user${System.currentTimeMillis()}",
            name = name,
            email = emailLower,
            phoneNumber = phoneNumber,
            createdAt = getCurrentDate()
        )

        users.add(emailLower to newUser)
        passwords[emailLower] = password
        currentUser = newUser

        return newUser
    }

    fun logoutUser() {
        currentUser = null
    }

    private fun getCurrentDate(): String {
        val calendar = java.util.Calendar.getInstance()
        val month = when (calendar.get(java.util.Calendar.MONTH)) {
            0 -> "Jan"
            1 -> "Feb"
            2 -> "Mar"
            3 -> "Apr"
            4 -> "May"
            5 -> "Jun"
            6 -> "Jul"
            7 -> "Aug"
            8 -> "Sep"
            9 -> "Oct"
            10 -> "Nov"
            else -> "Dec"
        }
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val year = calendar.get(java.util.Calendar.YEAR)
        return "$month $day, $year"
    }
}
