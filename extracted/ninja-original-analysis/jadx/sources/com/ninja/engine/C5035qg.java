package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C5035qg implements InterfaceC4972pg {
    @Override // com.ninja.engine.InterfaceC4972pg
    public double OooO00o(double[] dArr, double[] dArr2) {
        double d = dArr[0] - dArr2[0];
        double d2 = dArr[1] - dArr2[1];
        double d3 = dArr[2] - dArr2[2];
        return (d * d) + (d2 * d2) + (d3 * d3);
    }

    @Override // com.ninja.engine.InterfaceC4972pg
    public int OooO0O0(double[] dArr) {
        return C3171oO000o.OooO0O0(dArr[0], dArr[1], dArr[2]);
    }

    @Override // com.ninja.engine.InterfaceC4972pg
    public double[] OooO0OO(int i) {
        double[] dArrOooOO0o = C3171oO000o.OooOO0o(i);
        return new double[]{dArrOooOO0o[0], dArrOooOO0o[1], dArrOooOO0o[2]};
    }
}
