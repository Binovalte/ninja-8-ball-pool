package com.ninja.engine;

import android.content.pm.PackageManager;
import android.os.IInterface;
import android.os.UserManager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.LauncherApps")
public interface PO {
    @InterfaceC2646o0O0Ooo0
    Field _check_mPm();

    @InterfaceC2646o0O0Ooo0
    Field _check_mService();

    @InterfaceC2646o0O0Ooo0
    Field _check_mUserManager();

    @InterfaceC2647o0O0OooO
    void _set_mPm(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mService(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mUserManager(Object obj);

    @InterfaceC2645o0O0Ooo
    PackageManager mPm();

    @InterfaceC2645o0O0Ooo
    IInterface mService();

    @InterfaceC2645o0O0Ooo
    UserManager mUserManager();
}
