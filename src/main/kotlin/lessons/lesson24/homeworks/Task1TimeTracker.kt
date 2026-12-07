package lessons.lesson24.homeworks

/**
 * Задание 1. Измеряет время выполнения переданной функции
 * и возвращает его в миллисекундах.
 */
fun timeTracker(block: () -> Unit): Long {
    val start = System.currentTimeMillis()
    block()
    val end = System.currentTimeMillis()
    return end - start
}
