package components.extensions

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ripple
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import shared.AppTheme

@Stable
fun Modifier.modifyIf(condition: Boolean, modify: Modifier.() -> Modifier) =
    if (condition) modify(then(Modifier)) else this


@Stable
fun Modifier.rippleClickable(onClick: () -> Unit): Modifier = composed {
    then(
        Modifier.clickable(
            interactionSource = null,
            indication = ripple(color = AppTheme.colors.primary300),
            onClick = onClick
        )
    )
}

@Stable
fun Modifier.noRippleClickable(onClick: () -> Unit): Modifier = composed {
    then(
        Modifier.clickable(
            interactionSource = null,
            indication = null,
            onClick = onClick
        )
    )
}

@Stable
fun Modifier.bottomNavPadding(): Modifier {
    return this.padding(bottom = 64.dp)
}


@Stable
fun Modifier.clearFocusFromTap(): Modifier = composed {
    val localFocusManager = LocalFocusManager.current
    pointerInput(null) {
        detectTapGestures { localFocusManager.clearFocus() }
    }
}

@Stable
fun Modifier.clearFocusFromTap(focusManager: FocusManager): Modifier = composed {
    pointerInput(null) {
        detectTapGestures { focusManager.clearFocus() }
    }
}
