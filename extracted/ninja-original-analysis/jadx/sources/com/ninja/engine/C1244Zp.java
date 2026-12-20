package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Zp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public final class C1244Zp<T> implements InterfaceC4070oo000oo0<T> {

    @InterfaceC1993ka
    public final InterfaceC1157Wp<T> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C1244Zp(@InterfaceC1993ka InterfaceC1157Wp<? super T> interfaceC1157Wp) {
        this.OooOOoo = interfaceC1157Wp;
    }

    @Override // com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOoooOOo = this.OooOOoo.OoooOOo(t, interfaceC3787oOo00OOO);
        return objOoooOOo == C4721oooO00O0.OooOO0o() ? objOoooOOo : C1736hE.OooO00o;
    }
}
