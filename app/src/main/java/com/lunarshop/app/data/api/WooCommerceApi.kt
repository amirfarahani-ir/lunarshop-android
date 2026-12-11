package com.lunarshop.app.data.api

import com.lunarshop.app.data.model.Category
import com.lunarshop.app.data.model.Order
import com.lunarshop.app.data.model.Product
import com.lunarshop.app.data.model.User
import retrofit2.http.*

interface WooCommerceApi {
    
    @GET("products")
    suspend fun getProducts(
        @Query("category") categoryId: Int? = null,
        @Query("per_page") perPage: Int = 20,
        @Query("page") page: Int = 1,
        @Query("featured") featured: Boolean? = null,
        @Query("on_sale") onSale: Boolean? = null
    ): List<Product>
    
    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product
    
    @GET("products/categories")
    suspend fun getCategories(
        @Query("per_page") perPage: Int = 20,
        @Query("page") page: Int = 1,
        @Query("parent") parent: Int = 0
    ): List<Category>
    
    @GET("products/categories/{id}")
    suspend fun getCategory(@Path("id") id: Int): Category
    
    @GET("orders")
    suspend fun getOrders(
        @Query("customer") customer: Int? = null,
        @Query("per_page") perPage: Int = 20,
        @Query("page") page: Int = 1
    ): List<Order>
    
    @GET("orders/{id}")
    suspend fun getOrder(@Path("id") id: Int): Order
    
    @POST("orders")
    suspend fun createOrder(@Body order: Map<String, Any>): Order
    
    @GET("customers")
    suspend fun getCustomers(
        @Query("email") email: String? = null,
        @Query("per_page") perPage: Int = 10
    ): List<User>
    
    @GET("customers/{id}")
    suspend fun getCustomer(@Path("id") id: Int): User
    
    @POST("customers")
    suspend fun createCustomer(@Body customer: Map<String, Any>): User
}
