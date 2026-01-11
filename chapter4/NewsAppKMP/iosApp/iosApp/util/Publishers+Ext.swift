//
//  Publishers+Ext.swift
//  iosApp
//
//  Created by Anna Zharkova on 31.08.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import Foundation
import SwiftUI
import Combine
import shared

extension Publishers {
    static func createPublisher<T>(
        wrapper: AnyFlow<T>) -> AnyPublisher<T?, Error> {
            var job: shared.Cancellable? = nil //Kotlinx_coroutines_coreJob? = nil
            return Deferred {
                Future { promise in
                    job = wrapper.collect(onEach: { value
                        in promise(.success(value))
                    }, onCompletion: { error in promise(.failure( CustomError(error: error)))
                    })
                }.handleEvents( receiveCancel:
                                    {
                    job?.cancel()
                })
            }.eraseToAnyPublisher()
        }
}
