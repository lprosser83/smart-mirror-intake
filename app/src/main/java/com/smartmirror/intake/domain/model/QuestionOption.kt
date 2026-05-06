package com.smartmirror.intake.domain.model

import androidx.annotation.DrawableRes

data class QuestionOption(
    val id: String,
    val label: String,
    @DrawableRes val imageRes: Int? = null
)
