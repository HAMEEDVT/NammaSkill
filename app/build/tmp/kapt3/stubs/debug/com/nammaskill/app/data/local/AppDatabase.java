package com.nammaskill.app.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&\u00a8\u0006\r"}, d2 = {"Lcom/nammaskill/app/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "applicationDao", "Lcom/nammaskill/app/data/local/ApplicationDao;", "courseDao", "Lcom/nammaskill/app/data/local/CourseDao;", "interestDao", "Lcom/nammaskill/app/data/local/InterestDao;", "notificationDao", "Lcom/nammaskill/app/data/local/NotificationDao;", "userDao", "Lcom/nammaskill/app/data/local/UserDao;", "app_debug"})
@androidx.room.Database(entities = {com.nammaskill.app.data.local.UserEntity.class, com.nammaskill.app.data.local.CourseEntity.class, com.nammaskill.app.data.local.ApplicationEntity.class, com.nammaskill.app.data.local.InterestedCandidateEntity.class, com.nammaskill.app.data.local.NotificationEntity.class}, version = 7, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammaskill.app.data.local.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammaskill.app.data.local.CourseDao courseDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammaskill.app.data.local.ApplicationDao applicationDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammaskill.app.data.local.InterestDao interestDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.nammaskill.app.data.local.NotificationDao notificationDao();
}