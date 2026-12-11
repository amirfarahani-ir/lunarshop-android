package com.lunarshop.app.data.repository

import com.lunarshop.app.data.local.CartDao
import com.lunarshop.app.data.model.CartItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor(
    private val cartDao: CartDao
) {
    
    fun getAllCartItems(): Flow<List<CartItem>> = cartDao.getAllCartItems()
    
    fun getCartItemCount(): Flow<Int> = cartDao.getCartItemCount()
    
    fun getCartTotal(): Flow<Double?> = cartDao.getCartTotal()
    
    suspend fun addToCart(cartItem: CartItem) {
        val existingItem = cartDao.getCartItem(cartItem.productId)
        if (existingItem != null) {
            existingItem.quantity += cartItem.quantity
            cartDao.updateCartItem(existingItem)
        } else {
            cartDao.insertCartItem(cartItem)
        }
    }
    
    suspend fun updateCartItem(cartItem: CartItem) {
        cartDao.updateCartItem(cartItem)
    }
    
    suspend fun removeFromCart(cartItem: CartItem) {
        cartDao.deleteCartItem(cartItem)
    }
    
    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
