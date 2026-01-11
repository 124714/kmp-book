package ru.azharkova.newsappkmp.ui

interface Presenter {
    var IView: IView?

    fun attach(IView: IView)

    fun detach()
}

interface IView {
    var presenter: Presenter?
}

abstract class BasePresenter<T : IView>() {

    var view: T? = null

    fun attachView(view: T) {
        this.view = view
        //onViewAttached(view)
    }
}