package com.brolodex.app.data.local.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.brolodex.app.data.local.model.Event
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: Event)

    @Update
    suspend fun update(event: Event)

    @Delete
    suspend fun delete(event: Event)

    @Query("SELECT * FROM events WHERE contactId = :contactId ORDER BY date ASC")
    fun getEventsForContact(contactId: Long): Flow<List<Event>>

    @Query("SELECT * FROM events WHERE date >= :startDate AND date < :endDate ORDER BY date ASC")
    fun getEventsInRange(startDate: Long, endDate: Long): Flow<List<Event>>
}
