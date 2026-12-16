package com.josephpconley.ptsettracker

import org.junit.Assert.assertEquals
import org.junit.Test

class TimeFormatTest {
    @Test fun zero() = assertEquals("0:00.0", formatElapsed(0))
    @Test fun truncatesToTenths() = assertEquals("0:07.3", formatElapsed(7_399))
    @Test fun rollsOverMinutes() = assertEquals("1:05.0", formatElapsed(65_000))
    @Test fun negativeClampsToZero() = assertEquals("0:00.0", formatElapsed(-5))
}
