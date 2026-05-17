package com.nammaskill.app.di

import com.nammaskill.app.data.remote.api.ApplicationApi
import com.nammaskill.app.data.remote.api.CenterApi
import com.nammaskill.app.data.remote.api.CourseApi
import com.nammaskill.app.data.remote.api.ProfileApi
import com.nammaskill.app.data.remote.api.CourseDetailsApi
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    // Updated to local IP for physical device testing
    private const val BASE_URL = "http://192.168.31.101:3000/"

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCourseApi(retrofit: Retrofit): CourseApi {
        return retrofit.create(CourseApi::class.java)
    }

    @Provides
    @Singleton
    fun provideProfileApi(retrofit: Retrofit): ProfileApi {
        return retrofit.create(ProfileApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCourseDetailsApi(retrofit: Retrofit): CourseDetailsApi {
        return retrofit.create(CourseDetailsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideApplicationApi(retrofit: Retrofit): ApplicationApi {
        return retrofit.create(ApplicationApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCenterApi(retrofit: Retrofit): CenterApi {
        return retrofit.create(CenterApi::class.java)
    }

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }
}
