package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.rH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C5076rH {
    public static final String OooO00o = "ViewUtils";
    public static boolean OooO0O0;
    public static Method OooO0OO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC3028o0oo0000(api = 27)
    public static final boolean OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.rH$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(@InterfaceC1485da View view, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        OooO0Oo = Build.VERSION.SDK_INT >= 27;
    }

    public static void OooO00o(@InterfaceC1485da View view, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO00o.OooO00o(view, rect, rect2);
            return;
        }
        if (!OooO0O0) {
            OooO0O0 = true;
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                OooO0OO = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    OooO0OO.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        Method method = OooO0OO;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused2) {
            }
        }
    }

    public static boolean OooO0O0(View view) {
        return view.getLayoutDirection() == 1;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void OooO0OO(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}
