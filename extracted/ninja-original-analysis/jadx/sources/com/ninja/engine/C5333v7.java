package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;

/* JADX INFO: renamed from: com.ninja.engine.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5333v7 {
    public static final String OooO00o = "cubic-bezier";
    public static final String OooO0O0 = "path";
    public static final String OooO0OO = "(";
    public static final String OooO0Oo = ")";

    public static float OooO00o(String[] strArr, int i) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static String OooO0O0(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    public static TimeInterpolator OooO0OO(String str) {
        if (!OooO0o0(str, OooO00o)) {
            if (OooO0o0(str, "path")) {
                return C0569Fd.OooO0OO(C0801Nd.OooO0o0(OooO0O0(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = OooO0O0(str, OooO00o).split(",");
        if (strArrSplit.length == 4) {
            return C0569Fd.OooO0O0(OooO00o(strArrSplit, 0), OooO00o(strArrSplit, 1), OooO00o(strArrSplit, 2), OooO00o(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static boolean OooO0Oo(String str) {
        return OooO0o0(str, OooO00o) || OooO0o0(str, "path");
    }

    public static int OooO0o(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, int i2) {
        return C2086m1.OooO0o0(context, i, i2);
    }

    public static boolean OooO0o0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(OooO0OO);
        return str.startsWith(sb.toString()) && str.endsWith(OooO0Oo);
    }

    @InterfaceC1485da
    public static TimeInterpolator OooO0oO(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC1485da TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return OooO0Oo(strValueOf) ? OooO0OO(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
