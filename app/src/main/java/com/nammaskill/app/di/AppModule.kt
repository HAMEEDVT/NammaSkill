package com.nammaskill.app.di

import android.content.Context
import androidx.room.Room
import com.nammaskill.app.data.local.AppDatabase
import com.nammaskill.app.data.local.ApplicationDao
import com.nammaskill.app.data.local.CourseDao
import com.nammaskill.app.data.local.InterestDao
import com.nammaskill.app.data.local.NotificationDao
import com.nammaskill.app.data.local.UserDao
import com.nammaskill.app.data.remote.api.ApplicationApi
import com.nammaskill.app.data.remote.api.CenterApi
import com.nammaskill.app.data.remote.api.CourseApi
import com.nammaskill.app.data.remote.api.InterestApi
import com.nammaskill.app.data.repository.ApplicationRepository
import com.nammaskill.app.data.repository.CenterRepository
import com.nammaskill.app.data.repository.CourseRepository
import com.nammaskill.app.data.repository.InterestRepository
import com.nammaskill.app.data.repository.NotificationRepository
import com.nammaskill.app.data.repository.UserRepository
import com.nammaskill.app.data.local.FavoriteTradeManager
import com.google.firebase.firestore.FirebaseFirestore
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "nammaskill_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideFusedLocationProviderClient(@ApplicationContext context: Context): FusedLocationProviderClient {
        return LocationServices.getFusedLocationProviderClient(context)
    }

    @Provides
    @Singleton
    fun provideUserDao(db: AppDatabase): UserDao {
        return db.userDao()
    }

    @Provides
    @Singleton
    fun provideCourseDao(db: AppDatabase): CourseDao {
        return db.courseDao()
    }

    @Provides
    @Singleton
    fun provideApplicationDao(db: AppDatabase): ApplicationDao {
        return db.applicationDao()
    }

    @Provides
    @Singleton
    fun provideInterestDao(db: AppDatabase): InterestDao {
        return db.interestDao()
    }

    @Provides
    @Singleton
    fun provideNotificationDao(db: AppDatabase): NotificationDao {
        return db.notificationDao()
    }

    @Provides
    @Singleton
    fun provideInterestApi(retrofit: retrofit2.Retrofit): InterestApi {
        return retrofit.create(InterestApi::class.java)
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }

    @Provides
    @Singleton
    fun provideCourseRepository(api: CourseApi, courseDao: CourseDao): CourseRepository {
        return CourseRepository(api, courseDao)
    }

    @Provides
    @Singleton
    fun provideApplicationRepository(
        api: ApplicationApi,
        dao: ApplicationDao,
        userDao: UserDao
    ): ApplicationRepository {
        return ApplicationRepository(api, dao, userDao)
    }

    @Provides
    @Singleton
    fun provideCenterRepository(api: CenterApi): CenterRepository {
        return CenterRepository(api)
    }

    @Provides
    @Singleton
    fun provideInterestRepository(
        api: InterestApi,
        dao: InterestDao,
        userDao: UserDao
    ): InterestRepository {
        return InterestRepository(api, dao, userDao)
    }

    @Provides
    @Singleton
    fun provideNotificationRepository(
        dao: NotificationDao,
        firestore: FirebaseFirestore,
        favoriteTradeManager: FavoriteTradeManager
    ): NotificationRepository {
        return NotificationRepository(dao, firestore, favoriteTradeManager)
    }
}
