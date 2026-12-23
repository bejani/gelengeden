// data/AppDatabase.kt
package ir.zilbir.gelengeden.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context

@Database(
    entities = [TransactionEntity::class],
    version = 1,  // ✅ اگر تغییر کرد، این عدد را افزایش دهید
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gelengeden_database"
                )
                    .fallbackToDestructiveMigration()  // ✅ در صورت تغییر ساختار، دیتابیس را بازسازی کن
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}