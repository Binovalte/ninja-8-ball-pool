package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.cE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1393cE<T> extends C0852Oo<T> {

    @InterfaceC1993ka
    public ThreadLocal<C1996kd<InterfaceC3333oO0OoO, Object>> OooOo0O;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1393cE(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        C1538eE c1538eE = C1538eE.OooOOoo;
        super(interfaceC3333oO0OoO.OooO0O0(c1538eE) == null ? interfaceC3333oO0OoO.OoooOO0(c1538eE) : interfaceC3333oO0OoO, interfaceC3787oOo00OOO);
        this.OooOo0O = new ThreadLocal<>();
        if (interfaceC3787oOo00OOO.OooO().OooO0O0(InterfaceC3294oO0O0ooo.OooO) instanceof AbstractC3343oO0Ooo) {
            return;
        }
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoO, null);
        Xy.OooO00o(interfaceC3333oO0OoO, objOooO0OO);
        o000OoOO(interfaceC3333oO0OoO, objOooO0OO);
    }

    @Override // com.ninja.engine.C0852Oo, com.ninja.engine.AbstractC0884OooOo0o
    public void o000OOO(@InterfaceC0687Ja Object obj) {
        C1996kd<InterfaceC3333oO0OoO, Object> c1996kd = this.OooOo0O.get();
        if (c1996kd != null) {
            Xy.OooO00o(c1996kd.OooO00o(), c1996kd.OooO0O0());
            this.OooOo0O.set(null);
        }
        Object objOooO00o = C3204oO00OOoo.OooO00o(obj, this.OooOo0);
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0;
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO, null);
        C1393cE<?> c1393cEOooO0oO = objOooO0OO != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO, interfaceC3333oO0OoOOooO, objOooO0OO) : null;
        try {
            this.OooOo0.OooOo0O(objOooO00o);
            C1736hE c1736hE = C1736hE.OooO00o;
        } finally {
            if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
            }
        }
    }

    public final boolean o000Oo() {
        if (this.OooOo0O.get() == null) {
            return false;
        }
        this.OooOo0O.set(null);
        return true;
    }

    public final void o000OoOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Object obj) {
        this.OooOo0O.set(MB.OooO00o(interfaceC3333oO0OoO, obj));
    }
}
