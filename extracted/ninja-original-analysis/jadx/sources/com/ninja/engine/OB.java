package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class OB {
    public static final String OooO0Oo = "TwilightManager";
    public static final int OooO0o = 22;
    public static final int OooO0o0 = 6;
    public static OB OooO0oO;
    public final Context OooO00o;
    public final LocationManager OooO0O0;
    public final OooO00o OooO0OO = new OooO00o();

    public static class OooO00o {
        public boolean OooO00o;
        public long OooO0O0;
    }

    @PH
    public OB(@InterfaceC1485da Context context, @InterfaceC1485da LocationManager locationManager) {
        this.OooO00o = context;
        this.OooO0O0 = locationManager;
    }

    public static OB OooO00o(@InterfaceC1485da Context context) {
        if (OooO0oO == null) {
            Context applicationContext = context.getApplicationContext();
            OooO0oO = new OB(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return OooO0oO;
    }

    @PH
    public static void OooO0o(OB ob) {
        OooO0oO = ob;
    }

    @SuppressLint({"MissingPermission"})
    public final Location OooO0O0() {
        Location locationOooO0OO = C1048Sf.OooO0Oo(this.OooO00o, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? OooO0OO("network") : null;
        Location locationOooO0OO2 = C1048Sf.OooO0Oo(this.OooO00o, "android.permission.ACCESS_FINE_LOCATION") == 0 ? OooO0OO("gps") : null;
        if (locationOooO0OO2 == null || locationOooO0OO == null) {
            return locationOooO0OO2 != null ? locationOooO0OO2 : locationOooO0OO;
        }
        return locationOooO0OO2.getTime() > locationOooO0OO.getTime() ? locationOooO0OO2 : locationOooO0OO;
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final Location OooO0OO(String str) {
        try {
            if (this.OooO0O0.isProviderEnabled(str)) {
                return this.OooO0O0.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean OooO0Oo() {
        OooO00o oooO00o = this.OooO0OO;
        if (OooO0o0()) {
            return oooO00o.OooO00o;
        }
        Location locationOooO0O0 = OooO0O0();
        if (locationOooO0O0 != null) {
            OooO0oO(locationOooO0O0);
            return oooO00o.OooO00o;
        }
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    public final boolean OooO0o0() {
        return this.OooO0OO.OooO0O0 > System.currentTimeMillis();
    }

    public final void OooO0oO(@InterfaceC1485da Location location) {
        long j;
        OooO00o oooO00o = this.OooO0OO;
        long jCurrentTimeMillis = System.currentTimeMillis();
        NB nbOooO0O0 = NB.OooO0O0();
        nbOooO0O0.OooO00o(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        nbOooO0O0.OooO00o(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = nbOooO0O0.OooO0OO == 1;
        long j2 = nbOooO0O0.OooO0O0;
        long j3 = nbOooO0O0.OooO00o;
        nbOooO0O0.OooO00o(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j4 = nbOooO0O0.OooO0O0;
        if (j2 == -1 || j3 == -1) {
            j = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis <= j3) {
                j4 = jCurrentTimeMillis > j2 ? j3 : j2;
            }
            j = j4 + 60000;
        }
        oooO00o.OooO00o = z;
        oooO00o.OooO0O0 = j;
    }
}
