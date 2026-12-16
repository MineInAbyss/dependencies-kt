package com.mineinabyss.dependencies

import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ConcurrentResolution {
    @Test
    fun `factory can be resolved on another thread while one thread is inside it`() {
        val entered = CountDownLatch(1)
        val release = CountDownLatch(1)
        var blockOnce = true
        val di = DI {
            factory<String> {
                if (blockOnce) {
                    blockOnce = false
                    entered.countDown()
                    release.await(5, TimeUnit.SECONDS)
                }
                "value"
            }
        }

        var otherThreadError: Throwable? = null
        val other = thread {
            runCatching { di.get<String>() }.onFailure { otherThreadError = it }
        }
        entered.await(5, TimeUnit.SECONDS)

        try {
            assertEquals("value", di.get<String>())
        } finally {
            release.countDown()
            other.join()
        }
        assertNull(otherThreadError)
    }
}
