package com.ninja.engine;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.oooooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4910oooooOo0 {
    public static final String OooO0oo = "KeyCycleOscillator";
    public AbstractC3387oO0o0ooo OooO00o;
    public OooO0OO OooO0O0;
    public String OooO0OO;
    public int OooO0Oo = 0;
    public String OooO0o0 = null;
    public int OooO0o = 0;
    public ArrayList<C4912OooO0o0> OooO0oO = new ArrayList<>();

    /* JADX INFO: renamed from: com.ninja.engine.oooooOo0$OooO00o */
    public class OooO00o implements Comparator<C4912OooO0o0> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(C4912OooO0o0 c4912OooO0o0, C4912OooO0o0 c4912OooO0o1) {
            return Integer.compare(c4912OooO0o0.OooO00o, c4912OooO0o1.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOo0$OooO0O0 */
    public static class OooO0O0 extends AbstractC4910oooooOo0 {
        public String OooO;
        public int OooOO0;

        public OooO0O0(String str) {
            this.OooO = str;
            this.OooOO0 = C2102mC.OooO00o(str);
        }

        @Override // com.ninja.engine.AbstractC4910oooooOo0
        public void OooO0oo(C5393w7 c5393w7, float f) {
            c5393w7.OooO0O0(this.OooOO0, OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOo0$OooO0OO */
    public static class OooO0OO {
        public static final String OooOOo = "CycleOscillator";
        public static final int OooOOo0 = -1;
        public float[] OooO;
        public final int OooO00o;
        public C0489Cc OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;
        public float[] OooO0o;
        public final int OooO0o0;
        public double[] OooO0oO;
        public float[] OooO0oo;
        public float[] OooOO0;
        public float[] OooOO0O;
        public int OooOO0o;
        public double[] OooOOO;
        public AbstractC3387oO0o0ooo OooOOO0;
        public double[] OooOOOO;
        public float OooOOOo;

        public OooO0OO(int i, String str, int i2, int i3) {
            C0489Cc c0489Cc = new C0489Cc();
            this.OooO0O0 = c0489Cc;
            this.OooO0OO = 0;
            this.OooO0Oo = 1;
            this.OooO0o0 = 2;
            this.OooOO0o = i;
            this.OooO00o = i2;
            c0489Cc.OooO0oO(i, str);
            this.OooO0o = new float[i3];
            this.OooO0oO = new double[i3];
            this.OooO0oo = new float[i3];
            this.OooO = new float[i3];
            this.OooOO0 = new float[i3];
            this.OooOO0O = new float[i3];
        }

        public double OooO00o() {
            return this.OooOOO[1];
        }

        public double OooO0O0(float f) {
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOO0;
            if (abstractC3387oO0o0ooo != null) {
                double d = f;
                abstractC3387oO0o0ooo.OooO0oO(d, this.OooOOOO);
                this.OooOOO0.OooO0Oo(d, this.OooOOO);
            } else {
                double[] dArr = this.OooOOOO;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d2 = f;
            double dOooO0o0 = this.OooO0O0.OooO0o0(d2, this.OooOOO[1]);
            double dOooO0Oo = this.OooO0O0.OooO0Oo(d2, this.OooOOO[1], this.OooOOOO[1]);
            double[] dArr2 = this.OooOOOO;
            return dArr2[0] + (dOooO0o0 * dArr2[2]) + (dOooO0Oo * this.OooOOO[2]);
        }

        public double OooO0OO(float f) {
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOO0;
            if (abstractC3387oO0o0ooo != null) {
                abstractC3387oO0o0ooo.OooO0Oo(f, this.OooOOO);
            } else {
                double[] dArr = this.OooOOO;
                dArr[0] = this.OooO[0];
                dArr[1] = this.OooOO0[0];
                dArr[2] = this.OooO0o[0];
            }
            double[] dArr2 = this.OooOOO;
            return dArr2[0] + (this.OooO0O0.OooO0o0(f, dArr2[1]) * this.OooOOO[2]);
        }

        public void OooO0Oo(int i, int i2, float f, float f2, float f3, float f4) {
            this.OooO0oO[i] = ((double) i2) / 100.0d;
            this.OooO0oo[i] = f;
            this.OooO[i] = f2;
            this.OooOO0[i] = f3;
            this.OooO0o[i] = f4;
        }

        public void OooO0o0(float f) {
            this.OooOOOo = f;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.OooO0oO.length, 3);
            float[] fArr = this.OooO0o;
            this.OooOOO = new double[fArr.length + 2];
            this.OooOOOO = new double[fArr.length + 2];
            if (this.OooO0oO[0] > 0.0d) {
                this.OooO0O0.OooO00o(0.0d, this.OooO0oo[0]);
            }
            double[] dArr2 = this.OooO0oO;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.OooO0O0.OooO00o(1.0d, this.OooO0oo[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                double[] dArr3 = dArr[i];
                dArr3[0] = this.OooO[i];
                dArr3[1] = this.OooOO0[i];
                dArr3[2] = this.OooO0o[i];
                this.OooO0O0.OooO00o(this.OooO0oO[i], this.OooO0oo[i]);
            }
            this.OooO0O0.OooO0o();
            double[] dArr4 = this.OooO0oO;
            this.OooOOO0 = dArr4.length > 1 ? AbstractC3387oO0o0ooo.OooO00o(0, dArr4, dArr) : null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOo0$OooO0Oo, reason: case insensitive filesystem */
    public static class C4911OooO0Oo extends AbstractC4910oooooOo0 {
        public String OooO;
        public int OooOO0;

        public C4911OooO0Oo(String str) {
            this.OooO = str;
            this.OooOO0 = C2102mC.OooO00o(str);
        }

        @Override // com.ninja.engine.AbstractC4910oooooOo0
        public void OooO0oo(C5393w7 c5393w7, float f) {
            c5393w7.OooO0O0(this.OooOO0, OooO00o(f));
        }

        public void OooOO0o(C5393w7 c5393w7, float f, double d, double d2) {
            c5393w7.OoooO0(OooO00o(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOo0$OooO0o0, reason: case insensitive filesystem */
    public static class C4912OooO0o0 {
        public int OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public float OooO0o0;

        public C4912OooO0o0(int i, float f, float f2, float f3, float f4) {
            this.OooO00o = i;
            this.OooO0O0 = f4;
            this.OooO0OO = f2;
            this.OooO0Oo = f;
            this.OooO0o0 = f3;
        }
    }

    public static AbstractC4910oooooOo0 OooO0Oo(String str) {
        return str.equals("pathRotate") ? new C4911OooO0Oo(str) : new OooO0O0(str);
    }

    public void OooO(String str) {
        this.OooO0OO = str;
    }

    public float OooO00o(float f) {
        return (float) this.OooO0O0.OooO0OO(f);
    }

    public AbstractC3387oO0o0ooo OooO0O0() {
        return this.OooO00o;
    }

    public float OooO0OO(float f) {
        return (float) this.OooO0O0.OooO0O0(f);
    }

    public void OooO0o(int i, int i2, String str, int i3, float f, float f2, float f3, float f4) {
        this.OooO0oO.add(new C4912OooO0o0(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.OooO0o = i3;
        }
        this.OooO0Oo = i2;
        this.OooO0o0 = str;
    }

    public void OooO0oO(int i, int i2, String str, int i3, float f, float f2, float f3, float f4, Object obj) {
        this.OooO0oO.add(new C4912OooO0o0(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.OooO0o = i3;
        }
        this.OooO0Oo = i2;
        OooO0o0(obj);
        this.OooO0o0 = str;
    }

    public void OooOO0(float f) {
        int size = this.OooO0oO.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.OooO0oO, new OooO00o());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.OooO0O0 = new OooO0OO(this.OooO0Oo, this.OooO0o0, this.OooO0o, size);
        int i = 0;
        for (C4912OooO0o0 c4912OooO0o0 : this.OooO0oO) {
            float f2 = c4912OooO0o0.OooO0Oo;
            dArr[i] = ((double) f2) * 0.01d;
            double[] dArr3 = dArr2[i];
            float f3 = c4912OooO0o0.OooO0O0;
            dArr3[0] = f3;
            float f4 = c4912OooO0o0.OooO0OO;
            dArr3[1] = f4;
            float f5 = c4912OooO0o0.OooO0o0;
            dArr3[2] = f5;
            this.OooO0O0.OooO0Oo(i, c4912OooO0o0.OooO00o, f2, f4, f5, f3);
            i++;
            dArr2 = dArr2;
        }
        this.OooO0O0.OooO0o0(f);
        this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(0, dArr, dArr2);
    }

    public boolean OooOO0O() {
        return this.OooO0o == 1;
    }

    public String toString() {
        String str = this.OooO0OO;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (C4912OooO0o0 c4912OooO0o0 : this.OooO0oO) {
            str = str + "[" + c4912OooO0o0.OooO00o + " , " + decimalFormat.format(c4912OooO0o0.OooO0O0) + "] ";
        }
        return str;
    }

    public void OooO0o0(Object obj) {
    }

    public void OooO0oo(C5393w7 c5393w7, float f) {
    }
}
