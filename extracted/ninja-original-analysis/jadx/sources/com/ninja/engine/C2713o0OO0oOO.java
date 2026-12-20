package com.ninja.engine;

import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2713o0OO0oOO implements O000OO0 {
    public static final int OooO0o = 1000000000;
    public static final long OooO0o0 = 1000000000000L;
    public static final int OooO0oO = 1000000;
    public static final int OooO0oo = 1000;

    @Override // com.ninja.engine.O000OO0
    @InterfaceC1485da
    public String OooO00o(float f) {
        if (f >= 1.0E12f) {
            return String.format(Locale.US, "%.1fT", Float.valueOf(f / 1.0E12f));
        }
        if (f >= 1.0E9f) {
            return String.format(Locale.US, "%.1fB", Float.valueOf(f / 1.0E9f));
        }
        if (f >= 1000000.0f) {
            return String.format(Locale.US, "%.1fM", Float.valueOf(f / 1000000.0f));
        }
        return f >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f));
    }
}
