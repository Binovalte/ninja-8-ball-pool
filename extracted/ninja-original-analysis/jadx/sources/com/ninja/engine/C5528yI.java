package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.yI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(21)
@SuppressLint({"SoonBlockedPrivateApi"})
public final class C5528yI {

    @InterfaceC4385oo0ooo("sWeightCacheLock")
    public static final C4579ooOOoO00<SparseArray<Typeface>> OooO;
    public static final String OooO00o = "WeightTypeface";
    public static final String OooO0O0 = "native_instance";
    public static final String OooO0OO = "nativeCreateFromTypeface";
    public static final String OooO0Oo = "nativeCreateWeightAlias";
    public static final Method OooO0o;
    public static final Field OooO0o0;
    public static final Method OooO0oO;
    public static final Constructor<Typeface> OooO0oo;
    public static final Object OooOO0;

    static {
        Field declaredField;
        Method declaredMethod;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            declaredMethod2 = Typeface.class.getDeclaredMethod(OooO0OO, cls, cls2);
            declaredMethod2.setAccessible(true);
            declaredMethod = Typeface.class.getDeclaredMethod(OooO0Oo, cls, cls2);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredMethod = null;
            declaredConstructor = null;
            declaredMethod2 = null;
        }
        OooO0o0 = declaredField;
        OooO0o = declaredMethod2;
        OooO0oO = declaredMethod;
        OooO0oo = declaredConstructor;
        OooO = new C4579ooOOoO00<>(3);
        OooOO0 = new Object();
    }

    @InterfaceC0711Ka
    public static Typeface OooO00o(long j) {
        try {
            return OooO0oo.newInstance(Long.valueOf(j));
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
        synchronized (OooOO0) {
            try {
                long jOooO0OO = OooO0OO(typeface);
                C4579ooOOoO00<SparseArray<Typeface>> c4579ooOOoO00 = OooO;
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
                Typeface typefaceOooO00o = OooO00o(z == typeface.isItalic() ? OooO0o(jOooO0OO, i) : OooO0o0(jOooO0OO, i, z));
                sparseArrayOooOO0.put(i2 == true ? 1 : 0, typefaceOooO00o);
                return typefaceOooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long OooO0OO(@InterfaceC1485da Typeface typeface) {
        try {
            return OooO0o0.getLong(typeface);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean OooO0Oo() {
        return OooO0o0 != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static long OooO0o(long j, int i) {
        try {
            return ((Long) OooO0oO.invoke(null, Long.valueOf(j), Integer.valueOf(i))).longValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static long OooO0o0(long j, int i, boolean z) {
        try {
            Long l = (Long) OooO0o.invoke(null, Long.valueOf(j), Integer.valueOf(z ? 2 : 0));
            l.longValue();
            return ((Long) OooO0oO.invoke(null, l, Integer.valueOf(i))).longValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
