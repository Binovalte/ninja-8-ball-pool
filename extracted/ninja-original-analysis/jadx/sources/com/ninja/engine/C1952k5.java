package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1952k5 {
    @InterfaceC1485da
    public static C3334oO0OoO0 OooO00o(int i) {
        if (i != 0) {
            return i != 1 ? OooO0O0() : new C3395oO0oO0O0();
        }
        return new C5625zn();
    }

    @InterfaceC1485da
    public static C3334oO0OoO0 OooO0O0() {
        return new C5625zn();
    }

    @InterfaceC1485da
    public static C3723oOOoOoO0 OooO0OO() {
        return new C3723oOOoOoO0();
    }

    public static void OooO0Oo(@InterfaceC1485da View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof C1851j5) {
            ((C1851j5) background).o00Ooo(f);
        }
    }

    public static void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da C1851j5 c1851j5) {
        if (c1851j5.Ooooo0o()) {
            c1851j5.o00oO0O(C5013qH.OooOOOo(view));
        }
    }

    public static void OooO0o0(@InterfaceC1485da View view) {
        Drawable background = view.getBackground();
        if (background instanceof C1851j5) {
            OooO0o(view, (C1851j5) background);
        }
    }
}
