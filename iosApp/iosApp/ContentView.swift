import SwiftUI
import Shared

struct ContentView: View {
    @State private var shouldOpenAbout = false
    var body: some View {
        let articleScren =  ArticleScreen(viewModel: .init())
        NavigationStack{
            articleScren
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
        }.refreshable {
            articleScren.viewModel.articlesViewModel.getArticles(isForceFetch:true)
        }
        
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
