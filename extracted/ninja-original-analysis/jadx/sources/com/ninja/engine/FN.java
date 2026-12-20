package com.ninja.engine;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.ApplicationInfo")
public interface FN {
    @InterfaceC2646o0O0Ooo0
    Field _check_primaryCpuAbi();

    @InterfaceC2646o0O0Ooo0
    Field _check_privateFlags();

    @InterfaceC2646o0O0Ooo0
    Field _check_scanPublicSourceDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_scanSourceDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_secondaryCpuAbi();

    @InterfaceC2646o0O0Ooo0
    Field _check_secondaryNativeLibraryDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_splitPublicSourceDirs();

    @InterfaceC2646o0O0Ooo0
    Field _check_splitSourceDirs();

    @InterfaceC2647o0O0OooO
    void _set_primaryCpuAbi(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_privateFlags(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_scanPublicSourceDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_scanSourceDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_secondaryCpuAbi(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_secondaryNativeLibraryDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_splitPublicSourceDirs(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_splitSourceDirs(Object obj);

    @InterfaceC2645o0O0Ooo
    String primaryCpuAbi();

    @InterfaceC2645o0O0Ooo
    Integer privateFlags();

    @InterfaceC2645o0O0Ooo
    String scanPublicSourceDir();

    @InterfaceC2645o0O0Ooo
    String scanSourceDir();

    @InterfaceC2645o0O0Ooo
    String secondaryCpuAbi();

    @InterfaceC2645o0O0Ooo
    String secondaryNativeLibraryDir();

    @InterfaceC2645o0O0Ooo
    String[] splitPublicSourceDirs();

    @InterfaceC2645o0O0Ooo
    String[] splitSourceDirs();
}
