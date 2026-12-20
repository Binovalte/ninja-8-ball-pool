package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.ApplicationInfo")
public interface FP {
    @InterfaceC2654o0O0o00o
    Method _check_setHiddenApiEnforcementPolicy(int i);

    @InterfaceC2646o0O0Ooo0
    Field _check_splitClassLoaderNames();

    @InterfaceC2647o0O0OooO
    void _set_splitClassLoaderNames(Object obj);

    Void setHiddenApiEnforcementPolicy(int i);

    @InterfaceC2645o0O0Ooo
    String[] splitClassLoaderNames();
}
