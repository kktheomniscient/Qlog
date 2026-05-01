package com.hadiyarajesh.composetemplate.data.repository

import com.hadiyarajesh.composetemplate.data.database.dao.TrackerDao
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

interface TrackerRepository {
    fun getAllLogs(): Flow<List<TrackerEntity>>

    suspend fun insertLog(log: TrackerEntity)

    suspend fun deleteAllLogs()
}

@Singleton
class TrackerRepositoryImpl @Inject constructor(
    private val trackerDao: TrackerDao
) : TrackerRepository {
    override fun getAllLogs(): Flow<List<TrackerEntity>> {
        return trackerDao.getAllLogs()
    }

    override suspend fun insertLog(log: TrackerEntity) {
        trackerDao.insertLog(log)
    }

    override suspend fun deleteAllLogs() {
        trackerDao.deleteAllLogs()
    }
}
