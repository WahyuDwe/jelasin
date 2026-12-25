package com.dwe.jelasin.core.designsystem.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme

@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    minLines: Int = 1,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = { Text(label) },
        minLines = minLines,
        shape = MaterialTheme.shapes.medium,
    )
}

@Preview(showBackground = true)
@Composable
private fun InputFieldPreview() {
    JelasinTheme {
        InputField(value = "", onValueChange = {}, label = "Jawabanmu", minLines = 3)
    }
}
