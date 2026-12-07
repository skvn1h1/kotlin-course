package lessons.lesson24.homeworks

/**
 * Задание 5. То же преобразование, что и в задании 4, но через run.
 */
fun convertToEmployeeRun(person: Person, position: String): Employee {
    return person.run {
        Employee(name, age, position)
    }
}
