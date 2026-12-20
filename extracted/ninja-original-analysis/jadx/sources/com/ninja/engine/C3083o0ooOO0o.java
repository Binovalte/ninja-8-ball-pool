package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0ooOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3083o0ooOO0o {
    public static /* synthetic */ int OooO00o(double d) {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
