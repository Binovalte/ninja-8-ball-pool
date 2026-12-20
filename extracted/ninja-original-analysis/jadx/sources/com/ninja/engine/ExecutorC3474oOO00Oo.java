package com.ninja.engine;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oOO00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC3474oOO00Oo extends AbstractC3848oOoOOOoO implements Executor {

    @InterfaceC1993ka
    public static final ExecutorC3474oOO00Oo OooOo0O = new ExecutorC3474oOO00Oo();

    @InterfaceC1993ka
    public static final AbstractC3343oO0Ooo OooOo0o = C2177nE.OooOo0.o0000OoO(C4990px.OooO0Oo(C3566oOOO00o0.OooO00o, C0555Ek.OooOo0(64, C2222nx.OooO00o()), 0, 0, 12, null));

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(@InterfaceC1993ka Runnable runnable) {
        o0000OOo(C3750oOOooOo.OooOOoo, runnable);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        OooOo0o.o0000OOo(interfaceC3333oO0OoO, runnable);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC4717oooO0000
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        OooOo0o.o0000Oo0(interfaceC3333oO0OoO, runnable);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        return C2177nE.OooOo0.o0000OoO(i);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO
    @InterfaceC1993ka
    public Executor o0000o0O() {
        return this;
    }
}
