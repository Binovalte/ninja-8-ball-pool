package com.app.framework.utils;

import android.os.Process;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.ninja.engine.C3819oOoO0oo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class AttributionSourceUtils {
    private static final String TAG = "AttributionSourceUtils";

    public static Object createSafeAttributionSource() {
        try {
            Class<?> cls = Class.forName("android.content.AttributionSource");
            try {
                try {
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Integer.TYPE, String.class);
                    declaredConstructor.setAccessible(true);
                    return declaredConstructor.newInstance(Integer.valueOf(resolveRealCallingUid()), resolveRealCallingPackage());
                } catch (Exception unused) {
                    Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(null);
                    declaredConstructor2.setAccessible(true);
                    Object objNewInstance = declaredConstructor2.newInstance(null);
                    fixAttributionSourceUid(objNewInstance);
                    return objNewInstance;
                }
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public static void fixAttributionSourceInArgs(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            if (obj != null && obj.getClass().getName().contains("AttributionSource")) {
                try {
                    fixAttributionSourceUid(obj);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }
        for (Object obj2 : objArr) {
            if (obj2 != null && obj2.getClass().getName().contains("Bundle")) {
                try {
                    fixAttributionSourceInBundle(obj2);
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
        }
    }

    public static void fixAttributionSourceInBundle(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Iterator it = ((Set) obj.getClass().getMethod("keySet", null).invoke(obj, null)).iterator();
            while (it.hasNext()) {
                try {
                    Object objInvoke = obj.getClass().getMethod("get", String.class).invoke(obj, (String) it.next());
                    if (objInvoke != null && objInvoke.getClass().getName().contains("AttributionSource")) {
                        fixAttributionSourceUid(objInvoke);
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void fixAttributionSourceUid(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            int iResolveRealCallingUid = resolveRealCallingUid();
            String strResolveRealCallingPackage = resolveRealCallingPackage();
            Class<?> cls = obj.getClass();
            String[] strArr = {"mUid", "uid", "mCallingUid", "callingUid", "mSourceUid", "sourceUid"};
            for (int i = 0; i < 6; i++) {
                try {
                    Field declaredField = cls.getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    declaredField.set(obj, Integer.valueOf(iResolveRealCallingUid));
                    break;
                } catch (NoSuchFieldException unused) {
                }
            }
            try {
                Method declaredMethod = cls.getDeclaredMethod("setUid", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(obj, Integer.valueOf(iResolveRealCallingUid));
            } catch (Exception unused2) {
            }
            String[] strArr2 = {"mPackageName", "packageName", "mSourcePackage", "sourcePackage"};
            for (int i2 = 0; i2 < 4; i2++) {
                try {
                    Field declaredField2 = cls.getDeclaredField(strArr2[i2]);
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, strResolveRealCallingPackage);
                    return;
                } catch (NoSuchFieldException unused3) {
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static String resolveRealCallingPackage() {
        String packageName;
        try {
            if (BlackBoxCore.getContext() != null && (packageName = BlackBoxCore.getContext().getPackageName()) != null && !packageName.isEmpty()) {
                return packageName;
            }
        } catch (Throwable unused) {
        }
        try {
            String hostPkg = BlackBoxCore.getHostPkg();
            return (hostPkg == null || hostPkg.isEmpty()) ? C3819oOoO0oo.OooO00o : hostPkg;
        } catch (Throwable unused2) {
            return C3819oOoO0oo.OooO00o;
        }
    }

    private static int resolveRealCallingUid() {
        try {
            return Process.myUid();
        } catch (Throwable unused) {
            return BActivityThread.getBUid();
        }
    }

    public static boolean validateAttributionSource(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Class<?> cls = obj.getClass();
            String[] strArr = {"mUid", "uid", "mCallingUid", "callingUid", "mSourceUid", "sourceUid"};
            int iResolveRealCallingUid = resolveRealCallingUid();
            for (int i = 0; i < 6; i++) {
                try {
                    Field declaredField = cls.getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if ((obj2 instanceof Integer) && ((Integer) obj2).intValue() == iResolveRealCallingUid) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            fixAttributionSourceUid(obj);
            return true;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }
}
