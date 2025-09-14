package com.brolodex.app.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.brolodex.app.data.local.model.Contact
import com.brolodex.app.data.local.model.CustomField
import com.brolodex.app.data.local.model.Event

@Database(entities = [Contact::class, Event::class, CustomField::class], version = 1, exportSchema = false)
abstract class BrolodexDatabase : RoomDatabase() {

    abstract fun contactDao(): ContactDao
    abstract fun eventDao(): EventDao
    abstract fun customFieldDao(): CustomFieldDao

    companion object {
        @Volatile
        private var INSTANCE: BrolodexDatabase? = null

        fun getDatabase(context: Context): BrolodexDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BrolodexDatabase::class.java,
                    "brolodex_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
