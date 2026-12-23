package components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
@NonRestartableComposable
fun SpacerVertical(height: Int) {
    Spacer(modifier = Modifier.height(height.dp))
}

@Composable
@NonRestartableComposable
fun SpacerHorizontal(width: Int) {
    Spacer(modifier = Modifier.width(width.dp))
}

@Composable
@NonRestartableComposable
fun ColumnScope.SpacerWeight(weight: Float) {
    Spacer(modifier = Modifier.weight(weight))
}

@Composable
@NonRestartableComposable
fun RowScope.SpacerWeight(weight: Float) {
    Spacer(modifier = Modifier.weight(weight))
}