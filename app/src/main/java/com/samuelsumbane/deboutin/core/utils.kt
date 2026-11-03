package com.samuelsumbane.deboutin.core

import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import java.text.NumberFormat
import java.util.Locale


fun convertLongToDateTimeString(long: Long): String {
    val instant = Instant.fromEpochMilliseconds(long)
    val localDate = instant.toLocalDateTime(TimeZone.currentSystemDefault()).date
    val time = instant.toLocalDateTime(TimeZone.currentSystemDefault()).time
    return "%02d/%02d/%04d %02d:%02d".format(localDate.dayOfMonth, localDate.monthNumber, localDate.year, time.hour, time.minute)
}

fun Double.moneyFormat(): String {
    /*val splitedAmount = this.toString().split(".")
    val rightValue = splitedAmount.first()
    val leftValue = splitedAmount.last().take(2)
    return "${rightValue}.$leftValue"*/

    val f = NumberFormat.getNumberInstance(Locale("en")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }
    return "${f.format(this)}"
}