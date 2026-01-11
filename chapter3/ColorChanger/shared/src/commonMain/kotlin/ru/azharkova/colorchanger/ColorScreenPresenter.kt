package ru.azharkova.colorchanger

import ru.azharkova.colorchanger.data.Colors

class ColorScreenPresenter : IColorScreenPresenter{
    override var colorView: ISimpleColorView? = null

    private fun showColor(color: Colors) {
        colorView?.showColor(color)
    }

    override fun randomizeColor() {
        val colorCode = (0..2).random()
        val color = Colors.entries.find { it.color == colorCode}
        showColor(color ?: Colors.BLUE)
    }
}

interface IColorScreenPresenter {
    var colorView: ISimpleColorView?

    fun randomizeColor()
}