package com.ninja.engine;

import android.content.ComponentName;
import android.content.IntentFilter;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.iT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageParser$Component")
public interface InterfaceC1819iT {
    @InterfaceC2646o0O0Ooo0
    Field _check_className();

    @InterfaceC2646o0O0Ooo0
    Field _check_componentName();

    @InterfaceC2646o0O0Ooo0
    Field _check_intents();

    @InterfaceC2647o0O0OooO
    void _set_className(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_componentName(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_intents(Object obj);

    @InterfaceC2645o0O0Ooo
    String className();

    @InterfaceC2645o0O0Ooo
    ComponentName componentName();

    @InterfaceC2645o0O0Ooo
    List<IntentFilter> intents();
}
