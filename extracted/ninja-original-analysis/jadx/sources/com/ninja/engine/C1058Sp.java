package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.Sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1058Sp implements InterfaceC1012Rp {
    public final int OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0O0;

    @InterfaceC1993ka
    volatile /* synthetic */ int _availablePermits;

    @InterfaceC1993ka
    private volatile /* synthetic */ long deqIdx = 0;

    @InterfaceC1993ka
    private volatile /* synthetic */ long enqIdx = 0;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object head;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object tail;
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0OO = AtomicReferenceFieldUpdater.newUpdater(C1058Sp.class, Object.class, "head");
    public static final /* synthetic */ AtomicLongFieldUpdater OooO0Oo = AtomicLongFieldUpdater.newUpdater(C1058Sp.class, "deqIdx");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0o0 = AtomicReferenceFieldUpdater.newUpdater(C1058Sp.class, Object.class, "tail");
    public static final /* synthetic */ AtomicLongFieldUpdater OooO0o = AtomicLongFieldUpdater.newUpdater(C1058Sp.class, "enqIdx");
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0oO = AtomicIntegerFieldUpdater.newUpdater(C1058Sp.class, "_availablePermits");

    /* JADX INFO: renamed from: com.ninja.engine.Sp$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0OO(@InterfaceC1993ka Throwable th) {
            C1058Sp.this.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    public C1058Sp(int i, int i2) {
        this.OooO00o = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        C1108Up c1108Up = new C1108Up(0L, null, 2);
        this.head = c1108Up;
        this.tail = c1108Up;
        this._availablePermits = i - i2;
        this.OooO0O0 = new OooO00o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.ninja.engine.Cp, com.ninja.engine.oO0OOOoo] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.ninja.engine.dx] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final boolean OooO(InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        Object objOooO0O0;
        C1108Up c1108Up = (C1108Up) this.tail;
        long andIncrement = OooO0o.getAndIncrement(this);
        long j = andIncrement / ((long) C1083Tp.OooO0o);
        loop0: while (true) {
            ?? r5 = c1108Up;
            while (true) {
                if (r5.OooOOOO() >= j && !r5.OooO0oO()) {
                    break;
                }
                Object objOooO0o0 = r5.OooO0o0();
                if (objOooO0o0 == C3218oO00o0.OooO0O0) {
                    r5 = C3218oO00o0.OooO0O0;
                    break;
                }
                AbstractC3309oO0OOOoo abstractC3309oO0OOOooOooOO0 = (AbstractC0506Cp) ((AbstractC3309oO0OOOoo) objOooO0o0);
                if (abstractC3309oO0OOOooOooOO0 == null) {
                    abstractC3309oO0OOOooOooOO0 = C1083Tp.OooOO0(r5.OooOOOO() + 1, (C1108Up) r5);
                    if (r5.OooOOO0(abstractC3309oO0OOOooOooOO0)) {
                        if (r5.OooO0oO()) {
                            r5.OooOO0o();
                        }
                    }
                }
                r5 = abstractC3309oO0OOOooOooOO0;
            }
            objOooO0O0 = C0527Dp.OooO0O0(r5);
            if (!C0527Dp.OooO0oo(objOooO0O0)) {
                AbstractC0506Cp abstractC0506CpOooO0o = C0527Dp.OooO0o(objOooO0O0);
                while (true) {
                    AbstractC0506Cp abstractC0506Cp = (AbstractC0506Cp) this.tail;
                    if (abstractC0506Cp.OooOOOO() >= abstractC0506CpOooO0o.OooOOOO()) {
                        break loop0;
                    }
                    if (!abstractC0506CpOooO0o.OooOOo()) {
                        break;
                    }
                    if (C0902Oooo0o.OooO00o(OooO0o0, this, abstractC0506Cp, abstractC0506CpOooO0o)) {
                        if (!abstractC0506Cp.OooOOO()) {
                            break loop0;
                        }
                        abstractC0506Cp.OooOO0o();
                        break loop0;
                    }
                    if (abstractC0506CpOooO0o.OooOOO()) {
                        abstractC0506CpOooO0o.OooOO0o();
                    }
                }
            } else {
                break;
            }
        }
        C1108Up c1108Up2 = (C1108Up) C0527Dp.OooO0o(objOooO0O0);
        int i = (int) (andIncrement % ((long) C1083Tp.OooO0o));
        if (C3226oO00o0O0.OooO00o(c1108Up2.OooO0o0, i, null, interfaceC2898o0o00o00)) {
            interfaceC2898o0o00o00.OooOOO(new C2893o0o00Oo0(c1108Up2, i));
            return true;
        }
        if (!C3226oO00o0O0.OooO00o(c1108Up2.OooO0o0, i, C1083Tp.OooO0O0, C1083Tp.OooO0OO)) {
            return false;
        }
        interfaceC2898o0o00o00.OoooO0(C1736hE.OooO00o, this.OooO0O0);
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1012Rp
    public void OooO00o() {
        while (true) {
            int i = this._availablePermits;
            if (i >= this.OooO00o) {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.OooO00o).toString());
            }
            if (OooO0oO.compareAndSet(this, i, i + 1) && (i >= 0 || OooOO0O())) {
                return;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC1012Rp
    public int OooO0O0() {
        return Math.max(this._availablePermits, 0);
    }

    @Override // com.ninja.engine.InterfaceC1012Rp
    @InterfaceC0687Ja
    public Object OooO0OO(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (OooO0oO.getAndDecrement(this) > 0) {
            return C1736hE.OooO00o;
        }
        Object objOooO0oo = OooO0oo(interfaceC3787oOo00OOO);
        return objOooO0oo == C4721oooO00O0.OooOO0o() ? objOooO0oo : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1012Rp
    public boolean OooO0Oo() {
        int i;
        do {
            i = this._availablePermits;
            if (i <= 0) {
                return false;
            }
        } while (!OooO0oO.compareAndSet(this, i, i - 1));
        return true;
    }

    public final Object OooO0oo(InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0OooO0O0 = C2896o0o00o.OooO0O0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO));
        while (!OooO(c2897o0o00o0OooO0O0)) {
            if (OooO0oO.getAndDecrement(this) > 0) {
                c2897o0o00o0OooO0O0.OoooO0(C1736hE.OooO00o, this.OooO0O0);
                break;
            }
        }
        Object objOooOoO = c2897o0o00o0OooO0O0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    public final boolean OooOO0(InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        Object objOooo0 = interfaceC2898o0o00o00.Oooo0(C1736hE.OooO00o, null, this.OooO0O0);
        if (objOooo0 == null) {
            return false;
        }
        interfaceC2898o0o00o00.o00oO0O(objOooo0);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.ninja.engine.Cp, com.ninja.engine.oO0OOOoo] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.ninja.engine.dx] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final boolean OooOO0O() {
        Object objOooO0O0;
        C1108Up c1108Up = (C1108Up) this.head;
        long andIncrement = OooO0Oo.getAndIncrement(this);
        long j = andIncrement / ((long) C1083Tp.OooO0o);
        loop0: while (true) {
            ?? r5 = c1108Up;
            while (true) {
                if (r5.OooOOOO() >= j && !r5.OooO0oO()) {
                    break;
                }
                Object objOooO0o0 = r5.OooO0o0();
                if (objOooO0o0 == C3218oO00o0.OooO0O0) {
                    r5 = C3218oO00o0.OooO0O0;
                    break;
                }
                AbstractC3309oO0OOOoo abstractC3309oO0OOOooOooOO0 = (AbstractC0506Cp) ((AbstractC3309oO0OOOoo) objOooO0o0);
                if (abstractC3309oO0OOOooOooOO0 == null) {
                    abstractC3309oO0OOOooOooOO0 = C1083Tp.OooOO0(r5.OooOOOO() + 1, (C1108Up) r5);
                    if (r5.OooOOO0(abstractC3309oO0OOOooOooOO0)) {
                        if (r5.OooO0oO()) {
                            r5.OooOO0o();
                        }
                    }
                }
                r5 = abstractC3309oO0OOOooOooOO0;
            }
            objOooO0O0 = C0527Dp.OooO0O0(r5);
            if (C0527Dp.OooO0oo(objOooO0O0)) {
                break;
            }
            AbstractC0506Cp abstractC0506CpOooO0o = C0527Dp.OooO0o(objOooO0O0);
            while (true) {
                AbstractC0506Cp abstractC0506Cp = (AbstractC0506Cp) this.head;
                if (abstractC0506Cp.OooOOOO() >= abstractC0506CpOooO0o.OooOOOO()) {
                    break loop0;
                }
                if (!abstractC0506CpOooO0o.OooOOo()) {
                    break;
                }
                if (C0902Oooo0o.OooO00o(OooO0OO, this, abstractC0506Cp, abstractC0506CpOooO0o)) {
                    if (!abstractC0506Cp.OooOOO()) {
                        break loop0;
                    }
                    abstractC0506Cp.OooOO0o();
                    break loop0;
                }
                if (abstractC0506CpOooO0o.OooOOO()) {
                    abstractC0506CpOooO0o.OooOO0o();
                }
            }
        }
        C1108Up c1108Up2 = (C1108Up) C0527Dp.OooO0o(objOooO0O0);
        c1108Up2.OooO0O0();
        if (c1108Up2.OooOOOO() > j) {
            return false;
        }
        int i = (int) (andIncrement % ((long) C1083Tp.OooO0o));
        Object andSet = c1108Up2.OooO0o0.getAndSet(i, C1083Tp.OooO0O0);
        if (andSet != null) {
            if (andSet == C1083Tp.OooO0o0) {
                return false;
            }
            return OooOO0((InterfaceC2898o0o00o00) andSet);
        }
        int i2 = C1083Tp.OooO00o;
        for (int i3 = 0; i3 < i2; i3++) {
            if (c1108Up2.OooO0o0.get(i) == C1083Tp.OooO0OO) {
                return true;
            }
        }
        return !C3226oO00o0O0.OooO00o(c1108Up2.OooO0o0, i, C1083Tp.OooO0O0, C1083Tp.OooO0Oo);
    }
}
