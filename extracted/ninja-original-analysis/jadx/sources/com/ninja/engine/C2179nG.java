package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.nG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2179nG {
    public static final String OooO00o = "ViewConfigCompat";
    public static final int OooO0O0 = Integer.MAX_VALUE;
    public static final int OooO0OO = Integer.MIN_VALUE;
    public static final int OooO0Oo = 0;
    public static Method OooO0o = null;
    public static final int OooO0o0 = -1;

    /* JADX INFO: renamed from: com.ninja.engine.nG$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static float OooO00o(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        public static float OooO0O0(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nG$OooO0O0 */
    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static int OooO00o(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        public static boolean OooO0O0(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nG$OooO0OO */
    @InterfaceC1300am(34)
    public static class OooO0OO {
        public static int OooO00o(@InterfaceC1485da ViewConfiguration viewConfiguration, int i, int i2, int i3) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
        }

        public static int OooO0O0(@InterfaceC1485da ViewConfiguration viewConfiguration, int i, int i2, int i3) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                OooO0o = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
            }
        }
    }

    public static int OooO(@InterfaceC1485da Context context, @InterfaceC1485da final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO0OO.OooO0O0(viewConfiguration, i, i2, i3);
        }
        if (!OooOOO0(i, i2, i3)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iOooO0o0 = OooO0o0(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return OooO00o(resources, iOooO0o0, new Mw() { // from class: com.ninja.engine.mG
            @Override // com.ninja.engine.Mw
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    public static int OooO00o(Resources resources, int i, Mw<Integer> mw, int i2) {
        int dimensionPixelSize;
        if (i != -1) {
            return (i == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i)) < 0) ? i2 : dimensionPixelSize;
        }
        return mw.get().intValue();
    }

    public static float OooO0O0(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = OooO0o) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static int OooO0OO(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, C0524Dm.OooO0OO);
    }

    public static int OooO0Oo(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return OooO0OO(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static float OooO0o(@InterfaceC1485da ViewConfiguration viewConfiguration, @InterfaceC1485da Context context) {
        return Build.VERSION.SDK_INT >= 26 ? OooO00o.OooO00o(viewConfiguration) : OooO0O0(viewConfiguration, context);
    }

    public static int OooO0o0(Resources resources, int i, int i2) {
        if (i == 4194304 && i2 == 26) {
            return OooO0OO(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static int OooO0oO(@InterfaceC1485da ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? OooO0O0.OooO00o(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    public static int OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO0OO.OooO00o(viewConfiguration, i, i2, i3);
        }
        if (!OooOOO0(i, i2, i3)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iOooO0Oo = OooO0Oo(resources, i3, i2);
        Objects.requireNonNull(viewConfiguration);
        return OooO00o(resources, iOooO0Oo, new Mw() { // from class: com.ninja.engine.lG
            @Override // com.ninja.engine.Mw
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    @InterfaceC0698Jl(expression = "config.getScaledPagingTouchSlop()")
    @Deprecated
    public static int OooOO0(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledPagingTouchSlop();
    }

    public static float OooOO0O(@InterfaceC1485da ViewConfiguration viewConfiguration, @InterfaceC1485da Context context) {
        return Build.VERSION.SDK_INT >= 26 ? OooO00o.OooO0O0(viewConfiguration) : OooO0O0(viewConfiguration, context);
    }

    @InterfaceC0698Jl(expression = "config.hasPermanentMenuKey()")
    @Deprecated
    public static boolean OooOO0o(ViewConfiguration viewConfiguration) {
        return viewConfiguration.hasPermanentMenuKey();
    }

    public static boolean OooOOO(@InterfaceC1485da ViewConfiguration viewConfiguration, @InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0O0.OooO0O0(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iOooO0OO = OooO0OO(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iOooO0OO != 0 && resources.getBoolean(iOooO0OO);
    }

    public static boolean OooOOO0(int i, int i2, int i3) {
        InputDevice device = InputDevice.getDevice(i);
        return (device == null || device.getMotionRange(i2, i3) == null) ? false : true;
    }
}
