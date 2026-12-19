package com.atmos.core.designsystem.All


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.theme.extended

enum class AtmosButtonStyle { Primary, Secondary }

@Composable
fun AtmosButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: AtmosButtonStyle = AtmosButtonStyle.Primary,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null
) {
    val colors = MaterialTheme.colorScheme
    val isPrimary = style == AtmosButtonStyle.Primary
    val contentColor = if (isPrimary) colors.onPrimary else colors.extended.textPrimary

    Row(
        modifier = modifier
            .alpha(if (enabled) 1f else 0.5f)
            .heightIn(min = 48.dp)
            .background(if (isPrimary) colors.primary else colors.surface)
            .border(1.dp, if (isPrimary) colors.primary else colors.outline)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(18.dp), tint = contentColor)
        }
        Text(text, color = contentColor, style = MaterialTheme.typography.labelLarge)
        if (trailingIcon != null) {
            Icon(trailingIcon, contentDescription = null, modifier = Modifier.size(16.dp), tint = contentColor)
        }
    }
}