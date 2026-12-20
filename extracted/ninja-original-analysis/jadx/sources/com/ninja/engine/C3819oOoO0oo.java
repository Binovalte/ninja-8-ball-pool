package com.ninja.engine;

import android.os.Environment;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOoO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3819oOoO0oo {

    @Deprecated
    public static final String OooO00o = "unknown";

    /* JADX INFO: renamed from: com.ninja.engine.oOoO0oo$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static String OooO00o(File file) {
            return Environment.getExternalStorageState(file);
        }
    }

    @InterfaceC1485da
    public static String OooO00o(@InterfaceC1485da File file) {
        return OooO00o.OooO00o(file);
    }
}
