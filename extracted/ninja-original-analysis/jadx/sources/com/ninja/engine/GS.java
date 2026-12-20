package com.ninja.engine;

import android.os.IBinder;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.servertransaction.ClientTransaction")
public interface GS {
    @InterfaceC2646o0O0Ooo0
    Field _check_mActivityCallbacks();

    @InterfaceC2646o0O0Ooo0
    Field _check_mActivityToken();

    @InterfaceC2646o0O0Ooo0
    Field _check_mLifecycleStateRequest();

    @InterfaceC2647o0O0OooO
    void _set_mActivityCallbacks(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mActivityToken(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mLifecycleStateRequest(Object obj);

    @InterfaceC2645o0O0Ooo
    List<Object> mActivityCallbacks();

    @InterfaceC2645o0O0Ooo
    IBinder mActivityToken();

    @InterfaceC2645o0O0Ooo
    Object mLifecycleStateRequest();
}
