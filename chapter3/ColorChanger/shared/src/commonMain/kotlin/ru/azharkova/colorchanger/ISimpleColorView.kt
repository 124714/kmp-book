package ru.azharkova.colorchanger

import ru.azharkova.colorchanger.data.Colors

interface ISimpleColorView {

    var presenter: IColorScreenPresenter?

    fun showColor(color: Colors)
}