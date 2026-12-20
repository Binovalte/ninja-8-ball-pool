package com.ninja.engine;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread$AppBindData")
public interface InterfaceC3401oO0oOO0 {
    @InterfaceC2646o0O0Ooo0
    Field _check_appInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_info();

    @InterfaceC2646o0O0Ooo0
    Field _check_instrumentationName();

    @InterfaceC2646o0O0Ooo0
    Field _check_processName();

    @InterfaceC2646o0O0Ooo0
    Field _check_providers();

    @InterfaceC2647o0O0OooO
    void _set_appInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_info(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_instrumentationName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_processName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_providers(Object obj);

    @InterfaceC2645o0O0Ooo
    ApplicationInfo appInfo();

    @InterfaceC2645o0O0Ooo
    Object info();

    @InterfaceC2645o0O0Ooo
    ComponentName instrumentationName();

    @InterfaceC2645o0O0Ooo
    String processName();

    @InterfaceC2645o0O0Ooo
    List<ProviderInfo> providers();
}
