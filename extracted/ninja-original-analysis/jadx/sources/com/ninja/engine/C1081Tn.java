package com.ninja.engine;

import android.database.sqlite.SQLiteCursor;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.Tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1081Tn {

    /* JADX INFO: renamed from: com.ninja.engine.Tn$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static void OooO00o(SQLiteCursor sQLiteCursor, boolean z) {
            sQLiteCursor.setFillWindowForwardOnly(z);
        }
    }

    public static void OooO00o(@InterfaceC1485da SQLiteCursor sQLiteCursor, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            OooO00o.OooO00o(sQLiteCursor, z);
        }
    }
}
