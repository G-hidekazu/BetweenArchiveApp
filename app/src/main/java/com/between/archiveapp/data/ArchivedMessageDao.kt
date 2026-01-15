package com.between.archiveapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArchivedMessageDao {
    @Query("SELECT * FROM archived_messages ORDER BY receivedAt DESC")
    fun observeAll(): Flow<List<ArchivedMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: ArchivedMessage)

    @Query("DELETE FROM archived_messages")
    suspend fun clearAll()
}
