package com.ninja.engine;

import android.os.IBinder;
import android.os.PersistableBundle;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.job.JobParameters")
public interface RL {
    @InterfaceC2646o0O0Ooo0
    Field _check_callback();

    @InterfaceC2646o0O0Ooo0
    Field _check_extras();

    @InterfaceC2646o0O0Ooo0
    Field _check_jobId();

    @InterfaceC2647o0O0OooO
    void _set_callback(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_extras(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_jobId(Object obj);

    @InterfaceC2645o0O0Ooo
    IBinder callback();

    @InterfaceC2645o0O0Ooo
    PersistableBundle extras();

    @InterfaceC2645o0O0Ooo
    Integer jobId();
}
