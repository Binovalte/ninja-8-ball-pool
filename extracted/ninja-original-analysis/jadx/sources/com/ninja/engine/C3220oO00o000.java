package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.oO00o000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3220oO00o000 {
    public static final String OooO00o = "CompoundButtonCompat";
    public static Field OooO0O0;
    public static boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oO00o000$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static ColorStateList OooO00o(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        public static PorterDuff.Mode OooO0O0(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        public static void OooO0OO(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        public static void OooO0Oo(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o000$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        public static Drawable OooO00o(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    @InterfaceC0711Ka
    public static Drawable OooO00o(@InterfaceC1485da CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO0O0.OooO00o(compoundButton);
        }
        if (!OooO0OO) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                OooO0O0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0OO = true;
        }
        Field field = OooO0O0;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException unused2) {
                OooO0O0 = null;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0O0(@InterfaceC1485da CompoundButton compoundButton) {
        return OooO00o.OooO00o(compoundButton);
    }

    @InterfaceC0711Ka
    public static PorterDuff.Mode OooO0OO(@InterfaceC1485da CompoundButton compoundButton) {
        return OooO00o.OooO0O0(compoundButton);
    }

    public static void OooO0Oo(@InterfaceC1485da CompoundButton compoundButton, @InterfaceC0711Ka ColorStateList colorStateList) {
        OooO00o.OooO0OO(compoundButton, colorStateList);
    }

    public static void OooO0o0(@InterfaceC1485da CompoundButton compoundButton, @InterfaceC0711Ka PorterDuff.Mode mode) {
        OooO00o.OooO0Oo(compoundButton, mode);
    }
}
