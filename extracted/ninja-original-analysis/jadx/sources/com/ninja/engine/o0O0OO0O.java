package com.ninja.engine;

import android.location.ILocationListener;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo(ILocationListener.Stub.DESCRIPTOR)
public interface o0O0OO0O {

    @InterfaceC2648o0O0Oooo("android.location.ILocationListener$Stub")
    public interface OooO00o {
        @InterfaceC2665o0O0oO0o
        IInterface asInterface(IBinder iBinder);
    }

    @InterfaceC2653o0O0o00O
    void onLocationChanged(Location location);
}
