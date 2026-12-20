package com.ninja.engine;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class o0O00O0O extends AbstractC3848oOoOOOoO implements Rx, Executor {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOoOO = AtomicIntegerFieldUpdater.newUpdater(o0O00O0O.class, "inFlightTasks");

    @InterfaceC0687Ja
    public final String OooOo;

    @InterfaceC1993ka
    public final C3873oOoOo0O0 OooOo0O;
    public final int OooOo0o;
    public final int OooOoO0;

    @InterfaceC1993ka
    public final ConcurrentLinkedQueue<Runnable> OooOoO = new ConcurrentLinkedQueue<>();

    @InterfaceC1993ka
    private volatile /* synthetic */ int inFlightTasks = 0;

    public o0O00O0O(@InterfaceC1993ka C3873oOoOo0O0 c3873oOoOo0O0, int i, @InterfaceC0687Ja String str, int i2) {
        this.OooOo0O = c3873oOoOo0O0;
        this.OooOo0o = i;
        this.OooOo = str;
        this.OooOoO0 = i2;
    }

    @Override // com.ninja.engine.Rx
    public void Oooo0OO() {
        Runnable runnablePoll = this.OooOoO.poll();
        if (runnablePoll != null) {
            this.OooOo0O.o0000oOO(runnablePoll, this, true);
            return;
        }
        OooOoOO.decrementAndGet(this);
        Runnable runnablePoll2 = this.OooOoO.poll();
        if (runnablePoll2 == null) {
            return;
        }
        o0000o0o(runnablePoll2, true);
    }

    @Override // com.ninja.engine.Rx
    public int Ooooo0o() {
        return this.OooOoO0;
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(@InterfaceC1993ka Runnable runnable) {
        o0000o0o(runnable, false);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        o0000o0o(runnable, false);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        o0000o0o(runnable, true);
    }

    public final void o0000o0o(Runnable runnable, boolean z) {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = OooOoOO;
            if (atomicIntegerFieldUpdater.incrementAndGet(this) <= this.OooOo0o) {
                this.OooOo0O.o0000oOO(runnable, this, z);
                return;
            }
            this.OooOoO.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) >= this.OooOo0o) {
                return;
            } else {
                runnable = this.OooOoO.poll();
            }
        } while (runnable != null);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        String str = this.OooOo;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.OooOo0O + ']';
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO
    @InterfaceC1993ka
    public Executor o0000o0O() {
        return this;
    }
}
