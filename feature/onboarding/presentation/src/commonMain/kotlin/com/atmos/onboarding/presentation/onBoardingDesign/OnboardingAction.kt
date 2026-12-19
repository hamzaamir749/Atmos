package com.atmos.onboarding.presentation.onBoardingDesign



sealed interface OnboardingAction {
    data class SelectUnit(val unit: UnitSystem) : OnboardingAction
    data class ChangeQuery(val query: String) : OnboardingAction
    data class ToggleCity(val cityId: String) : OnboardingAction
    data class ToggleAlert(val option: AlertOption) : OnboardingAction
    data object EnableLocation : OnboardingAction
    data object UseGps : OnboardingAction
    data object Continue : OnboardingAction
    data object Back : OnboardingAction
    data object Skip : OnboardingAction
    data object Finish : OnboardingAction
    data object ToggleTheme : OnboardingAction
}
