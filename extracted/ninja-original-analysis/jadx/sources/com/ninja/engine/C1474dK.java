package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.dK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1474dK {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0O0 = AtomicReferenceFieldUpdater.newUpdater(C1474dK.class, Object.class, "lastScheduledTask");
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0OO = AtomicIntegerFieldUpdater.newUpdater(C1474dK.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0Oo = AtomicIntegerFieldUpdater.newUpdater(C1474dK.class, "consumerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0o0 = AtomicIntegerFieldUpdater.newUpdater(C1474dK.class, "blockingTasksInBuffer");

    @InterfaceC1993ka
    public final AtomicReferenceArray<Qx> OooO00o = new AtomicReferenceArray<>(128);

    @InterfaceC1993ka
    private volatile /* synthetic */ Object lastScheduledTask = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ int producerIndex = 0;

    @InterfaceC1993ka
    private volatile /* synthetic */ int consumerIndex = 0;

    @InterfaceC1993ka
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ Qx OooO0O0(C1474dK c1474dK, Qx qx, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return c1474dK.OooO00o(qx, z);
    }

    public final Qx OooO() {
        Qx andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (OooO0Oo.compareAndSet(this, i, i + 1) && (andSet = this.OooO00o.getAndSet(i2, null)) != null) {
                OooO0Oo(andSet);
                return andSet;
            }
        }
    }

    @InterfaceC0687Ja
    public final Qx OooO00o(@InterfaceC1993ka Qx qx, boolean z) {
        if (z) {
            return OooO0OO(qx);
        }
        Qx qx2 = (Qx) OooO0O0.getAndSet(this, qx);
        if (qx2 == null) {
            return null;
        }
        return OooO0OO(qx2);
    }

    public final Qx OooO0OO(Qx qx) {
        if (qx.OooOo00.Ooooo0o() == 1) {
            OooO0o0.incrementAndGet(this);
        }
        if (OooO0o0() == 127) {
            return qx;
        }
        int i = this.producerIndex & 127;
        while (this.OooO00o.get(i) != null) {
            Thread.yield();
        }
        this.OooO00o.lazySet(i, qx);
        OooO0OO.incrementAndGet(this);
        return null;
    }

    public final void OooO0Oo(Qx qx) {
        if (qx == null || qx.OooOo00.Ooooo0o() != 1) {
            return;
        }
        OooO0o0.decrementAndGet(this);
    }

    public final int OooO0o() {
        return this.lastScheduledTask != null ? OooO0o0() + 1 : OooO0o0();
    }

    public final int OooO0o0() {
        return this.producerIndex - this.consumerIndex;
    }

    public final void OooO0oO(@InterfaceC1993ka C4333oo0o0oo c4333oo0o0oo) {
        Qx qx = (Qx) OooO0O0.getAndSet(this, null);
        if (qx != null) {
            c4333oo0o0oo.OooO00o(qx);
        }
        while (OooOO0(c4333oo0o0oo)) {
        }
    }

    @InterfaceC0687Ja
    public final Qx OooO0oo() {
        Qx qx = (Qx) OooO0O0.getAndSet(this, null);
        return qx == null ? OooO() : qx;
    }

    public final boolean OooOO0(C4333oo0o0oo c4333oo0o0oo) {
        Qx qxOooO = OooO();
        if (qxOooO == null) {
            return false;
        }
        c4333oo0o0oo.OooO00o(qxOooO);
        return true;
    }

    public final long OooOO0O(@InterfaceC1993ka C1474dK c1474dK) {
        int i = c1474dK.producerIndex;
        AtomicReferenceArray<Qx> atomicReferenceArray = c1474dK.OooO00o;
        for (int i2 = c1474dK.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (c1474dK.blockingTasksInBuffer == 0) {
                break;
            }
            Qx qx = atomicReferenceArray.get(i3);
            if (qx != null && qx.OooOo00.Ooooo0o() == 1 && C3226oO00o0O0.OooO00o(atomicReferenceArray, i3, qx, null)) {
                OooO0o0.decrementAndGet(c1474dK);
                OooO0O0(this, qx, false, 2, null);
                return -1L;
            }
        }
        return OooOOO0(c1474dK, true);
    }

    public final long OooOO0o(@InterfaceC1993ka C1474dK c1474dK) {
        Qx qxOooO = c1474dK.OooO();
        if (qxOooO == null) {
            return OooOOO0(c1474dK, false);
        }
        OooO0O0(this, qxOooO, false, 2, null);
        return -1L;
    }

    public final long OooOOO0(C1474dK c1474dK, boolean z) {
        Qx qx;
        do {
            qx = (Qx) c1474dK.lastScheduledTask;
            if (qx == null) {
                return -2L;
            }
            if (z && qx.OooOo00.Ooooo0o() != 1) {
                return -2L;
            }
            long jOooO00o = C1443cy.OooO0o.OooO00o() - qx.OooOOoo;
            long j = C1443cy.OooO0O0;
            if (jOooO00o < j) {
                return j - jOooO00o;
            }
        } while (!C0902Oooo0o.OooO00o(OooO0O0, c1474dK, qx, null));
        OooO0O0(this, qx, false, 2, null);
        return -1L;
    }
}
