package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class GH {
    public static final GH OooOO0O = OooO00o(50.0d);
    public final double OooO;
    public final double OooO00o;
    public final double OooO0O0;
    public final double OooO0OO;
    public final double OooO0Oo;
    public final double OooO0o;
    public final double OooO0o0;
    public final double[] OooO0oO;
    public final double OooO0oo;
    public final double OooOO0;

    public GH(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9) {
        this.OooO0o = d;
        this.OooO00o = d2;
        this.OooO0O0 = d3;
        this.OooO0OO = d4;
        this.OooO0Oo = d5;
        this.OooO0o0 = d6;
        this.OooO0oO = dArr;
        this.OooO0oo = d7;
        this.OooO = d8;
        this.OooOO0 = d9;
    }

    public static GH OooO00o(double d) {
        return OooOO0o(C3171oO000o.OooOOo(), (C3171oO000o.OooOo00(50.0d) * 63.66197723675813d) / 100.0d, d, 2.0d, false);
    }

    public static GH OooOO0o(double[] dArr, double d, double d2, double d3, boolean z) {
        double d4;
        double d5;
        double d6;
        double dMax = Math.max(0.1d, d2);
        double[][] dArr2 = C2886o0o00O00.OooOO0O;
        double d7 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d8 = dArr3[0] * d7;
        double d9 = dArr[1];
        double d10 = d8 + (dArr3[1] * d9);
        double d11 = dArr[2];
        double d12 = d10 + (dArr3[2] * d11);
        double[] dArr4 = dArr2[1];
        double d13 = (dArr4[0] * d7) + (dArr4[1] * d9) + (dArr4[2] * d11);
        double[] dArr5 = dArr2[2];
        double d14 = (d7 * dArr5[0]) + (d9 * dArr5[1]) + (d11 * dArr5[2]);
        double d15 = (d3 / 10.0d) + 0.8d;
        if (d15 >= 0.9d) {
            d4 = (d15 - 0.9d) * 10.0d;
            d5 = 0.59d;
            d6 = 0.69d;
        } else {
            d4 = (d15 - 0.8d) * 10.0d;
            d5 = 0.525d;
            d6 = 0.59d;
        }
        double dOooO0Oo = C5585z5.OooO0Oo(d5, d6, d4);
        double dOooO00o = C5585z5.OooO00o(0.0d, 1.0d, z ? 1.0d : (1.0d - (Math.exp(((-d) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d15);
        double[] dArr6 = {(((100.0d / d12) * dOooO00o) + 1.0d) - dOooO00o, (((100.0d / d13) * dOooO00o) + 1.0d) - dOooO00o, (((100.0d / d14) * dOooO00o) + 1.0d) - dOooO00o};
        double d16 = 5.0d * d;
        double d17 = 1.0d / (d16 + 1.0d);
        double d18 = d17 * d17 * d17 * d17;
        double d19 = 1.0d - d18;
        double dCbrt = (d18 * d) + (0.1d * d19 * d19 * Math.cbrt(d16));
        double dOooOo00 = C3171oO000o.OooOo00(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dOooOo00) + 1.48d;
        double dPow = 0.725d / Math.pow(dOooOo00, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d12) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d13) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d14) / 100.0d, 0.42d)};
        double d20 = dArr7[0];
        double d21 = (d20 * 400.0d) / (d20 + 27.13d);
        double d22 = dArr7[1];
        double d23 = (d22 * 400.0d) / (d22 + 27.13d);
        double d24 = dArr7[2];
        double[] dArr8 = {d21, d23, (400.0d * d24) / (d24 + 27.13d)};
        return new GH(dOooOo00, ((dArr8[0] * 2.0d) + dArr8[1] + (dArr8[2] * 0.05d)) * dPow, dPow, dPow, dOooO0Oo, d15, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }

    public double OooO() {
        return this.OooO0OO;
    }

    public double OooO0O0() {
        return this.OooO00o;
    }

    public double OooO0OO() {
        return this.OooO0Oo;
    }

    public double OooO0Oo() {
        return this.OooO0oo;
    }

    public double OooO0o() {
        return this.OooO0o;
    }

    public double OooO0o0() {
        return this.OooO;
    }

    public double OooO0oO() {
        return this.OooO0O0;
    }

    public double OooO0oo() {
        return this.OooO0o0;
    }

    public double[] OooOO0() {
        return this.OooO0oO;
    }

    public double OooOO0O() {
        return this.OooOO0;
    }
}
