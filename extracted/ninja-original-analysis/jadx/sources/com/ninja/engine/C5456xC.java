package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.xC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@InterfaceC1300am(24)
public class C5456xC extends BC {
    public static final Constructor<?> OooO;
    public static final String OooO0Oo = "TypefaceCompatApi24Impl";
    public static final String OooO0o = "addFontWeightStyle";
    public static final String OooO0o0 = "android.graphics.FontFamily";
    public static final String OooO0oO = "createFromFamiliesWithDefault";
    public static final Class<?> OooO0oo;
    public static final Method OooOO0;
    public static final Method OooOO0O;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        OooO = constructor;
        OooO0oo = cls;
        OooOO0 = method2;
        OooOO0O = method;
    }

    public static boolean OooOOOo(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) OooOO0.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static boolean OooOOo() {
        return OooOO0 != null;
    }

    private static Typeface OooOOo0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(OooO0oo, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) OooOO0O.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private static Object OooOOoo() {
        try {
            return OooO.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0O0(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i) {
        Object objOooOOoo = OooOOoo();
        if (objOooOOoo == null) {
            return null;
        }
        for (C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0 : c4168OooO0Oo.OooO00o()) {
            ByteBuffer byteBufferOooO0O0 = CC.OooO0O0(context, resources, c4169OooO0o0.OooO0O0());
            if (byteBufferOooO0O0 == null || !OooOOOo(objOooOOoo, byteBufferOooO0O0, c4169OooO0o0.OooO0OO(), c4169OooO0o0.OooO0o0(), c4169OooO0o0.OooO0o())) {
                return null;
            }
        }
        return OooOOo0(objOooOOoo);
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0Oo(Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        Object objOooOOoo = OooOOoo();
        if (objOooOOoo == null) {
            return null;
        }
        C1714gt c1714gt = new C1714gt();
        for (C4173oo00oOOO.OooO0OO oooO0OO : oooO0OOArr) {
            Uri uriOooO0Oo = oooO0OO.OooO0Oo();
            ByteBuffer byteBufferOooO0o = (ByteBuffer) c1714gt.get(uriOooO0Oo);
            if (byteBufferOooO0o == null) {
                byteBufferOooO0o = CC.OooO0o(context, cancellationSignal, uriOooO0Oo);
                c1714gt.put(uriOooO0Oo, byteBufferOooO0o);
            }
            if (byteBufferOooO0o == null || !OooOOOo(objOooOOoo, byteBufferOooO0o, oooO0OO.OooO0OO(), oooO0OO.OooO0o0(), oooO0OO.OooO0o())) {
                return null;
            }
        }
        Typeface typefaceOooOOo0 = OooOOo0(objOooOOoo);
        if (typefaceOooOOo0 == null) {
            return null;
        }
        return Typeface.create(typefaceOooOOo0, i);
    }

    @Override // com.ninja.engine.BC
    @InterfaceC1485da
    public Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        Typeface typefaceOooO0O0;
        try {
            typefaceOooO0O0 = C5528yI.OooO0O0(typeface, i, z);
        } catch (RuntimeException unused) {
            typefaceOooO0O0 = null;
        }
        return typefaceOooO0O0 == null ? super.OooO0oo(context, typeface, i, z) : typefaceOooO0O0;
    }
}
