package com.example.foodshop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foodshop.data.NutritionInfo
import com.example.foodshop.data.Product
import com.example.foodshop.data.Review
import com.example.foodshop.ui.theme.*
import com.example.foodshop.viewmodel.ProductDetailsViewModel
import com.example.foodshop.viewmodel.ReviewViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: Int,
    categoryId: Int,
    viewModel: ProductDetailsViewModel = viewModel(),
    reviewViewModel: ReviewViewModel = viewModel(),
    cartViewModel: com.example.foodshop.viewmodel.CartViewModel,
    onBackClick: () -> Unit,
    onNavigateToReview: (Int, String) -> Unit = { _, _ -> }
) {
    LaunchedEffect(productId, categoryId) {
        viewModel.loadProduct(productId, categoryId)
        reviewViewModel.loadReviews(productId)
    }

    val product by viewModel.product.collectAsState()
    val quantity by viewModel.quantity.collectAsState()
    val reviews by reviewViewModel.reviews.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { product?.let { viewModel.toggleFavorite() } }) {
                        Icon(
                            imageVector = if (product?.isFavorite == true) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (product?.isFavorite == true) Color(0xFFEC4899) else TextSecondary
                        )
                    }
                    IconButton(onClick = { /* Share */ }) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Share",
                            tint = TextSecondary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundLight
                )
            )
        },
        bottomBar = {
            product?.let { prod ->
                BottomBar(
                    product = prod,
                    quantity = quantity,
                    onAddToCart = {
                        cartViewModel.addToCart(prod, quantity)
                        onBackClick()
                    }
                )
            }
        },
        containerColor = BackgroundLight
    ) { paddingValues ->
        product?.let { prod ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                // Product Image Section
                ProductImageSection(product = prod)

                // Product Info Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // Name and Price
                    Text(
                        text = prod.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Price and Unit
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$${prod.price}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Purple600
                        )
                        Text(
                            text = " ${prod.unit}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Rating and Reviews
                    RatingSection(
                        rating = prod.rating,
                        reviewCount = prod.reviewCount
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Product Information Card
                    ProductInfoCard(product = prod)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Certifications
                    if (prod.certifications.isNotEmpty()) {
                        CertificationsSection(certifications = prod.certifications, isOrganic = prod.isOrganic)
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Quantity Selector
                    QuantitySelector(
                        quantity = quantity,
                        onIncrease = { viewModel.increaseQuantity() },
                        onDecrease = { viewModel.decreaseQuantity() }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Description
                    if (prod.description.isNotEmpty()) {
                        SectionTitle(title = "Description")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = prod.description,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary,
                            lineHeight = 22.sp
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // Nutrition Information
                    prod.nutritionInfo?.let { nutrition ->
                        NutritionSection(nutrition = nutrition)
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // Storage Instructions
                    if (prod.storageInstructions.isNotEmpty()) {
                        StorageSection(instructions = prod.storageInstructions)
                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    // Reviews Section
                    ReviewsSection(
                        reviews = reviews,
                        productRating = prod.rating,
                        reviewCount = prod.reviewCount,
                        onWriteReview = { onNavigateToReview(prod.id, prod.name) }
                    )

                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        } ?: Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Purple600)
        }
    }
}

@Composable
fun ProductImageSection(product: Product) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .background(SurfaceLight),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.ImageNotSupported,
            contentDescription = product.name,
            modifier = Modifier.size(120.dp),
            tint = TextLight
        )
    }
}

@Composable
fun RatingSection(rating: Float, reviewCount: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Rating",
            tint = Color(0xFFFFC107),
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = String.format("%.1f", rating),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        Text(
            text = "($reviewCount reviews)",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Composable
fun InfoRow(
    label: String,
    value: String,
    valueColor: Color = TextPrimary
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = valueColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun QuantitySelector(
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Column {
        Text(
            text = "Quantity",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Decrease button
            FilledIconButton(
                onClick = onDecrease,
                enabled = quantity > 1,
                modifier = Modifier.size(44.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Purple600,
                    disabledContainerColor = SurfaceGray
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease",
                    tint = Color.White
                )
            }

            // Quantity display
            Card(
                modifier = Modifier.width(80.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SurfaceLight
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = quantity.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }

            // Increase button
            FilledIconButton(
                onClick = onIncrease,
                modifier = Modifier.size(44.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Purple600
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = TextPrimary
    )
}

@Composable
fun NutritionSection(nutrition: NutritionInfo) {
    Column {
        SectionTitle(title = "Nutrition Facts")
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = SurfaceLight
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                NutritionItem("Calories", "${nutrition.calories} kcal")
                Divider(modifier = Modifier.padding(vertical = 8.dp), color = SurfaceGray)
                NutritionItem("Protein", nutrition.protein)
                Divider(modifier = Modifier.padding(vertical = 8.dp), color = SurfaceGray)
                NutritionItem("Carbohydrates", nutrition.carbs)
                Divider(modifier = Modifier.padding(vertical = 8.dp), color = SurfaceGray)
                NutritionItem("Fat", nutrition.fat)
                Divider(modifier = Modifier.padding(vertical = 8.dp), color = SurfaceGray)
                NutritionItem("Fiber", nutrition.fiber)

                if (nutrition.vitamins.isNotEmpty()) {
                    Divider(modifier = Modifier.padding(vertical = 8.dp), color = SurfaceGray)
                    Column {
                        Text(
                            text = "Rich in Vitamins",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            nutrition.vitamins.forEach { vitamin ->
                                AssistChip(
                                    onClick = { },
                                    label = {
                                        Text(
                                            text = vitamin,
                                            fontSize = 12.sp
                                        )
                                    },
                                    colors = AssistChipDefaults.assistChipColors(
                                        containerColor = Purple600.copy(alpha = 0.1f),
                                        labelColor = Purple600
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NutritionItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
    }
}

@Composable
fun ProductInfoCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceLight
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Product Information",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Origin
            if (product.origin.isNotEmpty()) {
                InfoRowWithIcon(
                    icon = Icons.Default.Place,
                    label = "Origin",
                    value = product.origin
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Supplier
            if (product.supplier.isNotEmpty()) {
                InfoRowWithIcon(
                    icon = Icons.Default.Store,
                    label = "Supplier",
                    value = product.supplier
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Harvest Date
            if (product.harvestDate.isNotEmpty()) {
                InfoRowWithIcon(
                    icon = Icons.Default.CalendarToday,
                    label = "Harvest Date",
                    value = product.harvestDate
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Expiry Date
            if (product.expiryDate.isNotEmpty()) {
                InfoRowWithIcon(
                    icon = Icons.Default.EventAvailable,
                    label = "Best Before",
                    value = product.expiryDate
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Stock
            InfoRowWithIcon(
                icon = Icons.Default.Inventory,
                label = "Availability",
                value = if (product.stock > 50) "In Stock" else "Limited Stock (${product.stock})",
                valueColor = if (product.stock > 50) Green500 else Color(0xFFFF9800)
            )
        }
    }
}

@Composable
fun InfoRowWithIcon(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    valueColor: Color = TextPrimary
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Purple600,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                fontWeight = FontWeight.Medium
            )
        }
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = valueColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun CertificationsSection(certifications: List<String>, isOrganic: Boolean) {
    Column {
        Text(
            text = "Certifications & Quality",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isOrganic) {
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Green500.copy(alpha = 0.15f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Eco,
                                contentDescription = "Organic",
                                modifier = Modifier.size(16.dp),
                                tint = Green500
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Organic",
                                fontSize = 13.sp,
                                color = Green500,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                certifications.take(2).forEach { cert ->
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Purple600.copy(alpha = 0.1f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.VerifiedUser,
                                contentDescription = cert,
                                modifier = Modifier.size(16.dp),
                                tint = Purple600
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = cert,
                                fontSize = 12.sp,
                                color = Purple600,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            if (certifications.size > 2) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    certifications.drop(2).take(2).forEach { cert ->
                        Card(
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Purple600.copy(alpha = 0.1f)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VerifiedUser,
                                    contentDescription = cert,
                                    modifier = Modifier.size(16.dp),
                                    tint = Purple600
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = cert,
                                    fontSize = 12.sp,
                                    color = Purple600,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StorageSection(instructions: String) {
    Column {
        SectionTitle(title = "Storage Instructions")
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF9E6)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Storage info",
                    tint = Color(0xFFFF9800),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = instructions,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimary,
                    lineHeight = 22.sp
                )
            }
        }
    }
}

@Composable
fun BottomBar(
    product: Product,
    quantity: Int,
    onAddToCart: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = SurfaceLight,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Total Price",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Text(
                    text = "$${String.format("%.2f", product.price.toFloat() * quantity)}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Purple600
                )
            }

            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .height(56.dp)
                    .widthIn(min = 180.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green500
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Add to cart",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Add to Cart",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ReviewsSection(
    reviews: List<Review>,
    productRating: Float,
    reviewCount: Int,
    onWriteReview: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Header with rating
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Reviews & Ratings",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = Color(0xFFFBBF24),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = String.format("%.1f", productRating),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "($reviewCount reviews)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Write Review Button
        OutlinedButton(
            onClick = onWriteReview,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Purple600
            ),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Purple600)
        ) {
            Icon(
                imageVector = Icons.Default.RateReview,
                contentDescription = "Write Review",
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Write a Review",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Reviews List
        if (reviews.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = SurfaceGray
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.RateReview,
                        contentDescription = "No reviews",
                        tint = TextLight,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No reviews yet",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Be the first to review this product",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextLight
                    )
                }
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                reviews.take(3).forEach { review ->
                    ReviewCard(review = review)
                }

                if (reviews.size > 3) {
                    TextButton(
                        onClick = { /* Navigate to all reviews */ },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "View all ${reviews.size} reviews",
                            color = Purple600,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "View all",
                            tint = Purple600,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ReviewCard(review: Review) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceLight
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // User Avatar
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Purple600.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = review.userName.first().uppercase(),
                            color = Purple600,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = review.userName,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                color = TextPrimary
                            )
                            if (review.verified) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = "Verified",
                                    tint = Green500,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(
                            text = review.date,
                            fontSize = 12.sp,
                            color = TextLight
                        )
                    }
                }

                // Star Rating
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = if (index < review.rating) Icons.Filled.Star else Icons.Outlined.StarOutline,
                            contentDescription = "Star ${index + 1}",
                            tint = if (index < review.rating) Color(0xFFFBBF24) else TextLight,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            if (review.title.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = review.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = review.comment,
                fontSize = 14.sp,
                color = TextSecondary,
                lineHeight = 20.sp,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )

            if (review.helpfulCount > 0) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ThumbUp,
                        contentDescription = "Helpful",
                        tint = TextLight,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${review.helpfulCount} people found this helpful",
                        fontSize = 12.sp,
                        color = TextLight
                    )
                }
            }
        }
    }
}
