package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3171oO000o {
    public static final double[][] OooO00o = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] OooO0O0 = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final double[] OooO0OO = {95.047d, 100.0d, 108.883d};

    public static int OooO(int i) {
        return (i >> 8) & 255;
    }

    public static int OooO00o(int i) {
        return (i >> 24) & 255;
    }

    public static int OooO0O0(double d, double d2, double d3) {
        double[] dArr = OooO0OO;
        double d4 = (d + 16.0d) / 116.0d;
        double d5 = d4 - (d3 / 200.0d);
        return OooO0o(OooOOO0((d2 / 500.0d) + d4) * dArr[0], OooOOO0(d4) * dArr[1], OooOOO0(d5) * dArr[2]);
    }

    public static int OooO0OO(double[] dArr) {
        return OooO0o0(OooO0oo(dArr[0]), OooO0oo(dArr[1]), OooO0oo(dArr[2]));
    }

    public static int OooO0Oo(double d) {
        int iOooO0oo = OooO0oo(OooOo00(d));
        return OooO0o0(iOooO0oo, iOooO0oo, iOooO0oo);
    }

    public static int OooO0o(double d, double d2, double d3) {
        double[][] dArr = OooO0O0;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[0] * d) + (dArr2[1] * d2) + (dArr2[2] * d3);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[0] * d) + (dArr3[1] * d2) + (dArr3[2] * d3);
        double[] dArr4 = dArr[2];
        return OooO0o0(OooO0oo(d4), OooO0oo(d5), OooO0oo((dArr4[0] * d) + (dArr4[1] * d2) + (dArr4[2] * d3)));
    }

    public static int OooO0o0(int i, int i2, int i3) {
        return ((i & 255) << 16) | C1864jG.OooOoO0 | ((i2 & 255) << 8) | (i3 & 255);
    }

    public static int OooO0oO(int i) {
        return i & 255;
    }

    public static int OooO0oo(double d) {
        double d2 = d / 100.0d;
        return C5585z5.OooO0O0(0, 255, (int) Math.round((d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d));
    }

    public static boolean OooOO0(int i) {
        return OooO00o(i) >= 255;
    }

    public static double OooOO0O(double d) {
        return d > 0.008856451679035631d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    public static double[] OooOO0o(int i) {
        double dOooOOO = OooOOO(OooOOo0(i));
        double dOooOOO2 = OooOOO(OooO(i));
        double dOooOOO3 = OooOOO(OooO0oO(i));
        double[][] dArr = OooO00o;
        double[] dArr2 = dArr[0];
        double d = (dArr2[0] * dOooOOO) + (dArr2[1] * dOooOOO2) + (dArr2[2] * dOooOOO3);
        double[] dArr3 = dArr[1];
        double d2 = (dArr3[0] * dOooOOO) + (dArr3[1] * dOooOOO2) + (dArr3[2] * dOooOOO3);
        double[] dArr4 = dArr[2];
        double d3 = (dArr4[0] * dOooOOO) + (dArr4[1] * dOooOOO2) + (dArr4[2] * dOooOOO3);
        double[] dArr5 = OooO0OO;
        double d4 = d / dArr5[0];
        double d5 = d2 / dArr5[1];
        double d6 = d3 / dArr5[2];
        double dOooOO0O = OooOO0O(d4);
        double dOooOO0O2 = OooOO0O(d5);
        return new double[]{(116.0d * dOooOO0O2) - 16.0d, (dOooOO0O - dOooOO0O2) * 500.0d, (dOooOO0O2 - OooOO0O(d6)) * 200.0d};
    }

    public static double OooOOO(int i) {
        double d = ((double) i) / 255.0d;
        return (d <= 0.040449936d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static double OooOOO0(double d) {
        double d2 = d * d * d;
        return d2 > 0.008856451679035631d ? d2 : ((d * 116.0d) - 16.0d) / 903.2962962962963d;
    }

    public static double OooOOOO(int i) {
        return (OooOO0O(OooOOoo(i)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public static double OooOOOo(double d) {
        return (OooOO0O(d / 100.0d) * 116.0d) - 16.0d;
    }

    public static double[] OooOOo() {
        return OooO0OO;
    }

    public static int OooOOo0(int i) {
        return (i >> 16) & 255;
    }

    public static double[] OooOOoo(int i) {
        return C5585z5.OooO0o0(new double[]{OooOOO(OooOOo0(i)), OooOOO(OooO(i)), OooOOO(OooO0oO(i))}, OooO00o);
    }

    public static double OooOo00(double d) {
        return OooOOO0((d + 16.0d) / 116.0d) * 100.0d;
    }
}
