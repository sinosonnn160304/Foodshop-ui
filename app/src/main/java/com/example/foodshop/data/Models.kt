package com.example.foodshop.data

data class Category(
    val id: Int,
    val name: String,
    val itemCount: Int,
    val imageUrl: String
)

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val unit: String,
    val imageUrl: String,
    val categoryId: Int,
    var isFavorite: Boolean = false,
    val description: String = "",
    val rating: Float = 4.0f,
    val reviewCount: Int = 0,
    val origin: String = "",
    val nutritionInfo: NutritionInfo? = null,
    val stock: Int = 100,
    val harvestDate: String = "",
    val expiryDate: String = "",
    val supplier: String = "",
    val certifications: List<String> = emptyList(),
    val storageInstructions: String = "",
    val isOrganic: Boolean = false
)

data class NutritionInfo(
    val calories: Int,
    val protein: String,
    val carbs: String,
    val fat: String,
    val fiber: String,
    val vitamins: List<String> = emptyList()
)

data class Review(
    val id: String,
    val productId: Int,
    val rating: Int,
    val title: String,
    val comment: String,
    val userName: String,
    val userImage: String = "",
    val date: String,
    val helpfulCount: Int = 0,
    val verified: Boolean = false
)

data class FilterChip(
    val id: Int,
    val label: String,
    var isSelected: Boolean = false
)

data class CartItem(
    val product: Product,
    var quantity: Int = 1
) {
    val totalPrice: Float
        get() = product.price.toFloatOrNull()?.times(quantity) ?: 0f
}

data class Order(
    val id: String,
    val items: List<CartItem>,
    val subtotal: Float,
    val tax: Float,
    val deliveryFee: Float,
    val total: Float,
    val deliveryAddress: String,
    val paymentMethod: String,
    val status: OrderStatus = OrderStatus.PENDING
)

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    PROCESSING,
    DELIVERED,
    CANCELLED
}

data class DeliveryOption(
    val id: Int,
    val name: String,
    val description: String,
    val price: Float,
    val estimatedDays: String,
    val icon: String = "delivery"
)

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String = "",
    val address: String = "",
    val profileImage: String = "",
    val createdAt: String = ""
)

data class AuthState(
    val isAuthenticated: Boolean = false,
    val currentUser: User? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
