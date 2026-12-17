package lessons.lesson26.homeworks

fun main() {
    println("--- Задание 1 ---")
    println("Статусы теста: ${TestStatus.entries}")
    println("Типы недвижимости:")
    RealEstateType.entries.forEach { type ->
        println("${type.name} -> ${type.title}")
    }
    println("Планеты:")
    Planet.entries.forEach { planet ->
        println("${planet.title}: ${planet.distanceToSun} а.е., вес ${planet.weight} кг")
    }

    println("--- Задание 2 ---")
    printRealEstateTypes()

    println("--- Задание 3 ---")
    println("Успешный тест: ${runTest { val result = 2 + 2 }}")
    println("Тест с AssertionError: ${runTest { throw AssertionError("Проверка не пройдена") }}")
    println("Тест с другим исключением: ${runTest { throw IllegalStateException("Непредвиденная ошибка") }}")

    println("--- Задание 4 ---")
    println("Ближайшая к Солнцу планета: ${findPlanet { it.distanceToSun < 1.0 }.title}")
    println("Самая тяжёлая планета: ${findPlanet { it.weight > 1.0e27 }.title}")

    try {
        findPlanet { it.distanceToSun > 100.0 }
    } catch (e: IllegalArgumentException) {
        println("Исключение: ${e.message}")
    }

    println("--- Дополнительное задание 1: Светофор ---")
    startTrafficLight()
}

enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED
}

enum class RealEstateType(val title: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    ROOM("Комната"),
    STUDIO("Студия")
}

enum class Planet(
    val title: String,
    val distanceToSun: Double,
    val weight: Double
) {
    MERCURY("Меркурий", 0.39, 3.301e23),
    VENUS("Венера", 0.72, 4.867e24),
    EARTH("Земля", 1.0, 5.972e24),
    MARS("Марс", 1.52, 6.39e23),
    JUPITER("Юпитер", 5.20, 1.898e27),
    SATURN("Сатурн", 9.58, 5.683e26),
    URANUS("Уран", 19.2, 8.681e25),
    NEPTUNE("Нептун", 30.05, 1.024e26)
}

/**
 * Задание 2. Выводит человекочитаемые названия типов недвижимости
 * в порядке возрастания длины имени enum-константы.
 */
fun printRealEstateTypes() {
    RealEstateType.entries
        .sortedBy { it.name.length }
        .forEach { type -> println(type.title) }
}

/**
 * Задание 3. Запускает тест и возвращает его статус:
 * PASSED — без исключений, FAILED — AssertionError, BROKEN — другое исключение.
 */
fun runTest(block: () -> Unit): TestStatus {
    return try {
        block()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Exception) {
        TestStatus.BROKEN
    }
}

/**
 * Задание 4. Возвращает первую планету, подходящую под условие фильтра,
 * или выбрасывает исключение, если подходящих планет нет.
 */
fun findPlanet(filter: (Planet) -> Boolean): Planet {
    val filteredPlanets = Planet.entries.filter(filter)
    return filteredPlanets.firstOrNull()
        ?: throw IllegalArgumentException("Нет планеты, подходящей под условие")
}

enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000),
    YELLOW(Colors.YELLOW_COLOR, 2000),
    GREEN(Colors.GREEN_COLOR, 3000, 4)
}

// Функция для отображения сигнала
fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value) // Выводим сигнал с возвратом каретки
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

/**
 * Дополнительное задание 1. Бесконечно показывает сигналы светофора:
 * красный, жёлтый, зелёный и мигающий зелёный.
 */
fun startTrafficLight() {
    while (true) {
        TrafficLightSignal.entries.forEach { signal ->
            showSignal(signal)
            clear()

            signal.blinkTimes?.let { times ->
                repeat(times) {
                    showSignal(signal, 300)
                    clear()
                }
            }
        }
    }
}
