package com.ninja.engine;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface OO0O extends LocationListener {
    @Override // android.location.LocationListener
    void onFlushComplete(int i);

    @Override // android.location.LocationListener
    void onLocationChanged(@InterfaceC1485da List<Location> list);

    @Override // android.location.LocationListener
    void onProviderDisabled(@InterfaceC1485da String str);

    @Override // android.location.LocationListener
    void onProviderEnabled(@InterfaceC1485da String str);

    @Override // android.location.LocationListener
    void onStatusChanged(@InterfaceC1485da String str, int i, @InterfaceC0711Ka Bundle bundle);
}
