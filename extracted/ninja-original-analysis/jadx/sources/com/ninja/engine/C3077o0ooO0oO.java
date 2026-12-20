package com.ninja.engine;

import java.io.Closeable;

/* JADX INFO: renamed from: com.ninja.engine.o0ooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3077o0ooO0oO implements Closeable, InterfaceC3366oO0o0O0 {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOOoo;

    public C3077o0ooO0oO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        this.OooOOoo = interfaceC3333oO0OoO;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C4778oooOOO00.OooO(o000oOoO(), null, 1, null);
    }

    @Override // com.ninja.engine.InterfaceC3366oO0o0O0
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO o000oOoO() {
        return this.OooOOoo;
    }
}
