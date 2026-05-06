package com.smartmirror.intake.domain.model

data class FormResponse(
    val questionId: String,
    val selectedOptionIds: List<String> = emptyList(),
    val textValue: String? = null
)
