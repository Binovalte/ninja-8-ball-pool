package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2962o0oOOoOO<T> extends AbstractC2948o0o0Ooo0<T> {

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo0O;

    /* JADX WARN: Multi-variable type inference failed */
    public C2962o0oOOoOO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0O = interfaceC4244oo0OO0oo;
    }

    public static /* synthetic */ Object OooOOOo(C2962o0oOOoOO c2962o0oOOoOO, InterfaceC0950Ph interfaceC0950Ph, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        Object objOoooo00 = c2962o0oOOoOO.OooOo0O.Ooooo00(interfaceC0950Ph, interfaceC3787oOo00OOO);
        return objOoooo00 == C4721oooO00O0.OooOO0o() ? objOoooo00 : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return OooOOOo(this, interfaceC0950Ph, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2962o0oOOoOO(this.OooOo0O, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public String toString() {
        return "block[" + this.OooOo0O + "] -> " + super.toString();
    }

    public /* synthetic */ C2962o0oOOoOO(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4244oo0OO0oo, (i2 & 2) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
