//
//  VM.swift
//  iosApp
//
//  Created by Anna Zharkova on 01.03.2025.
//  Copyright © 2025 orgName. All rights reserved.
//

import shared
import Foundation

class ContentVM : ObservableObject {
    @Published var text: String = ""
    
    func readFile() {
        MyLibraryUtilsKt.foo()
        let fileReader = FileReader()
        if let path = Bundle.main.path(forResource: "file", ofType: "txt") {
            let content = fileReader.readFile(path: path)
            print(content)
            text = content
        } else {
            print("File not found")
        }
    }

}
