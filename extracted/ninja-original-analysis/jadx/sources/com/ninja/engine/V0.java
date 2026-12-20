package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class V0 {
    public final OooO00o OooO00o;
    public final C2370o00O00o OooO0O0;
    public final C2367o00O00O OooO0OO;
    public final boolean OooO0Oo;

    public enum OooO00o {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public V0(OooO00o oooO00o, C2370o00O00o c2370o00O00o, C2367o00O00O c2367o00O00O, boolean z) {
        this.OooO00o = oooO00o;
        this.OooO0O0 = c2370o00O00o;
        this.OooO0OO = c2367o00O00O;
        this.OooO0Oo = z;
    }

    public OooO00o OooO00o() {
        return this.OooO00o;
    }

    public C2370o00O00o OooO0O0() {
        return this.OooO0O0;
    }

    public C2367o00O00O OooO0OO() {
        return this.OooO0OO;
    }

    public boolean OooO0Oo() {
        return this.OooO0Oo;
    }
}
