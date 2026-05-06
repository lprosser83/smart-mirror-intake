package com.smartmirror.intake.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.smartmirror.intake.R
import com.smartmirror.intake.domain.model.QuestionOption

@Composable
fun HeroImageSelector(
    options: List<QuestionOption>,
    selectedOptionIds: List<String>,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    firstOptionFocusRequester: FocusRequester = remember { FocusRequester() }
) {
    val selectedOption = options.firstOrNull { it.id in selectedOptionIds }
    val heroImageRes = selectedOption?.imageRes ?: R.drawable.ic_face_zone_default

    Column(modifier = modifier) {
        Image(
            painter = painterResource(id = heroImageRes),
            contentDescription = "Face zone diagram",
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(12.dp))
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit,
            alignment = Alignment.Center
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(options, key = { _, option -> option.id }) { index, option ->
                OptionCard(
                    label = option.label,
                    isSelected = option.id in selectedOptionIds,
                    onClick = { onOptionSelected(option.id) },
                    focusRequester = if (index == 0) firstOptionFocusRequester
                        else remember { FocusRequester() }
                )
            }
        }
    }
}
