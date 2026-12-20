package com.ninja.engine;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oOooOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3976oOooOooO extends AbstractC3848oOoOOOoO implements oOO0O00O {

    @InterfaceC1993ka
    public final Executor OooOo0O;

    public C3976oOooOooO(@InterfaceC1993ka Executor executor) {
        this.OooOo0O = executor;
        C4566ooOOo0.OooO0OO(o0000o0O());
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorO0000o0O = o0000o0O();
        ExecutorService executorService = executorO0000o0O instanceof ExecutorService ? (ExecutorService) executorO0000o0O : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof C3976oOooOooO) && ((C3976oOooOooO) obj).o0000o0O() == o0000o0O();
    }

    public int hashCode() {
        return System.identityHashCode(o0000o0O());
    }

    @Override // com.ninja.engine.oOO0O00O
    public void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        Executor executorO0000o0O = o0000o0O();
        ScheduledExecutorService scheduledExecutorService = executorO0000o0O instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorO0000o0O : null;
        ScheduledFuture<?> scheduledFutureO0000o = scheduledExecutorService != null ? o0000o(scheduledExecutorService, new RunnableC1578en(this, interfaceC2898o0o00o00), interfaceC2898o0o00o00.OooO(), j) : null;
        if (scheduledFutureO0000o != null) {
            C4775oooOO0oo.OooOo0o(interfaceC2898o0o00o00, scheduledFutureO0000o);
        } else {
            oOO00OO0.OooOoO.o0000(j, interfaceC2898o0o00o00);
        }
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        Runnable runnableOooO;
        try {
            Executor executorO0000o0O = o0000o0O();
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O0 == null || (runnableOooO = abstractC0915OoooO0OOooO0O0.OooO(runnable)) == null) {
                runnableOooO = runnable;
            }
            executorO0000o0O.execute(runnableOooO);
        } catch (RejectedExecutionException e) {
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O1 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O1 != null) {
                abstractC0915OoooO0OOooO0O1.OooO0o();
            }
            o0000o0o(interfaceC3333oO0OoO, e);
            C3564oOOO00Oo.OooO0OO().o0000OOo(interfaceC3333oO0OoO, runnable);
        }
    }

    public final ScheduledFuture<?> o0000o(ScheduledExecutorService scheduledExecutorService, Runnable runnable, InterfaceC3333oO0OoO interfaceC3333oO0OoO, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            o0000o0o(interfaceC3333oO0OoO, e);
            return null;
        }
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO
    @InterfaceC1993ka
    public Executor o0000o0O() {
        return this.OooOo0O;
    }

    public final void o0000o0o(InterfaceC3333oO0OoO interfaceC3333oO0OoO, RejectedExecutionException rejectedExecutionException) {
        C4775oooOO0oo.OooO0o(interfaceC3333oO0OoO, C3842oOoOOO0o.OooO00o("The task was rejected", rejectedExecutionException));
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    public Object o000oOoO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return oOO0O00O.OooO00o.OooO00o(this, j, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        Executor executorO0000o0O = o0000o0O();
        ScheduledExecutorService scheduledExecutorService = executorO0000o0O instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorO0000o0O : null;
        ScheduledFuture<?> scheduledFutureO0000o = scheduledExecutorService != null ? o0000o(scheduledExecutorService, runnable, interfaceC3333oO0OoO, j) : null;
        return scheduledFutureO0000o != null ? new C3570oOOO0O0o(scheduledFutureO0000o) : oOO00OO0.OooOoO.oo0o0Oo(j, runnable, interfaceC3333oO0OoO);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        return o0000o0O().toString();
    }
}
