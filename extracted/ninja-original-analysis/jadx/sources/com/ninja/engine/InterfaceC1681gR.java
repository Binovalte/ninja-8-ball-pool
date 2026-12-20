package com.ninja.engine;

import android.app.Application;
import android.app.IServiceConnection;
import android.app.Instrumentation;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.gR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.LoadedApk")
public interface InterfaceC1681gR {
    @InterfaceC2654o0O0o00o
    Method _check_forgetServiceDispatcher(Context context, ServiceConnection serviceConnection);

    @InterfaceC2654o0O0o00o
    Method _check_getClassLoader();

    @InterfaceC2654o0O0o00o
    Method _check_getResources();

    @InterfaceC2654o0O0o00o
    Method _check_getServiceDispatcher(ServiceConnection serviceConnection, Context context, Handler handler, int i);

    @InterfaceC2646o0O0Ooo0
    Field _check_mApplication();

    @InterfaceC2646o0O0Ooo0
    Field _check_mApplicationInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_mCredentialProtectedDataDirFile();

    @InterfaceC2646o0O0Ooo0
    Field _check_mDataDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_mDataDirFile();

    @InterfaceC2646o0O0Ooo0
    Field _check_mDeviceProtectedDataDirFile();

    @InterfaceC2646o0O0Ooo0
    Field _check_mLibDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_mSecurityViolation();

    @InterfaceC2654o0O0o00o
    Method _check_makeApplication(boolean z, Instrumentation instrumentation);

    @InterfaceC2647o0O0OooO
    void _set_mApplication(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mApplicationInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mCredentialProtectedDataDirFile(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mDataDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mDataDirFile(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mDeviceProtectedDataDirFile(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mLibDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPackageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mSecurityViolation(Object obj);

    IServiceConnection forgetServiceDispatcher(Context context, ServiceConnection serviceConnection);

    ClassLoader getClassLoader();

    Object getResources();

    IServiceConnection getServiceDispatcher(ServiceConnection serviceConnection, Context context, Handler handler, int i);

    @InterfaceC2645o0O0Ooo
    Application mApplication();

    @InterfaceC2645o0O0Ooo
    ApplicationInfo mApplicationInfo();

    @InterfaceC2645o0O0Ooo
    File mCredentialProtectedDataDirFile();

    @InterfaceC2645o0O0Ooo
    String mDataDir();

    @InterfaceC2645o0O0Ooo
    File mDataDirFile();

    @InterfaceC2645o0O0Ooo
    File mDeviceProtectedDataDirFile();

    @InterfaceC2645o0O0Ooo
    String mLibDir();

    @InterfaceC2645o0O0Ooo
    Boolean mPackageName();

    @InterfaceC2645o0O0Ooo
    Boolean mSecurityViolation();

    Application makeApplication(boolean z, Instrumentation instrumentation);
}
