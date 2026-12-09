package cz.ubik.hello

import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.cinterop.CValue
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.UIKit.UIEdgeInsets
import platform.UIKit.UIViewController

@OptIn(ExperimentalForeignApi::class)
private fun CValue<UIEdgeInsets>.format(): String =
    useContents { "${top.toInt()},${bottom.toInt()},${left.toInt()},${right.toInt()}" }

@OptIn(ExperimentalForeignApi::class)
fun MainViewController(): UIViewController {
    lateinit var controller: UIViewController
    controller = ComposeUIViewController {
        // DOČASNÁ DIAGNOSTIKA: safeAreaInsets kontroleru a celého okna (top,bottom,left,right)
        App(nativeInsets = {
            val view = controller.view
            val window = view.window?.safeAreaInsets?.format() ?: "-"
            "kontroler ${view.safeAreaInsets.format()} | okno $window"
        })
    }
    return controller
}
