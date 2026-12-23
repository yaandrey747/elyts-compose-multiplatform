package elyts.ru.dialogs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.components.VSpacer
import components.components.buttons.ElytsFilledButton
import components.components.buttons.ElytsTextButton
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.city_confirmation_choose_another
import elyts.core.common.generated.resources.city_confirmation_confirmed_button_text
import elyts.core.common.generated.resources.city_confirmation_subtitle
import elyts.core.common.generated.resources.city_confirmation_your_city
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme
import shared.isDebugBuild

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@NonRestartableComposable
fun CityConfirmationDialog(
    locationCityName: String,
    cityName: String,
    sheetState: SheetState,
    onClose: () -> Unit,
    onDismiss: () -> Unit,
    confirmed: () -> Unit,
    selectOther: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier,
        shape = RectangleShape,
        dragHandle = {
            Box(modifier = Modifier.fillMaxWidth()) {
                HorizontalDivider(
                    modifier = Modifier
                        .width(40.dp)
                        .align(Alignment.TopCenter)
                        .padding(top = 10.dp),
                    thickness = 4.dp,
                    color = AppTheme.colors.neutral200
                )
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(imageVector = Icons.Rounded.Close, contentDescription = null)
                }
            }
        },
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = false
        ),
        containerColor = AppTheme.colors.white,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            if (isDebugBuild() && locationCityName.isNotBlank()) {
                Text(
                    text = "Город который определил GPS = $locationCityName",
                    style = AppTheme.typography.text_16
                )

                VSpacer(16)
            }

            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            color = AppTheme.colors.neutral500,
                            fontSize = 16.sp,
                            fontWeight = FontWeight(500)
                        )
                    ) {
                        append(stringResource(Res.string.city_confirmation_your_city))
                        append(" ")
                    }

                    withStyle(
                        SpanStyle(
                            color = AppTheme.colors.primary500,
                            fontSize = 16.sp,
                            fontWeight = FontWeight(500)
                        )
                    ) {
                        append(cityName)
                    }

                    withStyle(
                        SpanStyle(
                            color = AppTheme.colors.neutral500,
                            fontSize = 16.sp,
                            fontWeight = FontWeight(500)
                        )
                    ) {
                        append("?")
                    }
                }
            )

            VSpacer(8)

            Text(
                text = stringResource(Res.string.city_confirmation_subtitle),
                color = AppTheme.colors.neutral300,
                style = AppTheme.typography.text_12
            )

            VSpacer(28)

            ElytsFilledButton(
                text = stringResource(Res.string.city_confirmation_confirmed_button_text),
                modifier = Modifier.fillMaxWidth()
            ) {
                confirmed()
            }

            VSpacer(8)

            ElytsTextButton(
                text = stringResource(Res.string.city_confirmation_choose_another),
                modifier = Modifier.fillMaxWidth()
            ) {
                selectOther()
            }

            VSpacer(40)
        }
    }
}