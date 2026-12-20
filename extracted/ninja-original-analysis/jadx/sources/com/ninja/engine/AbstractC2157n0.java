package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2157n0 extends AbstractC3343oO0Ooo {
    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        o0O00O00.OooO00o(i);
        return this;
    }

    @InterfaceC1993ka
    public abstract AbstractC2157n0 o0000o0O();

    @InterfaceC4717oooO0000
    @InterfaceC0687Ja
    public final String o0000o0o() {
        AbstractC2157n0 abstractC2157n0O0000o0O;
        AbstractC2157n0 abstractC2157n0OooO0o0 = C3564oOOO00Oo.OooO0o0();
        if (this == abstractC2157n0OooO0o0) {
            return "Dispatchers.Main";
        }
        try {
            abstractC2157n0O0000o0O = abstractC2157n0OooO0o0.o0000o0O();
        } catch (UnsupportedOperationException unused) {
            abstractC2157n0O0000o0O = null;
        }
        if (this == abstractC2157n0O0000o0O) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        String strO0000o0o = o0000o0o();
        if (strO0000o0o != null) {
            return strO0000o0o;
        }
        return C3453oO0oooo0.OooO00o(this) + '@' + C3453oO0oooo0.OooO0O0(this);
    }
}
