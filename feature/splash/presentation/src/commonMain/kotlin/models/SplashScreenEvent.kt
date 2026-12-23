package models

import androidx.compose.runtime.Immutable

@Immutable
internal sealed interface SplashScreenEvent {
    data object LoadingData: SplashScreenEvent
}