package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0OoooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2866o0OoooOo extends Exception {
    public final String OooOOoo;
    public final String OooOo0;
    public final int OooOo00;

    public C2866o0OoooOo(String str, C2861o0Oooo0 c2861o0Oooo0) {
        int iOooOOOO;
        super(str);
        this.OooOOoo = str;
        if (c2861o0Oooo0 != null) {
            this.OooOo0 = c2861o0Oooo0.OooOOo0();
            iOooOOOO = c2861o0Oooo0.OooOOOO();
        } else {
            this.OooOo0 = C3819oOoO0oo.OooO00o;
            iOooOOOO = 0;
        }
        this.OooOo00 = iOooOOOO;
    }

    public String OooO00o() {
        return this.OooOOoo + " (" + this.OooOo0 + " at line " + this.OooOo00 + C5333v7.OooO0Oo;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + OooO00o();
    }
}
