package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1155Wn<T> extends AbstractC3293oO0O0ooO implements InterfaceC4070oo000oo0<T>, InterfaceC3365oO0o0O {

    @InterfaceC4816oooOoo0
    public final int OooOo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC4070oo000oo0<T> OooOo0O;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC3333oO0OoO OooOo0o;

    @InterfaceC0687Ja
    public InterfaceC3787oOo00OOO<? super C1736hE> OooOoO;

    @InterfaceC0687Ja
    public InterfaceC3333oO0OoO OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.Wn$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Integer, InterfaceC3333oO0OoO.OooO0O0, Integer> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @InterfaceC1993ka
        public final Integer OooO0OO(int i, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return Integer.valueOf(i + 1);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Integer Ooooo00(Integer num, InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return OooO0OO(num.intValue(), oooO0O0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1155Wn(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        super(U9.OooOOoo, C3750oOOooOo.OooOOoo);
        this.OooOo0O = interfaceC4070oo000oo0;
        this.OooOo0o = interfaceC3333oO0OoO;
        this.OooOo = ((Number) interfaceC3333oO0OoO.OooOO0o(0, OooO00o.OooOo00)).intValue();
    }

    @Override // com.ninja.engine.AbstractC3293oO0O0ooO, com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        InterfaceC3333oO0OoO interfaceC3333oO0OoO = this.OooOoO0;
        return interfaceC3333oO0OoO == null ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO;
    }

    @Override // com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        try {
            Object objOoooOoO = OoooOoO(interfaceC3787oOo00OOO, t);
            if (objOoooOoO == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            return objOoooOoO == C4721oooO00O0.OooOO0o() ? objOoooOoO : C1736hE.OooO00o;
        } catch (Throwable th) {
            this.OooOoO0 = new oOOOOOoo(th, interfaceC3787oOo00OOO.OooO());
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo, com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO = this.OooOoO;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    public final void Oooo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC3333oO0OoO interfaceC3333oO0OoO2, T t) {
        if (interfaceC3333oO0OoO2 instanceof oOOOOOoo) {
            OoooOoo((oOOOOOoo) interfaceC3333oO0OoO2, t);
        }
        C1216Yn.OooO00o(this, interfaceC3333oO0OoO);
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo
    @InterfaceC1993ka
    public Object Oooo00O(@InterfaceC1993ka Object obj) {
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        if (thOooO0o0 != null) {
            this.OooOoO0 = new oOOOOOoo(thOooO0o0, OooO());
        }
        InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO = this.OooOoO;
        if (interfaceC3787oOo00OOO != null) {
            interfaceC3787oOo00OOO.OooOo0O(obj);
        }
        return C4721oooO00O0.OooOO0o();
    }

    @Override // com.ninja.engine.AbstractC3293oO0O0ooO, com.ninja.engine.AbstractC2685o0O0oooo
    public void Oooo0O0() {
        super.Oooo0O0();
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo, com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }

    public final Object OoooOoO(InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO, T t) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
        C4775oooOO0oo.OooOoO(interfaceC3333oO0OoOOooO);
        InterfaceC3333oO0OoO interfaceC3333oO0OoO = this.OooOoO0;
        if (interfaceC3333oO0OoO != interfaceC3333oO0OoOOooO) {
            Oooo(interfaceC3333oO0OoOOooO, interfaceC3333oO0OoO, t);
            this.OooOoO0 = interfaceC3333oO0OoOOooO;
        }
        this.OooOoO = interfaceC3787oOo00OOO;
        Object objOooOo0o = C1177Xn.OooO00o.OooOo0o(this.OooOo0O, t, this);
        if (!C4897ooooo0.OooO0oO(objOooOo0o, C4721oooO00O0.OooOO0o())) {
            this.OooOoO = null;
        }
        return objOooOo0o;
    }

    public final void OoooOoo(oOOOOOoo oooooooo, Object obj) {
        throw new IllegalStateException(C1841iw.OooOOOo("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + oooooooo.OooOOoo + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }
}
