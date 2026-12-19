package com.atmos.core.designsystem.All

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.theme.extended

/** [current] starts at 1. */
@Composable
fun AtmosStepIndicator(current: Int, total: Int, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (step in 1..total) {
            Box(
                Modifier
                    .size(width = if (step == current) 28.dp else 12.dp, height = 6.dp)
                    .clip(CircleShape)
                    .background(if (step <= current) colors.primary else colors.extended.stepInactive)
            )
        }
        Text(
            text = "Step $current of $total",
            modifier = Modifier.padding(start = 4.dp),
            color = colors.extended.textSecondary,
            style = MaterialTheme.typography.labelMedium
        )
    }
}