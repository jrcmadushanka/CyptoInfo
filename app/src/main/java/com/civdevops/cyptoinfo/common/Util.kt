package com.civdevops.cyptoinfo.common

import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

fun formatDate(date: String, pattern: String): String {
    val parsedDate = ZonedDateTime.parse(date)
    val dateFormatter = DateTimeFormatter.ofPattern(pattern)

    return parsedDate.format(dateFormatter)
}