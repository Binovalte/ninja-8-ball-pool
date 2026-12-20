package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o00Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2893o0o00Oo0 extends AbstractC2890o0o00OOO {

    @InterfaceC1993ka
    public final C1108Up OooOOoo;
    public final int OooOo00;

    public C2893o0o00Oo0(@InterfaceC1993ka C1108Up c1108Up, int i) {
        this.OooOOoo = c1108Up;
        this.OooOo00 = i;
    }

    @Override // com.ninja.engine.AbstractC2891o0o00OOo
    public void OooO0OO(@InterfaceC0687Ja Throwable th) {
        this.OooOOoo.OooOOoo(this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0OO(th);
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public String toString() {
        return "CancelSemaphoreAcquisitionHandler[" + this.OooOOoo + ", " + this.OooOo00 + ']';
    }
}
