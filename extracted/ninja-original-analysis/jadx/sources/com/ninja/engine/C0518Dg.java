package com.ninja.engine;

import android.os.Build;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.Dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0518Dg {
    public static final String OooO00o = "PopupWindowCompatApi21";
    public static Method OooO0O0;
    public static boolean OooO0OO;
    public static Method OooO0Oo;
    public static Field OooO0o;
    public static boolean OooO0o0;
    public static boolean OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.Dg$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static boolean OooO00o(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        public static int OooO0O0(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        public static void OooO0OO(PopupWindow popupWindow, boolean z) {
            popupWindow.setOverlapAnchor(z);
        }

        public static void OooO0Oo(PopupWindow popupWindow, int i) {
            popupWindow.setWindowLayoutType(i);
        }
    }

    public static boolean OooO00o(@InterfaceC1485da PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO00o(popupWindow);
        }
        if (!OooO0oO) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                OooO0o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0oO = true;
        }
        Field field = OooO0o;
        if (field == null) {
            return false;
        }
        try {
            return ((Boolean) field.get(popupWindow)).booleanValue();
        } catch (IllegalAccessException unused2) {
            return false;
        }
    }

    public static int OooO0O0(@InterfaceC1485da PopupWindow popupWindow) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0O0(popupWindow);
        }
        if (!OooO0o0) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("getWindowLayoutType", null);
                OooO0Oo = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            OooO0o0 = true;
        }
        Method method = OooO0Oo;
        if (method == null) {
            return 0;
        }
        try {
            return ((Integer) method.invoke(popupWindow, null)).intValue();
        } catch (Exception unused2) {
            return 0;
        }
    }

    public static void OooO0OO(@InterfaceC1485da PopupWindow popupWindow, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0OO(popupWindow, z);
            return;
        }
        if (!OooO0oO) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                OooO0o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0oO = true;
        }
        Field field = OooO0o;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static void OooO0Oo(@InterfaceC1485da PopupWindow popupWindow, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0Oo(popupWindow, i);
            return;
        }
        if (!OooO0OO) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                OooO0O0 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            OooO0OO = true;
        }
        Method method = OooO0O0;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i));
            } catch (Exception unused2) {
            }
        }
    }

    @InterfaceC0698Jl(expression = "popup.showAsDropDown(anchor, xoff, yoff, gravity)")
    @Deprecated
    public static void OooO0o0(@InterfaceC1485da PopupWindow popupWindow, @InterfaceC1485da View view, int i, int i2, int i3) {
        popupWindow.showAsDropDown(view, i, i2, i3);
    }
}
