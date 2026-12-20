package com.ninja.engine;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.o0O0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread$ActivityClientRecord")
public interface InterfaceC2634o0O0OOo {
    @InterfaceC2646o0O0Ooo0
    Field _check_activity();

    @InterfaceC2646o0O0Ooo0
    Field _check_activityInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_intent();

    @InterfaceC2646o0O0Ooo0
    Field _check_isTopResumedActivity();

    @InterfaceC2646o0O0Ooo0
    Field _check_mPreserveWindow();

    @InterfaceC2646o0O0Ooo0
    Field _check_packageInfo();

    @InterfaceC2654o0O0o00o
    Method _check_toString();

    @InterfaceC2646o0O0Ooo0
    Field _check_token();

    @InterfaceC2646o0O0Ooo0
    Field _check_window();

    @InterfaceC2647o0O0OooO
    void _set_activity(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_activityInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_intent(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_isTopResumedActivity(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mPreserveWindow(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_packageInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_token(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_window(Object obj);

    @InterfaceC2645o0O0Ooo
    Activity activity();

    @InterfaceC2645o0O0Ooo
    ActivityInfo activityInfo();

    @InterfaceC2645o0O0Ooo
    Intent intent();

    @InterfaceC2645o0O0Ooo
    Boolean isTopResumedActivity();

    @InterfaceC2645o0O0Ooo
    Boolean mPreserveWindow();

    @InterfaceC2645o0O0Ooo
    Object packageInfo();

    String toString();

    @InterfaceC2645o0O0Ooo
    IBinder token();

    @InterfaceC2645o0O0Ooo
    Window window();
}
