package com.ninja.engine;

import android.os.IInterface;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oooo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager")
public interface InterfaceC4840oooo0O {
    @InterfaceC2646o0O0Ooo0
    Field _check_mGnssNmeaListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mGnssStatusListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mGpsNmeaListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mGpsStatusListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mNmeaListeners();

    @InterfaceC2646o0O0Ooo0
    Field _check_mService();

    @InterfaceC2647o0O0OooO
    void _set_mGnssNmeaListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mGnssStatusListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mGpsNmeaListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mGpsStatusListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mNmeaListeners(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_mService(Object obj);

    @InterfaceC2645o0O0Ooo
    HashMap mGnssNmeaListeners();

    @InterfaceC2645o0O0Ooo
    HashMap mGnssStatusListeners();

    @InterfaceC2645o0O0Ooo
    HashMap mGpsNmeaListeners();

    @InterfaceC2645o0O0Ooo
    HashMap mGpsStatusListeners();

    @InterfaceC2645o0O0Ooo
    HashMap mListeners();

    @InterfaceC2645o0O0Ooo
    HashMap mNmeaListeners();

    @InterfaceC2645o0O0Ooo
    IInterface mService();
}
