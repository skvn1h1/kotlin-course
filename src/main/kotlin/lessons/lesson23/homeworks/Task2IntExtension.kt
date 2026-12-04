package lessons.lesson23.homeworks

/**
 * Задача 2. Расширение Int. Принимает функцию-расширение Int,
 * которая берёт строку и возвращает список строк. Возвращает этот список.
 */
fun Int.transformWords(transform: Int.(String) -> List<String>): List<String> {
    // Внутри transform доступны и this (число), и переданная строка
    return transform("Число $this")
}
