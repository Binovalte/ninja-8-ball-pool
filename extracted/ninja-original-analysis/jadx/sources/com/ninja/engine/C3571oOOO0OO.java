package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3571oOOO0OO extends AbstractC2890o0o00OOO {

    @InterfaceC1993ka
    public final oOOO0OO0 OooOOoo;

    public C3571oOOO0OO(@InterfaceC1993ka oOOO0OO0 oooo0oo0) {
        this.OooOOoo = oooo0oo0;
    }

    @Override // com.ninja.engine.AbstractC2891o0o00OOo
    public void OooO0OO(@InterfaceC0687Ja Throwable th) {
        this.OooOOoo.OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0OO(th);
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public String toString() {
        return "DisposeOnCancel[" + this.OooOOoo + ']';
    }
}
