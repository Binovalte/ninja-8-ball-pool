package com.ninja.engine;

import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0560Ep {
    public static final long OooO00o = 65536;

    @Nullable
    public static C0481Bp OooO0O0;
    public static long OooO0OO;

    public static void OooO00o(C0481Bp c0481Bp) {
        if (c0481Bp.OooO0o != null || c0481Bp.OooO0oO != null) {
            throw new IllegalArgumentException();
        }
        if (c0481Bp.OooO0Oo) {
            return;
        }
        synchronized (C0560Ep.class) {
            try {
                long j = OooO0OO;
                if (j + 8192 > 65536) {
                    return;
                }
                OooO0OO = j + 8192;
                c0481Bp.OooO0o = OooO0O0;
                c0481Bp.OooO0OO = 0;
                c0481Bp.OooO0O0 = 0;
                OooO0O0 = c0481Bp;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C0481Bp OooO0O0() {
        synchronized (C0560Ep.class) {
            try {
                C0481Bp c0481Bp = OooO0O0;
                if (c0481Bp == null) {
                    return new C0481Bp();
                }
                OooO0O0 = c0481Bp.OooO0o;
                c0481Bp.OooO0o = null;
                OooO0OO -= 8192;
                return c0481Bp;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
