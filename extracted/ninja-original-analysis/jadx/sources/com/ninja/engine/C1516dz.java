package com.ninja.engine;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1516dz {
    @InterfaceC1993ka
    @oOO0O0O0
    public static final AbstractC3848oOoOOOoO OooO0O0(final int i, @InterfaceC1993ka final String str) {
        if (i >= 1) {
            final AtomicInteger atomicInteger = new AtomicInteger();
            return C3851oOoOOo0.OooO0Oo(Executors.newScheduledThreadPool(i, new ThreadFactory() { // from class: com.ninja.engine.cz
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return C1516dz.OooO0OO(i, str, atomicInteger, runnable);
                }
            }));
        }
        throw new IllegalArgumentException(("Expected at least one thread, but " + i + " specified").toString());
    }

    public static final Thread OooO0OO(int i, String str, AtomicInteger atomicInteger, Runnable runnable) {
        if (i != 1) {
            str = str + '-' + atomicInteger.incrementAndGet();
        }
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(true);
        return thread;
    }

    @InterfaceC1993ka
    @oOO0O0O0
    public static final AbstractC3848oOoOOOoO OooO0Oo(@InterfaceC1993ka String str) {
        return OooO0O0(1, str);
    }
}
