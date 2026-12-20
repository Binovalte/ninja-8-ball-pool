package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2156n {
    public final int OooO00o;
    public final int OooO0O0;
    public final String OooO0OO;
    public final String OooO0Oo;

    @InterfaceC0711Ka
    public Bitmap OooO0o;
    public final String OooO0o0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C2156n(int i, int i2, String str, String str2, String str3) {
        this.OooO00o = i;
        this.OooO0O0 = i2;
        this.OooO0OO = str;
        this.OooO0Oo = str2;
        this.OooO0o0 = str3;
    }

    @InterfaceC0711Ka
    public Bitmap OooO00o() {
        return this.OooO0o;
    }

    public String OooO0O0() {
        return this.OooO0o0;
    }

    public String OooO0OO() {
        return this.OooO0Oo;
    }

    public int OooO0Oo() {
        return this.OooO0O0;
    }

    public int OooO0o() {
        return this.OooO00o;
    }

    public String OooO0o0() {
        return this.OooO0OO;
    }

    public boolean OooO0oO() {
        return this.OooO0o != null || (this.OooO0Oo.startsWith("data:") && this.OooO0Oo.indexOf("base64,") > 0);
    }

    public void OooO0oo(@InterfaceC0711Ka Bitmap bitmap) {
        this.OooO0o = bitmap;
    }
}
