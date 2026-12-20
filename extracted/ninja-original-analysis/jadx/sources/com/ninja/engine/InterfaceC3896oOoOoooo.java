package com.ninja.engine;

import android.app.Application;
import android.app.Instrumentation;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread")
public interface InterfaceC3896oOoOoooo {
    @InterfaceC2654o0O0o00o
    Method _check_getActivityClient(IBinder iBinder);

    @InterfaceC2654o0O0o00o
    Method _check_getApplicationThread();

    @InterfaceC2654o0O0o00o
    Method _check_getHandler();

    @InterfaceC2654o0O0o00o
    Method _check_getLaunchingActivity(IBinder iBinder);

    @InterfaceC2654o0O0o00o
    Method _check_getPackageInfo(ApplicationInfo applicationInfo, @InterfaceC2663o0O0oO0("android.content.res.CompatibilityInfo") Object obj, int i);

    @InterfaceC2654o0O0o00o
    Method _check_getProcessName();

    @InterfaceC2654o0O0o00o
    Method _check_getSystemContext();

    @InterfaceC2646o0O0Ooo0
    Field _check_mActivities();

    @InterfaceC2646o0O0Ooo0
    Field _check_mAppThread();

    @InterfaceC2646o0O0Ooo0
    Field _check_mBoundApplication();

    @InterfaceC2646o0O0Ooo0
    Field _check_mH();

    @InterfaceC2646o0O0Ooo0
    Field _check_mInitialApplication();

    @InterfaceC2646o0O0Ooo0
    Field _check_mInstrumentation();

    @InterfaceC2646o0O0Ooo0
    Field _check_mLocalProvidersByName();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPackages();

    @InterfaceC2646o0O0Ooo0
    Field _check_mProviderMap();

    @InterfaceC2654o0O0o00o
    Method _check_performNewIntents(IBinder iBinder, List list);

    @InterfaceC2654o0O0o00o
    Method _check_sendActivityResult(IBinder iBinder, String str, int i, int i2, Intent intent);

    @InterfaceC2647o0O0OooO
    void _set_mActivities(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mAppThread(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mBoundApplication(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mH(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mInitialApplication(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mInstrumentation(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mLocalProvidersByName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPackages(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mProviderMap(Object obj);

    Object getActivityClient(IBinder iBinder);

    IBinder getApplicationThread();

    Handler getHandler();

    Object getLaunchingActivity(IBinder iBinder);

    Object getPackageInfo(ApplicationInfo applicationInfo, @InterfaceC2663o0O0oO0("android.content.res.CompatibilityInfo") Object obj, int i);

    String getProcessName();

    Object getSystemContext();

    @InterfaceC2645o0O0Ooo
    Map<IBinder, Object> mActivities();

    @InterfaceC2645o0O0Ooo
    Object mAppThread();

    @InterfaceC2645o0O0Ooo
    Object mBoundApplication();

    @InterfaceC2645o0O0Ooo
    Handler mH();

    @InterfaceC2645o0O0Ooo
    Application mInitialApplication();

    @InterfaceC2645o0O0Ooo
    Instrumentation mInstrumentation();

    @InterfaceC2645o0O0Ooo
    Map<?, ?> mLocalProvidersByName();

    @InterfaceC2645o0O0Ooo
    Map<String, WeakReference<?>> mPackages();

    @InterfaceC2645o0O0Ooo
    Map<?, ?> mProviderMap();

    Void performNewIntents(IBinder iBinder, List list);

    Void sendActivityResult(IBinder iBinder, String str, int i, int i2, Intent intent);
}
