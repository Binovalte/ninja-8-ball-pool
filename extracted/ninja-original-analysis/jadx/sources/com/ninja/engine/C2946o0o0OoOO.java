package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2946o0o0OoOO<T> extends AbstractC2948o0o0Ooo0<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo = AtomicIntegerFieldUpdater.newUpdater(C2946o0o0OoOO.class, "consumed");

    @InterfaceC1993ka
    public final InterfaceC1132Vk<T> OooOo0O;
    public final boolean OooOo0o;

    @InterfaceC1993ka
    private volatile /* synthetic */ int consumed;

    /* JADX WARN: Multi-variable type inference failed */
    public C2946o0o0OoOO(@InterfaceC1993ka InterfaceC1132Vk<? extends T> interfaceC1132Vk, boolean z, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0O = interfaceC1132Vk;
        this.OooOo0o = z;
        this.consumed = 0;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0o0 = C4073oo00O00.OooO0o0(new C1244Zp(interfaceC0950Ph), this.OooOo0O, this.OooOo0o, interfaceC3787oOo00OOO);
        return objOooO0o0 == C4721oooO00O0.OooOO0o() ? objOooO0o0 : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (this.OooOo00 != -3) {
            Object objOooO00o = super.OooO00o(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
        OooOOOo();
        Object objOooO0o0 = C4073oo00O00.OooO0o0(interfaceC4070oo000oo0, this.OooOo0O, this.OooOo0o, interfaceC3787oOo00OOO);
        return objOooO0o0 == C4721oooO00O0.OooOO0o() ? objOooO0o0 : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public String OooO0o0() {
        return "channel=" + this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2946o0o0OoOO(this.OooOo0O, this.OooOo0o, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooOO0O() {
        return new C2946o0o0OoOO(this.OooOo0O, this.OooOo0o, null, 0, null, 28, null);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public InterfaceC1132Vk<T> OooOOOO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        OooOOOo();
        return this.OooOo00 == -3 ? this.OooOo0O : super.OooOOOO(interfaceC3366oO0o0O0);
    }

    public final void OooOOOo() {
        if (this.OooOo0o && OooOo.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
    }

    public /* synthetic */ C2946o0o0OoOO(InterfaceC1132Vk interfaceC1132Vk, boolean z, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC1132Vk, z, (i2 & 4) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
