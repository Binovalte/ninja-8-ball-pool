package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooO0O000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C4432ooO0O000 {
    public double OooO00o;
    public double OooO0O0;
    public double OooO0OO;
    public int OooO0Oo;

    public C4432ooO0O000(int i) {
        OooO(i);
    }

    public static C4432ooO0O000 OooO00o(double d, double d2, double d3) {
        return new C4432ooO0O000(C4830oooo000.OooOOo(d, d2, d3));
    }

    public static C4432ooO0O000 OooO0O0(int i) {
        return new C4432ooO0O000(i);
    }

    public final void OooO(int i) {
        this.OooO0Oo = i;
        C2886o0o00O00 c2886o0o00O00OooO0O0 = C2886o0o00O00.OooO0O0(i);
        this.OooO00o = c2886o0o00O00OooO0O0.OooOO0o();
        this.OooO0O0 = c2886o0o00O00OooO0O0.OooOO0O();
        this.OooO0OO = C3171oO000o.OooOOOO(i);
    }

    public double OooO0OO() {
        return this.OooO0O0;
    }

    public double OooO0Oo() {
        return this.OooO00o;
    }

    public C4432ooO0O000 OooO0o(GH gh) {
        double[] dArrOooOo00 = C2886o0o00O00.OooO0O0(OooOO0O()).OooOo00(gh, null);
        C2886o0o00O00 c2886o0o00O00OooO0oo = C2886o0o00O00.OooO0oo(dArrOooOo00[0], dArrOooOo00[1], dArrOooOo00[2], GH.OooOO0O);
        return OooO00o(c2886o0o00O00OooO0oo.OooOO0o(), c2886o0o00O00OooO0oo.OooOO0O(), C3171oO000o.OooOOOo(dArrOooOo00[1]));
    }

    public double OooO0o0() {
        return this.OooO0OO;
    }

    public void OooO0oO(double d) {
        OooO(C4830oooo000.OooOOo(this.OooO00o, d, this.OooO0OO));
    }

    public void OooO0oo(double d) {
        OooO(C4830oooo000.OooOOo(d, this.OooO0O0, this.OooO0OO));
    }

    public void OooOO0(double d) {
        OooO(C4830oooo000.OooOOo(this.OooO00o, this.OooO0O0, d));
    }

    public int OooOO0O() {
        return this.OooO0Oo;
    }
}
