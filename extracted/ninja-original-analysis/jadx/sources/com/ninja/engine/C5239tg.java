package com.ninja.engine;

import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5239tg implements InterfaceC4563ooOOOoo0 {
    public final C2366o00O000o OooO;
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final C2366o00O000o OooO0OO;
    public final InterfaceC2377o00O0O0o<PointF, PointF> OooO0Oo;
    public final C2366o00O000o OooO0o;
    public final C2366o00O000o OooO0o0;
    public final C2366o00O000o OooO0oO;
    public final C2366o00O000o OooO0oo;
    public final boolean OooOO0;

    /* JADX INFO: renamed from: com.ninja.engine.tg$OooO00o */
    public enum OooO00o {
        STAR(1),
        POLYGON(2);

        public final int OooOOoo;

        OooO00o(int i) {
            this.OooOOoo = i;
        }

        public static OooO00o OooO0OO(int i) {
            for (OooO00o oooO00o : values()) {
                if (oooO00o.OooOOoo == i) {
                    return oooO00o;
                }
            }
            return null;
        }
    }

    public C5239tg(String str, OooO00o oooO00o, C2366o00O000o c2366o00O000o, InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0o, C2366o00O000o c2366o00O000o2, C2366o00O000o c2366o00O000o3, C2366o00O000o c2366o00O000o4, C2366o00O000o c2366o00O000o5, C2366o00O000o c2366o00O000o6, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = c2366o00O000o;
        this.OooO0Oo = interfaceC2377o00O0O0o;
        this.OooO0o0 = c2366o00O000o2;
        this.OooO0o = c2366o00O000o3;
        this.OooO0oO = c2366o00O000o4;
        this.OooO0oo = c2366o00O000o5;
        this.OooO = c2366o00O000o6;
        this.OooOO0 = z;
    }

    public C2366o00O000o OooO() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C5177sg(c1937k, abstractC2699o0OO00oo, this);
    }

    public C2366o00O000o OooO0O0() {
        return this.OooO0o;
    }

    public C2366o00O000o OooO0OO() {
        return this.OooO0oo;
    }

    public String OooO0Oo() {
        return this.OooO00o;
    }

    public C2366o00O000o OooO0o() {
        return this.OooO;
    }

    public C2366o00O000o OooO0o0() {
        return this.OooO0oO;
    }

    public C2366o00O000o OooO0oO() {
        return this.OooO0OO;
    }

    public InterfaceC2377o00O0O0o<PointF, PointF> OooO0oo() {
        return this.OooO0Oo;
    }

    public OooO00o OooOO0() {
        return this.OooO0O0;
    }

    public boolean OooOO0O() {
        return this.OooOO0;
    }
}
