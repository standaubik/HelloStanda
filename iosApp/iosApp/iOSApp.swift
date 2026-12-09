import UIKit
import Shared

// Kořenem okna je obyčejný UIKit kontroler a Compose kontroler je jeho potomek.
// - Bez SwiftUI obalu: ten na iOS 15 po návratu z landscape nepředal novou
//   bezpečnou oblast (horní okraj zůstal 0, obsah zajel pod status bar).
// - Compose kontroler není přímo rootViewController: v tom uspořádání se na
//   iOS 15 po zavření dialogu neodpojila jeho vrstva a dialog zůstal viset.

@main
class AppDelegate: UIResponder, UIApplicationDelegate {
    func application(
        _ application: UIApplication,
        configurationForConnecting connectingSceneSession: UISceneSession,
        options: UIScene.ConnectionOptions
    ) -> UISceneConfiguration {
        let configuration = UISceneConfiguration(name: nil, sessionRole: connectingSceneSession.role)
        configuration.delegateClass = SceneDelegate.self
        return configuration
    }
}

class SceneDelegate: UIResponder, UIWindowSceneDelegate {
    var window: UIWindow?

    func scene(
        _ scene: UIScene,
        willConnectTo session: UISceneSession,
        options connectionOptions: UIScene.ConnectionOptions
    ) {
        guard let windowScene = scene as? UIWindowScene else { return }
        let window = UIWindow(windowScene: windowScene)
        window.rootViewController = RootViewController()
        window.makeKeyAndVisible()
        self.window = window
    }
}

/// Kontejner, který vloží Compose kontroler jako potomka přes celou plochu.
class RootViewController: UIViewController {
    private let compose = MainViewControllerKt.MainViewController()

    override func viewDidLoad() {
        super.viewDidLoad()
        addChild(compose)
        compose.view.frame = view.bounds
        compose.view.autoresizingMask = [.flexibleWidth, .flexibleHeight]
        view.addSubview(compose.view)
        compose.didMove(toParent: self)
    }

    // Vzhled status baru a home indikátoru ať dál řídí Compose kontroler.
    override var childForStatusBarStyle: UIViewController? { compose }
    override var childForStatusBarHidden: UIViewController? { compose }
    override var childForHomeIndicatorAutoHidden: UIViewController? { compose }
}
