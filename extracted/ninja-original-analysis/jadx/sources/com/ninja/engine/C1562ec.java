package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1562ec {

    /* JADX INFO: renamed from: com.ninja.engine.ec$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ E OooOo0;
        public final /* synthetic */ InterfaceC4234oo0OO00<E, C1736hE> OooOo00;
        public final /* synthetic */ InterfaceC3333oO0OoO OooOo0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, E e, InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            super(1);
            this.OooOo00 = interfaceC4234oo0OO00;
            this.OooOo0 = e;
            this.OooOo0O = interfaceC3333oO0OoO;
        }

        public final void OooO0OO(@InterfaceC1993ka Throwable th) {
            C1562ec.OooO0O0(this.OooOo00, this.OooOo0, this.OooOo0O);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    public static final <E> InterfaceC4234oo0OO00<Throwable, C1736hE> OooO00o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, E e, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return new OooO00o(interfaceC4234oo0OO00, e, interfaceC3333oO0OoO);
    }

    public static final <E> void OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, E e, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C1266aE c1266aEOooO0OO = OooO0OO(interfaceC4234oo0OO00, e, null);
        if (c1266aEOooO0OO != null) {
            C3361oO0o0000.OooO0O0(interfaceC3333oO0OoO, c1266aEOooO0OO);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    public static final <E> C1266aE OooO0OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00, E e, @InterfaceC0687Ja C1266aE c1266aE) {
        try {
            interfaceC4234oo0OO00.OooOoO(e);
        } catch (Throwable th) {
            if (c1266aE == null || c1266aE.getCause() == th) {
                return new C1266aE("Exception in undelivered element handler for " + e, th);
            }
            C3844oOoOOOO0.OooO00o(c1266aE, th);
        }
        return c1266aE;
    }

    public static /* synthetic */ C1266aE OooO0Oo(InterfaceC4234oo0OO00 interfaceC4234oo0OO00, Object obj, C1266aE c1266aE, int i, Object obj2) {
        if ((i & 2) != 0) {
            c1266aE = null;
        }
        return OooO0OO(interfaceC4234oo0OO00, obj, c1266aE);
    }
}
