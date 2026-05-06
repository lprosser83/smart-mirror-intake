package com.smartmirror.intake.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "intake_responses")
data class IntakeResponseEntity(
    @PrimaryKey
    val questionId: String,
    val selectedOptionIds: String,
    val textValue: String?,
    val submittedAt: Long
)
