package com.atmos.onboarding.presentation.onBoardingDesign.steps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.theme.AtmosTheme

@Composable
fun OnBoardingWeatherCard(
    title: String = "",
    temperatureInfo: String = "",
    features: String = "",
    icon: ImageVector
) {
    val shape = RoundedCornerShape(16.dp)
    val accent = Color(0xFFC3E5FB)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(Color(0xFF141D2F), Color(0xFF1A253A))))
            .border(1.dp, Color(0xFF20293A), shape)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                title,
                color = accent,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = temperatureInfo,
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = features,
                color = accent,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(36.dp),
            tint = accent
        )
    }
}


@Preview
@Composable
fun OnBoardingWeatherCardPreview() {
    AtmosTheme {
        OnBoardingWeatherCard(
            title = "Berlin · Open-Meteo",
            temperatureInfo = "48°F · Cloudy",
            features = "Multi-model · Air quality · Offline ready",
            icon = AtmosIcons.PartlyCloudy
        )
    }
}