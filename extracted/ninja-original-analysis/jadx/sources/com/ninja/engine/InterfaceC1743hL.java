package com.ninja.engine;

import android.util.ArrayMap;

/* JADX INFO: renamed from: com.ninja.engine.hL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.location.LocationManager")
public interface InterfaceC1743hL {
    @InterfaceC2644o0O0OoOo
    ArrayMap mGnssNmeaListeners();

    @InterfaceC2644o0O0OoOo
    ArrayMap mGnssStatusListeners();

    @InterfaceC2644o0O0OoOo
    ArrayMap mGpsNmeaListeners();

    @InterfaceC2644o0O0OoOo
    ArrayMap mGpsStatusListeners();

    @InterfaceC2644o0O0OoOo
    ArrayMap mListeners();
}
