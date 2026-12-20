package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.sy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5199sy {
    public final Map<String, String> OooO00o;

    @InterfaceC0711Ka
    public final C1445d OooO0O0;

    @InterfaceC0711Ka
    public final C1937k OooO0OO;
    public boolean OooO0Oo;

    @PH
    public C5199sy() {
        this.OooO00o = new HashMap();
        this.OooO0Oo = true;
        this.OooO0O0 = null;
        this.OooO0OO = null;
    }

    public final String OooO0O0(String str) {
        if (this.OooO0Oo && this.OooO00o.containsKey(str)) {
            return this.OooO00o.get(str);
        }
        String strOooO00o = OooO00o(str);
        if (this.OooO0Oo) {
            this.OooO00o.put(str, strOooO00o);
        }
        return strOooO00o;
    }

    public final void OooO0OO() {
        C1445d c1445d = this.OooO0O0;
        if (c1445d != null) {
            c1445d.invalidate();
        }
        C1937k c1937k = this.OooO0OO;
        if (c1937k != null) {
            c1937k.invalidateSelf();
        }
    }

    public void OooO0Oo() {
        this.OooO00o.clear();
        OooO0OO();
    }

    public void OooO0o(boolean z) {
        this.OooO0Oo = z;
    }

    public void OooO0o0(String str) {
        this.OooO00o.remove(str);
        OooO0OO();
    }

    public void OooO0oO(String str, String str2) {
        this.OooO00o.put(str, str2);
        OooO0OO();
    }

    public C5199sy(C1445d c1445d) {
        this.OooO00o = new HashMap();
        this.OooO0Oo = true;
        this.OooO0O0 = c1445d;
        this.OooO0OO = null;
    }

    public C5199sy(C1937k c1937k) {
        this.OooO00o = new HashMap();
        this.OooO0Oo = true;
        this.OooO0OO = c1937k;
        this.OooO0O0 = null;
    }

    public final String OooO00o(String str) {
        return str;
    }
}
