package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.o00O0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2399o00O0oOo {
    public static final TimeInterpolator OooO00o = new LinearInterpolator();
    public static final TimeInterpolator OooO0O0 = new C3928oOoo0o00();
    public static final TimeInterpolator OooO0OO = new C3923oOoo0Oo();
    public static final TimeInterpolator OooO0Oo = new C2631o0O0OO0o();
    public static final TimeInterpolator OooO0o0 = new DecelerateInterpolator();

    public static float OooO00o(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static float OooO0O0(float f, float f2, float f3, float f4, float f5) {
        if (f5 <= f3) {
            return f;
        }
        return f5 >= f4 ? f2 : OooO00o(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int OooO0OO(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
