package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3693oOOo0o0o {
    public final C1534eA OooO;
    public final int OooO00o;
    public final C4432ooO0O000 OooO0O0;
    public final GF OooO0OO;
    public final boolean OooO0Oo;
    public final C1534eA OooO0o;
    public final double OooO0o0;
    public final C1534eA OooO0oO;
    public final C1534eA OooO0oo;
    public final C1534eA OooOO0;
    public final C1534eA OooOO0O = C1534eA.OooO0OO(25.0d, 84.0d);

    public C3693oOOo0o0o(C4432ooO0O000 c4432ooO0O000, GF gf, boolean z, double d, C1534eA c1534eA, C1534eA c1534eA2, C1534eA c1534eA3, C1534eA c1534eA4, C1534eA c1534eA5) {
        this.OooO00o = c4432ooO0O000.OooOO0O();
        this.OooO0O0 = c4432ooO0O000;
        this.OooO0OO = gf;
        this.OooO0Oo = z;
        this.OooO0o0 = d;
        this.OooO0o = c1534eA;
        this.OooO0oO = c1534eA2;
        this.OooO0oo = c1534eA3;
        this.OooO = c1534eA4;
        this.OooOO0 = c1534eA5;
    }

    public static double OooO00o(C4432ooO0O000 c4432ooO0O000, double[] dArr, double[] dArr2) {
        double d;
        double dOooO0Oo = c4432ooO0O000.OooO0Oo();
        int i = 0;
        if (dArr2.length != 1) {
            int length = dArr.length;
            while (i <= length - 2) {
                double d2 = dArr[i];
                int i2 = i + 1;
                double d3 = dArr[i2];
                if (d2 >= dOooO0Oo || dOooO0Oo >= d3) {
                    i = i2;
                } else {
                    d = dArr2[i];
                }
            }
            return dOooO0Oo;
        }
        d = dArr2[0];
        return C5585z5.OooO0oO(dOooO0Oo + d);
    }
}
