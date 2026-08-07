package com.muntazir.bridgelink.core

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Lightweight timestamp formatting for list rows and chat bubbles.
 */
object TimeFormat {

    fun clockTime(timestamp: Long): String =
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(timestamp))

    /** Telegram-style: time today, weekday this week, short date otherwise. */
    fun conversationTime(timestamp: Long, now: Long = System.currentTimeMillis()): String {
        val calendar = Calendar.getInstance().apply { timeInMillis = timestamp }
        val today = Calendar.getInstance().apply { timeInMillis = now }
        val sameDay = calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
            calendar.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)
        return when {
            sameDay -> clockTime(timestamp)
            now - timestamp < TimeUnit.DAYS.toMillis(7) ->
                SimpleDateFormat("EEE", Locale.getDefault()).format(Date(timestamp))

            else -> SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(timestamp))
        }
    }

    fun lastSeen(timestamp: Long, now: Long = System.currentTimeMillis()): String {
        val minutes = TimeUnit.MILLISECONDS.toMinutes(now - timestamp)
        return when {
            minutes < 1 -> "last seen just now"
            minutes < 60 -> "last seen $minutes min ago"
            minutes < 60 * 24 -> "last seen ${TimeUnit.MINUTES.toHours(minutes)} h ago"
            else -> "last seen ${conversationTime(timestamp, now)}"
        }
    }

    fun uptime(totalSeconds: Long): String {
        val days = TimeUnit.SECONDS.toDays(totalSeconds)
        val hours = TimeUnit.SECONDS.toHours(totalSeconds) % 24
        val minutes = TimeUnit.SECONDS.toMinutes(totalSeconds) % 60
        return when {
            days > 0 -> "${days}d ${hours}h ${minutes}m"
            hours > 0 -> "${hours}h ${minutes}m"
            else -> "${minutes}m"
        }
    }
}
