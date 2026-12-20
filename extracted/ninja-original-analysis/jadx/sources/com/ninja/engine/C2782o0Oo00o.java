package com.ninja.engine;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2782o0Oo00o {
    public static final String OooO00o = "BootstrapClass";
    public static Object OooO0O0;
    public static Method OooO0OO;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                OooO0OO = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                OooO0O0 = method.invoke(null, null);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean OooO00o(String str) {
        return OooO0O0(str);
    }

    public static boolean OooO0O0(String... strArr) {
        Method method;
        Object obj = OooO0O0;
        if (obj != null && (method = OooO0OO) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean OooO0OO() {
        return OooO0O0("L");
    }
}
