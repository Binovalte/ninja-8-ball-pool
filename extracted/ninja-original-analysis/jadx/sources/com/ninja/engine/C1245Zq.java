package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1245Zq implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final C2366o00O000o OooO0OO;
    public final C2366o00O000o OooO0Oo;
    public final boolean OooO0o;
    public final C2366o00O000o OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.Zq$OooO00o */
    public enum OooO00o {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static OooO00o OooO0OO(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public C1245Zq(String str, OooO00o oooO00o, C2366o00O000o c2366o00O000o, C2366o00O000o c2366o00O000o2, C2366o00O000o c2366o00O000o3, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = c2366o00O000o;
        this.OooO0Oo = c2366o00O000o2;
        this.OooO0o0 = c2366o00O000o3;
        this.OooO0o = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new KB(abstractC2699o0OO00oo, this);
    }

    public C2366o00O000o OooO0O0() {
        return this.OooO0Oo;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public C2366o00O000o OooO0Oo() {
        return this.OooO0o0;
    }

    public OooO00o OooO0o() {
        return this.OooO0O0;
    }

    public C2366o00O000o OooO0o0() {
        return this.OooO0OO;
    }

    public boolean OooO0oO() {
        return this.OooO0o;
    }

    public String toString() {
        return "Trim Path: {start: " + this.OooO0OO + ", end: " + this.OooO0Oo + ", offset: " + this.OooO0o0 + "}";
    }
}
