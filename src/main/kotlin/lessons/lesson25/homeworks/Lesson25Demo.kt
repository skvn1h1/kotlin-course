package lessons.lesson25.homeworks

import java.io.File

fun main() {
    println("--- Задание 1 ---")
    task1()

    println("--- Задание 2 ---")
    task2()

    println("--- Задание 3 ---")
    task3()

    println("--- Задание 4 ---")
    task4()

    println("--- Задание 5 ---")
    task5()

    println("--- Задание 6 ---")
    task6()

    println("--- Задание 7 ---")
    task7()

    println("--- Задание 8 ---")
    task8()
}

/**
 * Задание 1. Создаёт файл и записывает в него строку, используя scope-функции
 * без создания отдельной переменной для File.
 */
fun task1() {
    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()
        writeText("Hello, Kotlin!")
    }.also { file ->
        if (file.exists()) {
            println("Файл существует: ${file.path}")
        } else {
            println("Файл не найден")
        }
    }
}

/**
 * Задание 2. Создаёт директорию, проверяет, что это директория,
 * и выводит её абсолютный путь.
 */
fun task2() {
    File("workspace/task2/testDir").apply {
        mkdirs()
    }.also { directory ->
        println("Это директория: ${directory.isDirectory}")
        println("Абсолютный путь: ${directory.absolutePath}")
    }
}

/**
 * Задание 3. Создаёт структуру директорий с помощью scope-функций и resolve
 * и проверяет наличие вложенных поддиректорий.
 */
fun task3() {
    File("workspace/task3/structure").apply {
        mkdirs()

        resolve("myDir").apply {
            mkdirs()
            resolve("subDir1").mkdirs()
            resolve("subDir2").mkdirs()

            println("myDir содержит subDir1: ${resolve("subDir1").isDirectory}")
            println("myDir содержит subDir2: ${resolve("subDir2").isDirectory}")
            println("Содержимое myDir: ${listFiles()?.map { it.name }}")
        }
    }
}

/**
 * Задание 4. Создаёт вложенные файлы и директории, затем удаляет
 * всю директорию task4 вместе с содержимым.
 */
fun task4() {
    File("workspace/task4/temp").apply {
        mkdirs()
        resolve("dir1/nested").mkdirs()
        resolve("dir1/nested/file1.txt").writeText("Вложенный файл")
        resolve("dir1/file2.txt").writeText("Ещё один файл")
        resolve("file3.txt").writeText("Файл в temp")
    }

    if (File("workspace/task4").deleteRecursively()) {
        println("Директория task4 и всё её содержимое удалены")
    } else {
        println("Не удалось удалить директорию task4")
    }
}

/**
 * Задание 5. Записывает параметры в формате ключ=значение,
 * читает файл и выводит только значения.
 */
fun task5() {
    File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            host=localhost
            port=8080
            user=admin
            """.trimIndent()
        )
    }.also { file ->
        println("Значения параметров:")
        file.readLines()
            .filter { it.isNotBlank() }
            .forEach { line -> println(line.substringAfter("=")) }
    }
}

/**
 * Задание 6. Обходит все вложенные директории workspace
 * и выводит сначала пути директорий, а затем пути файлов.
 */
fun task6() {
    val workspace = File("workspace")
    val allEntries = workspace.walk().toList()

    println("Директории:")
    allEntries
        .filter { it.isDirectory && it != workspace }
        .forEach { println(it.path) }

    println("Файлы:")
    allEntries
        .filter { it.isFile }
        .forEach { println(it.path) }
}

/**
 * Задание 7. Проверяет наличие readme.md, создаёт его при отсутствии
 * и проверяет записанный текст.
 */
fun task7() {
    File("workspace/task7/docs").apply {
        mkdirs()

        val readme = resolve("readme.md")
        if (!readme.exists()) {
            readme.writeText("This is a README file.")
            println("Файл readme.md создан")
        } else {
            println("Файл readme.md уже существует")
        }

        val text = readme.readText()
        println("Текст в файле: $text")
        if (text == "This is a README file.") {
            println("Текст проверен успешно")
        } else {
            println("Текст не совпадает")
        }
    }
}

/**
 * Задание 8. Создаёт файлы в data, а затем копирует их в backup,
 * сохраняя структуру директорий через relativeTo и resolve.
 */
fun task8() {
    val dataDir = File("workspace/task8/data")
    val backupDir = File("workspace/task8/backup")

    val relativePaths = listOf(
        "1/4/prod/data14.mysql",
        "2/3/prod/data23.mysql",
        "5/2/prod/data52.mysql"
    )

    relativePaths.forEach { path ->
        dataDir.resolve(path).apply {
            parentFile.mkdirs()
            writeText("-- Содержимое файла $name")
        }
    }

    backupDir.mkdirs()

    dataDir.walk()
        .filter { it.isFile }
        .forEach { source ->
            val relativePath = source.relativeTo(dataDir)
            val destination = backupDir.resolve(relativePath)
            destination.parentFile.mkdirs()
            source.copyTo(destination, overwrite = true)
            println("Скопирован: ${relativePath.path}")
        }
}
