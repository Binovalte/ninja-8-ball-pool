package com.ninja.engine;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.oo0OoO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread$CreateServiceData")
public interface InterfaceC4276oo0OoO00 {
    @InterfaceC2646o0O0Ooo0
    Field _check_compatInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_info();

    @InterfaceC2646o0O0Ooo0
    Field _check_intent();

    @InterfaceC2646o0O0Ooo0
    Field _check_token();

    @InterfaceC2647o0O0OooO
    void _set_compatInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_info(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_intent(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_token(Object obj);

    @InterfaceC2645o0O0Ooo
    Object compatInfo();

    @InterfaceC2645o0O0Ooo
    ServiceInfo info();

    @InterfaceC2645o0O0Ooo
    Intent intent();

    @InterfaceC2645o0O0Ooo
    IBinder token();
}
