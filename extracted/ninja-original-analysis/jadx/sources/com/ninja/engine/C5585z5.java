package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5585z5 {
    public static int OooO(double d) {
        if (d < 0.0d) {
            return -1;
        }
        return d == 0.0d ? 0 : 1;
    }

    public static double OooO00o(double d, double d2, double d3) {
        if (d3 < d) {
            return d;
        }
        return d3 > d2 ? d2 : d3;
    }

    public static int OooO0O0(int i, int i2, int i3) {
        if (i3 < i) {
            return i;
        }
        return i3 > i2 ? i2 : i3;
    }

    public static double OooO0OO(double d, double d2) {
        return 180.0d - Math.abs(Math.abs(d - d2) - 180.0d);
    }

    public static double OooO0Oo(double d, double d2, double d3) {
        return ((1.0d - d3) * d) + (d3 * d2);
    }

    public static double OooO0o(double d, double d2) {
        return OooO0oO(d2 - d) <= 180.0d ? 1.0d : -1.0d;
    }

    public static double[] OooO0o0(double[] dArr, double[][] dArr2) {
        double d = dArr[0];
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = d2 + (dArr3[1] * d3);
        double d5 = dArr[2];
        double d6 = d4 + (dArr3[2] * d5);
        double[] dArr4 = dArr2[1];
        double d7 = (dArr4[0] * d) + (dArr4[1] * d3) + (dArr4[2] * d5);
        double[] dArr5 = dArr2[2];
        return new double[]{d6, d7, (d * dArr5[0]) + (d3 * dArr5[1]) + (d5 * dArr5[2])};
    }

    public static double OooO0oO(double d) {
        double d2 = d % 360.0d;
        return d2 < 0.0d ? d2 + 360.0d : d2;
    }

    public static int OooO0oo(int i) {
        int i2 = i % 360;
        return i2 < 0 ? i2 + 360 : i2;
    }
}
