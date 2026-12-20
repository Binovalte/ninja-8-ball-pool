package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0586Fu implements InterfaceC5438wv {
    public static final double OooOO0o = Double.MAX_VALUE;
    public float OooO;
    public double OooO0OO;
    public double OooO0Oo;
    public float OooO0o;
    public double OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public double OooO00o = 0.5d;
    public boolean OooO0O0 = false;
    public int OooOO0O = 0;

    @Override // com.ninja.engine.InterfaceC5438wv
    public float OooO00o() {
        return 0.0f;
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public String OooO0O0(String str, float f) {
        return null;
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public float OooO0OO(float f) {
        return this.OooO0oo;
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public boolean OooO0Oo() {
        double d = ((double) this.OooO0oO) - this.OooO0Oo;
        double d2 = this.OooO0OO;
        double d3 = this.OooO0oo;
        return Math.sqrt((((d3 * d3) * ((double) this.OooO)) + ((d2 * d) * d)) / d2) <= ((double) this.OooOO0);
    }

    public float OooO0o() {
        double d = this.OooO0OO;
        return ((float) (((-d) * (((double) this.OooO0oO) - this.OooO0Oo)) - (this.OooO00o * ((double) this.OooO0oo)))) / this.OooO;
    }

    public final void OooO0o0(double d) {
        if (d <= 0.0d) {
            return;
        }
        double d2 = this.OooO0OO;
        double d3 = this.OooO00o;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d2 / ((double) this.OooO)) * d) * 4.0d)) + 1.0d);
        double d4 = d / ((double) iSqrt);
        int i = 0;
        while (i < iSqrt) {
            float f = this.OooO0oO;
            double d5 = this.OooO0Oo;
            float f2 = this.OooO0oo;
            double d6 = d2;
            double d7 = ((-d2) * (((double) f) - d5)) - (((double) f2) * d3);
            float f3 = this.OooO;
            double d8 = d3;
            double d9 = ((double) f2) + (((d7 / ((double) f3)) * d4) / 2.0d);
            double d10 = ((((-((((double) f) + ((d4 * d9) / 2.0d)) - d5)) * d6) - (d9 * d8)) / ((double) f3)) * d4;
            double d11 = ((double) f2) + (d10 / 2.0d);
            float f4 = f2 + ((float) d10);
            this.OooO0oo = f4;
            float f5 = f + ((float) (d11 * d4));
            this.OooO0oO = f5;
            int i2 = this.OooOO0O;
            if (i2 > 0) {
                if (f5 < 0.0f && (i2 & 1) == 1) {
                    this.OooO0oO = -f5;
                    this.OooO0oo = -f4;
                }
                float f6 = this.OooO0oO;
                if (f6 > 1.0f && (i2 & 2) == 2) {
                    this.OooO0oO = 2.0f - f6;
                    this.OooO0oo = -this.OooO0oo;
                }
            }
            i++;
            d2 = d6;
            d3 = d8;
        }
    }

    public void OooO0oO(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    public void OooO0oo(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        this.OooO0Oo = f2;
        this.OooO00o = f6;
        this.OooO0O0 = false;
        this.OooO0oO = f;
        this.OooO0o0 = f3;
        this.OooO0OO = f5;
        this.OooO = f4;
        this.OooOO0 = f7;
        this.OooOO0O = i;
        this.OooO0o = 0.0f;
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public float getInterpolation(float f) {
        OooO0o0(f - this.OooO0o);
        this.OooO0o = f;
        if (OooO0Oo()) {
            this.OooO0oO = (float) this.OooO0Oo;
        }
        return this.OooO0oO;
    }
}
