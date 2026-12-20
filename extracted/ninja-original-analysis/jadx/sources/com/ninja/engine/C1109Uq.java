package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1109Uq implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final int OooO0O0;
    public final C2370o00O00o OooO0OO;
    public final boolean OooO0Oo;

    public C1109Uq(String str, int i, C2370o00O00o c2370o00O00o, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0OO = c2370o00O00o;
        this.OooO0Oo = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C0728Kq(c1937k, abstractC2699o0OO00oo, this);
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public C2370o00O00o OooO0OO() {
        return this.OooO0OO;
    }

    public boolean OooO0Oo() {
        return this.OooO0Oo;
    }

    public String toString() {
        return "ShapePath{name=" + this.OooO00o + ", index=" + this.OooO0O0 + '}';
    }
}
