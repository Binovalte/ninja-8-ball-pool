package com.ninja.engine;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.os.ServiceManager")
public interface UQ {
    @InterfaceC2665o0O0oO0o
    void addService(String str, IBinder iBinder);

    @InterfaceC2665o0O0oO0o
    IBinder checkService();

    @InterfaceC2665o0O0oO0o
    IInterface getIServiceManager();

    @InterfaceC2665o0O0oO0o
    IBinder getService(String str);

    @InterfaceC2665o0O0oO0o
    String[] listServices();

    @InterfaceC2664o0O0oO0O
    Map<String, IBinder> sCache();

    @InterfaceC2664o0O0oO0O
    IInterface sServiceManager();
}
