package com.ninja.engine;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.Au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0461Au {
    public static final String OooO0o = "SplineSet";
    public AbstractC3387oO0o0ooo OooO00o;
    public int[] OooO0O0 = new int[10];
    public float[] OooO0OO = new float[10];
    public int OooO0Oo;
    public String OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.Au$OooO00o */
    public static class OooO00o extends AbstractC0461Au {
        public String OooO0oO;
        public long OooO0oo;

        public OooO00o(String str, long j) {
            this.OooO0oO = str;
            this.OooO0oo = j;
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooO0oo(InterfaceC1967kC interfaceC1967kC, float f) {
            interfaceC1967kC.OooO0O0(interfaceC1967kC.OooO0o0(this.OooO0oO), OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Au$OooO0O0 */
    public static class OooO0O0 extends AbstractC0461Au {
        public float[] OooO;
        public String OooO0oO;
        public C4906oooooOO0.OooO00o OooO0oo;

        public OooO0O0(String str, C4906oooooOO0.OooO00o oooO00o) {
            this.OooO0oO = str.split(",")[1];
            this.OooO0oo = oooO00o;
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooO0oO(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooOO0(int i) {
            int iOooO0o = this.OooO0oo.OooO0o();
            int iOooO0oo = this.OooO0oo.OooO0oO(0).OooO0oo();
            double[] dArr = new double[iOooO0o];
            this.OooO = new float[iOooO0oo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iOooO0o, iOooO0oo);
            for (int i2 = 0; i2 < iOooO0o; i2++) {
                int iOooO0Oo = this.OooO0oo.OooO0Oo(i2);
                C3359oO0o c3359oO0oOooO0oO = this.OooO0oo.OooO0oO(i2);
                dArr[i2] = ((double) iOooO0Oo) * 0.01d;
                c3359oO0oOooO0oO.OooO0o0(this.OooO);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.OooO;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        public void OooOO0O(int i, C3359oO0o c3359oO0o) {
            this.OooO0oo.OooO00o(i, c3359oO0o);
        }

        public void OooOO0o(CI ci, float f) {
            this.OooO00o.OooO0o0(f, this.OooO);
            ci.OooOoo0(this.OooO0oo.OooO0oO(0), this.OooO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Au$OooO0OO */
    public static class OooO0OO extends AbstractC0461Au {
        public float[] OooO;
        public String OooO0oO;
        public C4906oooooOO0.OooO0O0 OooO0oo;

        public OooO0OO(String str, C4906oooooOO0.OooO0O0 oooO0O0) {
            this.OooO0oO = str.split(",")[1];
            this.OooO0oo = oooO0O0;
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooO0oO(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooO0oo(InterfaceC1967kC interfaceC1967kC, float f) {
            OooOO0o((C5393w7) interfaceC1967kC, f);
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooOO0(int i) {
            int iOooO0o = this.OooO0oo.OooO0o();
            int iOooOOo = this.OooO0oo.OooO0oO(0).OooOOo();
            double[] dArr = new double[iOooO0o];
            this.OooO = new float[iOooOOo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iOooO0o, iOooOOo);
            for (int i2 = 0; i2 < iOooO0o; i2++) {
                int iOooO0Oo = this.OooO0oo.OooO0Oo(i2);
                C3392oO0oO00o c3392oO0oO00oOooO0oO = this.OooO0oo.OooO0oO(i2);
                dArr[i2] = ((double) iOooO0Oo) * 0.01d;
                c3392oO0oO00oOooO0oO.OooOOOO(this.OooO);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.OooO;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        public void OooOO0O(int i, C3392oO0oO00o c3392oO0oO00o) {
            this.OooO0oo.OooO00o(i, c3392oO0oO00o);
        }

        public void OooOO0o(C5393w7 c5393w7, float f) {
            this.OooO00o.OooO0o0(f, this.OooO);
            this.OooO0oo.OooO0oO(0).OooOo0o(c5393w7, this.OooO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Au$OooO0Oo, reason: case insensitive filesystem */
    public static class C0462OooO0Oo {
        public static void OooO00o(int[] iArr, float[] fArr, int i, int i2) {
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

        public static int OooO0O0(int[] iArr, float[] fArr, int i, int i2) {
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

        public static void OooO0OO(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    public static AbstractC0461Au OooO0Oo(String str, C4906oooooOO0.OooO00o oooO00o) {
        return new OooO0O0(str, oooO00o);
    }

    public static AbstractC0461Au OooO0o(String str, long j) {
        return new OooO00o(str, j);
    }

    public static AbstractC0461Au OooO0o0(String str, C4906oooooOO0.OooO0O0 oooO0O0) {
        return new OooO0OO(str, oooO0O0);
    }

    public void OooO(String str) {
        this.OooO0o0 = str;
    }

    public float OooO00o(float f) {
        return (float) this.OooO00o.OooO0OO(f, 0);
    }

    public AbstractC3387oO0o0ooo OooO0O0() {
        return this.OooO00o;
    }

    public float OooO0OO(float f) {
        return (float) this.OooO00o.OooO0o(f, 0);
    }

    public void OooO0oO(int i, float f) {
        int[] iArr = this.OooO0O0;
        if (iArr.length < this.OooO0Oo + 1) {
            this.OooO0O0 = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.OooO0OO;
            this.OooO0OO = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.OooO0O0;
        int i2 = this.OooO0Oo;
        iArr2[i2] = i;
        this.OooO0OO[i2] = f;
        this.OooO0Oo = i2 + 1;
    }

    public void OooO0oo(InterfaceC1967kC interfaceC1967kC, float f) {
        interfaceC1967kC.OooO0O0(C1859jC.OooO00o(this.OooO0o0), OooO00o(f));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public void OooOO0(int i) {
        int i2 = this.OooO0Oo;
        if (i2 == 0) {
            return;
        }
        C0462OooO0Oo.OooO00o(this.OooO0O0, this.OooO0OO, 0, i2 - 1);
        int i3 = 1;
        for (int i4 = 1; i4 < this.OooO0Oo; i4++) {
            int[] iArr = this.OooO0O0;
            if (iArr[i4 - 1] != iArr[i4]) {
                i3++;
            }
        }
        double[] dArr = new double[i3];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, 1);
        int i5 = 0;
        for (int i6 = 0; i6 < this.OooO0Oo; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.OooO0O0;
                if (iArr2[i6] != iArr2[i6 - 1]) {
                    dArr[i5] = ((double) this.OooO0O0[i6]) * 0.01d;
                    dArr2[i5][0] = this.OooO0OO[i6];
                    i5++;
                }
            } else {
                dArr[i5] = ((double) this.OooO0O0[i6]) * 0.01d;
                dArr2[i5][0] = this.OooO0OO[i6];
                i5++;
            }
        }
        this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.OooO0o0;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.OooO0Oo; i++) {
            str = str + "[" + this.OooO0O0[i] + " , " + decimalFormat.format(this.OooO0OO[i]) + "] ";
        }
        return str;
    }
}
