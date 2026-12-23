package elyts.ru.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import components.components.HSpacer
import components.components.LoadingView
import components.components.VSpacer
import components.components.textFields.SearchTextField
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.back
import elyts.core.common.generated.resources.ic_chevron_left
import elyts.core.common.generated.resources.search_city_enter_city_hint
import elyts.core.common.generated.resources.select_city_subtitle
import elyts.core.common.generated.resources.select_city_title
import elyts.ru.components.CityItemView
import elyts.ru.components.CityRecommendedItemView
import models.CityItem
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@NonRestartableComposable
fun SearchCityDialog(
    onDismiss: () -> Unit,
    onBack: () -> Unit,
    sheetState: SheetState,
    searchQuery: String,
    isLoading: Boolean,
    resultCityList: List<CityItem>,
    recommendationCityList: List<CityItem>,
    onSearchTextChanged: (query: String) -> Unit,
    onItemClick: (item: CityItem) -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier
            .padding(top = 52.dp),
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                VSpacer(12)

                Row(
                    modifier = Modifier
                        .rippleClickable(onBack),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_chevron_left),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = AppTheme.colors.neutral400
                    )

                    HSpacer(6)

                    Text(
                        text = stringResource(Res.string.back),
                        color = AppTheme.colors.neutral400,
                        style = AppTheme.typography.text_14
                    )
                }

                VSpacer(8)

                Text(
                    text = stringResource(Res.string.select_city_title),
                    style = AppTheme.typography.h5
                )

                VSpacer(8)

                Text(
                    text = stringResource(Res.string.select_city_subtitle),
                    color = AppTheme.colors.neutral300,
                    style = AppTheme.typography.text_12
                )

                VSpacer(20)

                SearchTextField(
                    text = searchQuery,
                    hint = stringResource(Res.string.search_city_enter_city_hint),
                    modifier = Modifier.fillMaxWidth(),
                    onTextChanged = onSearchTextChanged
                )

                if (resultCityList.isEmpty()) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(recommendationCityList) { item ->
                            CityRecommendedItemView(
                                item = item,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = onItemClick
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(resultCityList) { item ->
                            CityItemView(
                                searchQuery = searchQuery,
                                item = item,
                                modifier = Modifier.fillMaxWidth(),
                                onClick = onItemClick
                            )
                        }
                    }
                }
            }

            LoadingView(isLoading)
        }
    }
}