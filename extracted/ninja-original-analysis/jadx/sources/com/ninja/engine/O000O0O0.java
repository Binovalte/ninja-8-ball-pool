package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager$GnssStatusListenerTransport")
public interface O000O0O0 {
    @InterfaceC2646o0O0Ooo0
    Field _check_mGpsListener();

    @InterfaceC2646o0O0Ooo0
    Field _check_mGpsNmeaListener();

    @InterfaceC2654o0O0o00o
    Method _check_onFirstFix(int i);

    @InterfaceC2654o0O0o00o
    Method _check_onGnssStarted();

    @InterfaceC2654o0O0o00o
    Method _check_onNmeaReceived(long j, String str);

    @InterfaceC2646o0O0Ooo0
    Field _check_this$0();

    @InterfaceC2647o0O0OooO
    void _set_mGpsListener(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mGpsNmeaListener(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_this$0(Object obj);

    @InterfaceC2645o0O0Ooo
    Object mGpsListener();

    @InterfaceC2645o0O0Ooo
    Object mGpsNmeaListener();

    Void onFirstFix(int i);

    Void onGnssStarted();

    Void onNmeaReceived(long j, String str);

    @InterfaceC2645o0O0Ooo
    Object this$0();
}
