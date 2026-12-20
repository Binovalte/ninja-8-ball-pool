package com.ninja.engine;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.ninja.engine.o0o00OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2889o0o00OO0 extends AbstractC4777oooOOO0 {

    @InterfaceC1993ka
    public final Future<?> OooOo0o;

    public C2889o0o00OO0(@InterfaceC1993ka Future<?> future) {
        this.OooOo0o = future;
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        o0000O(th);
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC3202oO00OOo0
    public void o0000O(@InterfaceC0687Ja Throwable th) {
        if (th != null) {
            this.OooOo0o.cancel(false);
        }
    }
}
