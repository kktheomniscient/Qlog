package com.hadiyarajesh.composetemplate.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hadiyarajesh.composetemplate.data.database.dao.TrackerDao
import com.hadiyarajesh.composetemplate.data.database.entity.TrackerEntity

@Database(
    version = 1,
    entities = [TrackerEntity::class],
    exportSchema = true
)
@TypeConverters(TrackerTypeConverters::class)
abstract class TrackerDatabase : RoomDatabase() {
    abstract fun trackerDao(): TrackerDao
}
