package com.lunarshop.app.data.repository

import com.lunarshop.app.data.api.WooCommerceApi
import com.lunarshop.app.data.model.Order
import com.lunarshop.app.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepository @Inject constructor(
    private val api: WooCommerceApi,
    private val userRepository: UserRepository
) {
    
    fun getOrders(): Flow<Resource<List<Order>>> = flow {
        emit(Resource.Loading())
        try {
            val customerId = userRepository.getCurrentUserId()
            val orders = api.getOrders(customer = customerId)
            emit(Resource.Success(orders))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در دریافت سفارشات"))
        }
    }
    
    fun getOrder(orderId: Int): Flow<Resource<Order>> = flow {
        emit(Resource.Loading())
        try {
            val order = api.getOrder(orderId)
            emit(Resource.Success(order))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در دریافت سفارش"))
        }
    }
    
    fun createOrder(orderData: Map<String, Any>): Flow<Resource<Order>> = flow {
        emit(Resource.Loading())
        try {
            val order = api.createOrder(orderData)
            emit(Resource.Success(order))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در ثبت سفارش"))
        }
    }
}
