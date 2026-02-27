import SwiftUI
import Shared

struct ContentView: View {
    @State private var shouldOpenAbout = false
    var body: some View {
        NavigationStack{
            ArticleScreen(viewModel: .init())
                .navigationTitle("Article")
                .navigationBarTitleDisplayMode(.automatic)
                .toolbar() {
                    ToolbarItem{
                        Button{
                            shouldOpenAbout = true
                        } label: {
                            Label("About", systemImage: "info.circle").labelStyle(.automatic)
                        }
                        .popover(isPresented:$shouldOpenAbout){
                            AboutDeviceScreen()
                        }
                    }
                }
        }
        
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
