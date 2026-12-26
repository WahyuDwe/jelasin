package com.dwe.jelasin.core.data

import kotlin.time.Clock
import kotlin.time.Instant

internal class FakeClock(var nowMillis: Long) : Clock {
    override fun now(): Instant = Instant.fromEpochMilliseconds(nowMillis)
}