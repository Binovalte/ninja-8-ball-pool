package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.uG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5276uG {
    public static boolean OooO00o = true;
    public static Method OooO0O0;
    public static boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.uG$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static int OooO00o(ViewGroup viewGroup, int i) {
            return viewGroup.getChildDrawingOrder(i);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(ViewGroup viewGroup, boolean z) {
            viewGroup.suppressLayout(z);
        }
    }

    public static int OooO00o(@InterfaceC1485da ViewGroup viewGroup, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return OooO00o.OooO00o(viewGroup, i);
        }
        if (!OooO0OO) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                OooO0O0 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            OooO0OO = true;
        }
        Method method = OooO0O0;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i;
    }

    @SuppressLint({"NewApi"})
    public static void OooO0O0(@InterfaceC1485da ViewGroup viewGroup, boolean z) {
        if (OooO00o) {
            try {
                OooO00o.OooO0O0(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                OooO00o = false;
            }
        }
    }

    public static void OooO0OO(@InterfaceC1485da ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO0O0(viewGroup, z);
        } else {
            OooO0O0(viewGroup, z);
        }
    }
}
