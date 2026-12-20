package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC1176Xm extends AbstractC1154Wm implements InterfaceC4250oo0OOo<Object>, Xw {
    public final int OooOo00;

    public AbstractC1176Xm(int i) {
        this(i, null);
    }

    @Override // com.ninja.engine.InterfaceC4250oo0OOo
    public int OooO0o() {
        return this.OooOo00;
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

    public AbstractC1176Xm(int i, @InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        super(interfaceC3787oOo00OOO);
        this.OooOo00 = i;
    }
}
