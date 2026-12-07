package lessons.lesson24.homeworks

fun main() {
    println("--- Задание 1 ---")
    val myFunction: () -> Unit = {
        val list = List(10_000_000) { (0..10_000).random() }
        list.sorted()
    }
    val spentTime = timeTracker(myFunction)
    println("Время выполнения: $spentTime мс")

    println("--- Задание 2 ---")
    val employee = createEmployeeWithApply()
    println("Имя: ${employee.name}")
    println("Возраст: ${employee.age}")
    println("Должность: ${employee.position}")
    println("Почта: ${employee.email}")
    println("Отдел: ${employee.department}")

    println("--- Задание 3 ---")
    val person = Person("Анна", 25).also {
        it.email = "anna@example.com"
        printPersonInfo(it)
    }

    println("--- Задание 4 ---")
    val employeeFromWith = convertToEmployeeWith(person, "Программист")
    println("${employeeFromWith.name}, ${employeeFromWith.age}, ${employeeFromWith.position}")

    println("--- Задание 5 ---")
    val employeeFromRun = convertToEmployeeRun(person, "Аналитик")
    println("${employeeFromRun.name}, ${employeeFromRun.age}, ${employeeFromRun.position}")

    println("--- Задание 6 ---")
    val employeeFromLet = person.toEmployee("Менеджер")
    println("${employeeFromLet?.name}, ${employeeFromLet?.age}, ${employeeFromLet?.position}")

    val nobody: Person? = null
    println("Из null получилось: ${nobody.toEmployee("Стажёр")}")
}
