package com.ninja.engine;

import android.content.LocusId;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class OOO00O {
    public final String OooO00o;
    public final LocusId OooO0O0;

    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC1485da
        public static LocusId OooO00o(@InterfaceC1485da String str) {
            return new LocusId(str);
        }

        @InterfaceC1485da
        public static String OooO0O0(@InterfaceC1485da LocusId locusId) {
            return locusId.getId();
        }
    }

    public OOO00O(@InterfaceC1485da String str) {
        this.OooO00o = (String) C1827ih.OooOOo0(str, "id cannot be empty");
        this.OooO0O0 = Build.VERSION.SDK_INT >= 29 ? OooO00o.OooO00o(str) : null;
    }

    @InterfaceC1300am(29)
    @InterfaceC1485da
    public static OOO00O OooO0Oo(@InterfaceC1485da LocusId locusId) {
        C1827ih.OooOOO0(locusId, "locusId cannot be null");
        return new OOO00O((String) C1827ih.OooOOo0(OooO00o.OooO0O0(locusId), "id cannot be empty"));
    }

    @InterfaceC1485da
    public String OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public final String OooO0O0() {
        return this.OooO00o.length() + "_chars";
    }

    @InterfaceC1300am(29)
    @InterfaceC1485da
    public LocusId OooO0OO() {
        return this.OooO0O0;
    }

    public boolean equals(@InterfaceC0711Ka Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OOO00O.class != obj.getClass()) {
            return false;
        }
        String str = this.OooO00o;
        String str2 = ((OOO00O) obj).OooO00o;
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    public int hashCode() {
        String str = this.OooO00o;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @InterfaceC1485da
    public String toString() {
        return "LocusIdCompat[" + OooO0O0() + "]";
    }
}
