package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.os.StrictMode")
public interface UP {
    @InterfaceC2645o0O0Ooo
    Integer DETECT_VM_FILE_URI_EXPOSURE();

    @InterfaceC2645o0O0Ooo
    Integer PENALTY_DEATH_ON_FILE_URI_EXPOSURE();

    @InterfaceC2646o0O0Ooo0
    Field _check_DETECT_VM_FILE_URI_EXPOSURE();

    @InterfaceC2646o0O0Ooo0
    Field _check_PENALTY_DEATH_ON_FILE_URI_EXPOSURE();

    @InterfaceC2654o0O0o00o
    Method _check_disableDeathOnFileUriExposure();

    @InterfaceC2646o0O0Ooo0
    Field _check_sVmPolicyMask();

    @InterfaceC2647o0O0OooO
    void _set_DETECT_VM_FILE_URI_EXPOSURE(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_PENALTY_DEATH_ON_FILE_URI_EXPOSURE(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sVmPolicyMask(Object obj);

    Void disableDeathOnFileUriExposure();

    @InterfaceC2645o0O0Ooo
    Integer sVmPolicyMask();
}
