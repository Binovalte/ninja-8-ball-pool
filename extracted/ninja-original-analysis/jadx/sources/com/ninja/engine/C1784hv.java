package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1784hv {

    @InterfaceC1993ka
    public static final C1514dx OooO00o = new C1514dx("NONE");

    @InterfaceC1993ka
    public static final C1514dx OooO0O0 = new C1514dx("PENDING");

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T OooO(@InterfaceC1993ka C8<T> c8, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        android.R.color colorVar;
        T tOooOoO;
        do {
            colorVar = (Object) c8.getValue();
            tOooOoO = interfaceC4234oo0OO00.OooOoO(colorVar);
        } while (!c8.OooO0oO(colorVar, tOooOoO));
        return tOooOoO;
    }

    @InterfaceC1993ka
    public static final <T> C8<T> OooO00o(T t) {
        if (t == null) {
            t = (T) C0650Ia.OooO00o;
        }
        return new C1716gv(t);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(@InterfaceC1993ka InterfaceC1644fv<? extends T> interfaceC1644fv, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return (((i < 0 || i >= 2) && i != -2) || enumC2803o0Oo0oOo != EnumC2803o0Oo0oOo.DROP_OLDEST) ? C2147mr.OooO0o0(interfaceC1644fv, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo) : interfaceC1644fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    public static final <T> T OooO0o0(@InterfaceC1993ka C8<T> c8, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        ?? r0;
        do {
            r0 = (Object) c8.getValue();
        } while (!c8.OooO0oO(r0, interfaceC4234oo0OO00.OooOoO(r0)));
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void OooO0oo(@InterfaceC1993ka C8<T> c8, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        android.R.color colorVar;
        do {
            colorVar = (Object) c8.getValue();
        } while (!c8.OooO0oO(colorVar, interfaceC4234oo0OO00.OooOoO(colorVar)));
    }

    public static /* synthetic */ void OooO0o() {
    }

    public static /* synthetic */ void OooO0oO() {
    }
}
