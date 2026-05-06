package com.smartmirror.intake.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.smartmirror.intake.data.local.dao.IntakeResponseDao
import com.smartmirror.intake.data.local.entity.IntakeResponseEntity

@Database(entities = [IntakeResponseEntity::class], version = 1, exportSchema = false)
abstract class IntakeDatabase : RoomDatabase() {
    abstract fun intakeResponseDao(): IntakeResponseDao

    companion object {
        @Volatile
        private var INSTANCE: IntakeDatabase? = null

        fun getInstance(context: Context): IntakeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    IntakeDatabase::class.java,
                    "intake_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
