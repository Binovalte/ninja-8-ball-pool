package com.ninja.engine;

import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.oO0OOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3313oO0OOo0O {
    @InterfaceC0711Ka
    public static InterfaceC3170oO000Ooo OooO00o() {
        int i = Build.VERSION.SDK_INT;
        if (30 <= i && i <= 33) {
            return C0959Pm.OooO0OO();
        }
        if (i >= 34) {
            return C0959Pm.OooO0OO();
        }
        return null;
    }
}
