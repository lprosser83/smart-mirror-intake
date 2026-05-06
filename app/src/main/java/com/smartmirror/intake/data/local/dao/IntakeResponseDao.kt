package com.smartmirror.intake.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.smartmirror.intake.data.local.entity.IntakeResponseEntity

@Dao
interface IntakeResponseDao {

    @Upsert
    suspend fun upsertResponse(response: IntakeResponseEntity)

    @Upsert
    suspend fun upsertAll(responses: List<IntakeResponseEntity>)

    @Query("SELECT * FROM intake_responses")
    suspend fun getAllResponses(): List<IntakeResponseEntity>

    @Query("DELETE FROM intake_responses")
    suspend fun clearAll()
}
