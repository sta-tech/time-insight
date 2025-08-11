package io.timeinsight.app

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration

fun CoroutineScope.startPeriodicFixedDelay(
    period: Duration,
    initialDelay: Duration = Duration.ZERO,
    action: suspend () -> Unit
): Job = launch {
    if (initialDelay > Duration.ZERO) delay(initialDelay)
    while (isActive) {
        action()
        delay(period)
    }
}
