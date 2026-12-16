package com.josephpconley.ptsettracker

/** Formats elapsed milliseconds as m:ss.t (e.g. 0:07.3, 12:04.0). */
fun formatElapsed(millis: Long): String {
    val tenths = millis.coerceAtLeast(0) / 100
    val minutes = tenths / 600
    val seconds = (tenths / 10) % 60
    return "%d:%02d.%d".format(minutes, seconds, tenths % 10)
}
