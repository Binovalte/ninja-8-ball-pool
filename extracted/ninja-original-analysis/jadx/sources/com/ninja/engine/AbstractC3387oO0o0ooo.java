package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3387oO0o0ooo {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0ooo$OooO00o */
    public static class OooO00o extends AbstractC3387oO0o0ooo {
        public double OooO0Oo;
        public double[] OooO0o0;

        public OooO00o(double d, double[] dArr) {
            this.OooO0Oo = d;
            this.OooO0o0 = dArr;
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public double OooO0OO(double d, int i) {
            return this.OooO0o0[i];
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public void OooO0Oo(double d, double[] dArr) {
            double[] dArr2 = this.OooO0o0;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public double OooO0o(double d, int i) {
            return 0.0d;
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public void OooO0o0(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.OooO0o0;
                if (i >= dArr.length) {
                    return;
                }
                fArr[i] = (float) dArr[i];
                i++;
            }
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public void OooO0oO(double d, double[] dArr) {
            for (int i = 0; i < this.OooO0o0.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // com.ninja.engine.AbstractC3387oO0o0ooo
        public double[] OooO0oo() {
            return new double[]{this.OooO0Oo};
        }
    }

    public static AbstractC3387oO0o0ooo OooO00o(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i != 0) {
            return i != 2 ? new o0O00OO0(dArr, dArr2) : new OooO00o(dArr[0], dArr2[0]);
        }
        return new R6(dArr, dArr2);
    }

    public static AbstractC3387oO0o0ooo OooO0O0(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C2543o00oo0(iArr, dArr, dArr2);
    }

    public abstract double OooO0OO(double d, int i);

    public abstract void OooO0Oo(double d, double[] dArr);

    public abstract double OooO0o(double d, int i);

    public abstract void OooO0o0(double d, float[] fArr);

    public abstract void OooO0oO(double d, double[] dArr);

    public abstract double[] OooO0oo();
}
