package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3583oOOO0oo extends AbstractC5552yh<double[]> {

    @InterfaceC1993ka
    public final double[] OooO0Oo;

    public C3583oOOO0oo(int i) {
        super(i);
        this.OooO0Oo = new double[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length;
    }

    public final void OooO0oo(double d) {
        double[] dArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        dArr[iOooO0O0] = d;
    }

    @InterfaceC1993ka
    public final double[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new double[OooO0o()]);
    }
}
