package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;

/* JADX INFO: renamed from: com.ninja.engine.o000O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2286o000O0oO {
    public Context OooO00o;

    public C2286o000O0oO(Context context) {
        this.OooO00o = context;
    }

    public static C2286o000O0oO OooO0O0(Context context) {
        return new C2286o000O0oO(context);
    }

    public boolean OooO00o() {
        return this.OooO00o.getApplicationInfo().targetSdkVersion < 14;
    }

    public int OooO0OO() {
        return this.OooO00o.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int OooO0Oo() {
        Configuration configuration = this.OooO00o.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int OooO0o() {
        TypedArray typedArrayObtainStyledAttributes = this.OooO00o.obtainStyledAttributes(null, C5554yj.OooOOO0.OooO00o, C5554yj.OooO0O0.OooO0o, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C5554yj.OooOOO0.OooOOOO, 0);
        Resources resources = this.OooO00o.getResources();
        if (!OooO0oO()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOO0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public int OooO0o0() {
        return this.OooO00o.getResources().getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOO0O);
    }

    public boolean OooO0oO() {
        return this.OooO00o.getResources().getBoolean(C5554yj.OooO0OO.OooO00o);
    }

    public boolean OooO0oo() {
        return true;
    }
}
