package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class T0 {
    public static String OooO0Oo = "\r";
    public final String OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;

    public T0(String str, float f, float f2) {
        this.OooO00o = str;
        this.OooO0OO = f2;
        this.OooO0O0 = f;
    }

    public boolean OooO00o(String str) {
        if (this.OooO00o.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.OooO00o.endsWith(OooO0Oo)) {
            String str2 = this.OooO00o;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
