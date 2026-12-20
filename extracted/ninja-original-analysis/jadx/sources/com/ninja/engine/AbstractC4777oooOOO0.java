package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4777oooOOO0 extends AbstractC3202oO00OOo0 implements oOOO0OO0, InterfaceC4604ooOo000 {
    public C4779oooOOO0O OooOo0O;

    @Override // com.ninja.engine.oOOO0OO0
    public void OooO0Oo() {
        o0000OO0().o000O00(this);
    }

    @Override // com.ninja.engine.InterfaceC4604ooOo000
    public boolean OooO0o0() {
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4604ooOo000
    @InterfaceC0687Ja
    public Z9 getList() {
        return null;
    }

    public final void o0000OO(@InterfaceC1993ka C4779oooOOO0O c4779oooOOO0O) {
        this.OooOo0O = c4779oooOOO0O;
    }

    @InterfaceC1993ka
    public final C4779oooOOO0O o0000OO0() {
        C4779oooOOO0O c4779oooOOO0O = this.OooOo0O;
        if (c4779oooOOO0O != null) {
            return c4779oooOOO0O;
        }
        C4897ooooo0.OoooO0O("job");
        return null;
    }

    @Override // com.ninja.engine.OoO00
    @InterfaceC1993ka
    public String toString() {
        return C3453oO0oooo0.OooO00o(this) + '@' + C3453oO0oooo0.OooO0O0(this) + "[job@" + C3453oO0oooo0.OooO0O0(o0000OO0()) + ']';
    }
}
