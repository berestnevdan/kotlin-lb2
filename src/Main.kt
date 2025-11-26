//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите количество секунд:")
    val input = readLine()
    val seconds = input?.toLongOrNull()

    if (seconds == null || seconds < 0) {
        println("Некорректный ввод или отрицательное число.")
    } else {
        println(agoToText(seconds))
    }
}

fun agoToText(secondsAgo: Long): String {
    return when {
        secondsAgo <= 60 -> "был(а) только что"
        secondsAgo <= 60 * 60 -> minutesText(secondsAgo / 60)
        secondsAgo <= 24 * 60 * 60 -> hoursText(secondsAgo / 3600)
        secondsAgo <= 2 * 24 * 60 * 60 -> "вчера"
        secondsAgo <= 3 * 24 * 60 * 60 -> "позавчера"
        else -> "давно"
    }
}

// Вспомогательные функции для минут
fun minutesText(minutes: Long): String {
    return when (minutes) {
        1L -> "был(а) 1 минуту назад"
        in 2..4 -> "был(а) $minutes минуты назад"
        in 5..20 -> "был(а) $minutes минут назад"
        else -> {
            val lastDigit = minutes % 10
            when (lastDigit) {
                1L -> "был(а) $minutes минуту назад"
                in 2..4 -> "был(а) $minutes минуты назад"
                else -> "был(а) $minutes минут назад"
            }
        }
    }
}

// Вспомогательные функции для часов
fun hoursText(hours: Long): String {
    return when (hours) {
        1L -> "в сети 1 час назад"
        in 2..4 -> "в сети $hours часа назад"
        in 5..23 -> "в сети $hours часов назад"
        else -> "в сети $hours часов назад"
    }
}