package com.ninja.engine;

import android.app.Application;
import android.os.IInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.iL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread")
public interface InterfaceC1811iL {
    @InterfaceC2654o0O0o00o
    Method _check_currentActivityThread();

    @InterfaceC2654o0O0o00o
    Method _check_currentApplication();

    @InterfaceC2654o0O0o00o
    Method _check_currentPackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_sPackageManager();

    @InterfaceC2646o0O0Ooo0
    Field _check_sPermissionManager();

    @InterfaceC2647o0O0OooO
    void _set_sPackageManager(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sPermissionManager(Object obj);

    Object currentActivityThread();

    Application currentApplication();

    String currentPackageName();

    @InterfaceC2645o0O0Ooo
    IInterface sPackageManager();

    @InterfaceC2645o0O0Ooo
    IInterface sPermissionManager();
}
