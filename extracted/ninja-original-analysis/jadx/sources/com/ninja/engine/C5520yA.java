package com.ninja.engine;

import android.os.Trace;

/* JADX INFO: renamed from: com.ninja.engine.yA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(29)
public final class C5520yA {
    public static void OooO00o(@InterfaceC1485da String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void OooO0O0(@InterfaceC1485da String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    @InterfaceC3578oOOO0o0
    public static boolean OooO0OO() {
        return Trace.isEnabled();
    }

    public static void OooO0Oo(@InterfaceC1485da String str, int i) {
        Trace.setCounter(str, i);
    }
}
