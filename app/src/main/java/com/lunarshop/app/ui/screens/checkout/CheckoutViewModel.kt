package com.lunarshop.app.ui.screens.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunarshop.app.data.model.CartItem
import com.lunarshop.app.data.repository.CartRepository
import com.lunarshop.app.data.repository.OrderRepository
import com.lunarshop.app.data.repository.UserRepository
import com.lunarshop.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CheckoutUiState(
    val isLoading: Boolean = false,
    val cartItems: List<CartItem> = emptyList(),
    val total: String = "0",
    val orderSuccess: Int? = null,
    val error: String? = null
)

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()
    
    init {
        loadCartItems()
    }
    
    private fun loadCartItems() {
        viewModelScope.launch {
            cartRepository.getCartItems().collect { items ->
                val total = items.sumOf { it.price.toDouble() * it.quantity }
                _uiState.value = _uiState.value.copy(
                    cartItems = items,
                    total = total.toInt().toString()
                )
            }
        }
    }
    
    fun createOrder(
        firstName: String,
        lastName: String,
        address: String,
        city: String,
        state: String,
        postcode: String,
        phone: String,
        email: String,
        orderNotes: String
    ) {
        if (firstName.isBlank() || lastName.isBlank() || address.isBlank() || 
            city.isBlank() || phone.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "لطفا تمام فیلدهای الزامی را پر کنید")
            return
        }
        
        viewModelScope.launch {
            val lineItems = _uiState.value.cartItems.map { item ->
                mapOf(
                    "product_id" to item.productId,
                    "quantity" to item.quantity
                )
            }
            
            val orderData = mapOf(
                "payment_method" to "cod",
                "payment_method_title" to "پرداخت در محل",
                "set_paid" to false,
                "billing" to mapOf(
                    "first_name" to firstName,
                    "last_name" to lastName,
                    "address_1" to address,
                    "city" to city,
                    "state" to state,
                    "postcode" to postcode,
                    "country" to "IR",
                    "email" to email,
                    "phone" to phone
                ),
                "shipping" to mapOf(
                    "first_name" to firstName,
                    "last_name" to lastName,
                    "address_1" to address,
                    "city" to city,
                    "state" to state,
                    "postcode" to postcode,
                    "country" to "IR"
                ),
                "line_items" to lineItems,
                "customer_note" to orderNotes
            )
            
            val customerId = userRepository.getCurrentUserId()
            val finalOrderData = if (customerId > 0) {
                orderData + ("customer_id" to customerId)
            } else {
                orderData
            }
            
            orderRepository.createOrder(finalOrderData).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
                    }
                    is Resource.Success -> {
                        result.data?.let { order ->
                            // Clear cart after successful order
                            cartRepository.clearCart()
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                orderSuccess = order.id,
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message ?: "خطا در ثبت سفارش"
                        )
                    }
                }
            }
        }
    }
}
