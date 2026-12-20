package com.ninja.engine;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C2822o0OoOO00 {
    @InterfaceC0698Jl(expression = "bundle.getBinder(key)")
    @InterfaceC0711Ka
    @Deprecated
    public static IBinder OooO00o(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str) {
        return bundle.getBinder(str);
    }

    @InterfaceC0698Jl(expression = "bundle.putBinder(key, binder)")
    @Deprecated
    public static void OooO0O0(@InterfaceC1485da Bundle bundle, @InterfaceC0711Ka String str, @InterfaceC0711Ka IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
