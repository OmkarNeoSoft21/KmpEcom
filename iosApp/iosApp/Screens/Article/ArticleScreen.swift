//
//  ArticleScreen.swift
//  iosApp
//
//  Created by Omkar on 25/02/26.
//

import SwiftUI
import Shared


 
extension ArticleScreen{
    @MainActor
    class ArticlesViewModelWrapper : ObservableObject{
        let articlesViewModel: ArticleViewModel
        
        init() {
            articlesViewModel = KoinInjector().articleViewModel
            articleState = articlesViewModel.articleState.value
        }
        
        @Published var articleState: ArticleState
        
        func startObserving(){
            Task{
                for await articlesS in articlesViewModel.articleState{
                    self.articleState = articlesS
                }
            }
        }
    }
}

struct ArticleScreen: View {
    
    @ObservedObject private(set) var viewModel : ArticlesViewModelWrapper
    
    var body: some View {
         
        VStack{
            //AppBar()
            
            if viewModel.articleState.loading{
                Loader()
            }
            
            if let error = viewModel.articleState.error{
                ErrorMessage(message: error)
            }
            
            if (!viewModel.articleState.articles.isEmpty) {
                ScrollView{
                    LazyVStack(spacing: 10) {
                        ForEach(viewModel.articleState.articles, id: \.self){ article in
                            ArticleItemView(article:article)
                        }
                    }
                }
            }
        }.onAppear {
            self.viewModel.startObserving()
        }
         
    }
}



struct AppBar : View {
    var body: some View {
        Text("Article")
            .font(.title)
            .fontWeight(.bold)
    }
}

struct ArticleItemView : View {
    var article : Article
    var body: some View {
       
        VStack(alignment: .leading, spacing: 15){
            AsyncImage(url: URL(string: article.imageUrl)){ phase in
                
                if phase.image != nil {
                    phase.image!
                        .resizable()
                        .aspectRatio(contentMode: .fit)
                }
                
                else if phase.error != nil{
                    Text("Image Load error")
                }else{
                    ProgressView()
                }
                
                Text(article.title)
                    .font(.title2)
                    .fontWeight(.bold)
                    .frame(maxWidth: .infinity ,alignment: .leading)
                    .padding(.horizontal, 2)
                
                Text(article.desc)
                    .frame(alignment: .leading)
                    .font(.subheadline)
                    .fontWeight(.regular)
                    .frame(maxWidth: .infinity ,alignment: .leading)
                    .padding(.horizontal, 2)
                
                Text(article.date).frame(maxWidth: .infinity, alignment: .trailing).foregroundStyle(.gray)
            }
        }
    }
}

struct Loader : View {
    var body: some View {
        ProgressView()
    }
}

struct ErrorMessage : View {
    var message : String
    var body: some View {
        Text(message)
            .font(.title)
    }
}


#Preview {
    //ArticleScreen()
}
