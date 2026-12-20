package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.zI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(26)
@SuppressLint({"SoonBlockedPrivateApi"})
public final class C5598zI {
    public static final String OooO00o = "WeightTypeface";
    public static final String OooO0O0 = "native_instance";
    public static final String OooO0OO = "nativeCreateFromTypefaceWithExactStyle";
    public static final Field OooO0Oo;
    public static final Constructor<Typeface> OooO0o;
    public static final Method OooO0o0;

    @InterfaceC4385oo0ooo("sWeightCacheLock")
    public static final C4579ooOOoO00<SparseArray<Typeface>> OooO0oO;
    public static final Object OooO0oo;

    static {
        Field declaredField;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod(OooO0OO, cls, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
        }
        OooO0Oo = declaredField;
        OooO0o0 = declaredMethod;
        OooO0o = declaredConstructor;
        OooO0oO = new C4579ooOOoO00<>(3);
        OooO0oo = new Object();
    }

    @InterfaceC0711Ka
    public static Typeface OooO00o(long j) {
        try {
            return OooO0o.newInstance(Long.valueOf(j));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @InterfaceC0711Ka
    public static Typeface OooO0O0(@InterfaceC1485da Typeface typeface, int i, boolean z) {
        if (!OooO0Oo()) {
            return null;
        }
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (OooO0oo) {
            try {
                long jOooO0OO = OooO0OO(typeface);
                C4579ooOOoO00<SparseArray<Typeface>> c4579ooOOoO00 = OooO0oO;
                SparseArray<Typeface> sparseArrayOooOO0 = c4579ooOOoO00.OooOO0(jOooO0OO);
                if (sparseArrayOooOO0 == null) {
                    sparseArrayOooOO0 = new SparseArray<>(4);
                    c4579ooOOoO00.OooOo00(jOooO0OO, sparseArrayOooOO0);
                } else {
                    Typeface typeface2 = sparseArrayOooOO0.get(i2 == true ? 1 : 0);
                    if (typeface2 != null) {
                        return typeface2;
                    }
                }
                Typeface typefaceOooO00o = OooO00o(OooO0o0(jOooO0OO, i, z));
                sparseArrayOooOO0.put(i2 == true ? 1 : 0, typefaceOooO00o);
                return typefaceOooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long OooO0OO(@InterfaceC1485da Typeface typeface) {
        try {
            return OooO0Oo.getLong(typeface);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean OooO0Oo() {
        return OooO0Oo != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static long OooO0o0(long j, int i, boolean z) {
        try {
            return ((Long) OooO0o0.invoke(null, Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z))).longValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
