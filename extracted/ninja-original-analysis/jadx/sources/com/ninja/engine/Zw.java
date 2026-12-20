package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public abstract class Zw extends AbstractC3293oO0O0ooO implements InterfaceC4250oo0OOo<Object>, Xw {
    public final int OooOo0O;

    public Zw(int i) {
        this(i, null);
    }

    @Override // com.ninja.engine.InterfaceC4250oo0OOo
    public int OooO0o() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo
    @InterfaceC1993ka
    public String toString() {
        if (Oooo000() != null) {
            return super.toString();
        }
        String strOooOo0o = C1906jl.OooOo0o(this);
        C4897ooooo0.OooOOOO(strOooOo0o, "renderLambdaToString(...)");
        return strOooOo0o;
    }

    public Zw(int i, @InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        super(interfaceC3787oOo00OOO);
        this.OooOo0O = i;
    }
}
