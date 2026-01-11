//
//  Observer.swift
//  iosApp
//
//  Created by Anna Zharkova on 06.07.2025.
//  Copyright © 2025 orgName. All rights reserved.
//
import Foundation
import shared

// Объявление псевдонима типа
typealias Collector = Kotlinx_coroutines_coreFlowCollector

// Собственно класс-обертка для подписки
class Observer: Collector {
    
    let callback: (Any?) -> Void
    
    init(callback: @escaping (Any?) -> Void) {
        self.callback = callback
    }
    
    func emit(value: Any?, completionHandler: @escaping ((any Error)?) -> Void) {
        // Передаем значение в callback
        callback(value)
        // Завершаем выполнение
        completionHandler(nil)
    }
}
