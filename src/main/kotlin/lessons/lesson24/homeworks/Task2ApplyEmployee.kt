package lessons.lesson24.homeworks

/**
 * Задание 2. Создаёт Employee и с помощью apply заполняет email и department.
 */
fun createEmployeeWithApply(): Employee {
    return Employee("Иван", 30, "Программист").apply {
        email = "ivan@example.com"
        department = "Разработка"
    }
}
