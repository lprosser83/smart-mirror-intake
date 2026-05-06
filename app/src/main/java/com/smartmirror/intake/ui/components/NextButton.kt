package com.smartmirror.intake.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartmirror.intake.ui.theme.ButtonBackground
import com.smartmirror.intake.ui.theme.ButtonBackgroundDisabled
import com.smartmirror.intake.ui.theme.TextPrimary
import com.smartmirror.intake.ui.theme.TextTertiary

@Composable
fun NextButton(
    onClick: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    text: String = "Next"
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .widthIn(min = 160.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ButtonBackground,
            contentColor = TextPrimary,
            disabledContainerColor = ButtonBackgroundDisabled,
            disabledContentColor = TextTertiary
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}
