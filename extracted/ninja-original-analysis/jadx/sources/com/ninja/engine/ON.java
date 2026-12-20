package com.ninja.engine;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.servertransaction.LaunchActivityItem")
public interface ON {
    @InterfaceC2646o0O0Ooo0
    Field _check_mCurConfig();

    @InterfaceC2646o0O0Ooo0
    Field _check_mInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_mIntent();

    @InterfaceC2646o0O0Ooo0
    Field _check_mOverrideConfig();

    @InterfaceC2647o0O0OooO
    void _set_mCurConfig(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mIntent(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mOverrideConfig(Object obj);

    @InterfaceC2645o0O0Ooo
    Configuration mCurConfig();

    @InterfaceC2645o0O0Ooo
    ActivityInfo mInfo();

    @InterfaceC2645o0O0Ooo
    Intent mIntent();

    @InterfaceC2645o0O0Ooo
    Configuration mOverrideConfig();
}
