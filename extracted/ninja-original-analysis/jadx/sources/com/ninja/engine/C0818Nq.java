package com.ninja.engine;

import android.graphics.Path;

/* JADX INFO: renamed from: com.ninja.engine.Nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0818Nq implements InterfaceC4563ooOOOoo0 {
    public final boolean OooO00o;
    public final Path.FillType OooO0O0;
    public final String OooO0OO;

    @InterfaceC0711Ka
    public final C2364o00O000 OooO0Oo;
    public final boolean OooO0o;

    @InterfaceC0711Ka
    public final C2367o00O00O OooO0o0;

    public C0818Nq(String str, boolean z, Path.FillType fillType, @InterfaceC0711Ka C2364o00O000 c2364o00O000, @InterfaceC0711Ka C2367o00O00O c2367o00O00O, boolean z2) {
        this.OooO0OO = str;
        this.OooO00o = z;
        this.OooO0O0 = fillType;
        this.OooO0Oo = c2364o00O000;
        this.OooO0o0 = c2367o00O00O;
        this.OooO0o = z2;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C3969oOooOoO(c1937k, abstractC2699o0OO00oo, this);
    }

    @InterfaceC0711Ka
    public C2364o00O000 OooO0O0() {
        return this.OooO0Oo;
    }

    public Path.FillType OooO0OO() {
        return this.OooO0O0;
    }

    public String OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean OooO0o() {
        return this.OooO0o;
    }

    @InterfaceC0711Ka
    public C2367o00O00O OooO0o0() {
        return this.OooO0o0;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.OooO00o + '}';
    }
}
