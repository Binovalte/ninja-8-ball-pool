package com.ninja.engine;

import android.graphics.Path;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4363oo0oo00 implements InterfaceC4563ooOOOoo0 {

    @InterfaceC0711Ka
    public final C2366o00O000o OooO;
    public final EnumC4369oo0oo0Oo OooO00o;
    public final Path.FillType OooO0O0;
    public final C2363o00O00 OooO0OO;
    public final C2367o00O00O OooO0Oo;
    public final C2369o00O00Oo OooO0o;
    public final C2369o00O00Oo OooO0o0;
    public final String OooO0oO;

    @InterfaceC0711Ka
    public final C2366o00O000o OooO0oo;
    public final boolean OooOO0;

    public C4363oo0oo00(String str, EnumC4369oo0oo0Oo enumC4369oo0oo0Oo, Path.FillType fillType, C2363o00O00 c2363o00O00, C2367o00O00O c2367o00O00O, C2369o00O00Oo c2369o00O00Oo, C2369o00O00Oo c2369o00O00Oo2, C2366o00O000o c2366o00O000o, C2366o00O000o c2366o00O000o2, boolean z) {
        this.OooO00o = enumC4369oo0oo0Oo;
        this.OooO0O0 = fillType;
        this.OooO0OO = c2363o00O00;
        this.OooO0Oo = c2367o00O00O;
        this.OooO0o0 = c2369o00O00Oo;
        this.OooO0o = c2369o00O00Oo2;
        this.OooO0oO = str;
        this.OooO0oo = c2366o00O000o;
        this.OooO = c2366o00O000o2;
        this.OooOO0 = z;
    }

    public C2367o00O00O OooO() {
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C4365oo0oo00O(c1937k, abstractC2699o0OO00oo, this);
    }

    public C2369o00O00Oo OooO0O0() {
        return this.OooO0o;
    }

    public Path.FillType OooO0OO() {
        return this.OooO0O0;
    }

    public C2363o00O00 OooO0Oo() {
        return this.OooO0OO;
    }

    @InterfaceC0711Ka
    public C2366o00O000o OooO0o() {
        return this.OooO;
    }

    public EnumC4369oo0oo0Oo OooO0o0() {
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public C2366o00O000o OooO0oO() {
        return this.OooO0oo;
    }

    public String OooO0oo() {
        return this.OooO0oO;
    }

    public C2369o00O00Oo OooOO0() {
        return this.OooO0o0;
    }

    public boolean OooOO0O() {
        return this.OooOO0;
    }
}
