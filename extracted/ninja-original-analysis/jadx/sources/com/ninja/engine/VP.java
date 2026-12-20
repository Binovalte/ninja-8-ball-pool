package com.ninja.engine;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("dalvik.system.VMRuntime")
public interface VP {
    @InterfaceC2654o0O0o00o
    Method _check_is64Bit();

    @InterfaceC2654o0O0o00o
    Method _check_isJavaDebuggable();

    @InterfaceC2654o0O0o00o
    Method _check_setTargetSdkVersion(int i);

    Boolean is64Bit();

    Boolean isJavaDebuggable();

    Void setTargetSdkVersion(int i);
}
