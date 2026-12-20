package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public final class HH {
    public static final HH OooOO0O = OooOO0O(C2887o0o00O0O.OooO0OO, (float) ((((double) C2887o0o00O0O.OooO0oo(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    public final float OooO;
    public final float OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;
    public final float OooO0Oo;
    public final float OooO0o;
    public final float OooO0o0;
    public final float[] OooO0oO;
    public final float OooO0oo;
    public final float OooOO0;

    public HH(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.OooO0o = f;
        this.OooO00o = f2;
        this.OooO0O0 = f3;
        this.OooO0OO = f4;
        this.OooO0Oo = f5;
        this.OooO0o0 = f6;
        this.OooO0oO = fArr;
        this.OooO0oo = f7;
        this.OooO = f8;
        this.OooOO0 = f9;
    }

    @InterfaceC1485da
    public static HH OooOO0O(@InterfaceC1485da float[] fArr, float f, float f2, float f3, boolean z) {
        float[][] fArr2 = C2887o0o00O0O.OooO00o;
        float f4 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f5 = fArr3[0] * f4;
        float f6 = fArr[1];
        float f7 = f5 + (fArr3[1] * f6);
        float f8 = fArr[2];
        float f9 = f7 + (fArr3[2] * f8);
        float[] fArr4 = fArr2[1];
        float f10 = (fArr4[0] * f4) + (fArr4[1] * f6) + (fArr4[2] * f8);
        float[] fArr5 = fArr2[2];
        float f11 = (f4 * fArr5[0]) + (f6 * fArr5[1]) + (f8 * fArr5[2]);
        float f12 = (f3 / 10.0f) + 0.8f;
        float fOooO0Oo = ((double) f12) >= 0.9d ? C2887o0o00O0O.OooO0Oo(0.59f, 0.69f, (f12 - 0.9f) * 10.0f) : C2887o0o00O0O.OooO0Oo(0.525f, 0.59f, (f12 - 0.8f) * 10.0f);
        float fExp = z ? 1.0f : (1.0f - (((float) Math.exp(((-f) - 42.0f) / 92.0f)) * 0.2777778f)) * f12;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f9) * fExp) + 1.0f) - fExp, (((100.0f / f10) * fExp) + 1.0f) - fExp, (((100.0f / f11) * fExp) + 1.0f) - fExp};
        float f13 = 1.0f / ((5.0f * f) + 1.0f);
        float f14 = f13 * f13 * f13 * f13;
        float f15 = 1.0f - f14;
        float fCbrt = (f14 * f) + (0.1f * f15 * f15 * ((float) Math.cbrt(((double) f) * 5.0d)));
        float fOooO0oo = C2887o0o00O0O.OooO0oo(f2) / fArr[1];
        double d2 = fOooO0oo;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f9)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f10)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f11)) / 100.0d, 0.42d)};
        float f16 = fArr7[0];
        float f17 = (f16 * 400.0f) / (f16 + 27.13f);
        float f18 = fArr7[1];
        float f19 = (f18 * 400.0f) / (f18 + 27.13f);
        float f20 = fArr7[2];
        float[] fArr8 = {f17, f19, (400.0f * f20) / (f20 + 27.13f)};
        return new HH(fOooO0oo, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fOooO0Oo, f12, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    @InterfaceC1485da
    public float[] OooO() {
        return this.OooO0oO;
    }

    public float OooO00o() {
        return this.OooO00o;
    }

    public float OooO0O0() {
        return this.OooO0Oo;
    }

    public float OooO0OO() {
        return this.OooO0oo;
    }

    public float OooO0Oo() {
        return this.OooO;
    }

    public float OooO0o() {
        return this.OooO0O0;
    }

    public float OooO0o0() {
        return this.OooO0o;
    }

    public float OooO0oO() {
        return this.OooO0o0;
    }

    public float OooO0oo() {
        return this.OooO0OO;
    }

    public float OooOO0() {
        return this.OooOO0;
    }
}
