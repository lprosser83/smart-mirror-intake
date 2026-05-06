package com.smartmirror.intake.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartmirror.intake.data.repository.IntakeRepository
import com.smartmirror.intake.domain.model.FormResponse
import com.smartmirror.intake.domain.model.FormStep
import com.smartmirror.intake.domain.model.Question
import com.smartmirror.intake.domain.model.QuestionType
import com.smartmirror.intake.domain.model.SampleFormData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IntakeFormUiState(
    val steps: List<FormStep> = emptyList(),
    val currentStepIndex: Int = 0,
    val currentQuestionIndexInStep: Int = 0,
    val responses: Map<String, FormResponse> = emptyMap(),
    val isComplete: Boolean = false,
    val isSubmitting: Boolean = false
) {
    val currentStep: FormStep? get() = steps.getOrNull(currentStepIndex)
    val currentQuestion: Question? get() = currentStep?.questions?.getOrNull(currentQuestionIndexInStep)
    val totalSteps: Int get() = steps.size

    val questionNumberInStep: Int get() = currentQuestionIndexInStep + 1
    val totalQuestionsInStep: Int get() = currentStep?.questions?.size ?: 0

    val currentResponse: FormResponse?
        get() = currentQuestion?.let { responses[it.id] }

    val isCurrentQuestionAnswered: Boolean
        get() {
            val question = currentQuestion ?: return false
            val response = responses[question.id] ?: return false
            return when (question.type) {
                QuestionType.TEXT_INPUT -> !response.textValue.isNullOrBlank() || !question.isRequired
                else -> response.selectedOptionIds.isNotEmpty()
            }
        }

    val isLastQuestion: Boolean
        get() {
            val step = currentStep ?: return true
            val isLastQuestionInStep = currentQuestionIndexInStep >= step.questions.size - 1
            val isLastStep = currentStepIndex >= steps.size - 1
            return isLastQuestionInStep && isLastStep
        }
}

class IntakeFormViewModel(
    private val repository: IntakeRepository? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(IntakeFormUiState())
    val uiState: StateFlow<IntakeFormUiState> = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(steps = SampleFormData.getFormSteps()) }
    }

    fun onOptionSelected(questionId: String, optionId: String) {
        _uiState.update { state ->
            val question = state.currentQuestion ?: return@update state
            val currentResponse = state.responses[questionId] ?: FormResponse(questionId)

            val updatedResponse = when (question.type) {
                QuestionType.SINGLE_SELECT,
                QuestionType.DROPDOWN,
                QuestionType.IMAGE_SELECT_THUMBNAIL,
                QuestionType.IMAGE_SELECT_HERO -> {
                    currentResponse.copy(selectedOptionIds = listOf(optionId))
                }
                QuestionType.MULTI_SELECT -> {
                    val currentIds = currentResponse.selectedOptionIds.toMutableList()
                    if (optionId in currentIds) {
                        currentIds.remove(optionId)
                    } else {
                        currentIds.add(optionId)
                    }
                    currentResponse.copy(selectedOptionIds = currentIds)
                }
                QuestionType.TEXT_INPUT -> currentResponse
            }

            state.copy(
                responses = state.responses + (questionId to updatedResponse)
            )
        }
    }

    fun onTextChanged(questionId: String, text: String) {
        _uiState.update { state ->
            val currentResponse = state.responses[questionId]
                ?: FormResponse(questionId)
            val updatedResponse = currentResponse.copy(textValue = text)
            state.copy(
                responses = state.responses + (questionId to updatedResponse)
            )
        }
    }

    fun onNext() {
        _uiState.update { state ->
            val step = state.currentStep ?: return@update state

            if (state.currentQuestionIndexInStep < step.questions.size - 1) {
                // Next question within current step
                state.copy(currentQuestionIndexInStep = state.currentQuestionIndexInStep + 1)
            } else if (state.currentStepIndex < state.steps.size - 1) {
                // Next step
                state.copy(
                    currentStepIndex = state.currentStepIndex + 1,
                    currentQuestionIndexInStep = 0
                )
            } else {
                // Form complete
                submitForm()
                state.copy(isComplete = true)
            }
        }
    }

    fun onBack(): Boolean {
        var handled = false
        _uiState.update { state ->
            if (state.currentQuestionIndexInStep > 0) {
                handled = true
                state.copy(currentQuestionIndexInStep = state.currentQuestionIndexInStep - 1)
            } else if (state.currentStepIndex > 0) {
                val prevStep = state.steps[state.currentStepIndex - 1]
                handled = true
                state.copy(
                    currentStepIndex = state.currentStepIndex - 1,
                    currentQuestionIndexInStep = prevStep.questions.size - 1
                )
            } else {
                // Already at the beginning — not handled
                state
            }
        }
        return handled
    }

    private fun submitForm() {
        val repo = repository ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true) }
            repo.saveResponses(_uiState.value.responses.values.toList())
            _uiState.update { it.copy(isSubmitting = false) }
        }
    }
}
