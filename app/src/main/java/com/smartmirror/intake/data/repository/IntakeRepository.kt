package com.smartmirror.intake.data.repository

import com.smartmirror.intake.data.local.dao.IntakeResponseDao
import com.smartmirror.intake.data.local.entity.IntakeResponseEntity
import com.smartmirror.intake.domain.model.FormResponse

class IntakeRepository(
    private val dao: IntakeResponseDao
) {
    suspend fun saveResponses(responses: List<FormResponse>) {
        val entities = responses.map { response ->
            IntakeResponseEntity(
                questionId = response.questionId,
                selectedOptionIds = response.selectedOptionIds.joinToString(","),
                textValue = response.textValue,
                submittedAt = System.currentTimeMillis()
            )
        }
        dao.upsertAll(entities)
    }

    suspend fun getAllResponses(): List<FormResponse> {
        return dao.getAllResponses().map { entity ->
            FormResponse(
                questionId = entity.questionId,
                selectedOptionIds = entity.selectedOptionIds
                    .split(",")
                    .filter { it.isNotBlank() },
                textValue = entity.textValue
            )
        }
    }

    suspend fun clearAll() {
        dao.clearAll()
    }
}
