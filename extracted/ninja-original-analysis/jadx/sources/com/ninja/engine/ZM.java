package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ContextImpl")
public interface ZM {
    @InterfaceC2654o0O0o00o
    Method _check_getAttributionSource();

    @InterfaceC2654o0O0o00o
    Method _check_getPackageManager();

    @InterfaceC2654o0O0o00o
    Method _check_getReceiverRestrictedContext();

    @InterfaceC2646o0O0Ooo0
    Field _check_mBasePackageName();

    @InterfaceC2646o0O0Ooo0
    Field _check_mContentResolver();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPackageInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPackageManager();

    @InterfaceC2654o0O0o00o
    Method _check_setOuterContext(Context context);

    @InterfaceC2647o0O0OooO
    void _set_mBasePackageName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mContentResolver(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPackageInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPackageManager(Object obj);

    Object getAttributionSource();

    PackageManager getPackageManager();

    Context getReceiverRestrictedContext();

    @InterfaceC2645o0O0Ooo
    String mBasePackageName();

    @InterfaceC2645o0O0Ooo
    ContentResolver mContentResolver();

    @InterfaceC2645o0O0Ooo
    Object mPackageInfo();

    @InterfaceC2645o0O0Ooo
    PackageManager mPackageManager();

    Void setOuterContext(Context context);
}
