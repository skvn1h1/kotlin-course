package lessons.lesson23.homeworks

/**
 * Задача 3. Расширяет первый дженерик. Принимает функцию-расширение T
 * без аргументов, возвращающую R, и возвращает результат этой функции.
 */
fun <T, R> T.produceWith(action: T.() -> R): R {
    return action()
}
