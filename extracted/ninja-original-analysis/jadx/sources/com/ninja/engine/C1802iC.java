package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.iC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1802iC {
    public static final float OooO00o = 0.013888889f;
    public static final float OooO0O0 = 0.03937008f;

    /* JADX INFO: renamed from: com.ninja.engine.iC$OooO00o */
    @InterfaceC1300am(34)
    public static class OooO00o {
        public static float OooO00o(int i, float f, DisplayMetrics displayMetrics) {
            return TypedValue.deriveDimension(i, f, displayMetrics);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.iC$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public static float OooO00o(int i, float f, @InterfaceC1485da DisplayMetrics displayMetrics) {
        float f2;
        float f3;
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO00o(i, f, displayMetrics);
        }
        if (i == 0) {
            return f;
        }
        if (i == 1) {
            float f4 = displayMetrics.density;
            if (f4 == 0.0f) {
                return 0.0f;
            }
            return f / f4;
        }
        if (i == 2) {
            float f5 = displayMetrics.scaledDensity;
            if (f5 == 0.0f) {
                return 0.0f;
            }
            return f / f5;
        }
        if (i == 3) {
            float f6 = displayMetrics.xdpi;
            if (f6 == 0.0f) {
                return 0.0f;
            }
            f2 = f / f6;
            f3 = 0.013888889f;
        } else {
            if (i == 4) {
                float f7 = displayMetrics.xdpi;
                if (f7 == 0.0f) {
                    return 0.0f;
                }
                return f / f7;
            }
            if (i != 5) {
                throw new IllegalArgumentException("Invalid unitToConvertTo " + i);
            }
            float f8 = displayMetrics.xdpi;
            if (f8 == 0.0f) {
                return 0.0f;
            }
            f2 = f / f8;
            f3 = 0.03937008f;
        }
        return f2 / f3;
    }

    public static float OooO0O0(float f, @InterfaceC1485da DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, f, displayMetrics);
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0OO(int i) {
        return i & 15;
    }

    public static float OooO0Oo(float f, @InterfaceC1485da DisplayMetrics displayMetrics) {
        return OooO00o(1, f, displayMetrics);
    }

    public static float OooO0o(float f, @InterfaceC1485da DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(2, f, displayMetrics);
    }

    public static float OooO0o0(float f, @InterfaceC1485da DisplayMetrics displayMetrics) {
        return OooO00o(2, f, displayMetrics);
    }
}
