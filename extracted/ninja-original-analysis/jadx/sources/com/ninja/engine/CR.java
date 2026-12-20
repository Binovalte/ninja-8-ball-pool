package com.ninja.engine;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.os.ServiceManager")
public interface CR {
    @InterfaceC2654o0O0o00o
    Method _check_addService(String str, IBinder iBinder);

    @InterfaceC2654o0O0o00o
    Method _check_checkService();

    @InterfaceC2654o0O0o00o
    Method _check_getIServiceManager();

    @InterfaceC2654o0O0o00o
    Method _check_getService(String str);

    @InterfaceC2654o0O0o00o
    Method _check_listServices();

    @InterfaceC2646o0O0Ooo0
    Field _check_sCache();

    @InterfaceC2646o0O0Ooo0
    Field _check_sServiceManager();

    @InterfaceC2647o0O0OooO
    void _set_sCache(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_sServiceManager(Object obj);

    Void addService(String str, IBinder iBinder);

    IBinder checkService();

    IInterface getIServiceManager();

    IBinder getService(String str);

    String[] listServices();

    @InterfaceC2645o0O0Ooo
    Map<String, IBinder> sCache();

    @InterfaceC2645o0O0Ooo
    IInterface sServiceManager();
}
