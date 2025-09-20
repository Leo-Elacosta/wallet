package com.project.mywallet.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    //Utilizando emulador
    private const val BASE_URL = "http://10.0.2.2:8080/api/v1/"

    //Utilizando Celular Fisico
    //private const val BASE_URL = "http://192.168.100.4:8080/api/v1/"

    //Cria um logger para ver os detalhes do response e do request no logcat
    private val  logginInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    //cria um OkHttpClient e adiciona um logger como um interceptor
    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(logginInterceptor)
        .build()

    //Cria a instância retrofit utilizando a delegação Lazy
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    //Expoe publicamente a ApiService que vai ser criada pelo Retrofit
    val apiService: FinanceApiService by lazy {
        retrofit.create(FinanceApiService::class.java)
    }


}