//
//  ColorExt.swift
//  iosApp
//
//  Created by Anna Zharkova on 02.03.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import shared
import SwiftUI

extension Colors {
    
    func toColor() -> Color {
        switch self {
        case .blue:
            return .blue
        case .red:
            return .red
        case .green:
            return .green
        default:
            return .clear
        }
    }
}
