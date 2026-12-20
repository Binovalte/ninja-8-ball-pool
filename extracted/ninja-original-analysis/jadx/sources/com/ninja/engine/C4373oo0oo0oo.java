package com.ninja.engine;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4373oo0oo0oo {
    public static final int OooO00o = 8388608;
    public static final int OooO0O0 = 8388611;
    public static final int OooO0OO = 8388613;
    public static final int OooO0Oo = 8388615;

    public static void OooO00o(int i, int i2, int i3, @InterfaceC1485da Rect rect, int i4, int i5, @InterfaceC1485da Rect rect2, int i6) {
        Gravity.apply(i, i2, i3, rect, i4, i5, rect2, i6);
    }

    public static void OooO0O0(int i, int i2, int i3, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, int i4) {
        Gravity.apply(i, i2, i3, rect, rect2, i4);
    }

    public static void OooO0OO(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, int i2) {
        Gravity.applyDisplay(i, rect, rect2, i2);
    }

    public static int OooO0Oo(int i, int i2) {
        return Gravity.getAbsoluteGravity(i, i2);
    }
}
