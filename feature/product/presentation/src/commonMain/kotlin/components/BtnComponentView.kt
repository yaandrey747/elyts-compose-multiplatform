package components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_brands
import elyts.core.common.generated.resources.ic_hanger
import elyts.core.common.generated.resources.ic_hanger_brand
import components.components.HSpacer
import components.components.VSpacer
import models.ui.UiBtnProduct
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun BtnComponentView(
    btn: UiBtnProduct,
    onClick: (UiBtnProduct) -> Unit,
) {
    Row(
        modifier = Modifier
            .border(
                width = 1.dp, color = AppTheme.colors.neutral200
            )
            .rippleClickable { onClick(btn) }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(
                when (btn.type) {
                    UiBtnProduct.BtnType.Brand -> Res.drawable.ic_brands
                    UiBtnProduct.BtnType.Section -> Res.drawable.ic_hanger
                    UiBtnProduct.BtnType.BrandSection -> Res.drawable.ic_hanger_brand
                }
            ),
            contentDescription = null,
            modifier = Modifier
                .background(color = AppTheme.colors.neutral20)
                .size(40.dp)
                .padding(8.dp)
        )

        HSpacer(10)

        Column {
            Text(
                text = btn.subtitle,
                color = AppTheme.colors.neutral200,
                style = AppTheme.typography.text_12,
            )

            VSpacer(2)

            Text(
                text = btn.title,
                color = AppTheme.colors.neutral500,
                style = AppTheme.typography.text_14,
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    BtnComponentView(
        btn = UiBtnProduct(
            id = "",
            title = "Пальто COLOMBO",
            subtitle = "Смотреть все",
            iconUrl = "",
            type = UiBtnProduct.BtnType.Brand
        )
    ) {

    }
}