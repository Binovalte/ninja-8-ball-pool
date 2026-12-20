package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "TimingKt")
public final class Nz {
    public static final long OooO00o(@InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        long jNanoTime = System.nanoTime();
        interfaceC4236oo0OO00o.OooOO0O();
        return System.nanoTime() - jNanoTime;
    }

    public static final long OooO0O0(@InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        interfaceC4236oo0OO00o.OooOO0O();
        return System.currentTimeMillis() - jCurrentTimeMillis;
    }
}
