package com.ninja.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.yC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@InterfaceC1300am(26)
public class C5522yC extends C5398wC {
    public static final String OooOo = "createFromFamiliesWithDefault";
    public static final String OooOo0 = "android.graphics.FontFamily";
    public static final String OooOo00 = "TypefaceCompatApi26Impl";
    public static final String OooOo0O = "addFontFromAssetManager";
    public static final String OooOo0o = "addFontFromBuffer";
    public static final String OooOoO = "abortCreation";
    public static final String OooOoO0 = "freeze";
    public static final int OooOoOO = -1;
    public final Constructor<?> OooOOO;
    public final Class<?> OooOOO0;
    public final Method OooOOOO;
    public final Method OooOOOo;
    public final Method OooOOo;
    public final Method OooOOo0;
    public final Method OooOOoo;

    public C5522yC() {
        Class<?> clsOooOooO;
        Constructor<?> constructorOooOooo;
        Method methodOooOoOO;
        Method methodOooOoo0;
        Method methodOooo000;
        Method methodOooOoO;
        Method methodOooOoo;
        try {
            clsOooOooO = OooOooO();
            constructorOooOooo = OooOooo(clsOooOooO);
            methodOooOoOO = OooOoOO(clsOooOooO);
            methodOooOoo0 = OooOoo0(clsOooOooO);
            methodOooo000 = Oooo000(clsOooOooO);
            methodOooOoO = OooOoO(clsOooOooO);
            methodOooOoo = OooOoo(clsOooOooO);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to collect necessary methods for class ");
            sb.append(e.getClass().getName());
            clsOooOooO = null;
            constructorOooOooo = null;
            methodOooOoOO = null;
            methodOooOoo0 = null;
            methodOooo000 = null;
            methodOooOoO = null;
            methodOooOoo = null;
        }
        this.OooOOO0 = clsOooOooO;
        this.OooOOO = constructorOooOooo;
        this.OooOOOO = methodOooOoOO;
        this.OooOOOo = methodOooOoo0;
        this.OooOOo0 = methodOooo000;
        this.OooOOo = methodOooOoO;
        this.OooOOoo = methodOooOoo;
    }

    @Override // com.ninja.engine.C5398wC, com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0O0(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i) {
        if (!OooOoO0()) {
            return super.OooO0O0(context, c4168OooO0Oo, resources, i);
        }
        Object objOooOo00 = OooOo00();
        if (objOooOo00 == null) {
            return null;
        }
        for (C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0 : c4168OooO0Oo.OooO00o()) {
            if (!OooOo0O(context, objOooOo00, c4169OooO0o0.OooO00o(), c4169OooO0o0.OooO0OO(), c4169OooO0o0.OooO0o0(), c4169OooO0o0.OooO0o() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c4169OooO0o0.OooO0Oo()))) {
                OooOo0(objOooOo00);
                return null;
            }
        }
        if (OooOo(objOooOo00)) {
            return OooOOo0(objOooOo00);
        }
        return null;
    }

    @Override // com.ninja.engine.C5398wC, com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0Oo(Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        Typeface typefaceOooOOo0;
        if (oooO0OOArr.length < 1) {
            return null;
        }
        if (!OooOoO0()) {
            C4173oo00oOOO.OooO0OO oooO0OOOooOOO0 = OooOOO0(oooO0OOArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(oooO0OOOooOOO0.OooO0Oo(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(oooO0OOOooOOO0.OooO0o0()).setItalic(oooO0OOOooOOO0.OooO0o()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapOooO0oo = CC.OooO0oo(context, oooO0OOArr, cancellationSignal);
        Object objOooOo00 = OooOo00();
        if (objOooOo00 == null) {
            return null;
        }
        boolean z = false;
        for (C4173oo00oOOO.OooO0OO oooO0OO : oooO0OOArr) {
            ByteBuffer byteBuffer = mapOooO0oo.get(oooO0OO.OooO0Oo());
            if (byteBuffer != null) {
                if (!OooOo0o(objOooOo00, byteBuffer, oooO0OO.OooO0OO(), oooO0OO.OooO0o0(), oooO0OO.OooO0o() ? 1 : 0)) {
                    OooOo0(objOooOo00);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            OooOo0(objOooOo00);
            return null;
        }
        if (OooOo(objOooOo00) && (typefaceOooOOo0 = OooOOo0(objOooOo00)) != null) {
            return Typeface.create(typefaceOooOOo0, i);
        }
        return null;
    }

    @Override // com.ninja.engine.BC
    @InterfaceC1300am(29)
    @InterfaceC0711Ka
    public /* bridge */ /* synthetic */ Typeface OooO0o0(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da List list, int i) {
        return super.OooO0o0(context, cancellationSignal, list, i);
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0oO(Context context, Resources resources, int i, String str, int i2) {
        if (!OooOoO0()) {
            return super.OooO0oO(context, resources, i, str, i2);
        }
        Object objOooOo00 = OooOo00();
        if (objOooOo00 == null) {
            return null;
        }
        if (!OooOo0O(context, objOooOo00, str, 0, -1, -1, null)) {
            OooOo0(objOooOo00);
            return null;
        }
        if (OooOo(objOooOo00)) {
            return OooOOo0(objOooOo00);
        }
        return null;
    }

    @Override // com.ninja.engine.C5398wC, com.ninja.engine.BC
    @InterfaceC1485da
    public Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        Typeface typefaceOooO0O0;
        try {
            typefaceOooO0O0 = C5598zI.OooO0O0(typeface, i, z);
        } catch (RuntimeException unused) {
            typefaceOooO0O0 = null;
        }
        return typefaceOooO0O0 == null ? super.OooO0oo(context, typeface, i, z) : typefaceOooO0O0;
    }

    @InterfaceC0711Ka
    public Typeface OooOOo0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.OooOOO0, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.OooOOoo.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean OooOo(Object obj) {
        try {
            return ((Boolean) this.OooOOo0.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final void OooOo0(Object obj) {
        try {
            this.OooOOo.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @InterfaceC0711Ka
    public final Object OooOo00() {
        try {
            return this.OooOOO.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean OooOo0O(Context context, Object obj, String str, int i, int i2, int i3, @InterfaceC0711Ka FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.OooOOOO.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean OooOo0o(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.OooOOOo.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method OooOoO(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(OooOoO, null);
    }

    public final boolean OooOoO0() {
        return this.OooOOOO != null;
    }

    public Method OooOoOO(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod(OooOo0O, AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method OooOoo(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public Method OooOoo0(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod(OooOo0o, ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Class<?> OooOooO() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    public Constructor<?> OooOooo(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(null);
    }

    public Method Oooo000(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(OooOoO0, null);
    }
}
