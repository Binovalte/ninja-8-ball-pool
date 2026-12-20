package com.ninja.engine;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.os.IInterface;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oooO0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.location.LocationManager")
public interface InterfaceC4734oooO0OO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO00o */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GnssStatusListenerTransport")
    public interface OooO00o {
        @InterfaceC2644o0O0OoOo
        Object mGpsListener();

        @InterfaceC2644o0O0OoOo
        Object mGpsNmeaListener();

        @InterfaceC2653o0O0o00O
        void onFirstFix(int i);

        @InterfaceC2653o0O0o00O
        void onGnssStarted();

        @InterfaceC2653o0O0o00O
        void onNmeaReceived(long j, String str);

        @InterfaceC2644o0O0OoOo
        Object this$0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0O0 */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GnssStatusListenerTransport")
    public interface OooO0O0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0OO */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GpsStatusListenerTransport")
    public interface OooO0OO {
        @InterfaceC2644o0O0OoOo
        Object mListener();

        @InterfaceC2644o0O0OoOo
        Object mNmeaListener();

        @InterfaceC2653o0O0o00O
        void onFirstFix(int i);

        @InterfaceC2653o0O0o00O
        void onGpsStarted();

        @InterfaceC2653o0O0o00O
        void onNmeaReceived(long j, String str);

        @InterfaceC2644o0O0OoOo
        Object this$0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GpsStatusListenerTransport")
    public interface InterfaceC4735OooO0Oo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0o */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GnssStatusListenerTransport")
    public interface OooO0o {
        @InterfaceC2653o0O0o00O
        void onSvStatusChanged(int i, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i2, int i3, int i4, long[] jArr);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GpsStatusListenerTransport")
    public interface InterfaceC4736OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OO0$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.location.LocationManager$GnssStatusListenerTransport")
    public interface InterfaceC4737OooO0oO {
        @InterfaceC2644o0O0OoOo
        LocationListener mListener();

        @InterfaceC2653o0O0o00O
        void onLocationChanged(Location location);

        @InterfaceC2653o0O0o00O
        void onProviderDisabled(String str);

        @InterfaceC2653o0O0o00O
        void onProviderEnabled(String str);

        @InterfaceC2653o0O0o00O
        void onStatusChanged(String str, int i, Bundle bundle);

        @InterfaceC2644o0O0OoOo
        Object this$0();
    }

    @InterfaceC2644o0O0OoOo
    HashMap mGnssNmeaListeners();

    @InterfaceC2644o0O0OoOo
    HashMap mGnssStatusListeners();

    @InterfaceC2644o0O0OoOo
    HashMap mGpsNmeaListeners();

    @InterfaceC2644o0O0OoOo
    HashMap mGpsStatusListeners();

    @InterfaceC2644o0O0OoOo
    HashMap mListeners();

    @InterfaceC2644o0O0OoOo
    HashMap mNmeaListeners();

    @InterfaceC2644o0O0OoOo
    IInterface mService();
}
