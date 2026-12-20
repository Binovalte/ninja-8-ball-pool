package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class Ty {
    public static final String OooO00o = "ThemeUtils";
    public static final ThreadLocal<TypedValue> OooO0O0 = new ThreadLocal<>();
    public static final int[] OooO0OO = {-16842910};
    public static final int[] OooO0Oo = {android.R.attr.state_focused};
    public static final int[] OooO0o0 = {android.R.attr.state_activated};
    public static final int[] OooO0o = {android.R.attr.state_pressed};
    public static final int[] OooO0oO = {android.R.attr.state_checked};
    public static final int[] OooO0oo = {android.R.attr.state_selected};
    public static final int[] OooO = {-16842919, -16842908};
    public static final int[] OooOO0 = new int[0];
    public static final int[] OooOO0O = new int[1];

    public static void OooO00o(@InterfaceC1485da View view, @InterfaceC1485da Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C5554yj.OooOOO0.o0000oO);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00O0oo0)) {
                StringBuilder sb = new StringBuilder();
                sb.append("View ");
                sb.append(view.getClass());
                sb.append(" is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @InterfaceC1485da
    public static ColorStateList OooO0O0(int i, int i2) {
        return new ColorStateList(new int[][]{OooO0OO, OooOO0}, new int[]{i2, i});
    }

    public static int OooO0OO(@InterfaceC1485da Context context, int i) {
        ColorStateList colorStateListOooO0o = OooO0o(context, i);
        if (colorStateListOooO0o != null && colorStateListOooO0o.isStateful()) {
            return colorStateListOooO0o.getColorForState(OooO0OO, colorStateListOooO0o.getDefaultColor());
        }
        TypedValue typedValueOooO0oO = OooO0oO();
        context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, typedValueOooO0oO, true);
        return OooO0o0(context, i, typedValueOooO0oO.getFloat());
    }

    public static int OooO0Oo(@InterfaceC1485da Context context, int i) {
        int[] iArr = OooOO0O;
        iArr[0] = i;
        Sz szOooo000 = Sz.Oooo000(context, null, iArr);
        try {
            return szOooo000.OooO0OO(0, 0);
        } finally {
            szOooo000.Oooo0();
        }
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0o(@InterfaceC1485da Context context, int i) {
        int[] iArr = OooOO0O;
        iArr[0] = i;
        Sz szOooo000 = Sz.Oooo000(context, null, iArr);
        try {
            return szOooo000.OooO0Oo(0);
        } finally {
            szOooo000.Oooo0();
        }
    }

    public static int OooO0o0(@InterfaceC1485da Context context, int i, float f) {
        int iOooO0Oo = OooO0Oo(context, i);
        return C3179oO000o0o.OooOooO(iOooO0Oo, Math.round(Color.alpha(iOooO0Oo) * f));
    }

    public static TypedValue OooO0oO() {
        ThreadLocal<TypedValue> threadLocal = OooO0O0;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
