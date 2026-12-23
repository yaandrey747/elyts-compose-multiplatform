import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.for_female
import elyts.core.common.generated.resources.for_male
import elyts.core.common.generated.resources.new_logo
import models.WelcomeScreenEvent
import models.WelcomeScreenState
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme

@Composable
internal fun WelcomeScreenContent(
    state: WelcomeScreenState,
    eventHandler: (WelcomeScreenEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(color = AppTheme.colors.white)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(Res.drawable.new_logo),
                contentDescription = null
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .rippleClickable {
                    eventHandler(
                        WelcomeScreenEvent.CategoryClick(
                            item = state.topItem,
                        )
                    )
                },
        ) {
            Image(
                painter = painterResource(Res.drawable.for_female),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                contentDescription = null
            )

            Text(
                modifier = Modifier.align(Alignment.Center),
                text = state.topItem.title,
                color = AppTheme.colors.white,
                style = AppTheme.typography.title_3
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .rippleClickable {
                    eventHandler(
                        WelcomeScreenEvent.CategoryClick(
                            item = state.bottomItem,
                        )
                    )
                },
        ) {
            Image(
                painter = painterResource(Res.drawable.for_male),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                contentDescription = null
            )

            Text(
                modifier = Modifier.align(Alignment.Center),
                text = state.bottomItem.title,
                color = AppTheme.colors.white,
                style = AppTheme.typography.title_3
            )
        }
    }
}