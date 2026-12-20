package com.ninja.engine;

import android.location.GnssStatus;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.oo0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(24)
public class C4351oo0oOo extends AbstractC4337oo0oO {
    public final GnssStatus OooO;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOo$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static float OooO00o(GnssStatus gnssStatus, int i) {
            return gnssStatus.getCarrierFrequencyHz(i);
        }

        public static boolean OooO0O0(GnssStatus gnssStatus, int i) {
            return gnssStatus.hasCarrierFrequencyHz(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOo$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 {
        public static float OooO00o(GnssStatus gnssStatus, int i) {
            return gnssStatus.getBasebandCn0DbHz(i);
        }

        public static boolean OooO0O0(GnssStatus gnssStatus, int i) {
            return gnssStatus.hasBasebandCn0DbHz(i);
        }
    }

    public C4351oo0oOo(Object obj) {
        this.OooO = C4340oo0oOO.OooO00o(C1827ih.OooOO0o(C4340oo0oOO.OooO00o(obj)));
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooO(int i) {
        return this.OooO.hasAlmanacData(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO00o(int i) {
        return this.OooO.getAzimuthDegrees(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0O0(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO0O0.OooO00o(this.OooO, i);
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0OO(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO00o.OooO00o(this.OooO, i);
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0Oo(int i) {
        return this.OooO.getCn0DbHz(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public float OooO0o(int i) {
        return this.OooO.getElevationDegrees(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0o0(int i) {
        return this.OooO.getConstellationType(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0oO() {
        return this.OooO.getSatelliteCount();
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public int OooO0oo(int i) {
        return this.OooO.getSvid(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO0O0.OooO0O0(this.OooO, i);
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0O(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO00o.OooO0O0(this.OooO, i);
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOO0o(int i) {
        return this.OooO.hasEphemerisData(i);
    }

    @Override // com.ninja.engine.AbstractC4337oo0oO
    public boolean OooOOO0(int i) {
        return this.OooO.usedInFix(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4351oo0oOo) {
            return this.OooO.equals(((C4351oo0oOo) obj).OooO);
        }
        return false;
    }

    public int hashCode() {
        return this.OooO.hashCode();
    }
}
