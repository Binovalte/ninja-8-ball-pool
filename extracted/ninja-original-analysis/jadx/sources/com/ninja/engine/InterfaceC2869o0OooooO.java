package com.ninja.engine;

import android.net.NetworkInfo;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.o0OooooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.net.NetworkInfo")
public interface InterfaceC2869o0OooooO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mDetailedState();

    @InterfaceC2646o0O0Ooo0
    Field _check_mIsAvailable();

    @InterfaceC2646o0O0Ooo0
    Field _check_mNetworkType();

    @InterfaceC2646o0O0Ooo0
    Field _check_mState();

    @InterfaceC2646o0O0Ooo0
    Field _check_mTypeName();

    @InterfaceC2647o0O0OooO
    void _set_mDetailedState(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mIsAvailable(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mNetworkType(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mState(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mTypeName(Object obj);

    @InterfaceC2645o0O0Ooo
    NetworkInfo.DetailedState mDetailedState();

    @InterfaceC2645o0O0Ooo
    Boolean mIsAvailable();

    @InterfaceC2645o0O0Ooo
    Integer mNetworkType();

    @InterfaceC2645o0O0Ooo
    NetworkInfo.State mState();

    @InterfaceC2645o0O0Ooo
    String mTypeName();
}
