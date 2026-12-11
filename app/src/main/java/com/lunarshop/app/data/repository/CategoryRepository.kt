package com.lunarshop.app.data.repository

import com.lunarshop.app.data.api.WooCommerceApi
import com.lunarshop.app.data.model.Category
import com.lunarshop.app.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepository @Inject constructor(
    private val api: WooCommerceApi
) {
    
    fun getCategories(parent: Int = 0): Flow<Resource<List<Category>>> = flow {
        try {
            emit(Resource.Loading())
            val response = api.getCategories(parent = parent)
            
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Success(it))
                } ?: emit(Resource.Error("خطا در دریافت دسته‌بندی‌ها"))
            } else {
                emit(Resource.Error("خطا: ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "خطای ناشناخته"))
        }
    }
    
    fun getCategory(id: Int): Flow<Resource<Category>> = flow {
        try {
            emit(Resource.Loading())
            val response = api.getCategory(id)
            
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Success(it))
                } ?: emit(Resource.Error("دسته‌بندی یافت نشد"))
            } else {
                emit(Resource.Error("خطا: ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "خطای ناشناخته"))
        }
    }
}
