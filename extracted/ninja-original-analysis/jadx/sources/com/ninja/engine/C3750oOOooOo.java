package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.oOOooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public final class C3750oOOooOo implements InterfaceC3333oO0OoO, Serializable {

    @InterfaceC1993ka
    public static final C3750oOOooOo OooOOoo = new C3750oOOooOo();
    public static final long OooOo00 = 0;

    private final Object OooO0o() {
        return OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    public <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        return r;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        return interfaceC3333oO0OoO;
    }

    public int hashCode() {
        return 0;
    }

    @InterfaceC1993ka
    public String toString() {
        return "EmptyCoroutineContext";
    }
}
