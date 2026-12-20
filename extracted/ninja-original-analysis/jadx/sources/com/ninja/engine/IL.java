package com.ninja.engine;

import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.AlarmManager")
public interface IL {
    @InterfaceC2646o0O0Ooo0
    Field _check_mService();

    @InterfaceC2646o0O0Ooo0
    Field _check_mTargetSdkVersion();

    @InterfaceC2647o0O0OooO
    void _set_mService(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mTargetSdkVersion(Object obj);

    @InterfaceC2645o0O0Ooo
    IInterface mService();

    @InterfaceC2645o0O0Ooo
    Integer mTargetSdkVersion();
}
