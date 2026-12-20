package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.ninja.engine.o0o000oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2883o0o000oo {
    @InterfaceC1485da
    public static Handler OooO00o() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
