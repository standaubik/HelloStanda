package cz.ubik.hello

// DOČASNÁ DIAGNOSTIKA: překrývání status baru po rotaci na iOS. Po vyřešení smazat.

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalWindowInfo
import kotlin.math.roundToInt

/**
 * Ukáže vedle sebe, jaké okraje bezpečné oblasti (v bodech/dp) má Compose
 * a jaké hlásí přímo platforma (na iOS safeAreaInsets kontroleru).
 * Klepnutím se hodnoty platformy načtou znovu.
 */
@Composable
fun InsetsDebug(nativeInsets: (() -> String)?) {
    val density = LocalDensity.current
    val direction = LocalLayoutDirection.current
    val size = LocalWindowInfo.current.containerSize
    var refresh by remember { mutableStateOf(0) }

    val insets = WindowInsets.safeContent
    fun Int.dp(): Int = with(density) { this@dp.toDp().value.roundToInt() }
    val compose = "top=${insets.getTop(density).dp()} bottom=${insets.getBottom(density).dp()} " +
        "left=${insets.getLeft(density, direction).dp()} right=${insets.getRight(density, direction).dp()}"

    // Načte se znovu při změně velikosti okna (rotace) nebo po klepnutí.
    val native = remember(size, refresh) { nativeInsets?.invoke() ?: "-" }

    Text(
        text = "Compose: $compose\nPlatforma: $native\nOkno: ${size.width.dp()}×${size.height.dp()} (#$refresh)",
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.clickable { refresh++ },
    )
}
