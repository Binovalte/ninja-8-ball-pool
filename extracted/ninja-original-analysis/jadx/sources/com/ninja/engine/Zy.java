package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Zy {

    @InterfaceC1993ka
    public static final Zy OooO00o = new Zy();

    @InterfaceC1993ka
    public static final ThreadLocal<AbstractC3818oOoO> OooO0O0 = new ThreadLocal<>();

    @InterfaceC0687Ja
    public final AbstractC3818oOoO OooO00o() {
        return OooO0O0.get();
    }

    @InterfaceC1993ka
    public final AbstractC3818oOoO OooO0O0() {
        ThreadLocal<AbstractC3818oOoO> threadLocal = OooO0O0;
        AbstractC3818oOoO abstractC3818oOoO = threadLocal.get();
        if (abstractC3818oOoO != null) {
            return abstractC3818oOoO;
        }
        AbstractC3818oOoO abstractC3818oOoOOooO00o = C3826oOoOO00O.OooO00o();
        threadLocal.set(abstractC3818oOoOOooO00o);
        return abstractC3818oOoOOooO00o;
    }

    public final void OooO0OO() {
        OooO0O0.set(null);
    }

    public final void OooO0Oo(@InterfaceC1993ka AbstractC3818oOoO abstractC3818oOoO) {
        OooO0O0.set(abstractC3818oOoO);
    }
}
