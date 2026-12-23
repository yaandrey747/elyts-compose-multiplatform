package utils

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

object DateTimeUtils {

    const val DATE_FORMAT_SL = "dd/MM/yyyy"

    fun getDateFromMilliseconds(milliSeconds: Long): String {
        val instant = Instant.fromEpochMilliseconds(milliSeconds)
        val localDatetime = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val localDate = localDatetime.date
        return localDate.toString()
    }

    fun getCurrentTime(): Long {
        return Clock.System.now().toEpochMilliseconds()
    }

    fun convertSecondToTimeStr(seconds: Long): String {
        val time = Instant.fromEpochSeconds(seconds)
        return time.toLocalDateTime(TimeZone.currentSystemDefault()).let {
            when {
                it.minute == 0 -> "${it.second} сек"
                it.second == 0 -> "${it.minute} мин"
                else -> "${it.minute} мин ${it.second} сек"
            }
        }
    }
}