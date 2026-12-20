package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public final class O7 extends AbstractC3378oO0o0o0 {
    /* JADX WARN: Multi-variable type inference failed */
    public O7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ninja.engine.AbstractC3378oO0o0o0
    @InterfaceC0687Ja
    public <T> T OooO00o(@InterfaceC1993ka AbstractC3378oO0o0o0.OooO0O0<T> oooO0O0) {
        C4897ooooo0.OooOOOo(oooO0O0, C1167Xf.OooOO0);
        return (T) OooO0O0().get(oooO0O0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void OooO0OO(@InterfaceC1993ka AbstractC3378oO0o0o0.OooO0O0<T> oooO0O0, T t) {
        C4897ooooo0.OooOOOo(oooO0O0, C1167Xf.OooOO0);
        OooO0O0().put(oooO0O0, t);
    }

    public O7(@InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "initialExtras");
        OooO0O0().putAll(abstractC3378oO0o0o0.OooO0O0());
    }

    public /* synthetic */ O7(AbstractC3378oO0o0o0 abstractC3378oO0o0o0, int i, C3469oOO000oo c3469oOO000oo) {
        this((i & 1) != 0 ? AbstractC3378oO0o0o0.OooO00o.OooO0O0 : abstractC3378oO0o0o0);
    }
}
