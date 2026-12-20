package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0Ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3344oO0Ooo0 {

    @InterfaceC1993ka
    public static final String OooO00o = " @";

    /* JADX INFO: renamed from: com.ninja.engine.oO0Ooo0$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<InterfaceC3333oO0OoO, InterfaceC3333oO0OoO.OooO0O0, InterfaceC3333oO0OoO> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3333oO0OoO Ooooo00(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return oooO0O0 instanceof InterfaceC3310oO0OOo ? interfaceC3333oO0OoO.OoooOO0(((InterfaceC3310oO0OOo) oooO0O0).oo000o()) : interfaceC3333oO0OoO.OoooOO0(oooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0Ooo0$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4244oo0OO0oo<InterfaceC3333oO0OoO, InterfaceC3333oO0OoO.OooO0O0, InterfaceC3333oO0OoO> {
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ C1702gl.C1706OooO0oo<InterfaceC3333oO0OoO> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(C1702gl.C1706OooO0oo<InterfaceC3333oO0OoO> c1706OooO0oo, boolean z) {
            super(2);
            this.OooOo00 = c1706OooO0oo;
            this.OooOo0 = z;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, com.ninja.engine.oO0OoO] */
        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3333oO0OoO Ooooo00(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            if (!(oooO0O0 instanceof InterfaceC3310oO0OOo)) {
                return interfaceC3333oO0OoO.OoooOO0(oooO0O0);
            }
            InterfaceC3333oO0OoO.OooO0O0 OooO0O0 = this.OooOo00.OooOOoo.OooO0O0(oooO0O0.getKey());
            if (OooO0O0 != null) {
                C1702gl.C1706OooO0oo<InterfaceC3333oO0OoO> c1706OooO0oo = this.OooOo00;
                c1706OooO0oo.OooOOoo = c1706OooO0oo.OooOOoo.OooO00o(oooO0O0.getKey());
                return interfaceC3333oO0OoO.OoooOO0(((InterfaceC3310oO0OOo) oooO0O0).o0000Ooo(OooO0O0));
            }
            InterfaceC3310oO0OOo interfaceC3310oO0OOoOo000o = (InterfaceC3310oO0OOo) oooO0O0;
            if (this.OooOo0) {
                interfaceC3310oO0OOoOo000o = interfaceC3310oO0OOoOo000o.oo000o();
            }
            return interfaceC3333oO0OoO.OoooOO0(interfaceC3310oO0OOoOo000o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0Ooo0$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4244oo0OO0oo<Boolean, InterfaceC3333oO0OoO.OooO0O0, Boolean> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(2);
        }

        @InterfaceC1993ka
        public final Boolean OooO0OO(boolean z, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return Boolean.valueOf(z || (oooO0O0 instanceof InterfaceC3310oO0OOo));
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Boolean Ooooo00(Boolean bool, InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return OooO0OO(bool.booleanValue(), oooO0O0);
        }
    }

    public static final <T> T OooO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoO, obj);
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            Xy.OooO00o(interfaceC3333oO0OoO, objOooO0OO);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final InterfaceC3333oO0OoO OooO00o(InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC3333oO0OoO interfaceC3333oO0OoO2, boolean z) {
        boolean zOooO0OO = OooO0OO(interfaceC3333oO0OoO);
        boolean zOooO0OO2 = OooO0OO(interfaceC3333oO0OoO2);
        if (!zOooO0OO && !zOooO0OO2) {
            return interfaceC3333oO0OoO.OoooOO0(interfaceC3333oO0OoO2);
        }
        C1702gl.C1706OooO0oo c1706OooO0oo = new C1702gl.C1706OooO0oo();
        c1706OooO0oo.OooOOoo = interfaceC3333oO0OoO2;
        C3750oOOooOo c3750oOOooOo = C3750oOOooOo.OooOOoo;
        InterfaceC3333oO0OoO interfaceC3333oO0OoO3 = (InterfaceC3333oO0OoO) interfaceC3333oO0OoO.OooOO0o(c3750oOOooOo, new OooO0O0(c1706OooO0oo, z));
        if (zOooO0OO2) {
            c1706OooO0oo.OooOOoo = ((InterfaceC3333oO0OoO) c1706OooO0oo.OooOOoo).OooOO0o(c3750oOOooOo, OooO00o.OooOo00);
        }
        return interfaceC3333oO0OoO3.OoooOO0((InterfaceC3333oO0OoO) c1706OooO0oo.OooOOoo);
    }

    @InterfaceC0687Ja
    public static final String OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return null;
    }

    public static final boolean OooO0OO(InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return ((Boolean) interfaceC3333oO0OoO.OooOO0o(Boolean.FALSE, OooO0OO.OooOo00)).booleanValue();
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public static final InterfaceC3333oO0OoO OooO0Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO2) {
        return !OooO0OO(interfaceC3333oO0OoO2) ? interfaceC3333oO0OoO.OoooOO0(interfaceC3333oO0OoO2) : OooO00o(interfaceC3333oO0OoO, interfaceC3333oO0OoO2, false);
    }

    @InterfaceC0687Ja
    public static final C1393cE<?> OooO0o(@InterfaceC1993ka InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        while (!(interfaceC3365oO0o0O instanceof C3562oOOO000o) && (interfaceC3365oO0o0O = interfaceC3365oO0o0O.OooOo00()) != null) {
            if (interfaceC3365oO0o0O instanceof C1393cE) {
                return (C1393cE) interfaceC3365oO0o0O;
            }
        }
        return null;
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final InterfaceC3333oO0OoO OooO0o0(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO00o = OooO00o(interfaceC3366oO0o0O0.getCoroutineContext(), interfaceC3333oO0OoO, true);
        return (interfaceC3333oO0OoOOooO00o == C3564oOOO00Oo.OooO00o() || interfaceC3333oO0OoOOooO00o.OooO0O0(InterfaceC3294oO0O0ooo.OooO) != null) ? interfaceC3333oO0OoOOooO00o : interfaceC3333oO0OoOOooO00o.OoooOO0(C3564oOOO00Oo.OooO00o());
    }

    @InterfaceC0687Ja
    public static final C1393cE<?> OooO0oO(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja Object obj) {
        if (!(interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) || interfaceC3333oO0OoO.OooO0O0(C1538eE.OooOOoo) == null) {
            return null;
        }
        C1393cE<?> c1393cEOooO0o = OooO0o((InterfaceC3365oO0o0O) interfaceC3787oOo00OOO);
        if (c1393cEOooO0o != null) {
            c1393cEOooO0o.o000OoOO(interfaceC3333oO0OoO, obj);
        }
        return c1393cEOooO0o;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[DONT_GENERATE] */
    public static final <T> T OooO0oo(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj);
        C1393cE<?> c1393cEOooO0oO = objOooO0OO != Xy.OooO00o ? OooO0oO(interfaceC3787oOo00OOO, interfaceC3333oO0OoOOooO, objOooO0OO) : null;
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
            }
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
