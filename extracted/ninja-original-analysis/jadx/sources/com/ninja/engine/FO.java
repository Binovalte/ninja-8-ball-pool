package com.ninja.engine;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.ApplicationInfo")
public interface FO {
    @InterfaceC2646o0O0Ooo0
    Field _check_credentialEncryptedDataDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_credentialProtectedDataDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_deviceEncryptedDataDir();

    @InterfaceC2646o0O0Ooo0
    Field _check_deviceProtectedDataDir();

    @InterfaceC2647o0O0OooO
    void _set_credentialEncryptedDataDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_credentialProtectedDataDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_deviceEncryptedDataDir(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_deviceProtectedDataDir(Object obj);

    @InterfaceC2645o0O0Ooo
    String credentialEncryptedDataDir();

    @InterfaceC2645o0O0Ooo
    String credentialProtectedDataDir();

    @InterfaceC2645o0O0Ooo
    String deviceEncryptedDataDir();

    @InterfaceC2645o0O0Ooo
    String deviceProtectedDataDir();
}
