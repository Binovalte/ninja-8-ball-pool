package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.iB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1801iB {
    public String OooO0o;
    public String OooO0o0;
    public String OooO0oO;
    public C1348bc OooO00o = null;
    public final int OooO0O0 = -1;
    public final int OooO0OO = 400;
    public final float OooO0Oo = 0.0f;
    public int OooO0oo = 0;
    public String OooO = null;
    public int OooOO0 = -1;
    public int OooOO0O = 400;
    public float OooOO0o = 0.0f;
    public C4907oooooOOO OooOOO0 = new C4907oooooOOO();

    public C1801iB(String str, String str2) {
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = null;
        this.OooO0o0 = "default";
        this.OooO0oO = str;
        this.OooO0o = str2;
    }

    public String OooO() {
        return toString();
    }

    public String OooO00o() {
        return this.OooO0o0;
    }

    public void OooO0O0(int i) {
        this.OooOO0O = i;
    }

    public void OooO0OO(String str) {
        this.OooO0oO = str;
    }

    public void OooO0Oo(String str) {
        this.OooO0o0 = str;
    }

    public void OooO0o(C1348bc c1348bc) {
        this.OooO00o = c1348bc;
    }

    public void OooO0o0(O000000 o000000) {
        this.OooOOO0.OooO00o(o000000);
    }

    public void OooO0oO(float f) {
        this.OooOO0o = f;
    }

    public void OooO0oo(String str) {
        this.OooO0o = str;
    }

    public String toString() {
        String str = this.OooO0o0 + ":{\nfrom:'" + this.OooO0oO + "',\nto:'" + this.OooO0o + "',\n";
        if (this.OooOO0O != 400) {
            str = str + "duration:" + this.OooOO0O + ",\n";
        }
        if (this.OooOO0o != 0.0f) {
            str = str + "stagger:" + this.OooOO0o + ",\n";
        }
        if (this.OooO00o != null) {
            str = str + this.OooO00o.toString();
        }
        return (str + this.OooOOO0.toString()) + "},\n";
    }

    public C1801iB(String str, String str2, String str3) {
        this.OooO0o0 = null;
        this.OooO0o = null;
        this.OooO0oO = null;
        this.OooO0o0 = str;
        this.OooO0oO = str2;
        this.OooO0o = str3;
    }
}
