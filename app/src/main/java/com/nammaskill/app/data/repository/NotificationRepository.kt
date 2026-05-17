package com.nammaskill.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.nammaskill.app.data.local.NotificationDao
import com.nammaskill.app.data.local.NotificationEntity
import com.nammaskill.app.data.local.FavoriteTradeManager
import com.nammaskill.app.data.model.CourseBatch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationRepository @Inject constructor(
    private val notificationDao: NotificationDao,
    private val firestore: FirebaseFirestore,
    private val favoriteTradeManager: FavoriteTradeManager
) {
    fun getAllNotifications(): Flow<List<NotificationEntity>> = notificationDao.getAllNotifications()

    fun getUnreadCount(): Flow<Int> = notificationDao.getUnreadCount()

    suspend fun markAsRead(id: Int) = notificationDao.markAsRead(id)

    suspend fun markAllAsRead() = notificationDao.markAllAsRead()

    suspend fun deleteNotification(id: Int) = notificationDao.deleteNotification(id)

    // Listen for new course batches in Firestore to trigger local notifications if matches favorite trades
    fun startBatchMonitoring() {
        firestore.collection("course_batches")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(5) // Only monitor recent additions
            .addSnapshotListener { snapshot, e ->
                if (e != null || snapshot == null) return@addSnapshotListener

                CoroutineScope(Dispatchers.IO).launch {
                    val favorites = favoriteTradeManager.favoriteTrades.first()
                    val isEnabled = favoriteTradeManager.isNotificationsEnabled.first()
                    if (!isEnabled) return@launch

                    snapshot.documentChanges.forEach { change ->
                        if (change.type == com.google.firebase.firestore.DocumentChange.Type.ADDED) {
                            val batch = change.document.toObject(CourseBatch::class.java)
                            if (favorites.contains(batch.category)) {
                                // Save to local Room DB
                                val notification = NotificationEntity(
                                    notificationId = batch.batchId,
                                    title = "New ${batch.category} Batch Open!",
                                    message = "A new ${batch.courseName} batch has started in ${batch.district}.",
                                    courseName = batch.courseName,
                                    district = batch.district,
                                    notificationType = "NEW_BATCH",
                                    timestamp = System.currentTimeMillis()
                                )
                                notificationDao.insertNotification(notification)
                                // In a real app, you would also trigger a system notification here if needed
                            }
                        }
                    }
                }
            }
    }
    
    suspend fun addNotification(notification: NotificationEntity) {
        notificationDao.insertNotification(notification)
    }
}
