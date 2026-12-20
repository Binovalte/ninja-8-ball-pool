package com.ninja.engine;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: com.ninja.engine.oOO000oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3468oOO000oO implements oO0OOO0O {
    public static final String OooO00o = "ConnectivityMonitor";
    public static final String OooO0O0 = "android.permission.ACCESS_NETWORK_STATE";

    @Override // com.ninja.engine.oO0OOO0O
    @InterfaceC1485da
    public InterfaceC3233oO00o0oO OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC3233oO00o0oO.OooO00o oooO00o) {
        boolean z = C3284oO0O0oO.OooO00o(context, OooO0O0) == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z ? new C3466oOO000o(context, oooO00o) : new C0587Ga();
    }
}
