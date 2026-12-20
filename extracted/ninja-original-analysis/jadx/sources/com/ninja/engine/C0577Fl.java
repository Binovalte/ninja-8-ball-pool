package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0577Fl implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final C2366o00O000o OooO0O0;
    public final C2366o00O000o OooO0OO;
    public final C2374o00O0O0 OooO0Oo;
    public final boolean OooO0o0;

    public C0577Fl(String str, C2366o00O000o c2366o00O000o, C2366o00O000o c2366o00O000o2, C2374o00O0O0 c2374o00O0O0, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = c2366o00O000o;
        this.OooO0OO = c2366o00O000o2;
        this.OooO0Oo = c2374o00O0O0;
        this.OooO0o0 = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    @InterfaceC0711Ka
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C0599Gl(c1937k, abstractC2699o0OO00oo, this);
    }

    public C2366o00O000o OooO0O0() {
        return this.OooO0O0;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public C2366o00O000o OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean OooO0o() {
        return this.OooO0o0;
    }

    public C2374o00O0O0 OooO0o0() {
        return this.OooO0Oo;
    }
}
