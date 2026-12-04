package lessons.lesson23.homeworks

/**
 * Задача 1. Принимает булево значение и функцию (String) -> Unit,
 * возвращает целое число.
 */
fun runFlaggedAction(flag: Boolean, action: (String) -> Unit): Int {
    return if (flag) {
        action("Действие выполнено")
        1
    } else {
        action("Действие пропущено")
        0
    }
}
