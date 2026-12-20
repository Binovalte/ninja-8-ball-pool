package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0525Dn implements InterfaceC3787oOo00OOO<C1736hE> {

    @InterfaceC0687Ja
    public C1241Zm<C1736hE> OooOOoo;

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return C3750oOOooOo.OooOOoo;
    }

    public final void OooO00o() {
        synchronized (this) {
            while (true) {
                try {
                    C1241Zm<C1736hE> c1241Zm = this.OooOOoo;
                    if (c1241Zm == null) {
                        C4897ooooo0.OooOOO(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } else {
                        C1301an.OooOOO(c1241Zm.OooOO0o());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @InterfaceC0687Ja
    public final C1241Zm<C1736hE> OooO0O0() {
        return this.OooOOoo;
    }

    public final void OooO0Oo(@InterfaceC0687Ja C1241Zm<C1736hE> c1241Zm) {
        this.OooOOoo = c1241Zm;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        synchronized (this) {
            this.OooOOoo = C1241Zm.OooO00o(obj);
            C4897ooooo0.OooOOO(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }
}
