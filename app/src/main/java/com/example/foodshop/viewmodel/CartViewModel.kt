package com.example.foodshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.foodshop.data.CartItem
import com.example.foodshop.data.DeliveryOption
import com.example.foodshop.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _deliveryAddress = MutableStateFlow("")
    val deliveryAddress: StateFlow<String> = _deliveryAddress.asStateFlow()

    private val _selectedDeliveryOption = MutableStateFlow(getDeliveryOptions()[0])
    val selectedDeliveryOption: StateFlow<DeliveryOption> = _selectedDeliveryOption.asStateFlow()

    private val _paymentMethod = MutableStateFlow("Cash on Delivery")
    val paymentMethod: StateFlow<String> = _paymentMethod.asStateFlow()

    // Calculated values
    val subtotal: StateFlow<Float> = MutableStateFlow(0f)
    val tax: StateFlow<Float> = MutableStateFlow(0f)
    val deliveryFee: StateFlow<Float> = MutableStateFlow(5.00f)
    val total: StateFlow<Float> = MutableStateFlow(0f)
    val itemCount: StateFlow<Int> = MutableStateFlow(0)

    init {
        // Update calculated values whenever cart changes
        updateCalculatedValues()
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        val currentItems = _cartItems.value.toMutableList()
        val existingItem = currentItems.find { it.product.id == product.id }

        if (existingItem != null) {
            // Update quantity if product already in cart
            existingItem.quantity += quantity
        } else {
            // Add new item to cart
            currentItems.add(CartItem(product, quantity))
        }

        _cartItems.value = currentItems
        updateCalculatedValues()
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
        updateCalculatedValues()
    }

    fun updateQuantity(productId: Int, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromCart(productId)
            return
        }

        val currentItems = _cartItems.value.toMutableList()
        val item = currentItems.find { it.product.id == productId }
        item?.quantity = newQuantity
        _cartItems.value = currentItems
        updateCalculatedValues()
    }

    fun increaseQuantity(productId: Int) {
        val currentItems = _cartItems.value.toMutableList()
        val item = currentItems.find { it.product.id == productId }
        item?.let {
            it.quantity += 1
            _cartItems.value = currentItems
            updateCalculatedValues()
        }
    }

    fun decreaseQuantity(productId: Int) {
        val currentItems = _cartItems.value.toMutableList()
        val item = currentItems.find { it.product.id == productId }
        item?.let {
            if (it.quantity > 1) {
                it.quantity -= 1
                _cartItems.value = currentItems
                updateCalculatedValues()
            } else {
                removeFromCart(productId)
            }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        updateCalculatedValues()
    }

    fun updateDeliveryAddress(address: String) {
        _deliveryAddress.value = address
    }

    fun updatePaymentMethod(method: String) {
        _paymentMethod.value = method
    }

    fun selectDeliveryOption(option: DeliveryOption) {
        _selectedDeliveryOption.value = option
        updateCalculatedValues()
    }

    fun getDeliveryOptions(): List<DeliveryOption> {
        return listOf(
            DeliveryOption(
                id = 1,
                name = "Standard Delivery",
                description = "Regular delivery, most economical option",
                price = 5.00f,
                estimatedDays = "3-5 business days"
            ),
            DeliveryOption(
                id = 2,
                name = "Express Delivery",
                description = "Faster delivery for urgent orders",
                price = 10.00f,
                estimatedDays = "1-2 business days"
            ),
            DeliveryOption(
                id = 3,
                name = "Next Day Delivery",
                description = "Get your order by tomorrow",
                price = 15.00f,
                estimatedDays = "Next business day"
            ),
            DeliveryOption(
                id = 4,
                name = "Same Day Delivery",
                description = "Receive your order today (order before 2 PM)",
                price = 20.00f,
                estimatedDays = "Within 4-6 hours"
            )
        )
    }

    private fun updateCalculatedValues() {
        val items = _cartItems.value
        val subtotalValue = items.sumOf { it.totalPrice.toDouble() }.toFloat()
        val taxValue = subtotalValue * 0.08f // 8% tax
        val deliveryValue = if (items.isEmpty()) 0f else _selectedDeliveryOption.value.price
        val totalValue = subtotalValue + taxValue + deliveryValue

        (subtotal as MutableStateFlow).value = subtotalValue
        (tax as MutableStateFlow).value = taxValue
        (deliveryFee as MutableStateFlow).value = deliveryValue
        (total as MutableStateFlow).value = totalValue
        (itemCount as MutableStateFlow).value = items.sumOf { it.quantity }
    }

    fun placeOrder(): String {
        val orderId = UUID.randomUUID().toString()
        // Here you would normally send the order to a backend
        // For now, we'll just clear the cart
        clearCart()
        return orderId
    }

    fun getCartItemCount(): Int {
        return _cartItems.value.sumOf { it.quantity }
    }
}
