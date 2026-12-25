package com.dwe.jelasin.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme
import com.dwe.jelasin.core.designsystem.theme.StatusTone

@Composable
fun ChoiceChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(text) },
        modifier = modifier,
        shape = CircleShape,
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outline,
        ),
    )
}

@Composable
fun StatusChip(
    text: String,
    tone: StatusTone,
    modifier: Modifier = Modifier,
) {
    val colors = JelasinTheme.statusColors[tone]
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = colors.container,
        contentColor = colors.content,
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChoiceChipPreview() {
    JelasinTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ChoiceChip(text = "Compose", selected = true, onClick = {})
            ChoiceChip(text = "Coroutines", selected = false, onClick = {})
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StatusChipPreview() {
    JelasinTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusChip(text = "Lupa", tone = StatusTone.Wrong)
            StatusChip(text = "3 perlu diulang", tone = StatusTone.Unsure)
            StatusChip(text = "Lancar", tone = StatusTone.Correct)
        }
    }
}
