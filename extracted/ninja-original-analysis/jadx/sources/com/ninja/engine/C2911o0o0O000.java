package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2911o0o0O000 {
    public static Method OooO00o;
    public static Method OooO0O0;
    public static boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O000$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(Canvas canvas) {
            canvas.disableZ();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(Canvas canvas) {
            canvas.enableZ();
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static void OooO00o(@InterfaceC1485da Canvas canvas, boolean z) {
        Method method;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            if (z) {
                OooO00o.OooO0O0(canvas);
                return;
            } else {
                OooO00o.OooO00o(canvas);
                return;
            }
        }
        if (i == 28) {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
        if (!OooO0OO) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                OooO00o = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                OooO0O0 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            OooO0OO = true;
        }
        if (z) {
            try {
                Method method2 = OooO00o;
                if (method2 != null) {
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        if (z || (method = OooO0O0) == null) {
            return;
        }
        method.invoke(canvas, null);
    }
}
