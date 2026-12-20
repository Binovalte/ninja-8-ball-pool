package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.ooO0OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4445ooO0OO0o extends C3350oO0OooOo implements InterfaceC3903oOoo000 {
    public final C1510dv o00O0O;
    public final C1510dv.EnumC1511OooO0Oo o00Oo0;
    public ArrayList<Object> o00Ooo;
    public C4447ooO0OOO0 o00o0O;

    public C4445ooO0OO0o(C1510dv c1510dv, C1510dv.EnumC1511OooO0Oo enumC1511OooO0Oo) {
        super(c1510dv);
        this.o00Ooo = new ArrayList<>();
        this.o00O0O = c1510dv;
        this.o00Oo0 = enumC1511OooO0Oo;
    }

    @Override // com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il
    public C3243oO00oOO0 OooO00o() {
        return o0000oo();
    }

    public C4445ooO0OO0o o0000(Object... objArr) {
        Collections.addAll(this.o00Ooo, objArr);
        return this;
    }

    public void o0000O0(C4447ooO0OOO0 c4447ooO0OOO0) {
        this.o00o0O = c4447ooO0OOO0;
    }

    public void o0000O00() {
        super.apply();
    }

    public C1510dv.EnumC1511OooO0Oo o0000oO() {
        return this.o00Oo0;
    }

    public C4447ooO0OOO0 o0000oo() {
        return this.o00o0O;
    }

    @Override // com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
    }
}
