package ru.k.feature_chat.util

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.number

// TODO("move text to string resource")
fun LocalDateTime.formatForMessage(): String {
    val months = listOf(
        "января", "февраля", "марта", "апреля", "мая", "июня",
        "июля", "августа", "сентября", "октября", "ноября", "декабря",
    )

    val hour = this.hour.toString().padStart(2, '0')
    val minute = this.minute.toString().padStart(2, '0')
    val day = this.day
    val month = months[this.month.number - 1]
    val year = this.year

    return "$hour:$minute • $day $month $year"
}

fun parseDateTime(dateTimeString: String): LocalDateTime {
    val cleaned = dateTimeString
        .substringBefore("[")
        .substringBefore("+")
        .substringBefore("Z")
        .trim()

    return try {
        LocalDateTime.parse(cleaned)
    } catch (e: Exception) {
        e.printStackTrace()
        LocalDateTime(2026, 1, 1, 16, 13, 55)
    }
}
