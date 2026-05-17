package com.nammaskill.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface InterestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInterest(interest: InterestedCandidateEntity)

    @Query("SELECT * FROM interest_pings ORDER BY requestDate DESC")
    fun getAllInterests(): Flow<List<InterestedCandidateEntity>>

    @Query("DELETE FROM interest_pings")
    suspend fun clearAll()
}
