package com.ninja.engine;

import android.util.Base64;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo00Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4153oo00Ooo {
    public final String OooO00o;
    public final String OooO0O0;
    public final String OooO0OO;
    public final List<List<byte[]>> OooO0Oo;
    public final String OooO0o;
    public final int OooO0o0;

    public C4153oo00Ooo(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da String str3, @InterfaceC2575o00oooo int i) {
        this.OooO00o = (String) C1827ih.OooOO0o(str);
        this.OooO0O0 = (String) C1827ih.OooOO0o(str2);
        this.OooO0OO = (String) C1827ih.OooOO0o(str3);
        this.OooO0Oo = null;
        C1827ih.OooO00o(i != 0);
        this.OooO0o0 = i;
        this.OooO0o = OooO00o(str, str2, str3);
    }

    public final String OooO00o(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    @InterfaceC0711Ka
    public List<List<byte[]>> OooO0O0() {
        return this.OooO0Oo;
    }

    @InterfaceC2575o00oooo
    public int OooO0OO() {
        return this.OooO0o0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public String OooO0Oo() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public String OooO0o() {
        return this.OooO00o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public String OooO0o0() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public String OooO0oO() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public String OooO0oo() {
        return this.OooO0OO;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.OooO00o + ", mProviderPackage: " + this.OooO0O0 + ", mQuery: " + this.OooO0OO + ", mCertificates:");
        for (int i = 0; i < this.OooO0Oo.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.OooO0Oo.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.OooO0o0);
        return sb.toString();
    }

    public C4153oo00Ooo(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da String str3, @InterfaceC1485da List<List<byte[]>> list) {
        this.OooO00o = (String) C1827ih.OooOO0o(str);
        this.OooO0O0 = (String) C1827ih.OooOO0o(str2);
        this.OooO0OO = (String) C1827ih.OooOO0o(str3);
        this.OooO0Oo = (List) C1827ih.OooOO0o(list);
        this.OooO0o0 = 0;
        this.OooO0o = OooO00o(str, str2, str3);
    }
}
