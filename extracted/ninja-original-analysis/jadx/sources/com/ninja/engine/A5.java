package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public final class A5 {
    public static final float OooO00o = 1.0E-4f;

    public static float OooO00o(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static float OooO0O0(float f, float f2, float f3, float f4, float f5, float f6) {
        return OooO0oO(OooO00o(f, f2, f3, f4), OooO00o(f, f2, f5, f4), OooO00o(f, f2, f5, f6), OooO00o(f, f2, f3, f6));
    }

    public static float OooO0OO(float f, int i) {
        float f2 = i;
        int i2 = (int) (f / f2);
        if (Math.signum(f) * f2 < 0.0f && i2 * i != f) {
            i2--;
        }
        return f - (i2 * i);
    }

    public static int OooO0Oo(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    public static float OooO0o(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    public static boolean OooO0o0(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    public static float OooO0oO(float f, float f2, float f3, float f4) {
        if (f > f2 && f > f3 && f > f4) {
            return f;
        }
        if (f2 <= f3 || f2 <= f4) {
            return f3 > f4 ? f3 : f4;
        }
        return f2;
    }
}
