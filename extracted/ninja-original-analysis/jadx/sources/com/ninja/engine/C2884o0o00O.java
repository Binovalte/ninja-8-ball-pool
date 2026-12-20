package com.ninja.engine;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.ninja.engine.o0o00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2884o0o00O extends AbstractC2890o0o00OOO {

    @InterfaceC1993ka
    public final Future<?> OooOOoo;

    public C2884o0o00O(@InterfaceC1993ka Future<?> future) {
        this.OooOOoo = future;
    }

    @Override // com.ninja.engine.AbstractC2891o0o00OOo
    public void OooO0OO(@InterfaceC0687Ja Throwable th) {
        if (th != null) {
            this.OooOOoo.cancel(false);
        }
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        OooO0OO(th);
        return C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public String toString() {
        return "CancelFutureOnCancel[" + this.OooOOoo + ']';
    }
}
