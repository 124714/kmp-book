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
    
    @Published var news: [NewsItem] = []
    // Коллектор Flow
    lazy var itemsCollector: Observer = {
        let collector = Observer { [weak self] value in
            guard let self = self else {return}
            if let value = value as? NewsList {
                // Присваивание результата
                self.news = value.articles
            }
        }
        return collector
    }()
    
    // VM из общего модуля
    private lazy var vm: NewsViewModel? = {
        // TODO: переделать на DI
        KoinDIFactory.shared.setupKoin { _ in}
        let vm = KoinDIFactory.shared.resolve(clazz_: NewsViewModel.self) as? NewsViewModel // Теперь тут instance!!
        vm?.newsFlow.collect(
            collector: itemsCollector, completionHandler: {_ in})
        return vm
    }()
    
    func loadNews()  {
        // Загрузка
        vm?.loadNews()
    }
}
