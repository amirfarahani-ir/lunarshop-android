package com.lunarshop.app.data.repository

import android.content.SharedPreferences
import com.lunarshop.app.data.api.WooCommerceApi
import com.lunarshop.app.data.model.User
import com.lunarshop.app.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val api: WooCommerceApi,
    private val prefs: SharedPreferences
) {
    
    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_AUTH_TOKEN = "auth_token"
    }
    
    fun isLoggedIn(): Boolean {
        return prefs.contains(KEY_USER_ID)
    }
    
    fun getCurrentUserId(): Int {
        return prefs.getInt(KEY_USER_ID, 0)
    }
    
    fun getCurrentUserEmail(): String {
        return prefs.getString(KEY_USER_EMAIL, "") ?: ""
    }
    
    fun getCurrentUserName(): String {
        return prefs.getString(KEY_USER_NAME, "") ?: ""
    }
    
    fun login(email: String, password: String): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        try {
            // WooCommerce doesn't have a built-in login endpoint
            // You would typically use WordPress JWT or similar authentication
            // For now, we'll fetch customer by email
            val customers = api.getCustomers(email = email)
            
            if (customers.isNotEmpty()) {
                val user = customers.first()
                // Save user data
                prefs.edit().apply {
                    putInt(KEY_USER_ID, user.id)
                    putString(KEY_USER_EMAIL, user.email)
                    putString(KEY_USER_NAME, "${user.firstName} ${user.lastName}")
                    apply()
                }
                emit(Resource.Success(user))
            } else {
                emit(Resource.Error("ایمیل یا رمز عبور اشتباه است"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در ورود"))
        }
    }
    
    fun register(
        email: String,
        firstName: String,
        lastName: String,
        username: String,
        password: String
    ): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        try {
            val userRequest = mapOf(
                "email" to email,
                "first_name" to firstName,
                "last_name" to lastName,
                "username" to username,
                "billing" to mapOf(
                    "first_name" to firstName,
                    "last_name" to lastName,
                    "email" to email
                )
            )
            
            val user = api.createCustomer(userRequest)
            
            // Save user data
            prefs.edit().apply {
                putInt(KEY_USER_ID, user.id)
                putString(KEY_USER_EMAIL, user.email)
                putString(KEY_USER_NAME, "${user.firstName} ${user.lastName}")
                apply()
            }
            
            emit(Resource.Success(user))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در ثبت‌نام"))
        }
    }
    
    fun logout() {
        prefs.edit().clear().apply()
    }
    
    fun getCurrentUser(): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        try {
            val userId = getCurrentUserId()
            if (userId > 0) {
                val user = api.getCustomer(userId)
                emit(Resource.Success(user))
            } else {
                emit(Resource.Error("کاربر وارد نشده است"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "خطا در دریافت اطلاعات کاربر"))
        }
    }
}
