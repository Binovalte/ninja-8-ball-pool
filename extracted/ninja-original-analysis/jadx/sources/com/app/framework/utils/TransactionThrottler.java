package com.app.framework.utils;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class TransactionThrottler {
    private static final int MAX_FAILURES_PER_WINDOW = 50;
    private static final String TAG = "TransactionThrottler";
    private static final long THROTTLE_DURATION_MS = 1000;
    private static final long WINDOW_DURATION_MS = 15000;
    private final AtomicInteger failureCount = new AtomicInteger(0);
    private final AtomicLong windowStartTime = new AtomicLong(0);
    private final AtomicLong lastThrottleTime = new AtomicLong(0);

    public int getFailureCount() {
        return this.failureCount.get();
    }

    public void recordFailure() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.windowStartTime.get();
        if (j == 0) {
            this.windowStartTime.set(jCurrentTimeMillis);
        }
        if (jCurrentTimeMillis - j > 15000) {
            this.failureCount.set(1);
            this.windowStartTime.set(jCurrentTimeMillis);
        } else {
            this.failureCount.incrementAndGet();
        }
        this.failureCount.get();
    }

    public void reset() {
        this.failureCount.set(0);
        this.windowStartTime.set(0L);
        this.lastThrottleTime.set(0L);
    }

    public boolean shouldThrottle() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.windowStartTime.get() > 15000) {
            this.failureCount.set(0);
            this.windowStartTime.set(jCurrentTimeMillis);
            return false;
        }
        if (jCurrentTimeMillis - this.lastThrottleTime.get() < 1000) {
            return true;
        }
        if (this.failureCount.get() < 50) {
            return false;
        }
        this.lastThrottleTime.set(jCurrentTimeMillis);
        this.failureCount.get();
        return true;
    }
}
