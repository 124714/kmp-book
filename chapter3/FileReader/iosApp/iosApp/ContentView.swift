import SwiftUI
import shared

struct ContentView: View {
    @ObservedObject var vm = ContentVM()
	let greet = Greeting().greet()

	var body: some View {
        Text(vm.text).onAppear {
            vm.readFile()
        }
	}
}

struct ContentView_Previews: PreviewProvider {
	static var previews: some View {
		ContentView()
	}
}
