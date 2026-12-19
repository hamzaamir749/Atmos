package com.atmos.core.designsystem.All

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.theme.extended

/** A title and description in a box. Pass selectable() or toggleable() in [modifier]. */
@Composable
fun AtmosOptionRow(
    title: String,
    description: String,
    isHighlighted: Boolean,
    modifier: Modifier = Modifier,
    trailing: @Composable RowScope.() -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme
    val extended = colors.extended

    Row(
        modifier = Modifier
            .background(if (isHighlighted) extended.selectedContainer else colors.surface)
            .border(1.dp, if (isHighlighted) colors.primary else colors.outline)
            .then(modifier)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                color = if (isHighlighted) extended.onSelectedContainer else extended.textPrimary,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                color = if (isHighlighted) extended.onSelectedContainer else extended.textSecondary,
                style = MaterialTheme.typography.bodySmall
            )
        }
        trailing()
    }
}