package com.ninja.engine;

import android.graphics.Color;

/* JADX INFO: renamed from: com.ninja.engine.o0o00O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2887o0o00O0O {
    public static final float[][] OooO00o = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] OooO0O0 = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] OooO0OO = {95.047f, 100.0f, 108.883f};
    public static final float[][] OooO0Oo = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    public static int OooO00o(float f) {
        if (f < 1.0f) {
            return C1864jG.OooOoO0;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = OooO0OO;
        return C3179oO000o0o.OooO0oo(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static float OooO0O0(int i) {
        return OooO0OO(OooO0oO(i));
    }

    public static float OooO0OO(float f) {
        float f2 = f / 100.0f;
        return f2 <= 0.008856452f ? f2 * 903.2963f : (((float) Math.cbrt(f2)) * 116.0f) - 16.0f;
    }

    public static float OooO0Oo(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public static void OooO0o(int i, @InterfaceC1485da float[] fArr) {
        float fOooO0o0 = OooO0o0(Color.red(i));
        float fOooO0o1 = OooO0o0(Color.green(i));
        float fOooO0o2 = OooO0o0(Color.blue(i));
        float[][] fArr2 = OooO0Oo;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * fOooO0o0) + (fArr3[1] * fOooO0o1) + (fArr3[2] * fOooO0o2);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * fOooO0o0) + (fArr4[1] * fOooO0o1) + (fArr4[2] * fOooO0o2);
        float[] fArr5 = fArr2[2];
        fArr[2] = (fOooO0o0 * fArr5[0]) + (fOooO0o1 * fArr5[1]) + (fOooO0o2 * fArr5[2]);
    }

    public static float OooO0o0(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static float OooO0oO(int i) {
        float fOooO0o0 = OooO0o0(Color.red(i));
        float fOooO0o1 = OooO0o0(Color.green(i));
        float fOooO0o2 = OooO0o0(Color.blue(i));
        float[] fArr = OooO0Oo[1];
        return (fOooO0o0 * fArr[0]) + (fOooO0o1 * fArr[1]) + (fOooO0o2 * fArr[2]);
    }

    public static float OooO0oo(float f) {
        return (f > 8.0f ? (float) Math.pow((((double) f) + 16.0d) / 116.0d, 3.0d) : f / 903.2963f) * 100.0f;
    }
}
