package com.nammaskill.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.nammaskill.app.data.model.CourseBatch
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CourseBatchRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val batchesCollection = firestore.collection("course_batches")

    fun getCourseBatches(): Flow<List<CourseBatch>> = callbackFlow {
        val subscription = batchesCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val batches = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(CourseBatch::class.java)
                } ?: emptyList()
                
                trySend(batches)
            }
        
        awaitClose { subscription.remove() }
    }

    suspend fun applyForBatch(batchId: String): Result<Unit> {
        return try {
            firestore.runTransaction { transaction ->
                val batchRef = batchesCollection.document(batchId)
                val snapshot = transaction.get(batchRef)
                val currentSeats = snapshot.getLong("seatsAvailable") ?: 0
                
                if (currentSeats > 0) {
                    transaction.update(batchRef, "seatsAvailable", currentSeats - 1)
                } else {
                    throw Exception("No seats available")
                }
            }.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
