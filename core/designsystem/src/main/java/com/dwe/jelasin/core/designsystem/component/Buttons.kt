package com.dwe.jelasin.core.designsystem.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme
import com.dwe.jelasin.core.designsystem.theme.StatusTone

private val MinTouchTarget = 48.dp

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = MinTouchTarget),
        enabled = enabled,
        shape = MaterialTheme.shapes.medium,
    ) {
        Text(text)
    }
}

@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = MinTouchTarget),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Text(text)
    }
}

@Composable
fun StatusButton(
    text: String,
    tone: StatusTone,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = JelasinTheme.statusColors[tone]
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = MinTouchTarget),
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.container,
            contentColor = colors.content,
        ),
    ) {
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
private fun PrimaryButtonPreview() {
    JelasinTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PrimaryButton(text = "Mulai latihan", onClick = {})
            PrimaryButton(text = "Nonaktif", onClick = {}, enabled = false)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SecondaryButtonPreview() {
    JelasinTheme {
        SecondaryButton(text = "Tambah kartu", onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun StatusButtonPreview() {
    JelasinTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusButton(text = "Lupa", tone = StatusTone.Wrong, onClick = {})
            StatusButton(text = "Ragu", tone = StatusTone.Unsure, onClick = {})
            StatusButton(text = "Lancar", tone = StatusTone.Correct, onClick = {})
        }
    }
}
