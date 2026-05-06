package com.smartmirror.intake.domain.model

data class FormStep(
    val id: String,
    val title: String,
    val questions: List<Question>
)
