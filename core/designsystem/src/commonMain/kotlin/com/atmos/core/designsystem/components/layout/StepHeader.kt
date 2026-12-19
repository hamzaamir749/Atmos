package com.atmos.core.designsystem.components.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.theme.extended

@Composable
fun StepHeader(title: String, description: String) {
    val extended = MaterialTheme.colorScheme.extended

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            color = extended.textPrimary,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = description,
            color = extended.textSecondary,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}