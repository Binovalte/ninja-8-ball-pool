package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2964o0oOOoo<T> extends AbstractC2965o0oOOoo0<T, T> {
    public C2964o0oOOoo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC4066oo000oO, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2964o0oOOoo(this.OooOo0O, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooOO0O() {
        return (InterfaceC4066oo000oO<T>) this.OooOo0O;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.ninja.engine.AbstractC2965o0oOOoo0
    @InterfaceC0687Ja
    public Object OooOo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = this.OooOo0O.OooO00o((InterfaceC4070oo000oo0<? super S>) interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    public /* synthetic */ C2964o0oOOoo(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4066oo000oO, (i2 & 2) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
