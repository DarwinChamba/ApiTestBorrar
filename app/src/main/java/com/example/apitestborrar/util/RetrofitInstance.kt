package com.example.apitestborrar.util

import com.example.apitestborrar.ApiService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    fun getApiService(): ApiService {
        return Retrofit.Builder()
            .baseUrl("http://192.168.100.4:8000/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(ApiService::class.java)
    }
}