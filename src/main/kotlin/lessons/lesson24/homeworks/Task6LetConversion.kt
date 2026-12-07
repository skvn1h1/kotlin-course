package lessons.lesson24.homeworks

/**
 * Задание 6. Безопасное преобразование: если Person равен null,
 * let не выполняется и функция возвращает null.
 */
fun Person?.toEmployee(position: String): Employee? {
    return this?.let { person ->
        Employee(person.name, person.age, position)
    }
}
