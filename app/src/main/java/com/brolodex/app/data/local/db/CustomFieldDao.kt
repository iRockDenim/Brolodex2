package com.brolodex.app.data.local.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.brolodex.app.data.local.model.CustomField
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomFieldDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(customField: CustomField)

    @Update
    suspend fun update(customField: CustomField)

    @Delete
    suspend fun delete(customField: CustomField)

    @Query("SELECT * FROM custom_fields WHERE contactId = :contactId ORDER BY name ASC")
    fun getCustomFieldsForContact(contactId: Long): Flow<List<CustomField>>
}
