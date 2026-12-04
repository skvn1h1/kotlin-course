package lessons.lesson23.homeworks

/**
 * Задача 6. Печатает слова строки, разбитые по пробелу.
 * Цвет каждого слова выбирает переданная функция colorizer.
 */
fun String.colorizeWords(colorizer: (String) -> String) {
    val words = split(" ").filter { it.isNotEmpty() }

    for (word in words) {
        print(colorizer(word))
        print(" ")
    }
    println()
}
