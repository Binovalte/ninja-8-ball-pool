package com.ninja.engine;

import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1501dl implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final InterfaceC2377o00O0O0o<PointF, PointF> OooO0O0;
    public final InterfaceC2377o00O0O0o<PointF, PointF> OooO0OO;
    public final C2366o00O000o OooO0Oo;
    public final boolean OooO0o0;

    public C1501dl(String str, InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o, InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o2, C2366o00O000o c2366o00O000o, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = interfaceC2377o00O0O0o;
        this.OooO0OO = interfaceC2377o00O0O0o2;
        this.OooO0Oo = c2366o00O000o;
        this.OooO0o0 = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C1430cl(c1937k, abstractC2699o0OO00oo, this);
    }

    public C2366o00O000o OooO0O0() {
        return this.OooO0Oo;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public InterfaceC2377o00O0O0o<PointF, PointF> OooO0Oo() {
        return this.OooO0O0;
    }

    public boolean OooO0o() {
        return this.OooO0o0;
    }

    public InterfaceC2377o00O0O0o<PointF, PointF> OooO0o0() {
        return this.OooO0OO;
    }

    public String toString() {
        return "RectangleShape{position=" + this.OooO0O0 + ", size=" + this.OooO0OO + '}';
    }
}
