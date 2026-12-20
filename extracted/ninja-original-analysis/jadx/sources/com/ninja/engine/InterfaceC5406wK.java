package com.ninja.engine;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.wK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager$GnssStatusListenerTransport")
public interface InterfaceC5406wK {
    @InterfaceC2646o0O0Ooo0
    Field _check_mListener();

    @InterfaceC2654o0O0o00o
    Method _check_onLocationChanged(Location location);

    @InterfaceC2654o0O0o00o
    Method _check_onProviderDisabled(String str);

    @InterfaceC2654o0O0o00o
    Method _check_onProviderEnabled(String str);

    @InterfaceC2654o0O0o00o
    Method _check_onStatusChanged(String str, int i, Bundle bundle);

    @InterfaceC2646o0O0Ooo0
    Field _check_this$0();

    @InterfaceC2647o0O0OooO
    void _set_mListener(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_this$0(Object obj);

    @InterfaceC2645o0O0Ooo
    LocationListener mListener();

    Void onLocationChanged(Location location);

    Void onProviderDisabled(String str);

    Void onProviderEnabled(String str);

    Void onStatusChanged(String str, int i, Bundle bundle);

    @InterfaceC2645o0O0Ooo
    Object this$0();
}
