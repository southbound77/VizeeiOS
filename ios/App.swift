import AVFoundation
import UIKit
import WebKit

/// Vizee on iPhone: a full screen web view with the visualizer engine (web/page), and sound that ignores the mute switch.
final class Screen: UIViewController, WKUIDelegate, WKNavigationDelegate {
    private var web: WKWebView!

    override func loadView() {
        let c = WKWebViewConfiguration()
        c.allowsInlineMediaPlayback = true
        c.mediaTypesRequiringUserActionForPlayback = []
        web = WKWebView(frame: .zero, configuration: c)
        web.isOpaque = false
        web.backgroundColor = .black
        web.scrollView.backgroundColor = .black
        web.scrollView.isScrollEnabled = false
        web.scrollView.contentInsetAdjustmentBehavior = .never
        web.navigationDelegate = self
        view = web
    }

    override func viewDidLoad() {
        super.viewDidLoad()
        load()
    }

    private func load() {
        let folder = Bundle.main.bundleURL.appendingPathComponent("page")
        var page = URLComponents(url: folder.appendingPathComponent("index.html"), resolvingAgainstBaseURL: false)!
        if let demo = CommandLine.arguments.first(where: { $0.hasPrefix("demo") }) { page.fragment = demo } // the test build's own beat
        web.loadFileURL(page.url!, allowingReadAccessTo: folder)
    }

    /// iOS ends the page's process when the phone runs out of memory: start again instead of showing nothing.
    func webViewWebContentProcessDidTerminate(_ webView: WKWebView) { load() }

    override var prefersHomeIndicatorAutoHidden: Bool { true }
    override var preferredStatusBarStyle: UIStatusBarStyle { .lightContent }
}

@main
final class App: UIResponder, UIApplicationDelegate {
    func application(_ application: UIApplication, didFinishLaunchingWithOptions options: [UIApplication.LaunchOptionsKey: Any]?) -> Bool {
        try? AVAudioSession.sharedInstance().setCategory(.playback, mode: .default)
        try? AVAudioSession.sharedInstance().setActive(true)
        application.isIdleTimerDisabled = true
        return true
    }

    func application(_ application: UIApplication, configurationForConnecting session: UISceneSession, options: UIScene.ConnectionOptions) -> UISceneConfiguration {
        let c = UISceneConfiguration(name: nil, sessionRole: session.role)
        c.delegateClass = Scene.self
        return c
    }
}

final class Scene: UIResponder, UIWindowSceneDelegate {
    var window: UIWindow?

    func scene(_ scene: UIScene, willConnectTo session: UISceneSession, options: UIScene.ConnectionOptions) {
        guard let s = scene as? UIWindowScene else { return }
        let w = UIWindow(windowScene: s)
        w.rootViewController = Screen()
        w.makeKeyAndVisible()
        window = w
    }
}
