package lessons.lesson23.homeworks

/**
 * Задача 6.1. Цвет зависит от характеристик слова.
 * Проверки идут по порядку, срабатывает первая подходящая:
 * 1. начинается с большой буквы — красный
 * 2. длина меньше трёх символов — зелёный
 * 3. длина больше шести символов — жёлтый
 * 4. длина кратна двум — синий
 * 5. всем остальным — фиолетовый
 */
fun colorByWordFeatures(word: String): String {
    val color = when {
        word.isNotEmpty() && word[0].isUpperCase() -> Colors.RED
        word.length < 3 -> Colors.GREEN
        word.length > 6 -> Colors.YELLOW
        word.length % 2 == 0 -> Colors.BLUE
        else -> Colors.PURPLE
    }
    return word.colorize(color)
}

/**
 * Задача 6.2. Цвета выбираются по кругу: счётчик доходит до конца списка
 * и обнуляется.
 */
fun createCyclicColorizer(colors: List<String>): (String) -> String {
    var counter = 0

    return { word ->
        val color = colors[counter]
        counter = (counter + 1) % colors.size // после последнего цвета снова первый
        word.colorize(color)
    }
}

/**
 * Задача 6.3. Цвета выбираются "маятником": счётчик идёт вперёд,
 * на краю списка функция шага меняется на декремент, на нуле — снова на инкремент.
 */
fun createPendulumColorizer(colors: List<String>): (String) -> String {
    var counter = 0
    var counterStep: () -> Unit = { counter++ } // сначала шаг вперёд

    return { word ->
        val color = colors[counter]
        counterStep()

        if (counter > colors.lastIndex) {
            counter = colors.lastIndex - 1
            counterStep = { counter-- } // дошли до края — идём назад
        } else if (counter < 0) {
            counter = 1
            counterStep = { counter++ } // дошли до нуля — снова вперёд
        }

        word.colorize(color)
    }
}
