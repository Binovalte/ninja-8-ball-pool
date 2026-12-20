package com.ninja.engine;

import android.view.ScaleGestureDetector;

/* JADX INFO: renamed from: com.ninja.engine.no, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2213no {
    @InterfaceC0698Jl(expression = "scaleGestureDetector.isQuickScaleEnabled()")
    @Deprecated
    public static boolean OooO00o(@InterfaceC1485da ScaleGestureDetector scaleGestureDetector) {
        return scaleGestureDetector.isQuickScaleEnabled();
    }

    @Deprecated
    public static boolean OooO0O0(Object obj) {
        return OooO00o((ScaleGestureDetector) obj);
    }

    @InterfaceC0698Jl(expression = "scaleGestureDetector.setQuickScaleEnabled(enabled)")
    @Deprecated
    public static void OooO0OO(@InterfaceC1485da ScaleGestureDetector scaleGestureDetector, boolean z) {
        scaleGestureDetector.setQuickScaleEnabled(z);
    }

    @Deprecated
    public static void OooO0Oo(Object obj, boolean z) {
        OooO0OO((ScaleGestureDetector) obj, z);
    }
}
