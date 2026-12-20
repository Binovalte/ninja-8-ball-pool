package com.ninja.engine;

import android.os.IInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.ooOOo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.telephony.TelephonyManager")
public interface InterfaceC4569ooOOo00o {
    @InterfaceC2654o0O0o00o
    Method _check_getSubscriberInfoService();

    @InterfaceC2646o0O0Ooo0
    Field _check_sIPhoneSubInfo();

    @InterfaceC2646o0O0Ooo0
    Field _check_sServiceHandleCacheEnabled();

    @InterfaceC2647o0O0OooO
    void _set_sIPhoneSubInfo(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sServiceHandleCacheEnabled(Object obj);

    Object getSubscriberInfoService();

    @InterfaceC2645o0O0Ooo
    IInterface sIPhoneSubInfo();

    @InterfaceC2645o0O0Ooo
    Boolean sServiceHandleCacheEnabled();
}
