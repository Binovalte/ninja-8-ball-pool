package com.ninja.engine;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.ninja.engine.oO0o000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC3363oO0o000o implements Executor, Closeable {
    public static final int OooOooo = -1;
    public static final long Oooo = -2097152;
    public static final long Oooo0 = 2097151;
    public static final int Oooo000 = 0;
    public static final int Oooo00O = 1;
    public static final int Oooo00o = 21;
    public static final long Oooo0O0 = 4398044413952L;
    public static final int Oooo0OO = 42;
    public static final int Oooo0o = 1;
    public static final long Oooo0o0 = 9223367638808264704L;
    public static final int Oooo0oO = 2097150;
    public static final long Oooo0oo = 2097151;
    public static final long OoooO00 = 2097152;

    @InterfaceC4816oooOoo0
    public final int OooOOoo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final C4333oo0o0oo OooOo;

    @InterfaceC4816oooOoo0
    public final long OooOo0;

    @InterfaceC4816oooOoo0
    public final int OooOo00;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final String OooOo0O;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final C4333oo0o0oo OooOo0o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final C5245tm<OooO0OO> OooOoO0;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _isTerminated;

    @InterfaceC1993ka
    volatile /* synthetic */ long controlState;

    @InterfaceC1993ka
    private volatile /* synthetic */ long parkedWorkersStack;

    @InterfaceC1993ka
    public static final OooO00o OooOoO = new OooO00o(null);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1514dx OooOooO = new C1514dx("NOT_IN_STACK");
    public static final /* synthetic */ AtomicLongFieldUpdater OooOoOO = AtomicLongFieldUpdater.newUpdater(ExecutorC3363oO0o000o.class, "parkedWorkersStack");
    public static final /* synthetic */ AtomicLongFieldUpdater OooOoo0 = AtomicLongFieldUpdater.newUpdater(ExecutorC3363oO0o000o.class, "controlState");
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOoo = AtomicIntegerFieldUpdater.newUpdater(ExecutorC3363oO0o000o.class, "_isTerminated");

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000o$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000o$OooO0O0 */
    public /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC3364OooO0Oo.values().length];
            iArr[EnumC3364OooO0Oo.PARKING.ordinal()] = 1;
            iArr[EnumC3364OooO0Oo.BLOCKING.ordinal()] = 2;
            iArr[EnumC3364OooO0Oo.CPU_ACQUIRED.ordinal()] = 3;
            iArr[EnumC3364OooO0Oo.DORMANT.ordinal()] = 4;
            iArr[EnumC3364OooO0Oo.TERMINATED.ordinal()] = 5;
            OooO00o = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000o$OooO0OO */
    public final class OooO0OO extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater OooOoO = AtomicIntegerFieldUpdater.newUpdater(OooO0OO.class, "workerCtl");

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final C1474dK OooOOoo;

        @InterfaceC4816oooOoo0
        public boolean OooOo;
        public long OooOo0;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public EnumC3364OooO0Oo OooOo00;
        public long OooOo0O;
        public int OooOo0o;
        private volatile int indexInArray;

        @InterfaceC0687Ja
        private volatile Object nextParkedWorker;

        @InterfaceC1993ka
        volatile /* synthetic */ int workerCtl;

        public OooO0OO() {
            setDaemon(true);
            this.OooOOoo = new C1474dK();
            this.OooOo00 = EnumC3364OooO0Oo.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = ExecutorC3363oO0o000o.OooOooO;
            this.OooOo0o = AbstractC5369vk.OooOOoo.OooOO0o();
        }

        @InterfaceC1993ka
        public final ExecutorC3363oO0o000o OooO() {
            return ExecutorC3363oO0o000o.this;
        }

        public final void OooO0O0(int i) {
            if (i == 0) {
                return;
            }
            ExecutorC3363oO0o000o.OooOoo0.addAndGet(ExecutorC3363oO0o000o.this, ExecutorC3363oO0o000o.Oooo);
            if (this.OooOo00 != EnumC3364OooO0Oo.TERMINATED) {
                this.OooOo00 = EnumC3364OooO0Oo.DORMANT;
            }
        }

        public final void OooO0OO(int i) {
            if (i != 0 && OooOo00(EnumC3364OooO0Oo.BLOCKING)) {
                ExecutorC3363oO0o000o.this.Oooooo();
            }
        }

        public final void OooO0Oo(Qx qx) {
            int iOoooo0o = qx.OooOo00.Ooooo0o();
            OooOO0(iOoooo0o);
            OooO0OO(iOoooo0o);
            ExecutorC3363oO0o000o.this.OoooOo0(qx);
            OooO0O0(iOoooo0o);
        }

        @InterfaceC0687Ja
        public final Qx OooO0o(boolean z) {
            Qx qxOooO0oO;
            if (OooOOo()) {
                return OooO0o0(z);
            }
            if (!z || (qxOooO0oO = this.OooOOoo.OooO0oo()) == null) {
                qxOooO0oO = ExecutorC3363oO0o000o.this.OooOo.OooO0oO();
            }
            return qxOooO0oO == null ? OooOo0(true) : qxOooO0oO;
        }

        public final Qx OooO0o0(boolean z) {
            Qx qxOooOOO;
            Qx qxOooOOO2;
            if (z) {
                boolean z2 = OooOO0o(ExecutorC3363oO0o000o.this.OooOOoo * 2) == 0;
                if (z2 && (qxOooOOO2 = OooOOO()) != null) {
                    return qxOooOOO2;
                }
                Qx qxOooO0oo = this.OooOOoo.OooO0oo();
                if (qxOooO0oo != null) {
                    return qxOooO0oo;
                }
                if (!z2 && (qxOooOOO = OooOOO()) != null) {
                    return qxOooOOO;
                }
            } else {
                Qx qxOooOOO3 = OooOOO();
                if (qxOooOOO3 != null) {
                    return qxOooOOO3;
                }
            }
            return OooOo0(false);
        }

        public final int OooO0oO() {
            return this.indexInArray;
        }

        @InterfaceC0687Ja
        public final Object OooO0oo() {
            return this.nextParkedWorker;
        }

        public final void OooOO0(int i) {
            this.OooOo0 = 0L;
            if (this.OooOo00 == EnumC3364OooO0Oo.PARKING) {
                this.OooOo00 = EnumC3364OooO0Oo.BLOCKING;
            }
        }

        public final boolean OooOO0O() {
            return this.nextParkedWorker != ExecutorC3363oO0o000o.OooOooO;
        }

        public final int OooOO0o(int i) {
            int i2 = this.OooOo0o;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.OooOo0o = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final Qx OooOOO() {
            C4333oo0o0oo c4333oo0o0oo;
            if (OooOO0o(2) == 0) {
                Qx qxOooO0oO = ExecutorC3363oO0o000o.this.OooOo0o.OooO0oO();
                if (qxOooO0oO != null) {
                    return qxOooO0oO;
                }
                c4333oo0o0oo = ExecutorC3363oO0o000o.this.OooOo;
            } else {
                Qx qxOooO0oO2 = ExecutorC3363oO0o000o.this.OooOo.OooO0oO();
                if (qxOooO0oO2 != null) {
                    return qxOooO0oO2;
                }
                c4333oo0o0oo = ExecutorC3363oO0o000o.this.OooOo0o;
            }
            return c4333oo0o0oo.OooO0oO();
        }

        public final void OooOOO0() {
            if (this.OooOo0 == 0) {
                this.OooOo0 = System.nanoTime() + ExecutorC3363oO0o000o.this.OooOo0;
            }
            LockSupport.parkNanos(ExecutorC3363oO0o000o.this.OooOo0);
            if (System.nanoTime() - this.OooOo0 >= 0) {
                this.OooOo0 = 0L;
                OooOo0O();
            }
        }

        public final void OooOOOO() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (ExecutorC3363oO0o000o.this.isTerminated() || this.OooOo00 == EnumC3364OooO0Oo.TERMINATED) {
                        break loop0;
                    }
                    Qx qxOooO0o = OooO0o(this.OooOo);
                    if (qxOooO0o != null) {
                        this.OooOo0O = 0L;
                        OooO0Oo(qxOooO0o);
                        break;
                    }
                    this.OooOo = false;
                    if (this.OooOo0O == 0) {
                        OooOOoo();
                    } else {
                        if (z) {
                            OooOo00(EnumC3364OooO0Oo.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.OooOo0O);
                            this.OooOo0O = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            OooOo00(EnumC3364OooO0Oo.TERMINATED);
        }

        public final void OooOOOo(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(ExecutorC3363oO0o000o.this.OooOo0O);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final boolean OooOOo() {
            long j;
            if (this.OooOo00 == EnumC3364OooO0Oo.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC3363oO0o000o executorC3363oO0o000o = ExecutorC3363oO0o000o.this;
            do {
                j = executorC3363oO0o000o.controlState;
                if (((int) ((ExecutorC3363oO0o000o.Oooo0o0 & j) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC3363oO0o000o.OooOoo0.compareAndSet(executorC3363oO0o000o, j, j - 4398046511104L));
            this.OooOo00 = EnumC3364OooO0Oo.CPU_ACQUIRED;
            return true;
        }

        public final void OooOOo0(@InterfaceC0687Ja Object obj) {
            this.nextParkedWorker = obj;
        }

        public final void OooOOoo() {
            if (!OooOO0O()) {
                ExecutorC3363oO0o000o.this.OoooOO0(this);
                return;
            }
            this.workerCtl = -1;
            while (OooOO0O() && this.workerCtl == -1 && !ExecutorC3363oO0o000o.this.isTerminated() && this.OooOo00 != EnumC3364OooO0Oo.TERMINATED) {
                OooOo00(EnumC3364OooO0Oo.PARKING);
                Thread.interrupted();
                OooOOO0();
            }
        }

        public final Qx OooOo0(boolean z) {
            int i = (int) (ExecutorC3363oO0o000o.this.controlState & 2097151);
            if (i < 2) {
                return null;
            }
            int iOooOO0o = OooOO0o(i);
            ExecutorC3363oO0o000o executorC3363oO0o000o = ExecutorC3363oO0o000o.this;
            long jMin = Long.MAX_VALUE;
            for (int i2 = 0; i2 < i; i2++) {
                iOooOO0o++;
                if (iOooOO0o > i) {
                    iOooOO0o = 1;
                }
                OooO0OO oooO0OOOooO0O0 = executorC3363oO0o000o.OooOoO0.OooO0O0(iOooOO0o);
                if (oooO0OOOooO0O0 != null && oooO0OOOooO0O0 != this) {
                    C1474dK c1474dK = this.OooOOoo;
                    C1474dK c1474dK2 = oooO0OOOooO0O0.OooOOoo;
                    long jOooOO0O = z ? c1474dK.OooOO0O(c1474dK2) : c1474dK.OooOO0o(c1474dK2);
                    if (jOooOO0O == -1) {
                        return this.OooOOoo.OooO0oo();
                    }
                    if (jOooOO0O > 0) {
                        jMin = Math.min(jMin, jOooOO0O);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.OooOo0O = jMin;
            return null;
        }

        public final boolean OooOo00(@InterfaceC1993ka EnumC3364OooO0Oo enumC3364OooO0Oo) {
            EnumC3364OooO0Oo enumC3364OooO0Oo2 = this.OooOo00;
            boolean z = enumC3364OooO0Oo2 == EnumC3364OooO0Oo.CPU_ACQUIRED;
            if (z) {
                ExecutorC3363oO0o000o.OooOoo0.addAndGet(ExecutorC3363oO0o000o.this, 4398046511104L);
            }
            if (enumC3364OooO0Oo2 != enumC3364OooO0Oo) {
                this.OooOo00 = enumC3364OooO0Oo;
            }
            return z;
        }

        public final void OooOo0O() {
            ExecutorC3363oO0o000o executorC3363oO0o000o = ExecutorC3363oO0o000o.this;
            synchronized (executorC3363oO0o000o.OooOoO0) {
                try {
                    if (executorC3363oO0o000o.isTerminated()) {
                        return;
                    }
                    if (((int) (executorC3363oO0o000o.controlState & 2097151)) <= executorC3363oO0o000o.OooOOoo) {
                        return;
                    }
                    if (OooOoO.compareAndSet(this, -1, 1)) {
                        int i = this.indexInArray;
                        OooOOOo(0);
                        executorC3363oO0o000o.o000oOoO(this, i, 0);
                        int andDecrement = (int) (ExecutorC3363oO0o000o.OooOoo0.getAndDecrement(executorC3363oO0o000o) & 2097151);
                        if (andDecrement != i) {
                            OooO0OO oooO0OOOooO0O0 = executorC3363oO0o000o.OooOoO0.OooO0O0(andDecrement);
                            C4897ooooo0.OooOOO0(oooO0OOOooO0O0);
                            OooO0OO oooO0OO = oooO0OOOooO0O0;
                            executorC3363oO0o000o.OooOoO0.OooO0OO(i, oooO0OO);
                            oooO0OO.OooOOOo(i);
                            executorC3363oO0o000o.o000oOoO(oooO0OO, andDecrement, i);
                        }
                        executorC3363oO0o000o.OooOoO0.OooO0OO(andDecrement, null);
                        C1736hE c1736hE = C1736hE.OooO00o;
                        this.OooOo00 = EnumC3364OooO0Oo.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            OooOOOO();
        }

        public OooO0OO(ExecutorC3363oO0o000o executorC3363oO0o000o, int i) {
            this();
            OooOOOo(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000o$OooO0Oo, reason: case insensitive filesystem */
    public enum EnumC3364OooO0Oo {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public ExecutorC3363oO0o000o(int i, int i2, long j, @InterfaceC1993ka String str) {
        this.OooOOoo = i;
        this.OooOo00 = i2;
        this.OooOo0 = j;
        this.OooOo0O = str;
        if (i < 1) {
            throw new IllegalArgumentException(("Core pool size " + i + " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.OooOo0o = new C4333oo0o0oo();
        this.OooOo = new C4333oo0o0oo();
        this.parkedWorkersStack = 0L;
        this.OooOoO0 = new C5245tm<>(i + 1);
        this.controlState = ((long) i) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void OooOOoo(ExecutorC3363oO0o000o executorC3363oO0o000o, Runnable runnable, Rx rx, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            rx = C1443cy.OooO;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        executorC3363oO0o000o.OooOOo(runnable, rx, z);
    }

    public static /* synthetic */ boolean oo000o(ExecutorC3363oO0o000o executorC3363oO0o000o, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = executorC3363oO0o000o.controlState;
        }
        return executorC3363oO0o000o.o00ooo(j);
    }

    public final boolean OooO00o(Qx qx) {
        return (qx.OooOo00.Ooooo0o() == 1 ? this.OooOo : this.OooOo0o).OooO00o(qx);
    }

    public final int OooO0O0(long j) {
        return (int) ((j & Oooo0o0) >> 42);
    }

    public final int OooO0OO(long j) {
        return (int) ((j & Oooo0O0) >> 21);
    }

    public final int OooO0Oo() {
        synchronized (this.OooOoO0) {
            if (isTerminated()) {
                return -1;
            }
            long j = this.controlState;
            int i = (int) (j & 2097151);
            int iOooOo0 = C0555Ek.OooOo0(i - ((int) ((j & Oooo0O0) >> 21)), 0);
            if (iOooOo0 >= this.OooOOoo) {
                return 0;
            }
            if (i >= this.OooOo00) {
                return 0;
            }
            int i2 = ((int) (this.controlState & 2097151)) + 1;
            if (i2 <= 0 || this.OooOoO0.OooO0O0(i2) != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            OooO0OO oooO0OO = new OooO0OO(this, i2);
            this.OooOoO0.OooO0OO(i2, oooO0OO);
            if (i2 != ((int) (2097151 & OooOoo0.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            oooO0OO.start();
            return iOooOo0 + 1;
        }
    }

    @InterfaceC1993ka
    public final Qx OooO0o0(@InterfaceC1993ka Runnable runnable, @InterfaceC1993ka Rx rx) {
        long jOooO00o = C1443cy.OooO0o.OooO00o();
        if (!(runnable instanceof Qx)) {
            return new Zx(runnable, jOooO00o, rx);
        }
        Qx qx = (Qx) runnable;
        qx.OooOOoo = jOooO00o;
        qx.OooOo00 = rx;
        return qx;
    }

    public final int OooOO0(long j) {
        return (int) (j & 2097151);
    }

    public final OooO0OO OooOO0O() {
        Thread threadCurrentThread = Thread.currentThread();
        OooO0OO oooO0OO = threadCurrentThread instanceof OooO0OO ? (OooO0OO) threadCurrentThread : null;
        if (oooO0OO == null || !C4897ooooo0.OooO0oO(ExecutorC3363oO0o000o.this, this)) {
            return null;
        }
        return oooO0OO;
    }

    public final void OooOO0o() {
        OooOoo0.addAndGet(this, Oooo);
    }

    public final int OooOOO0() {
        return (int) (OooOoo0.getAndDecrement(this) & 2097151);
    }

    public final void OooOOo(@InterfaceC1993ka Runnable runnable, @InterfaceC1993ka Rx rx, boolean z) {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0o0();
        }
        Qx qxOooO0o0 = OooO0o0(runnable, rx);
        OooO0OO oooO0OOOooOO0O = OooOO0O();
        Qx qxO00Oo0 = o00Oo0(oooO0OOOooOO0O, qxOooO0o0, z);
        if (qxO00Oo0 != null && !OooO00o(qxO00Oo0)) {
            throw new RejectedExecutionException(this.OooOo0O + " was terminated");
        }
        boolean z2 = z && oooO0OOOooOO0O != null;
        if (qxOooO0o0.OooOo00.Ooooo0o() != 0) {
            OooooOo(z2);
        } else {
            if (z2) {
                return;
            }
            Oooooo();
        }
    }

    public final int OooOoO0() {
        return (int) ((this.controlState & Oooo0o0) >> 42);
    }

    public final int OooOoOO() {
        return (int) (this.controlState & 2097151);
    }

    public final long OooOoo0() {
        return OooOoo0.addAndGet(this, OoooO00);
    }

    public final int Oooo0O0() {
        return (int) (OooOoo0.incrementAndGet(this) & 2097151);
    }

    public final int Oooo0OO(OooO0OO oooO0OO) {
        int iOooO0oO;
        do {
            Object objOooO0oo = oooO0OO.OooO0oo();
            if (objOooO0oo == OooOooO) {
                return -1;
            }
            if (objOooO0oo == null) {
                return 0;
            }
            oooO0OO = (OooO0OO) objOooO0oo;
            iOooO0oO = oooO0OO.OooO0oO();
        } while (iOooO0oO == 0);
        return iOooO0oO;
    }

    public final OooO0OO OoooO0O() {
        while (true) {
            long j = this.parkedWorkersStack;
            OooO0OO oooO0OOOooO0O0 = this.OooOoO0.OooO0O0((int) (2097151 & j));
            if (oooO0OOOooO0O0 == null) {
                return null;
            }
            long j2 = (OoooO00 + j) & Oooo;
            int iOooo0OO = Oooo0OO(oooO0OOOooO0O0);
            if (iOooo0OO >= 0 && OooOoOO.compareAndSet(this, j, ((long) iOooo0OO) | j2)) {
                oooO0OOOooO0O0.OooOOo0(OooOooO);
                return oooO0OOOooO0O0;
            }
        }
    }

    public final boolean OoooOO0(@InterfaceC1993ka OooO0OO oooO0OO) {
        long j;
        long j2;
        int iOooO0oO;
        if (oooO0OO.OooO0oo() != OooOooO) {
            return false;
        }
        do {
            j = this.parkedWorkersStack;
            j2 = (OoooO00 + j) & Oooo;
            iOooO0oO = oooO0OO.OooO0oO();
            oooO0OO.OooOOo0(this.OooOoO0.OooO0O0((int) (2097151 & j)));
        } while (!OooOoOO.compareAndSet(this, j, j2 | ((long) iOooO0oO)));
        return true;
    }

    public final long OoooOOO() {
        return OooOoo0.addAndGet(this, 4398046511104L);
    }

    public final void OoooOo0(@InterfaceC1993ka Qx qx) {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0;
        try {
            qx.run();
            abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O0 == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
                if (abstractC0915OoooO0OOooO0O0 == null) {
                    return;
                }
            } catch (Throwable th2) {
                AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O1 = C0912OoooO.OooO0O0();
                if (abstractC0915OoooO0OOooO0O1 != null) {
                    abstractC0915OoooO0OOooO0O1.OooO0o();
                }
                throw th2;
            }
        }
        abstractC0915OoooO0OOooO0O0.OooO0o();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    public final void Ooooo0o(long j) throws InterruptedException {
        int i;
        Qx qxOooO0oO;
        if (OooOoo.compareAndSet(this, 0, 1)) {
            OooO0OO oooO0OOOooOO0O = OooOO0O();
            synchronized (this.OooOoO0) {
                i = (int) (this.controlState & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    OooO0OO oooO0OOOooO0O0 = this.OooOoO0.OooO0O0(i2);
                    C4897ooooo0.OooOOO0(oooO0OOOooO0O0);
                    OooO0OO oooO0OO = oooO0OOOooO0O0;
                    if (oooO0OO != oooO0OOOooOO0O) {
                        while (oooO0OO.isAlive()) {
                            LockSupport.unpark(oooO0OO);
                            oooO0OO.join(j);
                        }
                        oooO0OO.OooOOoo.OooO0oO(this.OooOo);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.OooOo.OooO0O0();
            this.OooOo0o.OooO0O0();
            while (true) {
                if (oooO0OOOooOO0O == null) {
                    qxOooO0oO = this.OooOo0o.OooO0oO();
                    if (qxOooO0oO == null && (qxOooO0oO = this.OooOo.OooO0oO()) == null) {
                        break;
                    }
                } else {
                    qxOooO0oO = oooO0OOOooOO0O.OooO0o(true);
                    if (qxOooO0oO == null) {
                        qxOooO0oO = this.OooOo0o.OooO0oO();
                        if (qxOooO0oO == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                OoooOo0(qxOooO0oO);
            }
            if (oooO0OOOooOO0O != null) {
                oooO0OOOooOO0O.OooOo00(EnumC3364OooO0Oo.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public final void OooooOo(boolean z) {
        long jAddAndGet = OooOoo0.addAndGet(this, OoooO00);
        if (z || o00oO0o() || o00ooo(jAddAndGet)) {
            return;
        }
        o00oO0o();
    }

    public final void Oooooo() {
        if (o00oO0o() || oo000o(this, 0L, 1, null)) {
            return;
        }
        o00oO0o();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        Ooooo0o(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@InterfaceC1993ka Runnable runnable) {
        OooOOoo(this, runnable, null, false, 6, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void o000oOoO(@InterfaceC1993ka OooO0OO oooO0OO, int i, int i2) {
        while (true) {
            long j = this.parkedWorkersStack;
            int iOooo0OO = (int) (2097151 & j);
            long j2 = (OoooO00 + j) & Oooo;
            if (iOooo0OO == i) {
                iOooo0OO = i2 == 0 ? Oooo0OO(oooO0OO) : i2;
            }
            if (iOooo0OO >= 0 && OooOoOO.compareAndSet(this, j, j2 | ((long) iOooo0OO))) {
                return;
            }
        }
    }

    public final Qx o00Oo0(OooO0OO oooO0OO, Qx qx, boolean z) {
        if (oooO0OO == null || oooO0OO.OooOo00 == EnumC3364OooO0Oo.TERMINATED) {
            return qx;
        }
        if (qx.OooOo00.Ooooo0o() == 0 && oooO0OO.OooOo00 == EnumC3364OooO0Oo.BLOCKING) {
            return qx;
        }
        oooO0OO.OooOo = true;
        return oooO0OO.OooOOoo.OooO00o(qx, z);
    }

    public final boolean o00o0O() {
        long j;
        do {
            j = this.controlState;
            if (((int) ((Oooo0o0 & j) >> 42)) == 0) {
                return false;
            }
        } while (!OooOoo0.compareAndSet(this, j, j - 4398046511104L));
        return true;
    }

    public final boolean o00oO0o() {
        OooO0OO oooO0OOOoooO0O;
        do {
            oooO0OOOoooO0O = OoooO0O();
            if (oooO0OOOoooO0O == null) {
                return false;
            }
        } while (!OooO0OO.OooOoO.compareAndSet(oooO0OOOoooO0O, -1, 0));
        LockSupport.unpark(oooO0OOOoooO0O);
        return true;
    }

    public final boolean o00ooo(long j) {
        if (C0555Ek.OooOo0(((int) (2097151 & j)) - ((int) ((j & Oooo0O0) >> 21)), 0) < this.OooOOoo) {
            int iOooO0Oo = OooO0Oo();
            if (iOooO0Oo == 1 && this.OooOOoo > 1) {
                OooO0Oo();
            }
            if (iOooO0Oo > 0) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        char c;
        ArrayList arrayList = new ArrayList();
        int iOooO00o = this.OooOoO0.OooO00o();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iOooO00o; i6++) {
            OooO0OO oooO0OOOooO0O0 = this.OooOoO0.OooO0O0(i6);
            if (oooO0OOOooO0O0 != null) {
                int iOooO0o = oooO0OOOooO0O0.OooOOoo.OooO0o();
                int i7 = OooO0O0.OooO00o[oooO0OOOooO0O0.OooOo00.ordinal()];
                if (i7 != 1) {
                    if (i7 == 2) {
                        i2++;
                        sb = new StringBuilder();
                        sb.append(iOooO0o);
                        c = 'b';
                    } else if (i7 == 3) {
                        i++;
                        sb = new StringBuilder();
                        sb.append(iOooO0o);
                        c = 'c';
                    } else if (i7 == 4) {
                        i4++;
                        if (iOooO0o > 0) {
                            sb = new StringBuilder();
                            sb.append(iOooO0o);
                            c = 'd';
                        }
                    } else if (i7 == 5) {
                        i5++;
                    }
                    sb.append(c);
                    arrayList.add(sb.toString());
                } else {
                    i3++;
                }
            }
        }
        long j = this.controlState;
        return this.OooOo0O + '@' + C3453oO0oooo0.OooO0O0(this) + "[Pool Size {core = " + this.OooOOoo + ", max = " + this.OooOo00 + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.OooOo0o.OooO0OO() + ", global blocking queue size = " + this.OooOo.OooO0OO() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((Oooo0O0 & j) >> 21)) + ", CPUs acquired = " + (this.OooOOoo - ((int) ((Oooo0o0 & j) >> 42))) + "}]";
    }

    public /* synthetic */ ExecutorC3363oO0o000o(int i, int i2, long j, String str, int i3, C3469oOO000oo c3469oOO000oo) {
        this(i, i2, (i3 & 4) != 0 ? C1443cy.OooO0o0 : j, (i3 & 8) != 0 ? C1443cy.OooO00o : str);
    }
}
