//
//  AboutDeviceScreen.swift
//  iosApp
//
//  Created by Omkar on 20/02/26.
//

import SwiftUI

struct AboutDeviceScreen : View {
    var body: some View {
        NavigationStack{
            AboutDeviceListView().navigationTitle("About Device")
        }
    }
}

#Preview {
    AboutDeviceScreen()
}
