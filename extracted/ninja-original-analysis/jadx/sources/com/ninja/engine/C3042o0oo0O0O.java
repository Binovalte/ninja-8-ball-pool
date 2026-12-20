package com.ninja.engine;

import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3042o0oo0O0O implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final InterfaceC2377o00O0O0o<PointF, PointF> OooO0O0;
    public final C2369o00O00Oo OooO0OO;
    public final boolean OooO0Oo;
    public final boolean OooO0o0;

    public C3042o0oo0O0O(String str, InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o, C2369o00O00Oo c2369o00O00Oo, boolean z, boolean z2) {
        this.OooO00o = str;
        this.OooO0O0 = interfaceC2377o00O0O0o;
        this.OooO0OO = c2369o00O00Oo;
        this.OooO0Oo = z;
        this.OooO0o0 = z2;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C3730oOOoo0(c1937k, abstractC2699o0OO00oo, this);
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public InterfaceC2377o00O0O0o<PointF, PointF> OooO0OO() {
        return this.OooO0O0;
    }

    public C2369o00O00Oo OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean OooO0o() {
        return this.OooO0Oo;
    }

    public boolean OooO0o0() {
        return this.OooO0o0;
    }
}
