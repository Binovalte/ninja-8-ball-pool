package com.ninja.engine;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0455Ao extends AbstractC3848oOoOOOoO {
    public final long OooOo;
    public final int OooOo0O;
    public final int OooOo0o;

    @InterfaceC1993ka
    public ExecutorC3363oO0o000o OooOoO;

    @InterfaceC1993ka
    public final String OooOoO0;

    public C0455Ao() {
        this(0, 0, 0L, null, 15, null);
    }

    private final ExecutorC3363oO0o000o o0000o0o() {
        return new ExecutorC3363oO0o000o(this.OooOo0O, this.OooOo0o, this.OooOo, this.OooOoO0);
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.OooOoO.close();
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        ExecutorC3363oO0o000o.OooOOoo(this.OooOoO, runnable, null, false, 6, null);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        ExecutorC3363oO0o000o.OooOOoo(this.OooOoO, runnable, null, true, 2, null);
    }

    public final void o0000o(@InterfaceC1993ka Runnable runnable, @InterfaceC1993ka Rx rx, boolean z) {
        this.OooOoO.OooOOo(runnable, rx, z);
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO
    @InterfaceC1993ka
    public Executor o0000o0O() {
        return this.OooOoO;
    }

    public final void o0000oO0() {
        o0000oOo();
    }

    public final synchronized void o0000oOO(long j) {
        this.OooOoO.Ooooo0o(j);
    }

    public final synchronized void o0000oOo() {
        this.OooOoO.Ooooo0o(1000L);
        this.OooOoO = o0000o0o();
    }

    public C0455Ao(int i, int i2, long j, @InterfaceC1993ka String str) {
        this.OooOo0O = i;
        this.OooOo0o = i2;
        this.OooOo = j;
        this.OooOoO0 = str;
        this.OooOoO = o0000o0o();
    }

    public /* synthetic */ C0455Ao(int i, int i2, long j, String str, int i3, C3469oOO000oo c3469oOO000oo) {
        this((i3 & 1) != 0 ? C1443cy.OooO0OO : i, (i3 & 2) != 0 ? C1443cy.OooO0Oo : i2, (i3 & 4) != 0 ? C1443cy.OooO0o0 : j, (i3 & 8) != 0 ? "CoroutineScheduler" : str);
    }
}
