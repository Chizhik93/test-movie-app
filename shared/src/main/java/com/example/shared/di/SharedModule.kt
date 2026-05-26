package com.example.shared.di

import android.content.Context
import androidx.room.Room
import com.example.shared.BuildConfig
import com.example.shared.database.Database
import com.example.shared.database.repository.Repository
import com.example.shared.network.AuthInterceptor
import com.example.shared.network.api.ApiService
import com.example.shared.utils.Endpoint
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SharedModule {
    private val interceptor = AuthInterceptor()
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client: OkHttpClient = OkHttpClient.Builder().apply {
        if (BuildConfig.DEBUG) addInterceptor(logging)
    }.addInterceptor(interceptor).build()

    val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        isLenient = true
    }

    @Provides
    @Singleton
    fun providesApiServices(): ApiService {
        return Retrofit.Builder()
            .baseUrl(Endpoint.BASE_URL)
            .client(client)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun moviesDatabase(@ApplicationContext context: Context): Database {
        return Room.databaseBuilder(
            context,
            Database::class.java,
            "moviesDatabase.db"
        ).build()
    }

    @Provides
    @Singleton
    fun providesRepository( database: Database, apiService: ApiService) = Repository(database = database, apiService = apiService)
}