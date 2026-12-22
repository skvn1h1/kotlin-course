package lessons.lesson28.homeworks

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

const val EMPLOYEE_JSON_FILE = "cto.json"

fun main() {
    println("--- Задания 1 и 2 ---")
    val cto = createWorkGroup()
    println("CTO: ${cto.name}, подчинённых: ${cto.subordinates.size}")

    println("--- Задание 3 ---")
    serializeCtoToFile(cto)

    println("--- Задание 4 ---")
    val deserializedCto = deserializeCtoFromFile()

    println("--- Задание 5 ---")
    printEmployeesGroupedByPosition(deserializedCto)
}

/**
 * Задание 2. Создаёт рабочую группу:
 * у CTO есть PM и CRM, у PM — два тимлида, у каждого тимлида — сотрудники его стека.
 */
fun createWorkGroup(): Employee {
    val frontendDeveloper1 = Employee(
        name = "Иван Соколов",
        isEmployed = true,
        birthDate = "1995-03-12",
        position = CharacterTypes.FRONTEND_DEV
    )
    val frontendDeveloper2 = Employee(
        name = "Мария Кузнецова",
        isEmployed = true,
        birthDate = "1997-07-24",
        position = CharacterTypes.FRONTEND_DEV
    )
    val uxUiDesigner = Employee(
        name = "Елена Морозова",
        isEmployed = true,
        birthDate = "1993-11-05",
        position = CharacterTypes.UX_UI
    )

    val backendDeveloper1 = Employee(
        name = "Алексей Волков",
        isEmployed = true,
        birthDate = "1992-01-18",
        position = CharacterTypes.BACKEND_DEV
    )
    val backendDeveloper2 = Employee(
        name = "Дмитрий Лебедев",
        isEmployed = true,
        birthDate = "1994-09-30",
        position = CharacterTypes.BACKEND_DEV
    )
    val qaEngineer = Employee(
        name = "Ольга Новикова",
        isEmployed = true,
        birthDate = "1996-04-22",
        position = CharacterTypes.QA
    )
    val sysadmin = Employee(
        name = "Сергей Орлов",
        isEmployed = true,
        birthDate = "1990-12-01",
        position = CharacterTypes.SYSADMIN
    )

    val frontendTeamLead = Employee(
        name = "Павел Козлов",
        isEmployed = true,
        birthDate = "1988-06-14",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(frontendDeveloper1, frontendDeveloper2, uxUiDesigner)
    )
    val backendTeamLead = Employee(
        name = "Роман Зайцев",
        isEmployed = true,
        birthDate = "1987-02-09",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(backendDeveloper1, backendDeveloper2, qaEngineer, sysadmin)
    )
    val projectManager = Employee(
        name = "Анна Петрова",
        isEmployed = true,
        birthDate = "1989-08-21",
        position = CharacterTypes.PM,
        subordinates = listOf(frontendTeamLead, backendTeamLead)
    )
    val crmManager = Employee(
        name = "Виктория Смирнова",
        isEmployed = true,
        birthDate = "1991-10-03",
        position = CharacterTypes.CRM
    )

    return Employee(
        name = "Игорь Иванов",
        isEmployed = true,
        birthDate = "1982-05-15",
        position = CharacterTypes.CTO,
        subordinates = listOf(projectManager, crmManager)
    )
}

/**
 * Задание 3. Сериализует CTO с pretty printing и записывает JSON в файл в корне проекта.
 */
fun serializeCtoToFile(cto: Employee) {
    val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()
    val json = gson.toJson(cto)
    val file = File(EMPLOYEE_JSON_FILE)
    file.writeText(json)
    println("JSON записан в файл: ${file.absolutePath}")
}

/**
 * Задание 4. Читает JSON из файла, десериализует его в Employee и печатает в консоль.
 */
fun deserializeCtoFromFile(fileName: String = EMPLOYEE_JSON_FILE): Employee {
    val json = File(fileName).readText()
    val gson = Gson()
    val cto = gson.fromJson(json, Employee::class.java)
    println(cto)
    return cto
}

/**
 * Задание 5. Рекурсивно собирает всех сотрудников в плоский список.
 */
fun collectAllEmployees(employee: Employee): List<Employee> {
    val allEmployees = mutableListOf(employee)
    employee.subordinates.forEach { subordinate ->
        allEmployees.addAll(collectAllEmployees(subordinate))
    }
    return allEmployees
}

/**
 * Задание 5. Группирует всех сотрудников по должности и печатает секции
 * с должностью и именами сотрудников через запятую.
 */
fun printEmployeesGroupedByPosition(cto: Employee) {
    val employeesByPosition = collectAllEmployees(cto).groupBy { it.position }

    employeesByPosition.forEach { (position, employees) ->
        println("$position: ${employees.joinToString(", ") { it.name }}")
    }
}
