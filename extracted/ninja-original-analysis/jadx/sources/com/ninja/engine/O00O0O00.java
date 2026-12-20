package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class O00O0O00<E> extends C4837oooo00o<E> implements InterfaceC0758Lp<E, InterfaceC1157Wp<? super E>> {

    @InterfaceC1993ka
    public InterfaceC3787oOo00OOO<? super C1736hE> OooOo0O;

    public O00O0O00(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC2334o000o0O<E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        super(interfaceC3333oO0OoO, interfaceC2944o0o0OoO, false);
        this.OooOo0O = C4711oooO00.OooO0OO(interfaceC4244oo0OO0oo, this, this);
    }

    @Override // com.ninja.engine.C2947o0o0OoOo, com.ninja.engine.InterfaceC1157Wp
    public boolean OooO0o(E e) {
        start();
        return super.OooO0o(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC0758Lp
    public <R> void OooOo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, E e, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        start();
        super.Oooo00O().OooOo(interfaceC0787Mp, e, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.C2947o0o0OoOo, com.ninja.engine.InterfaceC1157Wp
    /* JADX INFO: renamed from: Oooo00o */
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        boolean zOooO0OO = super.OooO0OO(th);
        start();
        return zOooO0OO;
    }

    @Override // com.ninja.engine.C2947o0o0OoOo, com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public Object Oooo0oo(E e) {
        start();
        return super.Oooo0oo(e);
    }

    @Override // com.ninja.engine.C2947o0o0OoOo, com.ninja.engine.InterfaceC1157Wp
    @InterfaceC0687Ja
    public Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        start();
        Object objOoooOOo = super.OoooOOo(e, interfaceC3787oOo00OOO);
        return objOoooOOo == C4721oooO00O0.OooOO0o() ? objOoooOOo : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void o000O0o() throws Throwable {
        C2902o0o00oOO.OooO0OO(this.OooOo0O, this);
    }

    @Override // com.ninja.engine.C2947o0o0OoOo, com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O() {
        return this;
    }
}
