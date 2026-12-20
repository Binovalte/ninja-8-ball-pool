package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5623zl extends o0OOO00 {

    @InterfaceC1993ka
    public final OoO00 OooOOoo;

    public C5623zl(@InterfaceC1993ka OoO00 ooO00) {
        this.OooOOoo = ooO00;
    }

    @Override // com.ninja.engine.AbstractC2891o0o00OOo
    public void OooO0OO(@InterfaceC0687Ja Throwable th) {
        this.OooOOoo.o0000();
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0OO(th);
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public String toString() {
        return "RemoveOnCancel[" + this.OooOOoo + ']';
    }
}
