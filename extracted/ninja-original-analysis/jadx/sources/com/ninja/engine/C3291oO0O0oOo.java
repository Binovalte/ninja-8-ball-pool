package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3291oO0O0oOo implements InterfaceC3366oO0o0O0 {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOOoo;

    public C3291oO0O0oOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        this.OooOOoo = interfaceC3333oO0OoO;
    }

    @Override // com.ninja.engine.InterfaceC3366oO0o0O0
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO o000oOoO() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        return "CoroutineScope(coroutineContext=" + o000oOoO() + ')';
    }
}
