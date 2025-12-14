package LessionSeven

// пакет лессион7 - объявление пакета (сборка файлов в 1 папку)

data class Item( //по умолчанию формирует готовые методы работы с классом
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val weight: Int


) // {} не пишутся, ведь класс не содержит методов