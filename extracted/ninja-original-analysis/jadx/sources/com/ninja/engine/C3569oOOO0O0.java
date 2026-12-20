package com.ninja.engine;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3569oOOO0O0 {
    public static final String OooO0O0 = "android.hardware.display.category.PRESENTATION";
    public final Context OooO00o;

    public C3569oOOO0O0(Context context) {
        this.OooO00o = context;
    }

    @InterfaceC1485da
    public static C3569oOOO0O0 OooO0Oo(@InterfaceC1485da Context context) {
        return new C3569oOOO0O0(context);
    }

    @InterfaceC0711Ka
    public Display OooO00o(int i) {
        return ((DisplayManager) this.OooO00o.getSystemService("display")).getDisplay(i);
    }

    @InterfaceC1485da
    public Display[] OooO0O0() {
        return ((DisplayManager) this.OooO00o.getSystemService("display")).getDisplays();
    }

    @InterfaceC1485da
    public Display[] OooO0OO(@InterfaceC0711Ka String str) {
        return ((DisplayManager) this.OooO00o.getSystemService("display")).getDisplays();
    }
}
