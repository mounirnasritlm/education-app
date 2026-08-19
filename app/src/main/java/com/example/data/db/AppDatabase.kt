package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.db.dao.*
import com.example.data.db.entities.*

@Database(
    entities = [
        SavedModuleEntity::class,
        LearningProgressEntity::class,
        QuizAttemptEntity::class,
        ChatMessageEntity::class,
        GroupMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savedModuleDao(): SavedModuleDao
    abstract fun learningProgressDao(): LearningProgressDao
    abstract fun quizAttemptDao(): QuizAttemptDao
    abstract fun chatDao(): ChatDao
    abstract fun groupMessageDao(): GroupMessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bac_ai_teacher_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
