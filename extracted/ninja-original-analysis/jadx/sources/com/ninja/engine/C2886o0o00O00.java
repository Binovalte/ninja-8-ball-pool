package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o00O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C2886o0o00O00 {
    public static final double[][] OooOO0O = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    public static final double[][] OooOO0o = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};
    public final double OooO;
    public final double OooO00o;
    public final double OooO0O0;
    public final double OooO0OO;
    public final double OooO0Oo;
    public final double OooO0o;
    public final double OooO0o0;
    public final double OooO0oO;
    public final double OooO0oo;
    public final double[] OooOO0 = {0.0d, 0.0d, 0.0d};

    public C2886o0o00O00(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.OooO00o = d;
        this.OooO0O0 = d2;
        this.OooO0OO = d3;
        this.OooO0Oo = d4;
        this.OooO0o0 = d5;
        this.OooO0o = d6;
        this.OooO0oO = d7;
        this.OooO0oo = d8;
        this.OooO = d9;
    }

    public static C2886o0o00O00 OooO0O0(int i) {
        return OooO0OO(i, GH.OooOO0O);
    }

    public static C2886o0o00O00 OooO0OO(int i, GH gh) {
        double dOooOOO = C3171oO000o.OooOOO((16711680 & i) >> 16);
        double dOooOOO2 = C3171oO000o.OooOOO((65280 & i) >> 8);
        double dOooOOO3 = C3171oO000o.OooOOO(i & 255);
        return OooO0oo((0.41233895d * dOooOOO) + (0.35762064d * dOooOOO2) + (0.18051042d * dOooOOO3), (0.2126d * dOooOOO) + (0.7152d * dOooOOO2) + (0.0722d * dOooOOO3), (dOooOOO * 0.01932141d) + (dOooOOO2 * 0.11916382d) + (dOooOOO3 * 0.95034478d), gh);
    }

    public static C2886o0o00O00 OooO0Oo(double d, double d2, double d3) {
        return OooO0o0(d, d2, d3, GH.OooOO0O);
    }

    public static C2886o0o00O00 OooO0o(double d, double d2, double d3) {
        return OooO0oO(d, d2, d3, GH.OooOO0O);
    }

    public static C2886o0o00O00 OooO0o0(double d, double d2, double d3, GH gh) {
        double d4 = d / 100.0d;
        double dOooO0OO = (4.0d / gh.OooO0OO()) * Math.sqrt(d4) * (gh.OooO0O0() + 4.0d) * gh.OooO0o0();
        double dOooO0o0 = d2 * gh.OooO0o0();
        double dSqrt = Math.sqrt(((d2 / Math.sqrt(d4)) * gh.OooO0OO()) / (gh.OooO0O0() + 4.0d)) * 50.0d;
        double radians = Math.toRadians(d3);
        double d5 = (1.7000000000000002d * d) / ((0.007d * d) + 1.0d);
        double dLog1p = 43.859649122807014d * Math.log1p(dOooO0o0 * 0.0228d);
        return new C2886o0o00O00(d3, d2, d, dOooO0OO, dOooO0o0, dSqrt, d5, Math.cos(radians) * dLog1p, Math.sin(radians) * dLog1p);
    }

    public static C2886o0o00O00 OooO0oO(double d, double d2, double d3, GH gh) {
        double dExpm1 = (Math.expm1(Math.hypot(d2, d3) * 0.0228d) / 0.0228d) / gh.OooO0o0();
        double dAtan2 = Math.atan2(d3, d2) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return OooO0o0(d / (1.0d - ((d - 100.0d) * 0.007d)), dExpm1, dAtan2, gh);
    }

    public static C2886o0o00O00 OooO0oo(double d, double d2, double d3, GH gh) {
        double[][] dArr = OooOO0O;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[0] * d) + (dArr2[1] * d2) + (dArr2[2] * d3);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[0] * d) + (dArr3[1] * d2) + (dArr3[2] * d3);
        double[] dArr4 = dArr[2];
        double d6 = (dArr4[0] * d) + (dArr4[1] * d2) + (dArr4[2] * d3);
        double d7 = gh.OooOO0()[0] * d4;
        double d8 = gh.OooOO0()[1] * d5;
        double d9 = gh.OooOO0()[2] * d6;
        double dPow = Math.pow((gh.OooO0Oo() * Math.abs(d7)) / 100.0d, 0.42d);
        double dPow2 = Math.pow((gh.OooO0Oo() * Math.abs(d8)) / 100.0d, 0.42d);
        double dPow3 = Math.pow((gh.OooO0Oo() * Math.abs(d9)) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d7) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d8) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d9) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d10 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
        double d11 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
        double d12 = dSignum2 * 20.0d;
        double d13 = (((dSignum * 20.0d) + d12) + (21.0d * dSignum3)) / 20.0d;
        double d14 = (((dSignum * 40.0d) + d12) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d11, d10));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d15 = degrees;
        double radians = Math.toRadians(d15);
        double dPow4 = Math.pow((d14 * gh.OooO0oO()) / gh.OooO0O0(), gh.OooO0OO() * gh.OooOO0O()) * 100.0d;
        double d16 = dPow4 / 100.0d;
        double dOooO0OO = (4.0d / gh.OooO0OO()) * Math.sqrt(d16) * (gh.OooO0O0() + 4.0d) * gh.OooO0o0();
        double dPow5 = Math.pow(1.64d - Math.pow(0.29d, gh.OooO0o()), 0.73d) * Math.pow(((((((Math.cos(Math.toRadians(d15 < 20.14d ? d15 + 360.0d : d15) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * gh.OooO0oo()) * gh.OooO()) * Math.hypot(d10, d11)) / (d13 + 0.305d), 0.9d);
        double dSqrt = Math.sqrt(d16) * dPow5;
        double dOooO0o0 = dSqrt * gh.OooO0o0();
        double dLog1p = Math.log1p(dOooO0o0 * 0.0228d) * 43.859649122807014d;
        return new C2886o0o00O00(d15, dSqrt, dPow4, dOooO0OO, dOooO0o0, Math.sqrt((dPow5 * gh.OooO0OO()) / (gh.OooO0O0() + 4.0d)) * 50.0d, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), dLog1p * Math.cos(radians), dLog1p * Math.sin(radians));
    }

    public double OooO() {
        return this.OooO0oo;
    }

    public double OooO00o(C2886o0o00O00 c2886o0o00O00) {
        double dOooOOO = OooOOO() - c2886o0o00O00.OooOOO();
        double dOooO = OooO() - c2886o0o00O00.OooO();
        double dOooOO0 = OooOO0() - c2886o0o00O00.OooOO0();
        return Math.pow(Math.sqrt((dOooOOO * dOooOOO) + (dOooO * dOooO) + (dOooOO0 * dOooOO0)), 0.63d) * 1.41d;
    }

    public double OooOO0() {
        return this.OooO;
    }

    public double OooOO0O() {
        return this.OooO0O0;
    }

    public double OooOO0o() {
        return this.OooO00o;
    }

    public double OooOOO() {
        return this.OooO0oO;
    }

    public double OooOOO0() {
        return this.OooO0OO;
    }

    public double OooOOOO() {
        return this.OooO0o0;
    }

    public double OooOOOo() {
        return this.OooO0Oo;
    }

    public int OooOOo() {
        return OooOOoo(GH.OooOO0O);
    }

    public double OooOOo0() {
        return this.OooO0o;
    }

    public int OooOOoo(GH gh) {
        double[] dArrOooOo00 = OooOo00(gh, this.OooOO0);
        return C3171oO000o.OooO0o(dArrOooOo00[0], dArrOooOo00[1], dArrOooOo00[2]);
    }

    public double[] OooOo00(GH gh, double[] dArr) {
        double dPow = Math.pow(((OooOO0O() == 0.0d || OooOOO0() == 0.0d) ? 0.0d : OooOO0O() / Math.sqrt(OooOOO0() / 100.0d)) / Math.pow(1.64d - Math.pow(0.29d, gh.OooO0o()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(OooOO0o());
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double dOooO0O0 = gh.OooO0O0() * Math.pow(OooOOO0() / 100.0d, (1.0d / gh.OooO0OO()) / gh.OooOO0O());
        double dOooO0oo = dCos * 3846.153846153846d * gh.OooO0oo() * gh.OooO();
        double dOooO0oO = dOooO0O0 / gh.OooO0oO();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double d = (((0.305d + dOooO0oO) * 23.0d) * dPow) / (((dOooO0oo * 23.0d) + ((11.0d * dPow) * dCos2)) + ((dPow * 108.0d) * dSin));
        double d2 = dCos2 * d;
        double d3 = d * dSin;
        double d4 = dOooO0oO * 460.0d;
        double d5 = (((451.0d * d2) + d4) + (288.0d * d3)) / 1403.0d;
        double d6 = ((d4 - (891.0d * d2)) - (261.0d * d3)) / 1403.0d;
        double d7 = ((d4 - (d2 * 220.0d)) - (d3 * 6300.0d)) / 1403.0d;
        double dSignum = Math.signum(d5) * (100.0d / gh.OooO0Oo()) * Math.pow(Math.max(0.0d, (Math.abs(d5) * 27.13d) / (400.0d - Math.abs(d5))), 2.380952380952381d);
        double dSignum2 = Math.signum(d6) * (100.0d / gh.OooO0Oo()) * Math.pow(Math.max(0.0d, (Math.abs(d6) * 27.13d) / (400.0d - Math.abs(d6))), 2.380952380952381d);
        double dSignum3 = Math.signum(d7) * (100.0d / gh.OooO0Oo()) * Math.pow(Math.max(0.0d, (Math.abs(d7) * 27.13d) / (400.0d - Math.abs(d7))), 2.380952380952381d);
        double d8 = dSignum / gh.OooOO0()[0];
        double d9 = dSignum2 / gh.OooOO0()[1];
        double d10 = dSignum3 / gh.OooOO0()[2];
        double[][] dArr2 = OooOO0o;
        double[] dArr3 = dArr2[0];
        double d11 = (dArr3[0] * d8) + (dArr3[1] * d9) + (dArr3[2] * d10);
        double[] dArr4 = dArr2[1];
        double d12 = (dArr4[0] * d8) + (dArr4[1] * d9) + (dArr4[2] * d10);
        double[] dArr5 = dArr2[2];
        double d13 = (d8 * dArr5[0]) + (d9 * dArr5[1]) + (d10 * dArr5[2]);
        if (dArr == null) {
            return new double[]{d11, d12, d13};
        }
        dArr[0] = d11;
        dArr[1] = d12;
        dArr[2] = d13;
        return dArr;
    }
}
