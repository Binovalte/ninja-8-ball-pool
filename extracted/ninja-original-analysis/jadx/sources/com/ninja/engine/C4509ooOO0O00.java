package com.ninja.engine;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.ninja.engine.ooOO0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4509ooOO0O00 {
    public int OooO00o;
    public OooO00o[][] OooO0O0;
    public int OooO0OO;
    public double[] OooO0Oo;
    public double[][] OooO0o;
    public double OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.ooOO0O00$OooO00o */
    public static class OooO00o {
        public double OooO00o;
        public double OooO0O0;
        public double OooO0OO;
        public double OooO0Oo;

        public OooO00o(double d, double d2, double d3, double d4) {
            this.OooO00o = d;
            this.OooO0O0 = d2;
            this.OooO0OO = d3;
            this.OooO0Oo = d4;
        }

        public double OooO00o(double d) {
            return (((((this.OooO0Oo * d) + this.OooO0OO) * d) + this.OooO0O0) * d) + this.OooO00o;
        }

        public double OooO0O0(double d) {
            return (((this.OooO0Oo * 3.0d * d) + (this.OooO0OO * 2.0d)) * d) + this.OooO0O0;
        }
    }

    public C4509ooOO0O00() {
    }

    public static OooO00o[] OooO0O0(int i, double[] dArr) {
        double[] dArr2 = new double[i];
        double[] dArr3 = new double[i];
        double[] dArr4 = new double[i];
        int i2 = i - 1;
        int i3 = 0;
        dArr2[0] = 0.5d;
        int i4 = 1;
        for (int i5 = 1; i5 < i2; i5++) {
            dArr2[i5] = 1.0d / (4.0d - dArr2[i5 - 1]);
        }
        int i6 = i - 2;
        dArr2[i2] = 1.0d / (2.0d - dArr2[i6]);
        dArr3[0] = (dArr[1] - dArr[0]) * 3.0d * dArr2[0];
        while (i4 < i2) {
            int i7 = i4 + 1;
            int i8 = i4 - 1;
            dArr3[i4] = (((dArr[i7] - dArr[i8]) * 3.0d) - dArr3[i8]) * dArr2[i4];
            i4 = i7;
        }
        double d = (((dArr[i2] - dArr[i6]) * 3.0d) - dArr3[i6]) * dArr2[i2];
        dArr3[i2] = d;
        dArr4[i2] = d;
        while (i6 >= 0) {
            dArr4[i6] = dArr3[i6] - (dArr2[i6] * dArr4[i6 + 1]);
            i6--;
        }
        OooO00o[] oooO00oArr = new OooO00o[i2];
        while (i3 < i2) {
            double d2 = dArr[i3];
            double d3 = dArr4[i3];
            int i9 = i3 + 1;
            double d4 = dArr[i9];
            double d5 = dArr4[i9];
            oooO00oArr[i3] = new OooO00o((float) d2, d3, (((d4 - d2) * 3.0d) - (d3 * 2.0d)) - d5, ((d2 - d4) * 2.0d) + d3 + d5);
            i3 = i9;
        }
        return oooO00oArr;
    }

    public double OooO00o(OooO00o[] oooO00oArr) {
        int i;
        int length = oooO00oArr.length;
        double[] dArr = new double[length];
        double d = 0.0d;
        double d2 = 0.0d;
        double dSqrt = 0.0d;
        while (true) {
            i = 0;
            if (d2 >= 1.0d) {
                break;
            }
            double d3 = 0.0d;
            while (i < length) {
                double d4 = dArr[i];
                double dOooO00o = oooO00oArr[i].OooO00o(d2);
                dArr[i] = dOooO00o;
                double d5 = d4 - dOooO00o;
                d3 += d5 * d5;
                i++;
            }
            if (d2 > 0.0d) {
                dSqrt += Math.sqrt(d3);
            }
            d2 += 0.1d;
        }
        while (i < length) {
            double d6 = dArr[i];
            double dOooO00o2 = oooO00oArr[i].OooO00o(1.0d);
            dArr[i] = dOooO00o2;
            double d7 = d6 - dOooO00o2;
            d += d7 * d7;
            i++;
        }
        return dSqrt + Math.sqrt(d);
    }

    public double OooO0OO(double d, int i) {
        double[] dArr;
        double d2 = d * this.OooO0o0;
        int i2 = 0;
        while (true) {
            dArr = this.OooO0Oo;
            if (i2 >= dArr.length - 1) {
                break;
            }
            double d3 = dArr[i2];
            if (d3 >= d2) {
                break;
            }
            d2 -= d3;
            i2++;
        }
        return this.OooO0O0[i][i2].OooO00o(d2 / dArr[i2]);
    }

    public void OooO0Oo(double d, double[] dArr) {
        double d2 = d * this.OooO0o0;
        int i = 0;
        while (true) {
            double[] dArr2 = this.OooO0Oo;
            if (i >= dArr2.length - 1) {
                break;
            }
            double d3 = dArr2[i];
            if (d3 >= d2) {
                break;
            }
            d2 -= d3;
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.OooO0O0[i2][i].OooO00o(d2 / this.OooO0Oo[i]);
        }
    }

    public void OooO0o(double d, double[] dArr) {
        double d2 = d * this.OooO0o0;
        int i = 0;
        while (true) {
            double[] dArr2 = this.OooO0Oo;
            if (i >= dArr2.length - 1) {
                break;
            }
            double d3 = dArr2[i];
            if (d3 >= d2) {
                break;
            }
            d2 -= d3;
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.OooO0O0[i2][i].OooO0O0(d2 / this.OooO0Oo[i]);
        }
    }

    public void OooO0o0(double d, float[] fArr) {
        double d2 = d * this.OooO0o0;
        int i = 0;
        while (true) {
            double[] dArr = this.OooO0Oo;
            if (i >= dArr.length - 1) {
                break;
            }
            double d3 = dArr[i];
            if (d3 >= d2) {
                break;
            }
            d2 -= d3;
            i++;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = (float) this.OooO0O0[i2][i].OooO00o(d2 / this.OooO0Oo[i]);
        }
    }

    public void OooO0oO(double[][] dArr) {
        int i;
        int length = dArr[0].length;
        this.OooO0OO = length;
        int length2 = dArr.length;
        this.OooO00o = length2;
        this.OooO0o = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        this.OooO0O0 = new OooO00o[this.OooO0OO][];
        for (int i2 = 0; i2 < this.OooO0OO; i2++) {
            for (int i3 = 0; i3 < this.OooO00o; i3++) {
                this.OooO0o[i2][i3] = dArr[i3][i2];
            }
        }
        int i4 = 0;
        while (true) {
            i = this.OooO0OO;
            if (i4 >= i) {
                break;
            }
            OooO00o[][] oooO00oArr = this.OooO0O0;
            double[] dArr2 = this.OooO0o[i4];
            oooO00oArr[i4] = OooO0O0(dArr2.length, dArr2);
            i4++;
        }
        this.OooO0Oo = new double[this.OooO00o - 1];
        this.OooO0o0 = 0.0d;
        OooO00o[] oooO00oArr2 = new OooO00o[i];
        for (int i5 = 0; i5 < this.OooO0Oo.length; i5++) {
            for (int i6 = 0; i6 < this.OooO0OO; i6++) {
                oooO00oArr2[i6] = this.OooO0O0[i6][i5];
            }
            double d = this.OooO0o0;
            double[] dArr3 = this.OooO0Oo;
            double dOooO00o = OooO00o(oooO00oArr2);
            dArr3[i5] = dOooO00o;
            this.OooO0o0 = d + dOooO00o;
        }
    }

    public C4509ooOO0O00(double[][] dArr) {
        OooO0oO(dArr);
    }
}
