package com.smartmirror.intake.domain.model

data class Question(
    val id: String,
    val text: String,
    val type: QuestionType,
    val options: List<QuestionOption> = emptyList(),
    val isRequired: Boolean = true,
    val placeholder: String? = null
)
