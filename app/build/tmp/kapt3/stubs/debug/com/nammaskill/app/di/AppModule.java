package com.nammaskill.app.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0015H\u0007J\u0012\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\t\u001a\u00020\u0004H\u0007J \u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010\t\u001a\u00020\u0004H\u0007J \u0010&\u001a\u00020\'2\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u00a8\u0006/"}, d2 = {"Lcom/nammaskill/app/di/AppModule;", "", "()V", "provideAppDatabase", "Lcom/nammaskill/app/data/local/AppDatabase;", "context", "Landroid/content/Context;", "provideApplicationDao", "Lcom/nammaskill/app/data/local/ApplicationDao;", "db", "provideApplicationRepository", "Lcom/nammaskill/app/data/repository/ApplicationRepository;", "api", "Lcom/nammaskill/app/data/remote/api/ApplicationApi;", "dao", "userDao", "Lcom/nammaskill/app/data/local/UserDao;", "provideCenterRepository", "Lcom/nammaskill/app/data/repository/CenterRepository;", "Lcom/nammaskill/app/data/remote/api/CenterApi;", "provideCourseDao", "Lcom/nammaskill/app/data/local/CourseDao;", "provideCourseRepository", "Lcom/nammaskill/app/data/repository/CourseRepository;", "Lcom/nammaskill/app/data/remote/api/CourseApi;", "courseDao", "provideFusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "provideInterestApi", "Lcom/nammaskill/app/data/remote/api/InterestApi;", "retrofit", "Lretrofit2/Retrofit;", "provideInterestDao", "Lcom/nammaskill/app/data/local/InterestDao;", "provideInterestRepository", "Lcom/nammaskill/app/data/repository/InterestRepository;", "provideNotificationDao", "Lcom/nammaskill/app/data/local/NotificationDao;", "provideNotificationRepository", "Lcom/nammaskill/app/data/repository/NotificationRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "favoriteTradeManager", "Lcom/nammaskill/app/data/local/FavoriteTradeManager;", "provideUserDao", "provideUserRepository", "Lcom/nammaskill/app/data/repository/UserRepository;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.nammaskill.app.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.AppDatabase provideAppDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.google.android.gms.location.FusedLocationProviderClient provideFusedLocationProviderClient(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.UserDao provideUserDao(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.CourseDao provideCourseDao(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.ApplicationDao provideApplicationDao(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.InterestDao provideInterestDao(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.local.NotificationDao provideNotificationDao(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.remote.api.InterestApi provideInterestApi(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.UserRepository provideUserRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserDao userDao) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.CourseRepository provideCourseRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.CourseApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.CourseDao courseDao) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.ApplicationRepository provideApplicationRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.ApplicationApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.ApplicationDao dao, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserDao userDao) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.CenterRepository provideCenterRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.CenterApi api) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.InterestRepository provideInterestRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.InterestApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.InterestDao dao, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserDao userDao) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.nammaskill.app.data.repository.NotificationRepository provideNotificationRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.NotificationDao dao, @org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.FavoriteTradeManager favoriteTradeManager) {
        return null;
    }
}