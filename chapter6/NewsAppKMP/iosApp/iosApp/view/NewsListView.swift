//
//  NewsListView.swift
//  iosApp
//
//  Created by Anna Zharkova on 31.08.2025.
//  Copyright © 2025 orgName. All rights reserved.
//
import SwiftUI
import Foundation
import shared


struct NewsListView: View {
    @ObservedObject var model = NewsListViewModel()
  
  var body: some View {
    NavigationView {
        List(model.news, id: \.self) { item in
        //NavigationLink(destination: NewsItemView(item: item)) {
         // NewsItemRow(item: item)
        //}
          NewsItemRow(item: item)
      }.onAppear {
        // Загрузка новостей из ViewModel
        model.loadNews()
      }
    }
  }
}
