//
//  CustomError.swift
//  iosApp
//
//  Created by Anna Zharkova on 31.08.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import Foundation
import shared

class CustomError : Error {
    var message: String
    
    init(message: String) {
        self.message = message
    }
    
    init(error: Error) {
        self.message = error.localizedDescription
    }
    
    init(error: KotlinThrowable?){
        self.message = error?.message ?? "error"
    }
}
