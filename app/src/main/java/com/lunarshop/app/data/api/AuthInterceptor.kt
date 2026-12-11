package com.lunarshop.app.data.api

import com.lunarshop.app.BuildConfig
import okhttp3.Credentials
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val authenticatedRequest = request.newBuilder()
            .header(
                "Authorization",
                Credentials.basic(BuildConfig.CONSUMER_KEY, BuildConfig.CONSUMER_SECRET)
            )
            .build()
        return chain.proceed(authenticatedRequest)
    }
}
