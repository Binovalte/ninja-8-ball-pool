package com.ninja.engine;

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1722h0 {
    public static final String OooO0O0 = "mailto:";
    public static final String OooO0OO = "mailto";
    public static final String OooO0Oo = "to";
    public static final String OooO0o = "cc";
    public static final String OooO0o0 = "body";
    public static final String OooO0oO = "bcc";
    public static final String OooO0oo = "subject";
    public HashMap<String, String> OooO00o = new HashMap<>();

    @InterfaceC1485da
    public static C1722h0 OooO(@InterfaceC1485da Uri uri) throws C0444Ad {
        return OooOO0(uri.toString());
    }

    public static boolean OooO0oO(@InterfaceC0711Ka Uri uri) {
        return uri != null && OooO0OO.equals(uri.getScheme());
    }

    public static boolean OooO0oo(@InterfaceC0711Ka String str) {
        return str != null && str.startsWith(OooO0O0);
    }

    @InterfaceC1485da
    public static C1722h0 OooOO0(@InterfaceC1485da String str) throws C0444Ad {
        String strDecode;
        String strSubstring;
        C1827ih.OooOO0o(str);
        if (!OooO0oo(str)) {
            throw new C0444Ad("Not a mailto scheme");
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 == -1) {
            strDecode = Uri.decode(str.substring(7));
            strSubstring = null;
        } else {
            strDecode = Uri.decode(str.substring(7, iIndexOf2));
            strSubstring = str.substring(iIndexOf2 + 1);
        }
        C1722h0 c1722h0 = new C1722h0();
        if (strSubstring != null) {
            for (String str2 : strSubstring.split("&")) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length != 0) {
                    c1722h0.OooO00o.put(Uri.decode(strArrSplit[0]).toLowerCase(Locale.ROOT), strArrSplit.length > 1 ? Uri.decode(strArrSplit[1]) : null);
                }
            }
        }
        String strOooO0o = c1722h0.OooO0o();
        if (strOooO0o != null) {
            strDecode = strDecode + ", " + strOooO0o;
        }
        c1722h0.OooO00o.put("to", strDecode);
        return c1722h0;
    }

    @InterfaceC0711Ka
    public String OooO00o() {
        return this.OooO00o.get(OooO0oO);
    }

    @InterfaceC0711Ka
    public String OooO0O0() {
        return this.OooO00o.get(OooO0o0);
    }

    @InterfaceC0711Ka
    public String OooO0OO() {
        return this.OooO00o.get(OooO0o);
    }

    @InterfaceC0711Ka
    public Map<String, String> OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public String OooO0o() {
        return this.OooO00o.get("to");
    }

    @InterfaceC0711Ka
    public String OooO0o0() {
        return this.OooO00o.get(OooO0oo);
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder(OooO0O0);
        sb.append('?');
        for (Map.Entry<String, String> entry : this.OooO00o.entrySet()) {
            sb.append(Uri.encode(entry.getKey()));
            sb.append('=');
            sb.append(Uri.encode(entry.getValue()));
            sb.append(KC.OooO0Oo);
        }
        return sb.toString();
    }
}
