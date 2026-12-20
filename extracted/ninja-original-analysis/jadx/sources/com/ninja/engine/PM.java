package com.ninja.engine;

import android.content.Intent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.job.JobWorkItem")
public interface PM {
    @InterfaceC2654o0O0o00o
    Method _check_getIntent();

    @InterfaceC2646o0O0Ooo0
    Field _check_mDeliveryCount();

    @InterfaceC2646o0O0Ooo0
    Field _check_mGrants();

    @InterfaceC2646o0O0Ooo0
    Field _check_mWorkId();

    @InterfaceC2647o0O0OooO
    void _set_mDeliveryCount(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mGrants(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mWorkId(Object obj);

    Intent getIntent();

    @InterfaceC2645o0O0Ooo
    Integer mDeliveryCount();

    @InterfaceC2645o0O0Ooo
    Object mGrants();

    @InterfaceC2645o0O0Ooo
    Integer mWorkId();
}
