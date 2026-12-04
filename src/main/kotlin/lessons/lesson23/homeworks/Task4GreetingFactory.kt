package lessons.lesson23.homeworks

/**
 * Задача 4. Принимает строку и возвращает функцию без аргументов,
 * которая возвращает строку.
 */
fun createGreeting(name: String): () -> String {
    return { "Привет, $name!" }
}
