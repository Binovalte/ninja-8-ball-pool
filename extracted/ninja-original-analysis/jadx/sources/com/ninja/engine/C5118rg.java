package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: renamed from: com.ninja.engine.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5118rg {
    public static final int OooO = 1007;
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1000;
    public static final int OooO0Oo = 1001;
    public static final int OooO0o = 1003;
    public static final int OooO0o0 = 1002;
    public static final int OooO0oO = 1004;
    public static final int OooO0oo = 1006;
    public static final int OooOO0 = 1008;
    public static final int OooOO0O = 1009;
    public static final int OooOO0o = 1010;
    public static final int OooOOO = 1012;
    public static final int OooOOO0 = 1011;
    public static final int OooOOOO = 1013;
    public static final int OooOOOo = 1014;
    public static final int OooOOo = 1016;
    public static final int OooOOo0 = 1015;
    public static final int OooOOoo = 1017;
    public static final int OooOo = 1000;
    public static final int OooOo0 = 1019;
    public static final int OooOo00 = 1018;
    public static final int OooOo0O = 1020;
    public static final int OooOo0o = 1021;
    public final PointerIcon OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.rg$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static PointerIcon OooO00o(Bitmap bitmap, float f, float f2) {
            return PointerIcon.create(bitmap, f, f2);
        }

        public static PointerIcon OooO0O0(Context context, int i) {
            return PointerIcon.getSystemIcon(context, i);
        }

        public static PointerIcon OooO0OO(Resources resources, int i) {
            return PointerIcon.load(resources, i);
        }
    }

    public C5118rg(PointerIcon pointerIcon) {
        this.OooO00o = pointerIcon;
    }

    @InterfaceC1485da
    public static C5118rg OooO00o(@InterfaceC1485da Bitmap bitmap, float f, float f2) {
        return Build.VERSION.SDK_INT >= 24 ? new C5118rg(OooO00o.OooO00o(bitmap, f, f2)) : new C5118rg(null);
    }

    @InterfaceC1485da
    public static C5118rg OooO0OO(@InterfaceC1485da Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new C5118rg(OooO00o.OooO0O0(context, i)) : new C5118rg(null);
    }

    @InterfaceC1485da
    public static C5118rg OooO0Oo(@InterfaceC1485da Resources resources, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new C5118rg(OooO00o.OooO0OO(resources, i)) : new C5118rg(null);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public Object OooO0O0() {
        return this.OooO00o;
    }
}
