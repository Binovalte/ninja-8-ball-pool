package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oooO00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4722oooO00OO extends AbstractC4762oooOO00 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo = AtomicIntegerFieldUpdater.newUpdater(C4722oooO00OO.class, "_invoked");

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooOo0o;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C4722oooO00OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        this.OooOo0o = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC4234oo0OO00
    public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
        o0000O(th);
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC3202oO00OOo0
    public void o0000O(@InterfaceC0687Ja Throwable th) {
        if (OooOo.compareAndSet(this, 0, 1)) {
            this.OooOo0o.OooOoO(th);
        }
    }
}
