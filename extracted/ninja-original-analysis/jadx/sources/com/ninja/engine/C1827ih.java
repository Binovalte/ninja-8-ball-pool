package com.ninja.engine;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C1827ih {
    @InterfaceC4663ooOoOooO(from = 0)
    public static int OooO(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }

    public static void OooO00o(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void OooO0O0(boolean z, @InterfaceC1485da Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void OooO0OO(boolean z, @InterfaceC1485da String str, @InterfaceC1485da Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static float OooO0Oo(float f, @InterfaceC1485da String str) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException(str + " must not be NaN");
        }
        if (!Float.isInfinite(f)) {
            return f;
        }
        throw new IllegalArgumentException(str + " must not be infinite");
    }

    public static float OooO0o(float f, float f2, float f3, @InterfaceC1485da String str) {
        if (f < f2) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", str, Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (f <= f3) {
            return f;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", str, Float.valueOf(f2), Float.valueOf(f3)));
    }

    public static double OooO0o0(double d, double d2, double d3, @InterfaceC1485da String str) {
        if (d < d2) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", str, Double.valueOf(d2), Double.valueOf(d3)));
        }
        if (d <= d3) {
            return d;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", str, Double.valueOf(d2), Double.valueOf(d3)));
    }

    public static int OooO0oO(int i, int i2, int i3, @InterfaceC1485da String str) {
        if (i < i2) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        if (i <= i3) {
            return i;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static long OooO0oo(long j, long j2, long j3, @InterfaceC1485da String str) {
        if (j < j2) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Long.valueOf(j2), Long.valueOf(j3)));
        }
        if (j <= j3) {
            return j;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Long.valueOf(j2), Long.valueOf(j3)));
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public static int OooOO0(int i, @InterfaceC0711Ka String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str);
    }

    public static int OooOO0O(int i, int i2) {
        if ((i & i2) == i) {
            return i;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i) + ", but only 0x" + Integer.toHexString(i2) + " are allowed");
    }

    @InterfaceC1485da
    public static <T> T OooOO0o(@InterfaceC0711Ka T t) {
        t.getClass();
        return t;
    }

    public static void OooOOO(boolean z) {
        OooOOOO(z, null);
    }

    @InterfaceC1485da
    public static <T> T OooOOO0(@InterfaceC0711Ka T t, @InterfaceC1485da Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static void OooOOOO(boolean z, @InterfaceC0711Ka String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    @InterfaceC1485da
    public static <T extends CharSequence> T OooOOOo(@InterfaceC0711Ka T t) {
        if (TextUtils.isEmpty(t)) {
            throw new IllegalArgumentException();
        }
        return t;
    }

    @InterfaceC1485da
    public static <T extends CharSequence> T OooOOo(@InterfaceC0711Ka T t, @InterfaceC1485da String str, @InterfaceC1485da Object... objArr) {
        if (TextUtils.isEmpty(t)) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
        return t;
    }

    @InterfaceC1485da
    public static <T extends CharSequence> T OooOOo0(@InterfaceC0711Ka T t, @InterfaceC1485da Object obj) {
        if (TextUtils.isEmpty(t)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return t;
    }
}
