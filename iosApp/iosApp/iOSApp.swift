import SwiftUI
import Shared

@main
struct iOSApp: App {
    
    init(){
        KoinControllerKt.koinInit()
    }
    
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
