package com.ninja.engine;

import android.database.CursorWindow;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3386oO0o0ooO {

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0ooO$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static CursorWindow OooO00o(String str, long j) {
            return new CursorWindow(str, j);
        }
    }

    @InterfaceC1485da
    public static CursorWindow OooO00o(@InterfaceC0711Ka String str, long j) {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO00o(str, j) : new CursorWindow(str);
    }
}
