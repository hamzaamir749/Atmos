package com.atmos.onboarding.presentation.onBoardingDesign

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.All.AdaptiveLayout
import com.atmos.core.designsystem.All.AtmosButton
import com.atmos.core.designsystem.All.AtmosButtonStyle
import com.atmos.core.designsystem.All.AtmosStepIndicator
import com.atmos.core.designsystem.All.WindowSize
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.components.brand.AtmosLogo
import com.atmos.core.designsystem.preview.DarkDevicePreviews
import com.atmos.core.designsystem.preview.LightDevicePreviews
import com.atmos.core.designsystem.preview.PreviewTheme
import com.atmos.core.designsystem.theme.AtmosTheme
import com.atmos.core.designsystem.theme.extended
import com.atmos.onboarding.presentation.onBoardingDesign.steps.alert.AlertsStep
import com.atmos.onboarding.presentation.onBoardingDesign.steps.unit.UnitsStep


/** Holds the state and runs the whole flow. */
@Composable
fun OnboardingRoot(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onRequestLocation: () -> Unit,
    onSkip: () -> Unit,
    onFinish: (OnboardingState) -> Unit
) {
    var state by remember { mutableStateOf(OnboardingState()) }

    OnboardingScreen(
        state = state,
        isDarkTheme = isDarkTheme,
        onAction = { action ->
            when (action) {
                OnboardingAction.ToggleTheme -> onToggleTheme()
                OnboardingAction.EnableLocation,
                OnboardingAction.UseGps -> onRequestLocation()
                OnboardingAction.Skip -> onSkip()
                OnboardingAction.Finish -> onFinish(state)
                else -> Unit
            }
            state = state.reduce(action)
        }
    )
}

@Composable
fun OnboardingScreen(
    state: OnboardingState,
    isDarkTheme: Boolean,
    onAction: (OnboardingAction) -> Unit,
    modifier: Modifier = Modifier
) {
   AdaptiveLayout(
        modifier.background(
            MaterialTheme.colorScheme.background
        )
    ) { windowSize ->
        if (windowSize == WindowSize.Expanded) {
            WideOnboarding(state, isDarkTheme, onAction)
        } else {
            CompactOnboarding(state, isDarkTheme, onAction)
        }
    }
}

/** Phone and tablet layout. */
@Composable
private fun CompactOnboarding(
    state: OnboardingState,
    isDarkTheme: Boolean,
    onAction: (OnboardingAction) -> Unit
) {
    Column(
        modifier = Modifier
            .widthIn(max = 480.dp)
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        TopBar(isDarkTheme, onAction)

        AnimatedContent(
            targetState = state.step,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            label = "onboardingStep"
        ) { step ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically)
            ) {
                AtmosStepIndicator(
                    current = step.ordinal + 1,
                    total = OnboardingStep.entries.size
                )
                when (step) {
                    OnboardingStep.Units -> UnitsStep(state, onAction)
                    OnboardingStep.Cities -> CitiesStep(state, onAction)
                    OnboardingStep.Alerts -> AlertsStep(state, onAction)
                }
            }
        }

        BottomButtons(state, onAction)
    }
}

/** Used by both layouts. */
@Composable
internal fun TopBar(
    isDarkTheme: Boolean,
    onAction: (OnboardingAction) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Atmos",
    skipText: String = "Skip"
) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AtmosLogo(text = title)
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(colors.surface)
                .border(1.dp, colors.outline, CircleShape)
                .clickable(role = Role.Button) { onAction(OnboardingAction.ToggleTheme) },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isDarkTheme) AtmosIcons.Sun else AtmosIcons.Moon,
                contentDescription = if (isDarkTheme) "Switch to light theme" else "Switch to dark theme",
                modifier = Modifier.size(18.dp),
                tint = colors.extended.textPrimary
            )
        }
        Box(
            modifier = Modifier
                .heightIn(min = 40.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable(role = Role.Button) { onAction(OnboardingAction.Skip) }
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = skipText,
                color = colors.extended.textSecondary,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun BottomButtons(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    when (state.step) {
        OnboardingStep.Units -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          AtmosButton(
                text = "Enable Location & Continue",
                onClick = { onAction(OnboardingAction.EnableLocation) },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = AtmosIcons.Location
            )
            AtmosButton(
                text = "Choose City Manually",
                onClick = { onAction(OnboardingAction.Continue) },
                modifier = Modifier.fillMaxWidth(),
                style = AtmosButtonStyle.Secondary
            )
        }

        OnboardingStep.Cities,
        OnboardingStep.Alerts -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val isLastStep = state.step == OnboardingStep.Alerts
            AtmosButton(
                text = "Back",
                onClick = { onAction(OnboardingAction.Back) },
                style = AtmosButtonStyle.Secondary
            )
            AtmosButton(
                text = if (isLastStep) "Finish Setup" else "Continue",
                onClick = {
                    onAction(if (isLastStep) OnboardingAction.Finish else OnboardingAction.Continue)
                },
                modifier = Modifier.weight(1f),
                enabled = isLastStep || state.selectedCityIds.isNotEmpty(),
                trailingIcon = if (isLastStep) AtmosIcons.Check else AtmosIcons.ArrowRight
            )
        }
    }
}

// ---------- Previews ----------


@LightDevicePreviews
@Composable
private fun UnitsLightPreview() {
    PreviewTheme(false) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Units),
            isDarkTheme = false,
            onAction = {}
        )
    }
}

@DarkDevicePreviews
@Composable
private fun UnitsDarkPreview() {
    PreviewTheme(true) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Units),
            isDarkTheme = true,
            onAction = {}
        )
    }
}

@Composable
private fun ScreenPreview(step: OnboardingStep, isDark: Boolean) {
    AtmosTheme(darkTheme = isDark) {
        OnboardingScreen(
            state = OnboardingState(step = step),
            isDarkTheme = isDark,
            onAction = {}
        )
    }
}

@LightDevicePreviews
@Composable
private fun CitiesLightPreview() {
    PreviewTheme(false) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Cities),
            isDarkTheme = false,
            onAction = {}
        )
    }
}

@DarkDevicePreviews
@Composable
private fun CitiesDarkPreview() {
    PreviewTheme(true) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Cities),
            isDarkTheme = true,
            onAction = {}
        )
    }
}

@LightDevicePreviews
@Composable
private fun AlertsLightPreview() {
    PreviewTheme(false) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Alerts),
            isDarkTheme = false,
            onAction = {}
        )
    }
}

@DarkDevicePreviews
@Composable
private fun AlertsDarkPreview() {
    PreviewTheme(true) {
        OnboardingScreen(
            state = OnboardingState(OnboardingStep.Alerts),
            isDarkTheme = true,
            onAction = {}
        )
    }
}