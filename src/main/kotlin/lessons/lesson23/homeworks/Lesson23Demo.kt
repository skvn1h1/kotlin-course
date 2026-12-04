package lessons.lesson23.homeworks

fun main() {
    println("--- Задача 1 ---")
    val result = runFlaggedAction(true) { message -> println(message) }
    println("Возвращённое число: $result")

    println("--- Задача 2 ---")
    val words = 5.transformWords { text ->
        listOf(text, "Квадрат числа: ${this * this}")
    }
    println(words)

    println("--- Задача 3 ---")
    val length = "Kotlin".produceWith { length }
    println("Длина строки: $length")

    println("--- Задача 4 ---")
    val greeting = createGreeting("Мир")
    println(greeting())

    println("--- Задача 5 ---")
    val constant: (String) -> Int = 42.asStringFunction()
    println(constant("Эта строка не используется"))

    val text = "Функции высшего порядка могут принимать другие функции и возвращать их как результат"
    val palette = listOf(Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE, Colors.CYAN)

    println("--- Задача 6, цвет по характеристикам слова ---")
    text.colorizeWords(::colorByWordFeatures)

    println("--- Задача 6, цвета по кругу ---")
    text.colorizeWords(createCyclicColorizer(palette))

    println("--- Задача 6, цвета маятником ---")
    text.colorizeWords(createPendulumColorizer(palette))
}
