package com.lunarshop.app.ui.screens.product

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunarshop.app.data.model.CartItem
import com.lunarshop.app.data.model.Product
import com.lunarshop.app.data.repository.CartRepository
import com.lunarshop.app.data.repository.ProductRepository
import com.lunarshop.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProductDetailUiState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val error: String? = null,
    val addedToCart: Boolean = false
)

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private val productId: Int = savedStateHandle.get<Int>("productId") ?: 0
    
    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()
    
    init {
        loadProduct()
    }
    
    private fun loadProduct() {
        viewModelScope.launch {
            productRepository.getProduct(productId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            product = result.data
                        )
                    }
                    is Resource.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }
    
    fun addToCart() {
        viewModelScope.launch {
            _uiState.value.product?.let { product ->
                val cartItem = CartItem(
                    productId = product.id,
                    name = product.name,
                    price = product.price,
                    imageUrl = product.images.firstOrNull()?.src ?: "",
                    quantity = 1,
                    stockStatus = product.stockStatus
                )
                cartRepository.addToCart(cartItem)
                _uiState.value = _uiState.value.copy(addedToCart = true)
            }
        }
    }
    
    fun resetAddedToCart() {
        _uiState.value = _uiState.value.copy(addedToCart = false)
    }
}
