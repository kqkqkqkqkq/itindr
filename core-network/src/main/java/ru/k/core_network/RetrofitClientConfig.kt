@file:Suppress("PackageName")
package ru.k.core_network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Inject

class RetrofitClientConfig @Inject constructor(
    json: Json,
    okHttpClient: OkHttpClient,
    private val baseUrl: String,
) {
    private val jsonConverterFactory = json.asConverterFactory("application/json".toMediaType())

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(jsonConverterFactory)
        .build()

    fun <T> createApi(apiClass: Class<T>): T = retrofit.create(apiClass)
}
