package ru.azharkova.newsappkmp.android

import ru.azharkova.newsappkmp.ui.IView
import ru.azharkova.newsappkmp.ui.Presenter

class NewsPresenter() : Presenter {

    override var IView: IView? = null
    override fun attach(IView: IView) {}

    override fun detach() {}

}