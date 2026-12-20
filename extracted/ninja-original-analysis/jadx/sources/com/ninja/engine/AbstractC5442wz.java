package com.ninja.engine;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.ninja.engine.wz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5442wz {
    public static final String OooOO0O = "SplineSet";
    public static final int OooOO0o = 0;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static float OooOOOO = 6.2831855f;
    public long OooO;
    public AbstractC3387oO0o0ooo OooO00o;
    public String OooO0o;
    public int OooO0o0;
    public int OooO0O0 = 0;
    public int[] OooO0OO = new int[10];
    public float[][] OooO0Oo = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    public float[] OooO0oO = new float[3];
    public boolean OooO0oo = false;
    public float OooOO0 = Float.NaN;

    /* JADX INFO: renamed from: com.ninja.engine.wz$OooO00o */
    public static class OooO00o extends AbstractC5442wz {
        public String OooOOOo;
        public C4906oooooOO0.OooO0OO OooOOo = new C4906oooooOO0.OooO0OO();
        public C4906oooooOO0.OooO00o OooOOo0;
        public float[] OooOOoo;
        public float[] OooOo00;

        public OooO00o(String str, C4906oooooOO0.OooO00o oooO00o) {
            this.OooOOOo = str.split(",")[1];
            this.OooOOo0 = oooO00o;
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0OO(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0o(int i) {
            int iOooO0o = this.OooOOo0.OooO0o();
            int iOooO0oo = this.OooOOo0.OooO0oO(0).OooO0oo();
            double[] dArr = new double[iOooO0o];
            int i2 = iOooO0oo + 2;
            this.OooOOoo = new float[i2];
            this.OooOo00 = new float[iOooO0oo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iOooO0o, i2);
            for (int i3 = 0; i3 < iOooO0o; i3++) {
                int iOooO0Oo = this.OooOOo0.OooO0Oo(i3);
                C3359oO0o c3359oO0oOooO0oO = this.OooOOo0.OooO0oO(i3);
                float[] fArrOooO0oO = this.OooOOo.OooO0oO(i3);
                dArr[i3] = ((double) iOooO0Oo) * 0.01d;
                c3359oO0oOooO0oO.OooO0o0(this.OooOOoo);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.OooOOoo;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iOooO0oo] = fArrOooO0oO[0];
                dArr3[iOooO0oo + 1] = fArrOooO0oO[1];
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        public void OooO0oO(int i, C3359oO0o c3359oO0o, float f, int i2, float f2) {
            this.OooOOo0.OooO00o(i, c3359oO0o);
            this.OooOOo.OooO00o(i, new float[]{f, f2});
            this.OooO0O0 = Math.max(this.OooO0O0, i2);
        }

        public boolean OooO0oo(C5393w7 c5393w7, float f, long j, C4898ooooo00 c4898ooooo00) {
            this.OooO00o.OooO0o0(f, this.OooOOoo);
            float[] fArr = this.OooOOoo;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.OooO;
            if (Float.isNaN(this.OooOO0)) {
                float fOooO00o = c4898ooooo00.OooO00o(c5393w7, this.OooOOOo, 0);
                this.OooOO0 = fOooO00o;
                if (Float.isNaN(fOooO00o)) {
                    this.OooOO0 = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.OooOO0) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.OooOO0 = f4;
            this.OooO = j;
            float fOooO00o2 = OooO00o(f4);
            this.OooO0oo = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.OooOo00;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.OooO0oo;
                float f5 = this.OooOOoo[i];
                this.OooO0oo = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fOooO00o2) + f3;
                i++;
            }
            c5393w7.Oooo0o(this.OooOOo0.OooO0oO(0), this.OooOo00);
            if (f2 != 0.0f) {
                this.OooO0oo = true;
            }
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.wz$OooO0O0 */
    public static class OooO0O0 extends AbstractC5442wz {
        public String OooOOOo;
        public C4906oooooOO0.OooO0OO OooOOo = new C4906oooooOO0.OooO0OO();
        public C4906oooooOO0.OooO0O0 OooOOo0;
        public float[] OooOOoo;
        public float[] OooOo00;

        public OooO0O0(String str, C4906oooooOO0.OooO0O0 oooO0O0) {
            this.OooOOOo = str.split(",")[1];
            this.OooOOo0 = oooO0O0;
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0OO(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0o(int i) {
            int iOooO0o = this.OooOOo0.OooO0o();
            int iOooOOo = this.OooOOo0.OooO0oO(0).OooOOo();
            double[] dArr = new double[iOooO0o];
            int i2 = iOooOOo + 2;
            this.OooOOoo = new float[i2];
            this.OooOo00 = new float[iOooOOo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iOooO0o, i2);
            for (int i3 = 0; i3 < iOooO0o; i3++) {
                int iOooO0Oo = this.OooOOo0.OooO0Oo(i3);
                C3392oO0oO00o c3392oO0oO00oOooO0oO = this.OooOOo0.OooO0oO(i3);
                float[] fArrOooO0oO = this.OooOOo.OooO0oO(i3);
                dArr[i3] = ((double) iOooO0Oo) * 0.01d;
                c3392oO0oO00oOooO0oO.OooOOOO(this.OooOOoo);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.OooOOoo;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iOooOOo] = fArrOooO0oO[0];
                dArr3[iOooOOo + 1] = fArrOooO0oO[1];
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        public void OooO0oO(int i, C3392oO0oO00o c3392oO0oO00o, float f, int i2, float f2) {
            this.OooOOo0.OooO00o(i, c3392oO0oO00o);
            this.OooOOo.OooO00o(i, new float[]{f, f2});
            this.OooO0O0 = Math.max(this.OooO0O0, i2);
        }

        public boolean OooO0oo(C5393w7 c5393w7, float f, long j, C4898ooooo00 c4898ooooo00) {
            this.OooO00o.OooO0o0(f, this.OooOOoo);
            float[] fArr = this.OooOOoo;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.OooO;
            if (Float.isNaN(this.OooOO0)) {
                float fOooO00o = c4898ooooo00.OooO00o(c5393w7, this.OooOOOo, 0);
                this.OooOO0 = fOooO00o;
                if (Float.isNaN(fOooO00o)) {
                    this.OooOO0 = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.OooOO0) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.OooOO0 = f4;
            this.OooO = j;
            float fOooO00o2 = OooO00o(f4);
            this.OooO0oo = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.OooOo00;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.OooO0oo;
                float f5 = this.OooOOoo[i];
                this.OooO0oo = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fOooO00o2) + f3;
                i++;
            }
            this.OooOOo0.OooO0oO(0).OooOo0o(c5393w7, this.OooOo00);
            if (f2 != 0.0f) {
                this.OooO0oo = true;
            }
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.wz$OooO0OO */
    public static class OooO0OO {
        public static void OooO00o(int[] iArr, float[][] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = iArr2[i3 - 1];
                int i5 = i3 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int iOooO0O0 = OooO0O0(iArr, fArr, i4, i6);
                    iArr2[i5] = iOooO0O0 - 1;
                    iArr2[i3 - 1] = i4;
                    int i7 = i3 + 1;
                    iArr2[i3] = i6;
                    i3 += 2;
                    iArr2[i7] = iOooO0O0 + 1;
                } else {
                    i3 = i5;
                }
            }
        }

        public static int OooO0O0(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    OooO0OO(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            OooO0OO(iArr, fArr, i4, i2);
            return i4;
        }

        public static void OooO0OO(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    public float OooO00o(float f) {
        float fAbs;
        switch (this.OooO0O0) {
            case 1:
                return Math.signum(f * OooOOOO);
            case 2:
                fAbs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * OooOOOO);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f * OooOOOO);
        }
        return 1.0f - fAbs;
    }

    public AbstractC3387oO0o0ooo OooO0O0() {
        return this.OooO00o;
    }

    public void OooO0OO(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.OooO0OO;
        int i3 = this.OooO0o0;
        iArr[i3] = i;
        float[] fArr = this.OooO0Oo[i3];
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.OooO0O0 = Math.max(this.OooO0O0, i2);
        this.OooO0o0++;
    }

    public void OooO0Oo(long j) {
        this.OooO = j;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void OooO0o(int i) {
        int i2 = this.OooO0o0;
        if (i2 == 0) {
            System.err.println("Error no points added to " + this.OooO0o);
            return;
        }
        OooO0OO.OooO00o(this.OooO0OO, this.OooO0Oo, 0, i2 - 1);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.OooO0OO;
            if (i3 >= iArr.length) {
                break;
            }
            if (iArr[i3] != iArr[i3 - 1]) {
                i4++;
            }
            i3++;
        }
        if (i4 == 0) {
            i4 = 1;
        }
        double[] dArr = new double[i4];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i4, 3);
        int i5 = 0;
        for (int i6 = 0; i6 < this.OooO0o0; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.OooO0OO;
                if (iArr2[i6] != iArr2[i6 - 1]) {
                    dArr[i5] = ((double) this.OooO0OO[i6]) * 0.01d;
                    double[] dArr3 = dArr2[i5];
                    float[] fArr = this.OooO0Oo[i6];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i5++;
                }
            } else {
                dArr[i5] = ((double) this.OooO0OO[i6]) * 0.01d;
                double[] dArr4 = dArr2[i5];
                float[] fArr2 = this.OooO0Oo[i6];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i5++;
            }
        }
        this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
    }

    public void OooO0o0(String str) {
        this.OooO0o = str;
    }

    public String toString() {
        String str = this.OooO0o;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.OooO0o0; i++) {
            str = str + "[" + this.OooO0OO[i] + " , " + decimalFormat.format(this.OooO0Oo[i]) + "] ";
        }
        return str;
    }
}
