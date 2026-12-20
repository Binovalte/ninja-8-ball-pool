package com.ninja.engine;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.Qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager$GpsStatusListenerTransport")
public interface InterfaceC0973Qc {
    @InterfaceC2646o0O0Ooo0
    Field _check_mListener();

    @InterfaceC2646o0O0Ooo0
    Field _check_mNmeaListener();

    @InterfaceC2654o0O0o00o
    Method _check_onFirstFix(int i);

    @InterfaceC2654o0O0o00o
    Method _check_onGpsStarted();

    @InterfaceC2654o0O0o00o
    Method _check_onNmeaReceived(long j, String str);

    @InterfaceC2646o0O0Ooo0
    Field _check_this$0();

    @InterfaceC2647o0O0OooO
    void _set_mListener(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mNmeaListener(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_this$0(Object obj);

    @InterfaceC2645o0O0Ooo
    Object mListener();

    @InterfaceC2645o0O0Ooo
    Object mNmeaListener();

    Void onFirstFix(int i);

    Void onGpsStarted();

    Void onNmeaReceived(long j, String str);

    @InterfaceC2645o0O0Ooo
    Object this$0();
}
