package elyts.ru

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import components.components.VSpacer
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.geo_onboard
import elyts.core.common.generated.resources.onboarding_screen_off_location
import elyts.core.common.generated.resources.onboarding_screen_on_location
import elyts.core.common.generated.resources.onboarding_screen_subtitle
import elyts.core.common.generated.resources.onboarding_screen_title
import elyts.ru.models.OnboardingScreenEvent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
internal fun OnboardingContent(
    eventHandler: (OnboardingScreenEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(Res.drawable.geo_onboard),
            contentDescription = null,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = AppTheme.colors.neutral500)
                .padding(horizontal = 16.dp, vertical = 32.dp)
        ) {
            Text(
                text = stringResource(Res.string.onboarding_screen_title),
                color = AppTheme.colors.primary500,
                style = AppTheme.typography.h4
            )

            VSpacer(16)

            Text(
                text = stringResource(Res.string.onboarding_screen_subtitle),
                color = AppTheme.colors.primary500,
                style = AppTheme.typography.text_14
            )

            VSpacer(40)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .background(color = AppTheme.colors.primary500)
                    .rippleClickable { eventHandler(OnboardingScreenEvent.OnGeoLocation) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.onboarding_screen_on_location),
                    style = AppTheme.typography.button
                )
            }

            VSpacer(16)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .rippleClickable { eventHandler(OnboardingScreenEvent.OffGeoLocation) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.onboarding_screen_off_location),
                    color = AppTheme.colors.primary500,
                    style = AppTheme.typography.button
                )
            }

            VSpacer(16)
        }
    }
}