package com.ninja.engine;

import android.content.ComponentName;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.job.JobInfo")
public interface OK {
    @InterfaceC2646o0O0Ooo0
    Field _check_flexMillis();

    @InterfaceC2646o0O0Ooo0
    Field _check_intervalMillis();

    @InterfaceC2646o0O0Ooo0
    Field _check_jobId();

    @InterfaceC2646o0O0Ooo0
    Field _check_service();

    @InterfaceC2647o0O0OooO
    void _set_flexMillis(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_intervalMillis(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_jobId(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_service(Object obj);

    @InterfaceC2645o0O0Ooo
    Long flexMillis();

    @InterfaceC2645o0O0Ooo
    Long intervalMillis();

    @InterfaceC2645o0O0Ooo
    Integer jobId();

    @InterfaceC2645o0O0Ooo
    ComponentName service();
}
