package lessons.lesson24.homeworks

/**
 * Задание 4. Превращает Person в Employee с помощью with.
 * Возвращает новый объект Employee.
 */
fun convertToEmployeeWith(person: Person, position: String): Employee {
    return with(person) {
        Employee(name, age, position)
    }
}
