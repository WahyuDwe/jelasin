package com.dwe.jelasin.core.designsystem.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme

@Composable
fun ContentCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    OutlinedCard(modifier = modifier, shape = MaterialTheme.shapes.large) {
        Column(modifier = Modifier.padding(20.dp), content = content)
    }
}

@Preview(showBackground = true)
@Composable
private fun ContentCardPreview() {
    JelasinTheme {
        ContentCard {
            Text(text = "Apa itu recomposition?", style = MaterialTheme.typography.titleMedium)
        }
    }
}
