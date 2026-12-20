package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class o0O00OO0 extends AbstractC3387oO0o0ooo {
    public static final String OooO = "LinearCurveFit";
    public double[] OooO0Oo;
    public double OooO0o;
    public double[][] OooO0o0;
    public boolean OooO0oO = true;
    public double[] OooO0oo;

    public o0O00OO0(double[] dArr, double[][] dArr2) {
        this.OooO0o = Double.NaN;
        int length = dArr2[0].length;
        this.OooO0oo = new double[length];
        this.OooO0Oo = dArr;
        this.OooO0o0 = dArr2;
        if (length > 2) {
            double d = 0.0d;
            double d2 = 0.0d;
            int i = 0;
            while (i < dArr.length) {
                double d3 = dArr2[i][0];
                if (i > 0) {
                    Math.hypot(d3 - d, d3 - d2);
                }
                i++;
                d = d3;
                d2 = d;
            }
            this.OooO0o = 0.0d;
        }
    }

    public final double OooO(double d) {
        if (Double.isNaN(this.OooO0o)) {
            return 0.0d;
        }
        double[] dArr = this.OooO0Oo;
        int length = dArr.length;
        if (d <= dArr[0]) {
            return 0.0d;
        }
        int i = length - 1;
        if (d >= dArr[i]) {
            return this.OooO0o;
        }
        double dHypot = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i2 = 0;
        while (i2 < i) {
            double[] dArr2 = this.OooO0o0[i2];
            double d4 = dArr2[0];
            double d5 = dArr2[1];
            if (i2 > 0) {
                dHypot += Math.hypot(d4 - d2, d5 - d3);
            }
            double[] dArr3 = this.OooO0Oo;
            double d6 = dArr3[i2];
            if (d == d6) {
                return dHypot;
            }
            int i3 = i2 + 1;
            double d7 = dArr3[i3];
            if (d < d7) {
                double d8 = (d - d6) / (d7 - d6);
                double[][] dArr4 = this.OooO0o0;
                double[] dArr5 = dArr4[i2];
                double d9 = dArr5[0];
                double[] dArr6 = dArr4[i3];
                double d10 = 1.0d - d8;
                return dHypot + Math.hypot(d5 - ((dArr5[1] * d10) + (dArr6[1] * d8)), d4 - ((d9 * d10) + (dArr6[0] * d8)));
            }
            i2 = i3;
            d2 = d4;
            d3 = d5;
        }
        return 0.0d;
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double OooO0OO(double d, int i) {
        double d2;
        double[] dArr = this.OooO0Oo;
        int length = dArr.length;
        int i2 = 0;
        if (this.OooO0oO) {
            double d3 = dArr[0];
            if (d <= d3) {
                d2 = this.OooO0o0[0][i];
            } else {
                int i3 = length - 1;
                d3 = dArr[i3];
                if (d >= d3) {
                    d2 = this.OooO0o0[i3][i];
                }
            }
            return d2 + ((d - d3) * OooO0o(d3, i));
        }
        if (d <= dArr[0]) {
            return this.OooO0o0[0][i];
        }
        int i4 = length - 1;
        if (d >= dArr[i4]) {
            return this.OooO0o0[i4][i];
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.OooO0Oo;
            double d4 = dArr2[i2];
            if (d == d4) {
                return this.OooO0o0[i2][i];
            }
            int i5 = i2 + 1;
            double d5 = dArr2[i5];
            if (d < d5) {
                double d6 = (d - d4) / (d5 - d4);
                double[][] dArr3 = this.OooO0o0;
                return (dArr3[i2][i] * (1.0d - d6)) + (dArr3[i5][i] * d6);
            }
            i2 = i5;
        }
        return 0.0d;
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0Oo(double d, double[] dArr) {
        double[] dArr2 = this.OooO0Oo;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.OooO0o0[0].length;
        if (this.OooO0oO) {
            double d2 = dArr2[0];
            if (d <= d2) {
                OooO0oO(d2, this.OooO0oo);
                for (int i2 = 0; i2 < length2; i2++) {
                    dArr[i2] = this.OooO0o0[0][i2] + ((d - this.OooO0Oo[0]) * this.OooO0oo[i2]);
                }
                return;
            }
            int i3 = length - 1;
            double d3 = dArr2[i3];
            if (d >= d3) {
                OooO0oO(d3, this.OooO0oo);
                while (i < length2) {
                    dArr[i] = this.OooO0o0[i3][i] + ((d - this.OooO0Oo[i3]) * this.OooO0oo[i]);
                    i++;
                }
                return;
            }
        } else {
            if (d <= dArr2[0]) {
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = this.OooO0o0[0][i4];
                }
                return;
            }
            int i5 = length - 1;
            if (d >= dArr2[i5]) {
                while (i < length2) {
                    dArr[i] = this.OooO0o0[i5][i];
                    i++;
                }
                return;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            if (d == this.OooO0Oo[i6]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.OooO0o0[i6][i7];
                }
            }
            double[] dArr3 = this.OooO0Oo;
            int i8 = i6 + 1;
            double d4 = dArr3[i8];
            if (d < d4) {
                double d5 = dArr3[i6];
                double d6 = (d - d5) / (d4 - d5);
                while (i < length2) {
                    double[][] dArr4 = this.OooO0o0;
                    dArr[i] = (dArr4[i6][i] * (1.0d - d6)) + (dArr4[i8][i] * d6);
                    i++;
                }
                return;
            }
            i6 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double OooO0o(double d, int i) {
        double[] dArr = this.OooO0Oo;
        int length = dArr.length;
        int i2 = 0;
        double d2 = dArr[0];
        if (d < d2) {
            d = d2;
        } else {
            d2 = dArr[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.OooO0Oo;
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d <= d3) {
                double d4 = d3 - dArr2[i2];
                double[][] dArr3 = this.OooO0o0;
                return (dArr3[i3][i] - dArr3[i2][i]) / d4;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0o0(double d, float[] fArr) {
        double[] dArr = this.OooO0Oo;
        int length = dArr.length;
        int i = 0;
        int length2 = this.OooO0o0[0].length;
        if (this.OooO0oO) {
            double d2 = dArr[0];
            if (d <= d2) {
                OooO0oO(d2, this.OooO0oo);
                for (int i2 = 0; i2 < length2; i2++) {
                    fArr[i2] = (float) (this.OooO0o0[0][i2] + ((d - this.OooO0Oo[0]) * this.OooO0oo[i2]));
                }
                return;
            }
            int i3 = length - 1;
            double d3 = dArr[i3];
            if (d >= d3) {
                OooO0oO(d3, this.OooO0oo);
                while (i < length2) {
                    fArr[i] = (float) (this.OooO0o0[i3][i] + ((d - this.OooO0Oo[i3]) * this.OooO0oo[i]));
                    i++;
                }
                return;
            }
        } else {
            if (d <= dArr[0]) {
                for (int i4 = 0; i4 < length2; i4++) {
                    fArr[i4] = (float) this.OooO0o0[0][i4];
                }
                return;
            }
            int i5 = length - 1;
            if (d >= dArr[i5]) {
                while (i < length2) {
                    fArr[i] = (float) this.OooO0o0[i5][i];
                    i++;
                }
                return;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            if (d == this.OooO0Oo[i6]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) this.OooO0o0[i6][i7];
                }
            }
            double[] dArr2 = this.OooO0Oo;
            int i8 = i6 + 1;
            double d4 = dArr2[i8];
            if (d < d4) {
                double d5 = dArr2[i6];
                double d6 = (d - d5) / (d4 - d5);
                while (i < length2) {
                    double[][] dArr3 = this.OooO0o0;
                    fArr[i] = (float) ((dArr3[i6][i] * (1.0d - d6)) + (dArr3[i8][i] * d6));
                    i++;
                }
                return;
            }
            i6 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public void OooO0oO(double d, double[] dArr) {
        double[] dArr2 = this.OooO0Oo;
        int length = dArr2.length;
        int length2 = this.OooO0o0[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            d = d2;
        } else {
            d2 = dArr2[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i = 0;
        while (i < length - 1) {
            double[] dArr3 = this.OooO0Oo;
            int i2 = i + 1;
            double d3 = dArr3[i2];
            if (d <= d3) {
                double d4 = d3 - dArr3[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    double[][] dArr4 = this.OooO0o0;
                    dArr[i3] = (dArr4[i2][i3] - dArr4[i][i3]) / d4;
                }
                return;
            }
            i = i2;
        }
    }

    @Override // com.ninja.engine.AbstractC3387oO0o0ooo
    public double[] OooO0oo() {
        return this.OooO0Oo;
    }
}
