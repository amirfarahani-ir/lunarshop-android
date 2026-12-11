package com.lunarshop.app.data.repository

import com.lunarshop.app.data.api.WooCommerceApi
import com.lunarshop.app.data.model.Product
import com.lunarshop.app.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val api: WooCommerceApi
) {
    
    fun getProducts(
        page: Int = 1,
        perPage: Int = 20,
        categoryId: Int? = null,
        featured: Boolean? = null,
        onSale: Boolean? = null,
        search: String? = null
    ): Flow<Resource<List<Product>>> = flow {
        try {
            emit(Resource.Loading())
            val response = api.getProducts(
                page = page,
                perPage = perPage,
                category = categoryId,
                featured = featured,
                onSale = onSale,
                search = search
            )
            
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Success(it))
                } ?: emit(Resource.Error("خطا در دریافت محصولات"))
            } else {
                emit(Resource.Error("خطا: ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "خطای ناشناخته"))
        }
    }
    
    fun getProduct(id: Int): Flow<Resource<Product>> = flow {
        try {
            emit(Resource.Loading())
            val response = api.getProduct(id)
            
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Success(it))
                } ?: emit(Resource.Error("محصول یافت نشد"))
            } else {
                emit(Resource.Error("خطا: ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "خطای ناشناخته"))
        }
    }
    
    fun getFeaturedProducts(): Flow<Resource<List<Product>>> = 
        getProducts(featured = true, perPage = 10)
    
    fun getOnSaleProducts(): Flow<Resource<List<Product>>> = 
        getProducts(onSale = true, perPage = 10)
}
