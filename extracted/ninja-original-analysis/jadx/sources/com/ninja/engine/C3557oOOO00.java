package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3557oOOO00 {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 4;
    public static final int OooO0o0 = -1;

    public static final <T> void OooO00o(@InterfaceC1993ka AbstractC3623oOOOoO<? super T> abstractC3623oOOOoO, int i) {
        InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOOOooO0Oo = abstractC3623oOOOoO.OooO0Oo();
        boolean z = i == 4;
        if (z || !(interfaceC3787oOo00OOOOooO0Oo instanceof C3455oOO) || OooO0OO(i) != OooO0OO(abstractC3623oOOOoO.OooOo0)) {
            OooO0o0(abstractC3623oOOOoO, interfaceC3787oOo00OOOOooO0Oo, z);
            return;
        }
        AbstractC3343oO0Ooo abstractC3343oO0Ooo = ((C3455oOO) interfaceC3787oOo00OOOOooO0Oo).OooOo0O;
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOOOooO0Oo.OooO();
        if (abstractC3343oO0Ooo.o0000Oo(interfaceC3333oO0OoOOooO)) {
            abstractC3343oO0Ooo.o0000OOo(interfaceC3333oO0OoOOooO, abstractC3623oOOOoO);
        } else {
            OooO0o(abstractC3623oOOOoO);
        }
    }

    public static final boolean OooO0OO(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean OooO0Oo(int i) {
        return i == 2;
    }

    public static final void OooO0o(AbstractC3623oOOOoO<?> abstractC3623oOOOoO) {
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (abstractC3818oOoOOooO0O0.o000()) {
            abstractC3818oOoOOooO0O0.o0000oO0(abstractC3623oOOOoO);
            return;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            OooO0o0(abstractC3623oOOOoO, abstractC3623oOOOoO.OooO0Oo(), true);
            do {
            } while (abstractC3818oOoOOooO0O0.o000O0o());
        } catch (Throwable th) {
            try {
                abstractC3623oOOOoO.OooO0oo(th, null);
            } finally {
                abstractC3818oOoOOooO0O0.o0000o0O(true);
            }
        }
    }

    public static final <T> void OooO0o0(@InterfaceC1993ka AbstractC3623oOOOoO<? super T> abstractC3623oOOOoO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, boolean z) {
        Object objOooO0oO;
        Object objOooOO0 = abstractC3623oOOOoO.OooOO0();
        Throwable thOooO0o = abstractC3623oOOOoO.OooO0o(objOooOO0);
        if (thOooO0o != null) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0oO = C1301an.OooO00o(thOooO0o);
        } else {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0oO = abstractC3623oOOOoO.OooO0oO(objOooOO0);
        }
        Object objOooO0O0 = C1241Zm.OooO0O0(objOooO0oO);
        if (!z) {
            interfaceC3787oOo00OOO.OooOo0O(objOooO0O0);
            return;
        }
        C3455oOO c3455oOO = (C3455oOO) interfaceC3787oOo00OOO;
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO2 = c3455oOO.OooOo0o;
        Object obj = c3455oOO.OooOoO0;
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO2.OooO();
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj);
        C1393cE<?> c1393cEOooO0oO = objOooO0OO != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO2, interfaceC3333oO0OoOOooO, objOooO0OO) : null;
        try {
            c3455oOO.OooOo0o.OooOo0O(objOooO0O0);
            C1736hE c1736hE = C1736hE.OooO00o;
        } finally {
            if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
            }
        }
    }

    public static final void OooO0oO(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, @InterfaceC1993ka Throwable th) {
        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
        interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(th)));
    }

    public static final void OooO0oo(@InterfaceC1993ka AbstractC3623oOOOoO<?> abstractC3623oOOOoO, @InterfaceC1993ka AbstractC3818oOoO abstractC3818oOoO, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        abstractC3818oOoO.o0000oOo(true);
        try {
            interfaceC4236oo0OO00o.OooOO0O();
            do {
            } while (abstractC3818oOoO.o000O0o());
        } catch (Throwable th) {
            try {
                abstractC3623oOOOoO.OooO0oo(th, null);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                abstractC3818oOoO.o0000o0O(true);
                C4631ooOoO000.OooO0OO(1);
            }
        }
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0O0() {
    }
}
