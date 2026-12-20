package com.ninja.engine;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Q0 {
    @Deprecated
    public static int OooO00o(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        int layoutDirection = marginLayoutParams.getLayoutDirection();
        if (layoutDirection == 0 || layoutDirection == 1) {
            return layoutDirection;
        }
        return 0;
    }

    @InterfaceC0698Jl(expression = "lp.getMarginEnd()")
    @Deprecated
    public static int OooO0O0(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    @InterfaceC0698Jl(expression = "lp.getMarginStart()")
    @Deprecated
    public static int OooO0OO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    @InterfaceC0698Jl(expression = "lp.isMarginRelative()")
    @Deprecated
    public static boolean OooO0Oo(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    @InterfaceC0698Jl(expression = "lp.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void OooO0o(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.setLayoutDirection(i);
    }

    @InterfaceC0698Jl(expression = "lp.resolveLayoutDirection(layoutDirection)")
    @Deprecated
    public static void OooO0o0(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.resolveLayoutDirection(i);
    }

    @InterfaceC0698Jl(expression = "lp.setMarginEnd(marginEnd)")
    @Deprecated
    public static void OooO0oO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.setMarginEnd(i);
    }

    @InterfaceC0698Jl(expression = "lp.setMarginStart(marginStart)")
    @Deprecated
    public static void OooO0oo(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        marginLayoutParams.setMarginStart(i);
    }
}
