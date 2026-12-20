package com.ninja.engine;

import android.util.ArrayMap;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager")
public interface BL {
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

    @InterfaceC2645o0O0Ooo
    ArrayMap mGnssNmeaListeners();

    @InterfaceC2645o0O0Ooo
    ArrayMap mGnssStatusListeners();

    @InterfaceC2645o0O0Ooo
    ArrayMap mGpsNmeaListeners();

    @InterfaceC2645o0O0Ooo
    ArrayMap mGpsStatusListeners();

    @InterfaceC2645o0O0Ooo
    ArrayMap mListeners();
}
