package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class QG<R> implements InterfaceC2037lB<R> {
    public final XG.OooO00o OooO00o;
    public XG<R> OooO0O0;

    public QG(XG.OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2037lB
    public InterfaceC1733hB<R> OooO00o(EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        if (enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE || !z) {
            return X9.OooO0O0();
        }
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new XG<>(this.OooO00o);
        }
        return this.OooO0O0;
    }
}
