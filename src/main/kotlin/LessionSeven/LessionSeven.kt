package LessionSeven

class Player(
    val name: String
) {
    val inventory = Inventory()
}

fun main() {
    val player = Player("Oleg")

    val sword = Item(
        id = 1,
        name = "Ну меч",
        description = "Надежный б**ть как договорнячок",
        price = 20,
        weight = 10
    )

    val potion = Item(
        id = 2,
        name = "Хилка",
        description = "Дает 15 хп",
        price = 35,
        weight = 5
    )

    player.inventory.addItem(sword)
    player.inventory.addItem(sword)
    player.inventory.addItem(sword)
    player.inventory.removeItem(sword)
    player.inventory.addItem(potion)
    player.inventory.printInventory()
    println("Текущий вес инвентаря игрока: ${player.inventory.currentWeight}")
}
