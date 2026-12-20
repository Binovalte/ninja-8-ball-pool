package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.Cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0489Cc {
    public static String OooO = "Oscillator";
    public static final int OooOO0 = 0;
    public static final int OooOO0O = 1;
    public static final int OooOO0o = 2;
    public static final int OooOOO = 4;
    public static final int OooOOO0 = 3;
    public static final int OooOOOO = 5;
    public static final int OooOOOo = 6;
    public static final int OooOOo0 = 7;
    public double[] OooO0OO;
    public String OooO0Oo;
    public int OooO0o;
    public R6 OooO0o0;
    public float[] OooO00o = new float[0];
    public double[] OooO0O0 = new double[0];
    public double OooO0oO = 6.283185307179586d;
    public boolean OooO0oo = false;

    public void OooO00o(double d, float f) {
        int length = this.OooO00o.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.OooO0O0, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.OooO0O0 = Arrays.copyOf(this.OooO0O0, length);
        this.OooO00o = Arrays.copyOf(this.OooO00o, length);
        this.OooO0OO = new double[length];
        double[] dArr = this.OooO0O0;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.OooO0O0[iBinarySearch] = d;
        this.OooO00o[iBinarySearch] = f;
        this.OooO0oo = false;
    }

    public double OooO0O0(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.OooO0O0, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.OooO00o;
        float f = fArr[iBinarySearch];
        int i = iBinarySearch - 1;
        float f2 = fArr[i];
        double d2 = f - f2;
        double[] dArr = this.OooO0O0;
        double d3 = dArr[iBinarySearch];
        double d4 = dArr[i];
        double d5 = d2 / (d3 - d4);
        return (d * d5) + (((double) f2) - (d5 * d4));
    }

    public double OooO0OO(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.OooO0O0, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.OooO00o;
        float f = fArr[iBinarySearch];
        int i = iBinarySearch - 1;
        float f2 = fArr[i];
        double d2 = f - f2;
        double[] dArr = this.OooO0O0;
        double d3 = dArr[iBinarySearch];
        double d4 = dArr[i];
        double d5 = d2 / (d3 - d4);
        return this.OooO0OO[i] + ((((double) f2) - (d5 * d4)) * (d - d4)) + ((d5 * ((d * d) - (d4 * d4))) / 2.0d);
    }

    public double OooO0Oo(double d, double d2, double d3) {
        double dOooO0OO = d2 + OooO0OO(d);
        double dOooO0O0 = OooO0O0(d) + d3;
        switch (this.OooO0o) {
            case 1:
                return 0.0d;
            case 2:
                return dOooO0O0 * 4.0d * Math.signum((((dOooO0OO * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dOooO0O0 * 2.0d;
            case 4:
                return (-dOooO0O0) * 2.0d;
            case 5:
                double d4 = this.OooO0oO;
                return (-d4) * dOooO0O0 * Math.sin(d4 * dOooO0OO);
            case 6:
                return dOooO0O0 * 4.0d * ((((dOooO0OO * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.OooO0o0.OooO0o(dOooO0OO % 1.0d, 0);
            default:
                double d5 = this.OooO0oO;
                return dOooO0O0 * d5 * Math.cos(d5 * dOooO0OO);
        }
    }

    public void OooO0o() {
        double d = 0.0d;
        int i = 0;
        while (true) {
            float[] fArr = this.OooO00o;
            if (i >= fArr.length) {
                break;
            }
            d += (double) fArr[i];
            i++;
        }
        double d2 = 0.0d;
        int i2 = 1;
        while (true) {
            float[] fArr2 = this.OooO00o;
            if (i2 >= fArr2.length) {
                break;
            }
            int i3 = i2 - 1;
            float f = (fArr2[i3] + fArr2[i2]) / 2.0f;
            double[] dArr = this.OooO0O0;
            d2 += (dArr[i2] - dArr[i3]) * ((double) f);
            i2++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr3 = this.OooO00o;
            if (i4 >= fArr3.length) {
                break;
            }
            fArr3[i4] = fArr3[i4] * ((float) (d / d2));
            i4++;
        }
        this.OooO0OO[0] = 0.0d;
        int i5 = 1;
        while (true) {
            float[] fArr4 = this.OooO00o;
            if (i5 >= fArr4.length) {
                this.OooO0oo = true;
                return;
            }
            int i6 = i5 - 1;
            float f2 = (fArr4[i6] + fArr4[i5]) / 2.0f;
            double[] dArr2 = this.OooO0O0;
            double d3 = dArr2[i5] - dArr2[i6];
            double[] dArr3 = this.OooO0OO;
            dArr3[i5] = dArr3[i6] + (d3 * ((double) f2));
            i5++;
        }
    }

    public double OooO0o0(double d, double d2) {
        double dAbs;
        double dOooO0OO = OooO0OO(d) + d2;
        switch (this.OooO0o) {
            case 1:
                return Math.signum(0.5d - (dOooO0OO % 1.0d));
            case 2:
                dAbs = Math.abs((((dOooO0OO * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dOooO0OO * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dOooO0OO * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.OooO0oO * (d2 + dOooO0OO));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dOooO0OO * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.OooO0o0.OooO0OO(dOooO0OO % 1.0d, 0);
            default:
                return Math.sin(this.OooO0oO * dOooO0OO);
        }
        return 1.0d - dAbs;
    }

    public void OooO0oO(int i, String str) {
        this.OooO0o = i;
        this.OooO0Oo = str;
        if (str != null) {
            this.OooO0o0 = R6.OooO(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.OooO0O0) + " period=" + Arrays.toString(this.OooO00o);
    }
}
