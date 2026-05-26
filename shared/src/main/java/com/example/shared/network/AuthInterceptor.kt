package com.example.shared.network

import com.example.shared.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(
        chain: Interceptor.Chain
    ): Response {

        val request = chain.request()
            .newBuilder()
            .addHeader(
                "Authorization",
                "Bearer ${BuildConfig.API_KEY}"
            )
            .addHeader(
                "accept",
                "application/json"
            )
            .build()

        return chain.proceed(request)
    }
}