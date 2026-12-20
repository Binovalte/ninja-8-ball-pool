package com.ninja.engine;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.yN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.Activity")
public interface InterfaceC5533yN {
    @InterfaceC2646o0O0Ooo0
    Field _check_mActivityInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_mEmbeddedID();

    @InterfaceC2646o0O0Ooo0
    Field _check_mFinished();

    @InterfaceC2646o0O0Ooo0
    Field _check_mParent();

    @InterfaceC2646o0O0Ooo0
    Field _check_mResultCode();

    @InterfaceC2646o0O0Ooo0
    Field _check_mResultData();

    @InterfaceC2646o0O0Ooo0
    Field _check_mToken();

    @InterfaceC2654o0O0o00o
    Method _check_onActivityResult(int i, int i2, Intent intent);

    @InterfaceC2647o0O0OooO
    void _set_mActivityInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mEmbeddedID(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mFinished(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mParent(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mResultCode(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mResultData(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mToken(Object obj);

    @InterfaceC2645o0O0Ooo
    ActivityInfo mActivityInfo();

    @InterfaceC2645o0O0Ooo
    String mEmbeddedID();

    @InterfaceC2645o0O0Ooo
    Boolean mFinished();

    @InterfaceC2645o0O0Ooo
    Activity mParent();

    @InterfaceC2645o0O0Ooo
    Integer mResultCode();

    @InterfaceC2645o0O0Ooo
    Intent mResultData();

    @InterfaceC2645o0O0Ooo
    IBinder mToken();

    Void onActivityResult(int i, int i2, Intent intent);
}
