package com.smartmirror.intake.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.smartmirror.intake.domain.model.QuestionType
import com.smartmirror.intake.ui.components.DropdownSelector
import com.smartmirror.intake.ui.components.HeroImageSelector
import com.smartmirror.intake.ui.components.ImageOptionCard
import com.smartmirror.intake.ui.components.IntakeTopBar
import com.smartmirror.intake.ui.components.NextButton
import com.smartmirror.intake.ui.components.OptionCard
import com.smartmirror.intake.ui.components.TextInputField
import com.smartmirror.intake.ui.theme.TextPrimary
import com.smartmirror.intake.viewmodel.IntakeFormViewModel

@Composable
fun IntakeFormScreen(
    viewModel: IntakeFormViewModel,
    onFormComplete: () -> Unit,
    onExit: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isComplete) {
        if (uiState.isComplete) onFormComplete()
    }

    val question = uiState.currentQuestion ?: return
    val step = uiState.currentStep ?: return
    val response = uiState.currentResponse
    val firstOptionFocusRequester = remember(question.id) { FocusRequester() }

    // Auto-focus first option when question changes
    LaunchedEffect(question.id) {
        try {
            firstOptionFocusRequester.requestFocus()
        } catch (_: Exception) {
            // Focus requester may not be attached yet
        }
    }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Left half — form content
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.5f)
                .padding(24.dp)
        ) {
            IntakeTopBar(
                title = "Skincare Intake",
                stepTitle = step.title,
                questionNumber = uiState.questionNumberInStep,
                totalQuestionsInStep = uiState.totalQuestionsInStep,
                currentStepIndex = uiState.currentStepIndex,
                totalSteps = uiState.totalSteps,
                onBackClick = {
                    if (!viewModel.onBack()) onExit()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = question.text,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            if (question.type == QuestionType.MULTI_SELECT) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Select all that apply",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Question content — fills available space
            Box(modifier = Modifier.weight(1f)) {
                QuestionContent(
                    question = question,
                    response = response,
                    onOptionSelected = { optionId ->
                        viewModel.onOptionSelected(question.id, optionId)
                    },
                    onTextChanged = { text ->
                        viewModel.onTextChanged(question.id, text)
                    },
                    firstOptionFocusRequester = firstOptionFocusRequester
                )
            }

            // Next button
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                NextButton(
                    onClick = { viewModel.onNext() },
                    enabled = uiState.isCurrentQuestionAnswered || !question.isRequired,
                    text = if (uiState.isLastQuestion) "Submit" else "Next"
                )
            }
        }

        // Right half — empty dark area (smart mirror)
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
                .background(Color.Black)
        )
    }
}

@Composable
private fun QuestionContent(
    question: com.smartmirror.intake.domain.model.Question,
    response: com.smartmirror.intake.domain.model.FormResponse?,
    onOptionSelected: (String) -> Unit,
    onTextChanged: (String) -> Unit,
    firstOptionFocusRequester: FocusRequester
) {
    val selectedIds = response?.selectedOptionIds ?: emptyList()

    when (question.type) {
        QuestionType.SINGLE_SELECT,
        QuestionType.MULTI_SELECT -> {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(
                    question.options,
                    key = { _, option -> option.id }
                ) { index, option ->
                    OptionCard(
                        label = option.label,
                        isSelected = option.id in selectedIds,
                        onClick = { onOptionSelected(option.id) },
                        focusRequester = if (index == 0) firstOptionFocusRequester
                            else remember { FocusRequester() }
                    )
                }
            }
        }

        QuestionType.IMAGE_SELECT_THUMBNAIL -> {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(
                    question.options,
                    key = { _, option -> option.id }
                ) { index, option ->
                    ImageOptionCard(
                        label = option.label,
                        imageRes = option.imageRes ?: return@itemsIndexed,
                        isSelected = option.id in selectedIds,
                        onClick = { onOptionSelected(option.id) },
                        focusRequester = if (index == 0) firstOptionFocusRequester
                            else remember { FocusRequester() }
                    )
                }
            }
        }

        QuestionType.IMAGE_SELECT_HERO -> {
            HeroImageSelector(
                options = question.options,
                selectedOptionIds = selectedIds,
                onOptionSelected = onOptionSelected,
                firstOptionFocusRequester = firstOptionFocusRequester
            )
        }

        QuestionType.DROPDOWN -> {
            DropdownSelector(
                options = question.options,
                selectedOptionId = selectedIds.firstOrNull(),
                onOptionSelected = onOptionSelected,
                placeholder = question.placeholder ?: "Select an option",
                focusRequester = firstOptionFocusRequester
            )
        }

        QuestionType.TEXT_INPUT -> {
            TextInputField(
                value = response?.textValue ?: "",
                onValueChange = onTextChanged,
                placeholder = question.placeholder,
                focusRequester = firstOptionFocusRequester
            )
        }
    }
}
