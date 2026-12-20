package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oOoOO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3824oOoOO000 extends AbstractC3823oOoOO00 implements oOO0O00O {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo = AtomicReferenceFieldUpdater.newUpdater(AbstractC3824oOoOO000.class, Object.class, "_queue");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOoO0 = AtomicReferenceFieldUpdater.newUpdater(AbstractC3824oOoOO000.class, Object.class, "_delayed");

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _queue = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _delayed = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _isCompleted = 0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOO000$OooO00o */
    public final class OooO00o extends OooO0OO {

        @InterfaceC1993ka
        public final InterfaceC2898o0o00o00<C1736hE> OooOo0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(@InterfaceC1993ka long j, InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
            super(j);
            this.OooOo0 = interfaceC2898o0o00o00;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOo0.Oooooo0(AbstractC3824oOoOO000.this, C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC3824oOoOO000.OooO0OO
        @InterfaceC1993ka
        public String toString() {
            return super.toString() + this.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOO000$OooO0O0 */
    public static final class OooO0O0 extends OooO0OO {

        @InterfaceC1993ka
        public final Runnable OooOo0;

        public OooO0O0(long j, @InterfaceC1993ka Runnable runnable) {
            super(j);
            this.OooOo0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOo0.run();
        }

        @Override // com.ninja.engine.AbstractC3824oOoOO000.OooO0OO
        @InterfaceC1993ka
        public String toString() {
            return super.toString() + this.OooOo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOO000$OooO0OO */
    public static abstract class OooO0OO implements Runnable, Comparable<OooO0OO>, oOOO0OO0, InterfaceC1648fz {

        @InterfaceC4816oooOoo0
        public long OooOOoo;
        public int OooOo00 = -1;

        @InterfaceC0687Ja
        private volatile Object _heap;

        public OooO0OO(long j) {
            this.OooOOoo = j;
        }

        @Override // com.ninja.engine.InterfaceC1648fz
        public void OooO0OO(@InterfaceC0687Ja C1590ez<?> c1590ez) {
            if (this._heap == C3827oOoOO00o.OooO00o) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = c1590ez;
        }

        @Override // com.ninja.engine.oOOO0OO0
        public final synchronized void OooO0Oo() {
            try {
                Object obj = this._heap;
                if (obj == C3827oOoOO00o.OooO00o) {
                    return;
                }
                C3825OooO0Oo c3825OooO0Oo = obj instanceof C3825OooO0Oo ? (C3825OooO0Oo) obj : null;
                if (c3825OooO0Oo != null) {
                    c3825OooO0Oo.OooOO0O(this);
                }
                this._heap = C3827oOoOO00o.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.ninja.engine.InterfaceC1648fz
        public void OooO0o(int i) {
            this.OooOo00 = i;
        }

        @Override // com.ninja.engine.InterfaceC1648fz
        @InterfaceC0687Ja
        public C1590ez<?> OooO0o0() {
            Object obj = this._heap;
            if (obj instanceof C1590ez) {
                return (C1590ez) obj;
            }
            return null;
        }

        @Override // com.ninja.engine.InterfaceC1648fz
        public int OooO0oo() {
            return this.OooOo00;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public int compareTo(@InterfaceC1993ka OooO0OO oooO0OO) {
            long j = this.OooOOoo - oooO0OO.OooOOoo;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final synchronized int OooOO0O(long j, @InterfaceC1993ka C3825OooO0Oo c3825OooO0Oo, @InterfaceC1993ka AbstractC3824oOoOO000 abstractC3824oOoOO000) {
            if (this._heap == C3827oOoOO00o.OooO00o) {
                return 2;
            }
            synchronized (c3825OooO0Oo) {
                try {
                    OooO0OO oooO0OOOooO0o = c3825OooO0Oo.OooO0o();
                    if (abstractC3824oOoOO000.OooOOO0()) {
                        return 1;
                    }
                    if (oooO0OOOooO0o == null) {
                        c3825OooO0Oo.OooO0O0 = j;
                    } else {
                        long j2 = oooO0OOOooO0o.OooOOoo;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - c3825OooO0Oo.OooO0O0 > 0) {
                            c3825OooO0Oo.OooO0O0 = j;
                        }
                    }
                    long j3 = this.OooOOoo;
                    long j4 = c3825OooO0Oo.OooO0O0;
                    if (j3 - j4 < 0) {
                        this.OooOOoo = j4;
                    }
                    c3825OooO0Oo.OooO00o(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean OooOO0o(long j) {
            return j - this.OooOOoo >= 0;
        }

        @InterfaceC1993ka
        public String toString() {
            return "Delayed[nanos=" + this.OooOOoo + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOO000$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3825OooO0Oo extends C1590ez<OooO0OO> {

        @InterfaceC4816oooOoo0
        public long OooO0O0;

        public C3825OooO0Oo(long j) {
            this.OooO0O0 = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean OooOOO0() {
        return this._isCompleted;
    }

    @Override // com.ninja.engine.oOO0O00O
    public void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        long jOooO0Oo = C3827oOoOO00o.OooO0Oo(j);
        if (jOooO0Oo < 4611686018427387903L) {
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
            long jOooO0O0 = abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime();
            OooO00o oooO00o = new OooO00o(jOooO0Oo + jOooO0O0, interfaceC2898o0o00o00);
            o000O0oo(jOooO0O0, oooO00o);
            C2896o0o00o.OooO00o(interfaceC2898o0o00o00, oooO00o);
        }
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public final void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        o000OO0O(runnable);
    }

    @Override // com.ninja.engine.AbstractC3818oOoO
    public long o0000oOO() {
        OooO0OO oooO0OOOooO;
        if (super.o0000oOO() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof C3768oOo00000)) {
                return obj == C3827oOoOO00o.OooO0oo ? Long.MAX_VALUE : 0L;
            }
            if (!((C3768oOo00000) obj).OooO0oo()) {
                return 0L;
            }
        }
        C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
        if (c3825OooO0Oo == null || (oooO0OOOooO = c3825OooO0Oo.OooO()) == null) {
            return Long.MAX_VALUE;
        }
        long j = oooO0OOOooO.OooOOoo;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        return C0555Ek.OooOo0O(j - (abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime()), 0L);
    }

    @Override // com.ninja.engine.AbstractC3818oOoO
    public boolean o0000ooO() {
        if (!o000O000()) {
            return false;
        }
        C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
        if (c3825OooO0Oo != null && !c3825OooO0Oo.OooO0oo()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof C3768oOo00000) {
                return ((C3768oOo00000) obj).OooO0oo();
            }
            if (obj != C3827oOoOO00o.OooO0oo) {
                return false;
            }
        }
        return true;
    }

    public final int o000O(long j, OooO0OO oooO0OO) {
        if (OooOOO0()) {
            return 1;
        }
        C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
        if (c3825OooO0Oo == null) {
            C0902Oooo0o.OooO00o(OooOoO0, this, null, new C3825OooO0Oo(j));
            Object obj = this._delayed;
            C4897ooooo0.OooOOO0(obj);
            c3825OooO0Oo = (C3825OooO0Oo) obj;
        }
        return oooO0OO.OooOO0O(j, c3825OooO0Oo, this);
    }

    public final void o000O0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (C0902Oooo0o.OooO00o(OooOo, this, null, C3827oOoOO00o.OooO0oo)) {
                    return;
                }
            } else if (obj instanceof C3768oOo00000) {
                ((C3768oOo00000) obj).OooO0Oo();
                return;
            } else {
                if (obj == C3827oOoOO00o.OooO0oo) {
                    return;
                }
                C3768oOo00000 c3768oOo00000 = new C3768oOo00000(8, true);
                c3768oOo00000.OooO00o((Runnable) obj);
                if (C0902Oooo0o.OooO00o(OooOo, this, obj, c3768oOo00000)) {
                    return;
                }
            }
        }
    }

    public final boolean o000O0O0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (OooOOO0()) {
                return false;
            }
            if (obj == null) {
                if (C0902Oooo0o.OooO00o(OooOo, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C3768oOo00000) {
                C3768oOo00000 c3768oOo00000 = (C3768oOo00000) obj;
                int iOooO00o = c3768oOo00000.OooO00o(runnable);
                if (iOooO00o == 0) {
                    return true;
                }
                if (iOooO00o == 1) {
                    C0902Oooo0o.OooO00o(OooOo, this, obj, c3768oOo00000.OooOO0O());
                } else if (iOooO00o == 2) {
                    return false;
                }
            } else {
                if (obj == C3827oOoOO00o.OooO0oo) {
                    return false;
                }
                C3768oOo00000 c3768oOo00001 = new C3768oOo00000(8, true);
                c3768oOo00001.OooO00o((Runnable) obj);
                c3768oOo00001.OooO00o(runnable);
                if (C0902Oooo0o.OooO00o(OooOo, this, obj, c3768oOo00001)) {
                    return true;
                }
            }
        }
    }

    public final Runnable o000O0Oo() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof C3768oOo00000) {
                C3768oOo00000 c3768oOo00000 = (C3768oOo00000) obj;
                Object objOooOO0o = c3768oOo00000.OooOO0o();
                if (objOooOO0o != C3768oOo00000.OooOo00) {
                    return (Runnable) objOooOO0o;
                }
                C0902Oooo0o.OooO00o(OooOo, this, obj, c3768oOo00000.OooOO0O());
            } else {
                if (obj == C3827oOoOO00o.OooO0oo) {
                    return null;
                }
                if (C0902Oooo0o.OooO00o(OooOo, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    public final void o000O0o0() {
        OooO0OO oooO0OOOooOOO;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        long jOooO0O0 = abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime();
        while (true) {
            C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
            if (c3825OooO0Oo == null || (oooO0OOOooOOO = c3825OooO0Oo.OooOOO()) == null) {
                return;
            } else {
                o000Oo0(jOooO0O0, oooO0OOOooOOO);
            }
        }
    }

    public final void o000O0oO() {
        this._queue = null;
        this._delayed = null;
    }

    public final void o000O0oo(long j, @InterfaceC1993ka OooO0OO oooO0OO) {
        int iO000O = o000O(j, oooO0OO);
        if (iO000O == 0) {
            if (o000OO0o(oooO0OO)) {
                o000O00();
            }
        } else if (iO000O == 1) {
            o000Oo0(j, oooO0OO);
        } else if (iO000O != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @InterfaceC1993ka
    public final oOOO0OO0 o000OO00(long j, @InterfaceC1993ka Runnable runnable) {
        long jOooO0Oo = C3827oOoOO00o.OooO0Oo(j);
        if (jOooO0Oo >= 4611686018427387903L) {
            return C1346ba.OooOOoo;
        }
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        long jOooO0O0 = abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime();
        OooO0O0 oooO0O0 = new OooO0O0(jOooO0Oo + jOooO0O0, runnable);
        o000O0oo(jOooO0O0, oooO0O0);
        return oooO0O0;
    }

    public void o000OO0O(@InterfaceC1993ka Runnable runnable) {
        if (o000O0O0(runnable)) {
            o000O00();
        } else {
            oOO00OO0.OooOoO.o000OO0O(runnable);
        }
    }

    public final boolean o000OO0o(OooO0OO oooO0OO) {
        C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
        return (c3825OooO0Oo != null ? c3825OooO0Oo.OooO() : null) == oooO0OO;
    }

    @Override // com.ninja.engine.AbstractC3818oOoO
    public long o000OoO() {
        OooO0OO oooO0OOOooOO0o;
        if (o000O0o()) {
            return 0L;
        }
        C3825OooO0Oo c3825OooO0Oo = (C3825OooO0Oo) this._delayed;
        if (c3825OooO0Oo != null && !c3825OooO0Oo.OooO0oo()) {
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
            long jOooO0O0 = abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime();
            do {
                synchronized (c3825OooO0Oo) {
                    try {
                        OooO0OO oooO0OOOooO0o = c3825OooO0Oo.OooO0o();
                        oooO0OOOooOO0o = null;
                        if (oooO0OOOooO0o != null) {
                            OooO0OO oooO0OO = oooO0OOOooO0o;
                            if (oooO0OO.OooOO0o(jOooO0O0) ? o000O0O0(oooO0OO) : false) {
                                oooO0OOOooOO0o = c3825OooO0Oo.OooOO0o(0);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (oooO0OOOooOO0o != null);
        }
        Runnable runnableO000O0Oo = o000O0Oo();
        if (runnableO000O0Oo == null) {
            return o0000oOO();
        }
        runnableO000O0Oo.run();
        return 0L;
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    public Object o000oOoO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return oOO0O00O.OooO00o.OooO00o(this, j, interfaceC3787oOo00OOO);
    }

    public final void o0OoO0o(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return oOO0O00O.OooO00o.OooO0O0(this, j, runnable, interfaceC3333oO0OoO);
    }

    @Override // com.ninja.engine.AbstractC3818oOoO
    public void shutdown() {
        Zy.OooO00o.OooO0OO();
        o0OoO0o(true);
        o000O0();
        while (o000OoO() <= 0) {
        }
        o000O0o0();
    }
}
