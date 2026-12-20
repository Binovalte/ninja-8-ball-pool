package com.ninja.engine;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4334oo0o0oo0 implements InterfaceC4889ooooOoO {
    public static final String OooOO0 = "@#&=*+-_.,:!?()/~'%;$";
    public int OooO;
    public final InterfaceC4434ooO0O0O OooO0OO;

    @InterfaceC0711Ka
    public final URL OooO0Oo;

    @InterfaceC0711Ka
    public String OooO0o;

    @InterfaceC0711Ka
    public final String OooO0o0;

    @InterfaceC0711Ka
    public URL OooO0oO;

    @InterfaceC0711Ka
    public volatile byte[] OooO0oo;

    public C4334oo0o0oo0(String str) {
        this(str, InterfaceC4434ooO0O0O.OooO0O0);
    }

    public URL OooO() throws MalformedURLException {
        return OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0Oo());
    }

    public String OooO0OO() {
        String str = this.OooO0o0;
        return str != null ? str : ((URL) C1760hh.OooO0o0(this.OooO0Oo)).toString();
    }

    public final byte[] OooO0Oo() {
        if (this.OooO0oo == null) {
            this.OooO0oo = OooO0OO().getBytes(InterfaceC4889ooooOoO.OooO0O0);
        }
        return this.OooO0oo;
    }

    public final String OooO0o() {
        if (TextUtils.isEmpty(this.OooO0o)) {
            String string = this.OooO0o0;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) C1760hh.OooO0o0(this.OooO0Oo)).toString();
            }
            this.OooO0o = Uri.encode(string, OooOO0);
        }
        return this.OooO0o;
    }

    public Map<String, String> OooO0o0() {
        return this.OooO0OO.OooO00o();
    }

    public final URL OooO0oO() throws MalformedURLException {
        if (this.OooO0oO == null) {
            this.OooO0oO = new URL(OooO0o());
        }
        return this.OooO0oO;
    }

    public String OooO0oo() {
        return OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C4334oo0o0oo0)) {
            return false;
        }
        C4334oo0o0oo0 c4334oo0o0oo0 = (C4334oo0o0oo0) obj;
        return OooO0OO().equals(c4334oo0o0oo0.OooO0OO()) && this.OooO0OO.equals(c4334oo0o0oo0.OooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        if (this.OooO == 0) {
            int iHashCode = OooO0OO().hashCode();
            this.OooO = iHashCode;
            this.OooO = (iHashCode * 31) + this.OooO0OO.hashCode();
        }
        return this.OooO;
    }

    public String toString() {
        return OooO0OO();
    }

    public C4334oo0o0oo0(String str, InterfaceC4434ooO0O0O interfaceC4434ooO0O0O) {
        this.OooO0Oo = null;
        this.OooO0o0 = C1760hh.OooO0OO(str);
        this.OooO0OO = (InterfaceC4434ooO0O0O) C1760hh.OooO0o0(interfaceC4434ooO0O0O);
    }

    public C4334oo0o0oo0(URL url) {
        this(url, InterfaceC4434ooO0O0O.OooO0O0);
    }

    public C4334oo0o0oo0(URL url, InterfaceC4434ooO0O0O interfaceC4434ooO0O0O) {
        this.OooO0Oo = (URL) C1760hh.OooO0o0(url);
        this.OooO0o0 = null;
        this.OooO0OO = (InterfaceC4434ooO0O0O) C1760hh.OooO0o0(interfaceC4434ooO0O0O);
    }
}
