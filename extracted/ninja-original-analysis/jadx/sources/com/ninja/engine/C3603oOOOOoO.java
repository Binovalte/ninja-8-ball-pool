package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3603oOOOOoO {
    public static final String OooO00o = "DrawableCompat";
    public static Method OooO0O0;
    public static boolean OooO0OO;
    public static Method OooO0Oo;
    public static boolean OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoO$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static void OooO(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }

        public static void OooO00o(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        public static boolean OooO0O0(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        public static ColorFilter OooO0OO(Drawable drawable) {
            return drawable.getColorFilter();
        }

        public static void OooO0Oo(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        public static void OooO0o(Drawable drawable, int i, int i2, int i3, int i4) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }

        public static void OooO0o0(Drawable drawable, float f, float f2) {
            drawable.setHotspot(f, f2);
        }

        public static void OooO0oO(Drawable drawable, int i) {
            drawable.setTint(i);
        }

        public static void OooO0oo(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoO$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        public static int OooO00o(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        public static boolean OooO0O0(Drawable drawable, int i) {
            return drawable.setLayoutDirection(i);
        }
    }

    @InterfaceC0698Jl(expression = "drawable.jumpToCurrentState()")
    @Deprecated
    public static void OooO(@InterfaceC1485da Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void OooO00o(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Resources.Theme theme) {
        OooO00o.OooO00o(drawable, theme);
    }

    public static boolean OooO0O0(@InterfaceC1485da Drawable drawable) {
        return OooO00o.OooO0O0(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooO0OO(@InterfaceC1485da Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable drawableOooO0O0;
        int i = Build.VERSION.SDK_INT;
        drawable.clearColorFilter();
        if (i >= 23) {
            return;
        }
        if (drawable instanceof InsetDrawable) {
            drawableOooO0O0 = ((InsetDrawable) drawable).getDrawable();
        } else {
            if (!(drawable instanceof InterfaceC1674gK)) {
                if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
                    return;
                }
                int childCount = drawableContainerState.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    Drawable child = drawableContainerState.getChild(i2);
                    if (child != null) {
                        OooO0OO(child);
                    }
                }
                return;
            }
            drawableOooO0O0 = ((InterfaceC1674gK) drawable).OooO0O0();
        }
        OooO0OO(drawableOooO0O0);
    }

    @InterfaceC0698Jl(expression = "drawable.getAlpha()")
    @Deprecated
    public static int OooO0Oo(@InterfaceC1485da Drawable drawable) {
        return drawable.getAlpha();
    }

    public static int OooO0o(@InterfaceC1485da Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO0O0.OooO00o(drawable);
        }
        if (!OooO0o0) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                OooO0Oo = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            OooO0o0 = true;
        }
        Method method = OooO0Oo;
        if (method == null) {
            return 0;
        }
        try {
            return ((Integer) method.invoke(drawable, null)).intValue();
        } catch (Exception unused2) {
            OooO0Oo = null;
            return 0;
        }
    }

    @InterfaceC0711Ka
    public static ColorFilter OooO0o0(@InterfaceC1485da Drawable drawable) {
        return OooO00o.OooO0OO(drawable);
    }

    public static void OooO0oO(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        OooO00o.OooO0Oo(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    @InterfaceC0698Jl(expression = "drawable.isAutoMirrored()")
    @Deprecated
    public static boolean OooO0oo(@InterfaceC1485da Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @InterfaceC0698Jl(expression = "drawable.setAutoMirrored(mirrored)")
    @Deprecated
    public static void OooOO0(@InterfaceC1485da Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static void OooOO0O(@InterfaceC1485da Drawable drawable, float f, float f2) {
        OooO00o.OooO0o0(drawable, f, f2);
    }

    public static void OooOO0o(@InterfaceC1485da Drawable drawable, int i, int i2, int i3, int i4) {
        OooO00o.OooO0o(drawable, i, i2, i3, i4);
    }

    public static void OooOOO(@InterfaceC1485da Drawable drawable, @InterfaceC3158oO0000O int i) {
        OooO00o.OooO0oO(drawable, i);
    }

    public static boolean OooOOO0(@InterfaceC1485da Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO0O0.OooO0O0(drawable, i);
        }
        if (!OooO0OO) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                OooO0O0 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            OooO0OO = true;
        }
        Method method = OooO0O0;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i));
                return true;
            } catch (Exception unused2) {
                OooO0O0 = null;
            }
        }
        return false;
    }

    public static void OooOOOO(@InterfaceC1485da Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList) {
        OooO00o.OooO0oo(drawable, colorStateList);
    }

    public static void OooOOOo(@InterfaceC1485da Drawable drawable, @InterfaceC0711Ka PorterDuff.Mode mode) {
        OooO00o.OooO(drawable, mode);
    }

    @InterfaceC1485da
    public static Drawable OooOOo(@InterfaceC1485da Drawable drawable) {
        return (Build.VERSION.SDK_INT < 23 && !(drawable instanceof Oz)) ? new C1810iK(drawable) : drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T OooOOo0(@InterfaceC1485da Drawable drawable) {
        return drawable instanceof InterfaceC1674gK ? (T) ((InterfaceC1674gK) drawable).OooO0O0() : drawable;
    }
}
