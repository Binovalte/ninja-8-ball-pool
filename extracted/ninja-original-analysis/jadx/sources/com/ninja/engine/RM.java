package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationRequest")
public interface RM {
    @InterfaceC2654o0O0o00o
    Method _check_getProvider();

    @InterfaceC2646o0O0Ooo0
    Field _check_mHideFromAppOps();

    @InterfaceC2646o0O0Ooo0
    Field _check_mProvider();

    @InterfaceC2646o0O0Ooo0
    Field _check_mWorkSource();

    @InterfaceC2647o0O0OooO
    void _set_mHideFromAppOps(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mProvider(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mWorkSource(Object obj);

    String getProvider();

    @InterfaceC2645o0O0Ooo
    Boolean mHideFromAppOps();

    @InterfaceC2645o0O0Ooo
    String mProvider();

    @InterfaceC2645o0O0Ooo
    Object mWorkSource();
}
