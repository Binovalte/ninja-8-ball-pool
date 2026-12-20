package com.ninja.engine;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1443cy {

    @InterfaceC1993ka
    public static final String OooO00o = "DefaultDispatcher";
    public static final int OooO0oO = 0;
    public static final int OooO0oo = 1;

    @InterfaceC4816oooOoo0
    public static final long OooO0O0 = C4990px.OooO0o0("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    @InterfaceC4816oooOoo0
    public static final int OooO0OO = C4990px.OooO0Oo("kotlinx.coroutines.scheduler.core.pool.size", C0555Ek.OooOo0(C2222nx.OooO00o(), 2), 1, 0, 8, null);

    @InterfaceC4816oooOoo0
    public static final int OooO0Oo = C4990px.OooO0Oo("kotlinx.coroutines.scheduler.max.pool.size", ExecutorC3363oO0o000o.Oooo0oO, 0, ExecutorC3363oO0o000o.Oooo0oO, 4, null);

    @InterfaceC4816oooOoo0
    public static final long OooO0o0 = TimeUnit.SECONDS.toNanos(C4990px.OooO0o0("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static AbstractC0505Co OooO0o = S8.OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Rx OooO = new Sx(0);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Rx OooOO0 = new Sx(1);

    public static final boolean OooO00o(@InterfaceC1993ka Qx qx) {
        return qx.OooOo00.Ooooo0o() == 1;
    }
}
