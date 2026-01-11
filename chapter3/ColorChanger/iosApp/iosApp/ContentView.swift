import SwiftUI
import shared

struct ContentView: View {
    @ObservedObject var viewModel: ContentViewModel = .init()
    
	var body: some View {
        VStack(alignment: .center) {
            Text("Press for color")
            Button(action: {
                self.viewModel.presenter?.randomizeColor()
            }) {
                Text("Change color")
            }
        }.padding(10)
            .frame(
                  minWidth: 0,
                  maxWidth: .infinity,
                  minHeight: 0,
                  maxHeight: .infinity,
                  alignment: .center
                )
            .background(viewModel.color)
            .onAppear {
                viewModel.setup()
            }
	}
    
    
}

class ContentViewModel: ObservableObject, ISimpleColorView {
    
    var presenter: (any IColorScreenPresenter)?
    
    @Published var color: Color = .clear
    
    func setup() {
        self.presenter = ColorScreenPresenter()
        self.presenter?.colorView = self
    }
    
    func showColor(color: Colors) {
        self.color = color.toColor()
    }
}

struct ContentView_Previews: PreviewProvider {
	static var previews: some View {
		ContentView()
	}
}
