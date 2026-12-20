package com.ninja.engine;

import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.net.NetworkInfo")
public interface InterfaceC2662o0O0oO {
    @InterfaceC4258oo0OOoo
    InterfaceC2662o0O0oO _new(int i);

    @InterfaceC4258oo0OOoo
    InterfaceC2662o0O0oO _new(int i, int i2, String str, String str2);

    @InterfaceC2644o0O0OoOo
    NetworkInfo.DetailedState mDetailedState();

    @InterfaceC2644o0O0OoOo
    boolean mIsAvailable();

    @InterfaceC2644o0O0OoOo
    int mNetworkType();

    @InterfaceC2644o0O0OoOo
    NetworkInfo.State mState();

    @InterfaceC2644o0O0OoOo
    String mTypeName();
}
