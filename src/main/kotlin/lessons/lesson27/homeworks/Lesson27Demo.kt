package lessons.lesson27.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

fun main() {
    println("--- Задание 1 ---")
    val currentInstant = Instant.now()
    println("Текущая метка времени: $currentInstant")

    println("--- Задание 2 ---")
    val birthday = LocalDate.of(1983, 10, 2)
    println("Дата рождения: $birthday")

    println("--- Задание 3 ---")
    val periodFromBirthdayToNow = Period.between(birthday, LocalDate.now())
    println("Количество лет: ${periodFromBirthdayToNow.years}")

    println("--- Задания 4 и 5 ---")
    val localDate = LocalDate.of(2024, 5, 20)
    val localTime = LocalTime.of(14, 30, 45)
    val localDateTime = LocalDateTime.of(2024, 5, 20, 14, 30, 45)
    val zonedDateTime = ZonedDateTime.of(
        2024, 5, 20, 14, 30, 45, 0,
        ZoneId.of("Europe/Moscow")
    )
    val offsetDateTime = OffsetDateTime.of(
        2024, 5, 20, 14, 30, 45, 0,
        ZoneOffset.of("+03:00")
    )
    val instant = Instant.parse("2024-05-20T11:30:45Z")

    val temporalObjects: List<Temporal> = listOf(
        localDate,
        localTime,
        localDateTime,
        zonedDateTime,
        offsetDateTime,
        instant
    )

    temporalObjects.forEach { temporal ->
        println("Объект: ${temporal::class.simpleName}")
        print("  Своё форматирование: ")
        printFormattedCustom(temporal)
        print("  ISO форматирование: ")
        printFormattedIso(temporal)
    }

    println("--- Задание 6 ---")
    LocalDate.of(1960, 6, 15).identifyGeneration()
    LocalDate.of(2005, 3, 10).identifyGeneration()
    LocalDate.of(1985, 8, 20).identifyGeneration()

    println("--- Задания 7–9 ---")
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val monthDayFormatter = DateTimeFormatter.ofPattern("dd.MM")

    println("2023: ${date2023.plusDays(10).format(monthDayFormatter)}")
    println("2024: ${date2024.plusDays(10).format(monthDayFormatter)}")
    println("Разница в том, что 2024 год високосный: в феврале 29 дней, поэтому даты отличаются на один день.")
}

private val customDateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
private val customTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
private val customDateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
private val customZonedFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z")
private val customOffsetFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss ZZZ")

/**
 * Задание 4. Выводит дату, время и часовой пояс в зависимости от типа Temporal,
 * используя собственные шаблоны форматирования.
 */
fun printFormattedCustom(temporal: Temporal) {
    val formatted = when (temporal) {
        is LocalDate -> temporal.format(customDateFormatter)
        is LocalTime -> temporal.format(customTimeFormatter)
        is LocalDateTime -> temporal.format(customDateTimeFormatter)
        is ZonedDateTime -> temporal.format(customZonedFormatter)
        is OffsetDateTime -> temporal.format(customOffsetFormatter)
        is Instant -> temporal.atZone(ZoneOffset.UTC).format(customZonedFormatter)
        else -> temporal.toString()
    }
    println(formatted)
}

/**
 * Задание 4. Выводит дату, время и часовой пояс в зависимости от типа Temporal,
 * используя стандартные ISO-форматтеры.
 */
fun printFormattedIso(temporal: Temporal) {
    val formatted = when (temporal) {
        is LocalDate -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE)
        is LocalTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_TIME)
        is LocalDateTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        is ZonedDateTime -> temporal.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)
        is OffsetDateTime -> temporal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        is Instant -> DateTimeFormatter.ISO_INSTANT.format(temporal)
        else -> temporal.toString()
    }
    println(formatted)
}

private val boomerStartDate = LocalDate.of(1946, 1, 1)
private val boomerEndDate = LocalDate.of(1964, 12, 31)
private val zoomerStartDate = LocalDate.of(1997, 1, 1)
private val zoomerEndDate = LocalDate.of(2012, 12, 31)

/**
 * Задание 6. Печатает поколение человека по дате рождения.
 */
fun LocalDate.identifyGeneration() {
    when {
        !isBefore(boomerStartDate) && !isAfter(boomerEndDate) -> println("Бумер")
        !isBefore(zoomerStartDate) && !isAfter(zoomerEndDate) -> println("Зумер")
        else -> println("Не определено")
    }
}
