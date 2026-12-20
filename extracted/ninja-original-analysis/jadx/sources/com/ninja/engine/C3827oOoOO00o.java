package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoOO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3827oOoOO00o {
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final long OooO0o = 9223372036854L;
    public static final long OooO0o0 = 1000000;
    public static final long OooO0oO = 4611686018427387903L;

    @InterfaceC1993ka
    public static final C1514dx OooO00o = new C1514dx("REMOVED_TASK");

    @InterfaceC1993ka
    public static final C1514dx OooO0oo = new C1514dx("CLOSED_EMPTY");

    public static final long OooO0OO(long j) {
        return j / OooO0o0;
    }

    public static final long OooO0Oo(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= OooO0o) {
            return Long.MAX_VALUE;
        }
        return OooO0o0 * j;
    }

    public static /* synthetic */ void OooO0o() {
    }

    public static /* synthetic */ void OooO0o0() {
    }
}
