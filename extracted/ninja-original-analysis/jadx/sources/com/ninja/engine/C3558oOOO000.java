package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oOOO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3558oOOO000 {

    @InterfaceC1993ka
    public static final C1514dx OooO00o = new C1514dx("UNDEFINED");

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1514dx OooO0O0 = new C1514dx("REUSABLE_CLAIMED");

    public static final boolean OooO0O0(C3455oOO<?> c3455oOO, Object obj, int i, boolean z, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (z && abstractC3818oOoOOooO0O0.o000O000()) {
            return false;
        }
        if (abstractC3818oOoOOooO0O0.o000()) {
            c3455oOO.OooOo = obj;
            c3455oOO.OooOo0 = i;
            abstractC3818oOoOOooO0O0.o0000oO0(c3455oOO);
            return true;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            interfaceC4236oo0OO00o.OooOO0O();
            do {
            } while (abstractC3818oOoOOooO0O0.o000O0o());
        } catch (Throwable th) {
            try {
                c3455oOO.OooO0oo(th, null);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                abstractC3818oOoOOooO0O0.o0000o0O(true);
                C4631ooOoO000.OooO0OO(1);
            }
        }
        return false;
    }

    public static /* synthetic */ boolean OooO0OO(C3455oOO c3455oOO, Object obj, int i, boolean z, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (z && abstractC3818oOoOOooO0O0.o000O000()) {
            return false;
        }
        if (abstractC3818oOoOOooO0O0.o000()) {
            c3455oOO.OooOo = obj;
            c3455oOO.OooOo0 = i;
            abstractC3818oOoOOooO0O0.o0000oO0(c3455oOO);
            return true;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            interfaceC4236oo0OO00o.OooOO0O();
            do {
            } while (abstractC3818oOoOOooO0O0.o000O0o());
        } catch (Throwable th) {
            try {
                c3455oOO.OooO0oo(th, null);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                abstractC3818oOoOOooO0O0.o0000o0O(true);
                C4631ooOoO000.OooO0OO(1);
            }
        }
        return false;
    }

    @InterfaceC4717oooO0000
    public static final <T> void OooO0o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, @InterfaceC1993ka Object obj, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        if (!(interfaceC3787oOo00OOO instanceof C3455oOO)) {
            interfaceC3787oOo00OOO.OooOo0O(obj);
            return;
        }
        C3455oOO c3455oOO = (C3455oOO) interfaceC3787oOo00OOO;
        Object objOooO0OO = C3204oO00OOoo.OooO0OO(obj, interfaceC4234oo0OO00);
        if (c3455oOO.OooOo0O.o0000Oo(c3455oOO.OooO())) {
            c3455oOO.OooOo = objOooO0OO;
            c3455oOO.OooOo0 = 1;
            c3455oOO.OooOo0O.o0000OOo(c3455oOO.OooO(), c3455oOO);
            return;
        }
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (abstractC3818oOoOOooO0O0.o000()) {
            c3455oOO.OooOo = objOooO0OO;
            c3455oOO.OooOo0 = 1;
            abstractC3818oOoOOooO0O0.o0000oO0(c3455oOO);
            return;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) c3455oOO.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
            if (interfaceC4709oooO == null || interfaceC4709oooO.OooO0o0()) {
                InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO2 = c3455oOO.OooOo0o;
                Object obj2 = c3455oOO.OooOoO0;
                InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO2.OooO();
                Object objOooO0OO2 = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj2);
                C1393cE<?> c1393cEOooO0oO = objOooO0OO2 != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO2, interfaceC3333oO0OoOOooO, objOooO0OO2) : null;
                try {
                    c3455oOO.OooOo0o.OooOo0O(obj);
                    C1736hE c1736hE = C1736hE.OooO00o;
                    if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                        Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO2);
                    }
                } catch (Throwable th) {
                    if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                        Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO2);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionOoooO0O = interfaceC4709oooO.OoooO0O();
                c3455oOO.OooO0O0(objOooO0OO, cancellationExceptionOoooO0O);
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                c3455oOO.OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(cancellationExceptionOoooO0O)));
            }
            while (abstractC3818oOoOOooO0O0.o000O0o()) {
            }
        } catch (Throwable th2) {
            try {
                c3455oOO.OooO0oo(th2, null);
            } finally {
                abstractC3818oOoOOooO0O0.o0000o0O(true);
            }
        }
    }

    public static /* synthetic */ void OooO0oO(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, Object obj, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj2) {
        if ((i & 2) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        OooO0o(interfaceC3787oOo00OOO, obj, interfaceC4234oo0OO00);
    }

    public static final boolean OooO0oo(@InterfaceC1993ka C3455oOO<? super C1736hE> c3455oOO) {
        C1736hE c1736hE = C1736hE.OooO00o;
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (abstractC3818oOoOOooO0O0.o000O000()) {
            return false;
        }
        if (abstractC3818oOoOOooO0O0.o000()) {
            c3455oOO.OooOo = c1736hE;
            c3455oOO.OooOo0 = 1;
            abstractC3818oOoOOooO0O0.o0000oO0(c3455oOO);
            return true;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            c3455oOO.run();
            do {
            } while (abstractC3818oOoOOooO0O0.o000O0o());
        } catch (Throwable th) {
            try {
                c3455oOO.OooO0oo(th, null);
            } finally {
                abstractC3818oOoOOooO0O0.o0000o0O(true);
            }
        }
        return false;
    }

    public static /* synthetic */ void OooO0Oo() {
    }

    public static /* synthetic */ void OooO0o0() {
    }
}
