package com.ninja.engine;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.oO0OO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3296oO0OO00 extends AtomicBoolean implements Runnable {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<C1736hE> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC3296oO0OO00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        super(false);
        this.OooOOoo = interfaceC3787oOo00OOO;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            InterfaceC3787oOo00OOO<C1736hE> interfaceC3787oOo00OOO = this.OooOOoo;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @InterfaceC1993ka
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
