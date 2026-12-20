package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.wC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@InterfaceC1300am(21)
public class C5398wC extends BC {
    public static Constructor<?> OooO = null;
    public static final String OooO0Oo = "TypefaceCompatApi21Impl";
    public static final String OooO0o = "addFontWeightStyle";
    public static final String OooO0o0 = "android.graphics.FontFamily";
    public static final String OooO0oO = "createFromFamiliesWithDefault";
    public static Class<?> OooO0oo = null;
    public static Method OooOO0 = null;
    public static Method OooOO0O = null;
    public static boolean OooOO0o = false;

    public static boolean OooOOOo(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        OooOOoo();
        try {
            return ((Boolean) OooOO0.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static Typeface OooOOo0(Object obj) throws NoSuchMethodException {
        OooOOoo();
        try {
            Object objNewInstance = Array.newInstance(OooO0oo, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) OooOO0O.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void OooOOoo() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (OooOO0o) {
            return;
        }
        OooOO0o = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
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

    private static Object OooOo00() throws NoSuchMethodException {
        OooOOoo();
        try {
            return OooO.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.ninja.engine.BC
    public Typeface OooO0O0(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i) throws NoSuchMethodException {
        Object objOooOo00 = OooOo00();
        for (C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0 : c4168OooO0Oo.OooO00o()) {
            File fileOooO0o0 = CC.OooO0o0(context);
            if (fileOooO0o0 == null) {
                return null;
            }
            try {
                if (!CC.OooO0OO(fileOooO0o0, resources, c4169OooO0o0.OooO0O0())) {
                    fileOooO0o0.delete();
                    return null;
                }
                boolean zOooOOOo = OooOOOo(objOooOo00, fileOooO0o0.getPath(), c4169OooO0o0.OooO0o0(), c4169OooO0o0.OooO0o());
                fileOooO0o0.delete();
                if (!zOooOOOo) {
                    return null;
                }
            } catch (RuntimeException unused) {
                fileOooO0o0.delete();
                return null;
            } catch (Throwable th) {
                fileOooO0o0.delete();
                throw th;
            }
        }
        return OooOOo0(objOooOo00);
    }

    @Override // com.ninja.engine.BC
    public Typeface OooO0Oo(Context context, CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        if (oooO0OOArr.length < 1) {
            return null;
        }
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
                File fileOooOOo = OooOOo(parcelFileDescriptorOpenFileDescriptor);
                if (fileOooOOo != null && fileOooOOo.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileOooOOo);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceOooO0o = super.OooO0o(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceOooO0o;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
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

    public final File OooOOo(@InterfaceC1485da ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = android.system.Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(android.system.Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }
}
