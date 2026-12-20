package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooO00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4723oooO00Oo extends AbstractC2890o0o00OOO {

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C4723oooO00Oo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        this.OooOOoo = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.AbstractC2891o0o00OOo
    public void OooO0OO(@InterfaceC0687Ja Throwable th) {
        this.OooOOoo.OooOoO(th);
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0OO(th);
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public String toString() {
        return "InvokeOnCancel[" + C3453oO0oooo0.OooO00o(this.OooOOoo) + '@' + C3453oO0oooo0.OooO0O0(this) + ']';
    }
}
