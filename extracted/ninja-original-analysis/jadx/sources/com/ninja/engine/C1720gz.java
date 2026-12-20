package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.gz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1720gz {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC3333oO0OoO OooO00o;

    @InterfaceC1993ka
    public final Object[] OooO0O0;

    @InterfaceC1993ka
    public final Vy<Object>[] OooO0OO;
    public int OooO0Oo;

    public C1720gz(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i) {
        this.OooO00o = interfaceC3333oO0OoO;
        this.OooO0O0 = new Object[i];
        this.OooO0OO = new Vy[i];
    }

    public final void OooO00o(@InterfaceC1993ka Vy<?> vy, @InterfaceC0687Ja Object obj) {
        Object[] objArr = this.OooO0O0;
        int i = this.OooO0Oo;
        objArr[i] = obj;
        Vy<Object>[] vyArr = this.OooO0OO;
        this.OooO0Oo = i + 1;
        vyArr[i] = vy;
    }

    public final void OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        int length = this.OooO0OO.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            Vy<Object> vy = this.OooO0OO[length];
            C4897ooooo0.OooOOO0(vy);
            vy.o00000oo(interfaceC3333oO0OoO, this.OooO0O0[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
