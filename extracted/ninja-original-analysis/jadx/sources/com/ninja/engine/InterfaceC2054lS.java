package com.ninja.engine;

import android.content.Intent;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.ninja.engine.lS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ServiceStartArgs")
public interface InterfaceC2054lS {
    @InterfaceC2646o0O0Ooo0
    Field _check_args();

    @InterfaceC2646o0O0Ooo0
    Field _check_flags();

    @InterfaceC2646o0O0Ooo0
    Field _check_startId();

    @InterfaceC2646o0O0Ooo0
    Field _check_taskRemoved();

    @InterfaceC2647o0O0OooO
    void _set_args(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_flags(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_startId(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_taskRemoved(Object obj);

    @InterfaceC2645o0O0Ooo
    Intent args();

    @InterfaceC2645o0O0Ooo
    Integer flags();

    @InterfaceC2645o0O0Ooo
    Integer startId();

    @InterfaceC2645o0O0Ooo
    Boolean taskRemoved();
}
