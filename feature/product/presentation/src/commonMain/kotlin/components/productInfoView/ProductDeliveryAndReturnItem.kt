package components.productInfoView

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import models.DescriptionTab
import shared.AppTheme

@Composable
internal fun ProductDeliveryAndReturnItem(
    descriptionTab: DescriptionTab
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = descriptionTab.title,
            style = AppTheme.typography.h6
        )

        descriptionTab.elements.forEach { item ->
            Row {
                Box(
                    modifier = Modifier
                        .padding(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(4.dp)
                            .background(color = AppTheme.colors.neutral500, CircleShape)
                    )
                }

                Text(
                    text = item,
                    style = AppTheme.typography.text_14
                )
            }
        }
    }

}