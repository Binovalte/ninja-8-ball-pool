package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo00Oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C4149oo00Oo0o {
    public final List<C0963Pq> OooO00o;
    public final char OooO0O0;
    public final double OooO0OO;
    public final double OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;

    public C4149oo00Oo0o(List<C0963Pq> list, char c, double d, double d2, String str, String str2) {
        this.OooO00o = list;
        this.OooO0O0 = c;
        this.OooO0OO = d;
        this.OooO0Oo = d2;
        this.OooO0o0 = str;
        this.OooO0o = str2;
    }

    public static int OooO0o0(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<C0963Pq> OooO00o() {
        return this.OooO00o;
    }

    public double OooO0O0() {
        return this.OooO0OO;
    }

    public String OooO0OO() {
        return this.OooO0o0;
    }

    public double OooO0Oo() {
        return this.OooO0Oo;
    }

    public int hashCode() {
        return OooO0o0(this.OooO0O0, this.OooO0o, this.OooO0o0);
    }
}
