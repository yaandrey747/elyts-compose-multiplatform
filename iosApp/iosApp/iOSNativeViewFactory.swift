//
//  Untitled.swift
//  iosApp
//
//  Created by Андрей Ямщиков on 05.04.2025.
//

import ComposeApp
import Foundation
import SwiftUI
import UIKit

class iOSNativeViewFactory: MainNativeViewFactory {
    static var shared = iOSNativeViewFactory()

    func createButton(text: String) -> UIViewController {
        let swiftUiView = TabView {
            Text(text + "1")
            Text(text + "2")
            Text(text + "3")
            Text(text + "4")
        }.tabViewStyle(.page(indexDisplayMode: .always))

        return UIHostingController(rootView: swiftUiView)
    }

    func startLocation(onLocationListener: @escaping (String?) -> Void) {
        onLocationListener("Город демо")
    }
}
