//
//  Services+Ext.swift
//  iosApp
//
//  Created by Anna Zharkova on 31.08.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import Foundation
import SwiftUI
import Combine
import shared


extension NewsService {
    func getNewsList()-> AnyPublisher<[NewsItem], Error> {
        return Deferred {
            Future { promise in
                self.getNewsList { response, error in
                    if let data = response?.content?.articles {
                        promise(.success(data))
                        if let error = response?.errorResponse {
                            promise(.failure(CustomError(error: error.message)))
                        }
                        if let error = error {
                            promise(.failure(error))
                        }
                    }
                }
            }
        }.eraseToAnyPublisher()
    }
}


