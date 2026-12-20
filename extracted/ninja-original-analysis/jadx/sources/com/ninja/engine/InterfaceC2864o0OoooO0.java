package com.ninja.engine;

import android.location.ILocationListener;
import android.location.Location;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.o0OoooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0(ILocationListener.Stub.DESCRIPTOR)
public interface InterfaceC2864o0OoooO0 {
    @InterfaceC2654o0O0o00o
    Method _check_onLocationChanged(Location location);

    Void onLocationChanged(Location location);
}
