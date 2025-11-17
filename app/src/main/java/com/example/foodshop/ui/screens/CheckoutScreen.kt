package com.example.foodshop.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foodshop.ui.theme.*
import com.example.foodshop.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    viewModel: CartViewModel = viewModel(),
    onBackClick: () -> Unit,
    onOrderPlaced: (String) -> Unit
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val subtotal by viewModel.subtotal.collectAsState()
    val tax by viewModel.tax.collectAsState()
    val deliveryFee by viewModel.deliveryFee.collectAsState()
    val total by viewModel.total.collectAsState()
    val deliveryAddress by viewModel.deliveryAddress.collectAsState()
    val selectedDeliveryOption by viewModel.selectedDeliveryOption.collectAsState()
    val paymentMethod by viewModel.paymentMethod.collectAsState()

    var showOrderDialog by remember { mutableStateOf(false) }
    var orderId by remember { mutableStateOf("") }

    val deliveryOptions = viewModel.getDeliveryOptions()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Checkout",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundLight
                )
            )
        },
        bottomBar = {
            CheckoutBottomBar(
                total = total,
                onPlaceOrder = {
                    orderId = viewModel.placeOrder()
                    showOrderDialog = true
                }
            )
        },
        containerColor = BackgroundLight
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Order Summary
            OrderSummarySection(
                itemCount = cartItems.size,
                subtotal = subtotal,
                tax = tax,
                deliveryFee = deliveryFee
            )

            // Delivery Address
            DeliveryAddressSection(
                address = deliveryAddress,
                onAddressChange = { viewModel.updateDeliveryAddress(it) }
            )

            // Delivery Options
            DeliveryOptionsSection(
                options = deliveryOptions,
                selectedOption = selectedDeliveryOption,
                onOptionSelected = { viewModel.selectDeliveryOption(it) }
            )

            // Payment Method
            PaymentMethodSection(
                selectedMethod = paymentMethod,
                onMethodSelected = { viewModel.updatePaymentMethod(it) }
            )

            Spacer(modifier = Modifier.height(80.dp))
        }
    }

    // Order Success Dialog
    if (showOrderDialog) {
        OrderSuccessDialog(
            orderId = orderId,
            onDismiss = {
                showOrderDialog = false
                onOrderPlaced(orderId)
            }
        )
    }
}

@Composable
fun OrderSummarySection(
    itemCount: Int,
    subtotal: Float,
    tax: Float,
    deliveryFee: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Receipt,
                    contentDescription = "Order summary",
                    tint = Purple600,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Order Summary",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            PriceRow(label = "Items ($itemCount)", amount = subtotal)
            Spacer(modifier = Modifier.height(8.dp))
            PriceRow(label = "Tax (8%)", amount = tax)
            Spacer(modifier = Modifier.height(8.dp))
            PriceRow(label = "Delivery Fee", amount = deliveryFee)
        }
    }
}

@Composable
fun DeliveryAddressSection(
    address: String,
    onAddressChange: (String) -> Unit
) {
    var isEditing by remember { mutableStateOf(address.isEmpty()) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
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
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Delivery address",
                        tint = Purple600,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Delivery Address",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                if (address.isNotEmpty() && !isEditing) {
                    TextButton(
                        onClick = { isEditing = true }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Change address",
                            modifier = Modifier.size(18.dp),
                            tint = Purple600
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Change",
                            color = Purple600,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isEditing || address.isEmpty()) {
                OutlinedTextField(
                    value = address,
                    onValueChange = onAddressChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter your delivery address")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Address",
                            tint = TextSecondary
                        )
                    },
                    trailingIcon = {
                        if (address.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    isEditing = false
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Done",
                                    tint = Green500
                                )
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Purple600,
                        unfocusedBorderColor = SurfaceGray
                    ),
                    minLines = 3
                )
            } else {
                // Display address in read-only mode
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SurfaceLight
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Address",
                            tint = Purple600,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = address,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextPrimary,
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DeliveryOptionsSection(
    options: List<com.example.foodshop.data.DeliveryOption>,
    selectedOption: com.example.foodshop.data.DeliveryOption,
    onOptionSelected: (com.example.foodshop.data.DeliveryOption) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocalShipping,
                    contentDescription = "Delivery options",
                    tint = Purple600,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Delivery Options",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            options.forEach { option ->
                DeliveryOptionItem(
                    option = option,
                    isSelected = selectedOption.id == option.id,
                    onSelect = { onOptionSelected(option) }
                )
                if (option != options.last()) {
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun DeliveryOptionItem(
    option: com.example.foodshop.data.DeliveryOption,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 2.dp,
                color = if (isSelected) Purple600 else SurfaceGray,
                shape = RoundedCornerShape(12.dp)
            )
            .background(
                color = if (isSelected) Purple600.copy(alpha = 0.1f) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = Purple600
            )
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = option.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                    color = if (isSelected) Purple600 else TextPrimary
                )
                Text(
                    text = "€${String.format("%.2f", option.price)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Purple600 else TextPrimary
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = option.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = "Estimated time",
                    tint = if (isSelected) Purple600 else TextLight,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = option.estimatedDays,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isSelected) Purple600 else TextSecondary,
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun PaymentMethodSection(
    selectedMethod: String,
    onMethodSelected: (String) -> Unit
) {
    val paymentMethods = listOf(
        PaymentOption("Cash on Delivery", Icons.Default.Money),
        PaymentOption("Credit Card", Icons.Default.CreditCard),
        PaymentOption("Debit Card", Icons.Default.CreditCard),
        PaymentOption("Digital Wallet", Icons.Default.Wallet)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Payment,
                    contentDescription = "Payment method",
                    tint = Purple600,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Payment Method",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            paymentMethods.forEach { option ->
                PaymentMethodItem(
                    option = option,
                    isSelected = selectedMethod == option.name,
                    onSelect = { onMethodSelected(option.name) }
                )
                if (option != paymentMethods.last()) {
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun PaymentMethodItem(
    option: PaymentOption,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 2.dp,
                color = if (isSelected) Purple600 else SurfaceGray,
                shape = RoundedCornerShape(12.dp)
            )
            .background(
                color = if (isSelected) Purple600.copy(alpha = 0.1f) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onSelect)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = Purple600
            )
        )
        Spacer(modifier = Modifier.width(12.dp))
        Icon(
            imageVector = option.icon,
            contentDescription = option.name,
            tint = if (isSelected) Purple600 else TextSecondary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = option.name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) Purple600 else TextPrimary
        )
    }
}

@Composable
fun CheckoutBottomBar(
    total: Float,
    onPlaceOrder: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 8.dp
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
                Column {
                    Text(
                        text = "Total Amount",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = "€${String.format("%.2f", total)}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Purple600
                    )
                }

                Button(
                    onClick = onPlaceOrder,
                    modifier = Modifier
                        .height(56.dp)
                        .widthIn(min = 160.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TealGreen
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Place order",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Place Order",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun OrderSuccessDialog(
    orderId: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Success",
                tint = TealGreen,
                modifier = Modifier.size(64.dp)
            )
        },
        title = {
            Text(
                text = "Order Placed Successfully!",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Your order has been placed successfully.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Order ID: ${orderId.take(8)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextLight,
                    fontSize = 12.sp
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TealGreen
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Continue Shopping")
            }
        },
        shape = RoundedCornerShape(20.dp)
    )
}

data class PaymentOption(
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
