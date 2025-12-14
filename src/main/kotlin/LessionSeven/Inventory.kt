package LessionSeven

class Inventory{

    val items: MutableList<Item> = mutableListOf()
    var maxWeight: Int = 50

    val currentWeight: Int
        get() = items.sumOf { item -> item.weight }

    fun addItem(item: Item) {
        if (currentWeight + item.weight > maxWeight) {
            println("Инвентарь полон")
            return
        }

        items.add(item)
        println("В инвентарь добавлен ${item.name}")
        println("Текущий вес: $currentWeight / $maxWeight")
    }

    fun removeItem(item: Item): Boolean {
        val removed = items.remove(item)

        if (removed) {
            println("Успешно удален ${item.name}")
        } else {
            println("Такого предмета у тебя нет")
        }
        return removed
    }

    fun printInventory() {
        println("=== Инвентарь ===")
        println("Максимальный вес: $maxWeight")

        if (items.isEmpty()) {
            println("Инвентарь пуст")
            return
        }

        for (item in items) {
            println(
                "Название: ${item.name} | Цена: ${item.price} | Описание: ${item.description} | Вес: ${item.weight}"
            )
        }
        println("Текущий вес: $currentWeight / $maxWeight")
    }
}
