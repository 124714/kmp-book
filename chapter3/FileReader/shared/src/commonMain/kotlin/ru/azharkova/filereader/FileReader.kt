package ru.azharkova.filereader

expect class FileReader constructor(){
    fun readFile(path: String): String
}