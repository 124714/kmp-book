//
//  NewsItemRow.swift
//  iosApp
//
//  Created by Anna Zharkova on 31.08.2025.
//  Copyright © 2025 orgName. All rights reserved.
//
import SwiftUI
import Foundation
import shared
import Kingfisher

struct NewsItemRow: View {
    // Локальная переменная
    @State var item: NewsItem
    
    var body: some View {
        //Горизонтальный стэк
        HStack(alignment: .top) {
            // Изображение с загрузкой по url
            KFImage(URL(string: item.urlToImage ?? ""))
            //Вертикальный стэк
            VStack(alignment: .leading, spacing: 7) {
                // Текстовый поля
                Text(item.title ?? "").lineLimit(4).textTitle()  // Модификаторы стиля
                Text(item.description).lineLimit(4).subtextTitle()
                Text(item.publishedAt ?? "").smallTitle()
            }
        }.background(Color.white)  // Заливка
    }
}
