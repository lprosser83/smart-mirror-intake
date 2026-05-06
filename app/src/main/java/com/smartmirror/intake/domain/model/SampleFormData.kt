package com.smartmirror.intake.domain.model

import com.smartmirror.intake.R

object SampleFormData {

    fun getFormSteps(): List<FormStep> = listOf(
        FormStep(
            id = "skin_profile",
            title = "Skin Profile",
            questions = listOf(
                Question(
                    id = "primary_concern",
                    text = "What is your primary skin concern?",
                    type = QuestionType.SINGLE_SELECT,
                    options = listOf(
                        QuestionOption("clear_skin", "Clear Skin"),
                        QuestionOption("hydration", "Hydration"),
                        QuestionOption("smoothness", "Smoothness"),
                        QuestionOption("anti_aging", "Anti-Aging"),
                        QuestionOption("even_tone", "Even Tone"),
                        QuestionOption("acne_control", "Acne Control")
                    )
                ),
                Question(
                    id = "skin_type",
                    text = "How would you describe your skin type?",
                    type = QuestionType.IMAGE_SELECT_THUMBNAIL,
                    options = listOf(
                        QuestionOption("oily", "Oily", R.drawable.ic_skin_oily),
                        QuestionOption("dry", "Dry", R.drawable.ic_skin_dry),
                        QuestionOption("combination", "Combination", R.drawable.ic_skin_combination),
                        QuestionOption("normal", "Normal", R.drawable.ic_skin_normal),
                        QuestionOption("sensitive", "Sensitive", R.drawable.ic_skin_sensitive)
                    )
                )
            )
        ),
        FormStep(
            id = "current_routine",
            title = "Current Routine",
            questions = listOf(
                Question(
                    id = "current_products",
                    text = "Which products do you currently use?",
                    type = QuestionType.MULTI_SELECT,
                    options = listOf(
                        QuestionOption("cleanser", "Cleanser"),
                        QuestionOption("toner", "Toner"),
                        QuestionOption("moisturizer", "Moisturizer"),
                        QuestionOption("sunscreen", "Sunscreen"),
                        QuestionOption("serum", "Serum"),
                        QuestionOption("exfoliant", "Exfoliant"),
                        QuestionOption("retinol", "Retinol"),
                        QuestionOption("none", "None")
                    )
                ),
                Question(
                    id = "routine_frequency",
                    text = "How often do you follow a skincare routine?",
                    type = QuestionType.DROPDOWN,
                    options = listOf(
                        QuestionOption("twice_daily", "Twice daily"),
                        QuestionOption("once_daily", "Once daily"),
                        QuestionOption("few_times_week", "A few times a week"),
                        QuestionOption("rarely", "Rarely"),
                        QuestionOption("never", "Never")
                    )
                )
            )
        ),
        FormStep(
            id = "skin_conditions",
            title = "Skin Conditions",
            questions = listOf(
                Question(
                    id = "problem_areas",
                    text = "Where do you experience the most skin issues?",
                    type = QuestionType.IMAGE_SELECT_HERO,
                    options = listOf(
                        QuestionOption("forehead", "Forehead", R.drawable.ic_face_zone_forehead),
                        QuestionOption("cheeks", "Cheeks", R.drawable.ic_face_zone_default),
                        QuestionOption("chin_jawline", "Chin / Jawline", R.drawable.ic_face_zone_default),
                        QuestionOption("t_zone", "T-Zone", R.drawable.ic_face_zone_default),
                        QuestionOption("around_eyes", "Around Eyes", R.drawable.ic_face_zone_default),
                        QuestionOption("full_face", "Full Face", R.drawable.ic_face_zone_default)
                    )
                ),
                Question(
                    id = "allergies",
                    text = "List any known skin allergies or sensitivities",
                    type = QuestionType.TEXT_INPUT,
                    isRequired = false,
                    placeholder = "e.g., fragrance, latex, salicylic acid..."
                )
            )
        ),
        FormStep(
            id = "goals",
            title = "Goals",
            questions = listOf(
                Question(
                    id = "desired_outcome",
                    text = "What result matters most to you?",
                    type = QuestionType.SINGLE_SELECT,
                    options = listOf(
                        QuestionOption("fewer_breakouts", "Fewer breakouts"),
                        QuestionOption("reduced_wrinkles", "Reduced wrinkles"),
                        QuestionOption("even_skin_tone", "Even skin tone"),
                        QuestionOption("better_hydration", "Better hydration"),
                        QuestionOption("smoother_texture", "Smoother texture"),
                        QuestionOption("reduced_redness", "Reduced redness")
                    )
                )
            )
        )
    )
}
