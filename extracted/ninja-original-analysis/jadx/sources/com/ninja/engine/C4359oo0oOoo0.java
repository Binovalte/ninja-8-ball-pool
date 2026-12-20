package com.ninja.engine;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.os.Build;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oo0oOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C4359oo0oOoo0 extends AbstractC4337oo0oO {
    public static final int OooOOO = 0;
    public static final int OooOOOO = 32;
    public static final int OooOOOo = 33;
    public static final int OooOOo = -87;
    public static final int OooOOo0 = 64;
    public static final int OooOOoo = 64;
    public static final int OooOo = 35;
    public static final int OooOo0 = 193;
    public static final int OooOo00 = 24;
    public static final int OooOo0O = 200;
    public static final int OooOo0o = 200;
    public final GpsStatus OooO;

    @InterfaceC4385oo0ooo("mWrapped")
    public int OooOO0;

    @InterfaceC4385oo0ooo("mWrapped")
    public Iterator<GpsSatellite> OooOO0O;

    @InterfaceC4385oo0ooo("mWrapped")
    public int OooOO0o;

    @InterfaceC4385oo0ooo("mWrapped")
    public GpsSatellite OooOOO0;

    public C4359oo0oOoo0(GpsStatus gpsStatus) {
        GpsStatus gpsStatus2 = (GpsStatus) C1827ih.OooOO0o(gpsStatus);
        this.OooO = gpsStatus2;
        this.OooOO0 = -1;
        this.OooOO0O = gpsStatus2.getSatellites().iterator();
        this.OooOO0o = -1;
        this.OooOOO0 = null;
    }

    public static int OooOOOo(int i) {
        if (i > 0 && i <= 32) {
            return 1;
        }
        if (i >= 33 && i <= 64) {
            return 2;
        }
        if (i > 64 && i <= 88) {
            return 3;
        }
        if (i <= 200 || i > 235) {
            return (i < 193 || i > 200) ? 0 : 4;
        }
        return 5;
    }

    public static int OooOOo(int i) {
        int iOooOOOo = OooOOOo(i);
        if (iOooOOOo == 2) {
            return i + 87;
        }
        if (iOooOOOo != 3) {
            return iOooOOOo != 5 ? i : i - 200;
        }
        return i - 64;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooO(int i) {
        return OooOOo0(i).hasAlmanac();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO00o(int i) {
        return OooOOo0(i).getAzimuth();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0O0(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0OO(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0Oo(int i) {
        return OooOOo0(i).getSnr();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0o(int i) {
        return OooOOo0(i).getElevation();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0o0(int i) {
        if (Build.VERSION.SDK_INT < 24) {
            return 1;
        }
        return OooOOOo(OooOOo0(i).getPrn());
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0oO() {
        int i;
        synchronized (this.OooO) {
            try {
                if (this.OooOO0 == -1) {
                    for (GpsSatellite gpsSatellite : this.OooO.getSatellites()) {
                        this.OooOO0++;
                    }
                    this.OooOO0++;
                }
                i = this.OooOO0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0oo(int i) {
        int i2 = Build.VERSION.SDK_INT;
        int prn = OooOOo0(i).getPrn();
        return i2 < 24 ? prn : OooOOo(prn);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0(int i) {
        return false;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0O(int i) {
        return false;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0o(int i) {
        return OooOOo0(i).hasEphemeris();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOOO0(int i) {
        return OooOOo0(i).usedInFix();
    }

    public final GpsSatellite OooOOo0(int i) {
        GpsSatellite gpsSatellite;
        synchronized (this.OooO) {
            try {
                if (i < this.OooOO0o) {
                    this.OooOO0O = this.OooO.getSatellites().iterator();
                    this.OooOO0o = -1;
                }
                while (true) {
                    int i2 = this.OooOO0o;
                    if (i2 >= i) {
                        break;
                    }
                    this.OooOO0o = i2 + 1;
                    if (!this.OooOO0O.hasNext()) {
                        this.OooOOO0 = null;
                        break;
                    }
                    this.OooOOO0 = this.OooOO0O.next();
                }
                gpsSatellite = this.OooOOO0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (GpsSatellite) C1827ih.OooOO0o(gpsSatellite);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4359oo0oOoo0) {
            return this.OooO.equals(((C4359oo0oOoo0) obj).OooO);
        }
        return false;
    }

    public int hashCode() {
        return this.OooO.hashCode();
    }
}
