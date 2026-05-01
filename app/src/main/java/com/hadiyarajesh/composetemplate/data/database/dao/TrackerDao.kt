package com.hadiyarajesh.composetemplate.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackerDao {
    @Insert
    suspend fun insertLog(log: TrackerEntity): Long

    @Query("SELECT * FROM tracker_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<TrackerEntity>>

    @Query("DELETE FROM tracker_logs")
    suspend fun deleteAllLogs()
}
