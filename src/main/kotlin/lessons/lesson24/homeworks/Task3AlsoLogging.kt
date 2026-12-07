package lessons.lesson24.homeworks

/**
 * Задание 3. Печатает данные о Person в отформатированном виде.
 * Внутри with поля доступны напрямую, без имени переменной.
 */
fun printPersonInfo(person: Person) {
    with(person) {
        println("===== Данные о человеке =====")
        println("Имя:     $name")
        println("Возраст: $age")
        println("Почта:   ${if (email.isEmpty()) "не указана" else email}")
        println("=============================")
    }
}
