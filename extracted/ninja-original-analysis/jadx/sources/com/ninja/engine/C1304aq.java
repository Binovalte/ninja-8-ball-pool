package com.ninja.engine;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1304aq {
    public static final /* synthetic */ AtomicLongFieldUpdater OooO00o = AtomicLongFieldUpdater.newUpdater(C1304aq.class, "number");

    @InterfaceC1993ka
    private volatile /* synthetic */ long number = 1;

    public final long OooO00o() {
        return OooO00o.incrementAndGet(this);
    }
}
