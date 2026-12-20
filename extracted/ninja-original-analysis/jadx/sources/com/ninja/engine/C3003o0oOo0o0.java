package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3003o0oOo0o0 {
    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC2792o0Oo0OOO<E> OooO00o(int i) {
        if (i == -2) {
            return new C2554o00ooO0(InterfaceC2944o0o0OoO.OooO0O0.OooO00o());
        }
        if (i == -1) {
            return new C3230oO00o0o0();
        }
        if (i == 0) {
            throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
        }
        if (i != Integer.MAX_VALUE) {
            return new C2554o00ooO0(i);
        }
        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
    }
}
