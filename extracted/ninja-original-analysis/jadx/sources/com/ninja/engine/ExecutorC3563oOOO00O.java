package com.ninja.engine;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oOOO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC3563oOOO00O implements Executor {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final AbstractC3343oO0Ooo OooOOoo;

    public ExecutorC3563oOOO00O(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo) {
        this.OooOOoo = abstractC3343oO0Ooo;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@InterfaceC1993ka Runnable runnable) {
        this.OooOOoo.o0000OOo(C3750oOOooOo.OooOOoo, runnable);
    }

    @InterfaceC1993ka
    public String toString() {
        return this.OooOOoo.toString();
    }
}
