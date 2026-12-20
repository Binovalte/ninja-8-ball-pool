package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3343oO0Ooo extends OooOo implements InterfaceC3294oO0O0ooo {

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.oO0Ooo$OooO00o */
    @InterfaceC4564ooOOOooo
    public static final class OooO00o extends AbstractC0886OooOoO0<InterfaceC3294oO0O0ooo, AbstractC3343oO0Ooo> {

        /* JADX INFO: renamed from: com.ninja.engine.oO0Ooo$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0106OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<InterfaceC3333oO0OoO.OooO0O0, AbstractC3343oO0Ooo> {
            public static final C0106OooO00o OooOo00 = new C0106OooO00o();

            public C0106OooO00o() {
                super(1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final AbstractC3343oO0Ooo OooOoO(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
                if (oooO0O0 instanceof AbstractC3343oO0Ooo) {
                    return (AbstractC3343oO0Ooo) oooO0O0;
                }
                return null;
            }
        }

        public OooO00o() {
            super(InterfaceC3294oO0O0ooo.OooO, C0106OooO00o.OooOo00);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public AbstractC3343oO0Ooo() {
        super(InterfaceC3294oO0O0ooo.OooO);
    }

    @Override // com.ninja.engine.OooOo, com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        return InterfaceC3294oO0O0ooo.OooO00o.OooO0OO(this, oooO0OO);
    }

    @Override // com.ninja.engine.OooOo, com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        return (E) InterfaceC3294oO0O0ooo.OooO00o.OooO0O0(this, oooO0OO);
    }

    public abstract void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable);

    public boolean o0000Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return true;
    }

    @InterfaceC4717oooO0000
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        o0000OOo(interfaceC3333oO0OoO, runnable);
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        o0O00O00.OooO00o(i);
        return new O0O00O0(this, i);
    }

    @Override // com.ninja.engine.InterfaceC3294oO0O0ooo
    @InterfaceC1993ka
    public final <T> InterfaceC3787oOo00OOO<T> o00Oo0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return new C3455oOO(this, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC3294oO0O0ooo
    public final void o00oO0o(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        ((C3455oOO) interfaceC3787oOo00OOO).OooOo0o();
    }

    @InterfaceC1993ka
    public String toString() {
        return C3453oO0oooo0.OooO00o(this) + '@' + C3453oO0oooo0.OooO0O0(this);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two CoroutineDispatcher objects is meaningless. CoroutineDispatcher is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The dispatcher to the right of `+` just replaces the dispatcher to the left.")
    public final AbstractC3343oO0Ooo o0000o0(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo) {
        return abstractC3343oO0Ooo;
    }
}
