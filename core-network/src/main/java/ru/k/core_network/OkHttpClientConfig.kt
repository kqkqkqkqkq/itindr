@file:Suppress("PackageName")
package ru.k.core_network

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class OkHttpClientConfig @Inject constructor(
    private val interceptors: List<Interceptor>,
) {

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30L, TimeUnit.SECONDS)
        .readTimeout(30L, TimeUnit.SECONDS)
        .writeTimeout(30L, TimeUnit.SECONDS)
        .apply {
            interceptors.forEach { interceptor ->
                addInterceptor(interceptor)
            }
        }
        .build()

    fun getClient() = okHttpClient
}
