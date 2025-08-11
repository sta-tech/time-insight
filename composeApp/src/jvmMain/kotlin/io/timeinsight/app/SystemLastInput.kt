package io.timeinsight.app

import com.sun.jna.Library
import com.sun.jna.Native
import java.time.LocalDateTime

object SystemLastInput {
    private interface ApplicationServices : Library {
        // CFTimeInterval CGEventSourceSecondsSinceLastEventType(CGEventSourceStateID sourceStateID, CGEventType eventType)
        fun CGEventSourceSecondsSinceLastEventType(sourceStateID: Int, eventType: Int): Double
    }

    // Lazy load macOS ApplicationServices. Returns null on non-macOS or if unavailable.
    private val appServices: ApplicationServices? by lazy {
        try {
            Native.load("ApplicationServices", ApplicationServices::class.java)
        } catch (_: Throwable) {
            null
        }
    }

    // Returns local time of the last user input system-wide
    fun lastInputTimeMillisOrNull(): LocalDateTime? {
        val lib = appServices ?: return null
        val kCGEventSourceStateCombinedSessionState = 0 // CGEventSourceStateID
        val kCGAnyInputEventType = -1 // CGEventType special constant

        val seconds: Double = try {
            lib.CGEventSourceSecondsSinceLastEventType(
                kCGEventSourceStateCombinedSessionState,
                kCGAnyInputEventType
            )
        } catch (_: Throwable) {
            return null
        }

        if (seconds.isNaN() || seconds.isInfinite() || seconds < 0) return null

        val now = LocalDateTime.now()
        val wholeSeconds = seconds.toLong()
        val fractionalNanos = ((seconds - wholeSeconds) * 1_000_000_000.0).toLong()

        val eventDateTime = now.minusSeconds(wholeSeconds).minusNanos(fractionalNanos)
        return eventDateTime
    }
}
