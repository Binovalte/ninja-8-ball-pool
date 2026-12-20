package com.ninja.engine;

import java.io.File;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ContextImpl")
public interface HO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mDisplayAdjustments();

    @InterfaceC2646o0O0Ooo0
    Field _check_mExternalCacheDirs();

    @InterfaceC2646o0O0Ooo0
    Field _check_mExternalFilesDirs();

    @InterfaceC2646o0O0Ooo0
    Field _check_mOpPackageName();

    @InterfaceC2647o0O0OooO
    void _set_mDisplayAdjustments(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mExternalCacheDirs(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mExternalFilesDirs(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mOpPackageName(Object obj);

    @InterfaceC2645o0O0Ooo
    Object mDisplayAdjustments();

    @InterfaceC2645o0O0Ooo
    File[] mExternalCacheDirs();

    @InterfaceC2645o0O0Ooo
    File[] mExternalFilesDirs();

    @InterfaceC2645o0O0Ooo
    String mOpPackageName();
}
