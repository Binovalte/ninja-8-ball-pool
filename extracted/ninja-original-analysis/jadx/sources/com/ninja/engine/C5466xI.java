package com.ninja.engine;

import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.xI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class C5466xI {
    public static final String OooO00o = "WeightTypeface";
    public static final String OooO0O0 = "native_instance";
    public static final Field OooO0OO;

    @InterfaceC4385oo0ooo("sWeightCacheLock")
    public static final C4579ooOOoO00<SparseArray<Typeface>> OooO0Oo;
    public static final Object OooO0o0;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        OooO0OO = declaredField;
        OooO0Oo = new C4579ooOOoO00<>(3);
        OooO0o0 = new Object();
    }

    @InterfaceC0711Ka
    public static Typeface OooO00o(@InterfaceC1485da BC bc, @InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        if (!OooO0Oo()) {
            return null;
        }
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (OooO0o0) {
            try {
                long jOooO0OO = OooO0OO(typeface);
                C4579ooOOoO00<SparseArray<Typeface>> c4579ooOOoO00 = OooO0Oo;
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
                Typeface typefaceOooO0O0 = OooO0O0(bc, context, typeface, i, z);
                if (typefaceOooO0O0 == null) {
                    typefaceOooO0O0 = OooO0o0(typeface, i, z);
                }
                sparseArrayOooOO0.put(i2 == true ? 1 : 0, typefaceOooO0O0);
                return typefaceOooO0O0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public static Typeface OooO0O0(@InterfaceC1485da BC bc, @InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        C4167oo00oO0O.C4168OooO0Oo c4168OooO0OoOooOOO = bc.OooOOO(typeface);
        if (c4168OooO0OoOooOOO == null) {
            return null;
        }
        return bc.OooO0OO(context, c4168OooO0OoOooOOO, context.getResources(), i, z);
    }

    public static long OooO0OO(@InterfaceC1485da Typeface typeface) {
        try {
            return ((Number) OooO0OO.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean OooO0Oo() {
        return OooO0OO != null;
    }

    public static Typeface OooO0o0(Typeface typeface, int i, boolean z) {
        int i2 = 0;
        boolean z2 = i >= 600;
        if (z2 || z) {
            if (z2) {
                i2 = !z ? 1 : 3;
            } else {
                i2 = 2;
            }
        }
        return Typeface.create(typeface, i2);
    }
}
