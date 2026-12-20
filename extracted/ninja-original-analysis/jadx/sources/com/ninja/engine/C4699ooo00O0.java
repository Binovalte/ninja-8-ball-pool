package com.ninja.engine;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.ninja.engine.ooo00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4699ooo00O0 {
    public static final double OooO00o = 1.0d / Math.pow(10.0d, 6.0d);

    public static double OooO00o(long j) {
        return (OooO0O0() - j) * OooO00o;
    }

    @TargetApi(17)
    public static long OooO0O0() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
