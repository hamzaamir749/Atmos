package com.atmos.onboarding.presentation.onBoardingDesign

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.theme.extended

// ---------- Phone and tablet steps ----------


// ---------- Shared by phone, desktop and web ----------


@Composable
fun CheckDot(isChecked: Boolean) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(if (isChecked) colors.primary else Color.Transparent)
            .border(
                1.5.dp,
                if (isChecked) colors.primary else colors.extended.textSecondary,
                CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        if (isChecked) {
            Icon(
                imageVector = AtmosIcons.Check,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = Color.White
            )
        }
    }
}

// ---------- Phone weather card: dark in both themes ----------


