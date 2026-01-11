//
//  NewsViewModel.swift
//  iosApp
//
//  Created by Anna Zharkova on 06.07.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import SwiftUI
import Foundation
import shared

class NewsListViewModel : ObservableObject {
    
    lazy var collector: Observer = {
        let collector = Observer { value in
            // Получаем данные из потока
            if let value = value as? NewsList {
                let data = value.articles
                // Выводим данные
                self.processNews(data: data)
            }
        }
        return collector
    }()
    
    lazy var newsViewModel: NewsViewModel = {
        let newsViewModel =  NewsViewModel()
        newsViewModel.newsFlow.collect(collector: self.collector,
                                       completionHandler: {_ in })
        return newsViewModel
    }()
    
    func processNews(data: [NewsItem]) {
        
    }
    
    func requestAsync<T>(wrapper: AnyFlow<T>) async -> Result<T?,Error>{
        return await withCheckedContinuation{
            continuation in
            wrapper.collect { result in
                continuation.resume(returning: .success(result))
            } onCompletion: { error in
                continuation.resume(returning:  .failure(CustomError(error: error)))
            }
        }
    }
}
