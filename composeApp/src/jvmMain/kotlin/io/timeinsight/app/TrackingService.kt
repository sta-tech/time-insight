package io.timeinsight.app

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlin.time.Duration.Companion.seconds

class TrackingService(private val scope: CoroutineScope) {
    private var job: Job? = null

    fun start() {
        if (job?.isActive == true) return
        job = scope.startPeriodicFixedDelay(period = 2.seconds) {
            val lastInput = SystemLastInput.lastInputTimeMillisOrNull()
            println("Last input time: $lastInput")
        }
    }

    fun stop() {
        job?.cancel()
        job = null
    }
}