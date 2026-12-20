package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0981Qk<T> implements InterfaceC2012kr<T>, InterfaceC2901o0o00oO0<T>, InterfaceC4264oo0Oo000<T> {

    @InterfaceC0687Ja
    public final InterfaceC4709oooO OooOOoo;
    public final /* synthetic */ InterfaceC2012kr<T> OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    public C0981Qk(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr, @InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO) {
        this.OooOOoo = interfaceC4709oooO;
        this.OooOo00 = interfaceC2012kr;
    }

    @Override // com.ninja.engine.InterfaceC2012kr, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        return this.OooOo00.OooO00o(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC2012kr
    @InterfaceC1993ka
    public List<T> OooO0O0() {
        return this.OooOo00.OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC4264oo0Oo000
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return C2147mr.OooO0o0(this, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }
}
