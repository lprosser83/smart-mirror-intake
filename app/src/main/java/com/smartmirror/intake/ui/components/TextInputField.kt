package com.smartmirror.intake.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.dp
import com.smartmirror.intake.ui.theme.CardBackground
import com.smartmirror.intake.ui.theme.CardBorderDefault
import com.smartmirror.intake.ui.theme.CardBorderFocused
import com.smartmirror.intake.ui.theme.TextPrimary
import com.smartmirror.intake.ui.theme.TextSecondary

@Composable
fun TextInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String?,
    modifier: Modifier = Modifier,
    focusRequester: FocusRequester = remember { FocusRequester() }
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = placeholder?.let {
            { Text(it, color = TextSecondary) }
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .focusRequester(focusRequester),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            cursorColor = TextPrimary,
            focusedContainerColor = CardBackground,
            unfocusedContainerColor = CardBackground,
            focusedBorderColor = CardBorderFocused,
            unfocusedBorderColor = CardBorderDefault
        ),
        maxLines = 5
    )
}
