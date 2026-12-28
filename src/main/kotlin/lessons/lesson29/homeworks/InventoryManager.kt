package lessons.lesson29.homeworks

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Метод возвращает количество инвентаря. Если наименования нет, возвращает 0
     */
    fun getItemCount(itemName: String): Int {
        return items[itemName] ?: 0
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     * @throws IllegalArgumentException если количество не положительное
     */
    fun addItem(itemName: String, quantity: Int) {
        require(quantity > 0) { "Количество инвентаря должно быть положительным" }
        checkCapacity(quantity)
        items[itemName] = (items[itemName] ?: 0) + quantity
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        if (quantity <= 0) {
            return false
        }

        val currentQuantity = items[itemName] ?: return false
        if (quantity > currentQuantity) {
            return false
        }

        val remainingQuantity = currentQuantity - quantity
        if (remainingQuantity == 0) {
            items.remove(itemName)
        } else {
            items[itemName] = remainingQuantity
        }
        return true
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}
