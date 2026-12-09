package cz.ubik.hello

import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.UIKit.UIViewController

@OptIn(ExperimentalForeignApi::class)
fun MainViewController(): UIViewController {
    lateinit var controller: UIViewController
    controller = ComposeUIViewController {
        // DOČASNÁ DIAGNOSTIKA: safeAreaInsets, které iOS hlásí tomuto kontroleru
        App(nativeInsets = {
            controller.view.safeAreaInsets.useContents {
                "top=${top.toInt()} bottom=${bottom.toInt()} left=${left.toInt()} right=${right.toInt()}"
            }
        })
    }
    return controller
}
