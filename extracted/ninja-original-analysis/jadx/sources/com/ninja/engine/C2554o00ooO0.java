package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.ninja.engine.o00ooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2554o00ooO0<E> extends AbstractC0908Oooo0oO<E> implements InterfaceC2792o0Oo0OOO<E> {

    @InterfaceC1993ka
    public final Object[] OooOo;
    public final int OooOo0O;

    @InterfaceC1993ka
    public final ReentrantLock OooOo0o;

    @InterfaceC1993ka
    public final List<OooO00o<E>> OooOoO0;

    @InterfaceC1993ka
    private volatile /* synthetic */ long _head;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _size;

    @InterfaceC1993ka
    private volatile /* synthetic */ long _tail;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooO0$OooO00o */
    public static final class OooO00o<E> extends AbstractC0878OooOo00<E> implements InterfaceC1132Vk<E> {

        @InterfaceC1993ka
        public final C2554o00ooO0<E> OooOo0O;

        @InterfaceC1993ka
        public final ReentrantLock OooOo0o;

        @InterfaceC1993ka
        private volatile /* synthetic */ long _subHead;

        public OooO00o(@InterfaceC1993ka C2554o00ooO0<E> c2554o00ooO0) {
            super(null);
            this.OooOo0O = c2554o00ooO0;
            this.OooOo0o = new ReentrantLock();
            this._subHead = 0L;
        }

        @Override // com.ninja.engine.AbstractC0908Oooo0oO
        public boolean OooOooo() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // com.ninja.engine.AbstractC0908Oooo0oO
        public boolean Oooo000() {
            throw new IllegalStateException("Should not be used".toString());
        }

        @Override // com.ninja.engine.AbstractC0908Oooo0oO, com.ninja.engine.InterfaceC1157Wp
        public boolean Oooo00o(@InterfaceC0687Ja Throwable th) {
            boolean zOooo00o = super.Oooo00o(th);
            if (zOooo00o) {
                C2554o00ooO0.o00O0O(this.OooOo0O, null, this, 1, null);
                ReentrantLock reentrantLock = this.OooOo0o;
                reentrantLock.lock();
                try {
                    o0Oo0oo(this.OooOo0O.Oooooo());
                    C1736hE c1736hE = C1736hE.OooO00o;
                } finally {
                    reentrantLock.unlock();
                }
            }
            return zOooo00o;
        }

        @Override // com.ninja.engine.AbstractC0878OooOo00
        public boolean Oooooo() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC0878OooOo00
        public boolean OoooooO() {
            return o0ooOOo() >= this.OooOo0O.Oooooo();
        }

        @Override // com.ninja.engine.AbstractC0878OooOo00
        @InterfaceC0687Ja
        public Object o00Ooo() {
            boolean z;
            ReentrantLock reentrantLock = this.OooOo0o;
            reentrantLock.lock();
            try {
                Object objO0OOO0o = o0OOO0o();
                if ((objO0OOO0o instanceof C3082o0ooOO0O) || objO0OOO0o == C0877OooOo0.OooO0o) {
                    z = false;
                } else {
                    o0Oo0oo(o0ooOOo() + 1);
                    z = true;
                }
                reentrantLock.unlock();
                C3082o0ooOO0O c3082o0ooOO0O = objO0OOO0o instanceof C3082o0ooOO0O ? (C3082o0ooOO0O) objO0OOO0o : null;
                if (c3082o0ooOO0O != null) {
                    Oooo00o(c3082o0ooOO0O.OooOo0O);
                }
                if (o0ooOO0() ? true : z) {
                    C2554o00ooO0.o00O0O(this.OooOo0O, null, null, 3, null);
                }
                return objO0OOO0o;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // com.ninja.engine.AbstractC0878OooOo00
        @InterfaceC0687Ja
        public Object o00o0O(@InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
            ReentrantLock reentrantLock = this.OooOo0o;
            reentrantLock.lock();
            try {
                Object objO0OOO0o = o0OOO0o();
                boolean z = false;
                if (!(objO0OOO0o instanceof C3082o0ooOO0O) && objO0OOO0o != C0877OooOo0.OooO0o) {
                    if (interfaceC0787Mp.OooOooo()) {
                        o0Oo0oo(o0ooOOo() + 1);
                        z = true;
                    } else {
                        objO0OOO0o = C0934Op.OooO0Oo();
                    }
                }
                reentrantLock.unlock();
                C3082o0ooOO0O c3082o0ooOO0O = objO0OOO0o instanceof C3082o0ooOO0O ? (C3082o0ooOO0O) objO0OOO0o : null;
                if (c3082o0ooOO0O != null) {
                    Oooo00o(c3082o0ooOO0O.OooOo0O);
                }
                if (o0ooOO0() ? true : z) {
                    C2554o00ooO0.o00O0O(this.OooOo0O, null, null, 3, null);
                }
                return objO0OOO0o;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        public final Object o0OOO0o() {
            long jO0ooOOo = o0ooOOo();
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOOo = this.OooOo0O.OooOOOo();
            if (jO0ooOOo < this.OooOo0O.Oooooo()) {
                Object objOoooo0o = this.OooOo0O.Ooooo0o(jO0ooOOo);
                C3082o0ooOO0O<?> c3082o0ooOO0OOooOOOo2 = OooOOOo();
                return c3082o0ooOO0OOooOOOo2 != null ? c3082o0ooOO0OOooOOOo2 : objOoooo0o;
            }
            if (c3082o0ooOO0OOooOOOo != null) {
                return c3082o0ooOO0OOooOOOo;
            }
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOOo3 = OooOOOo();
            return c3082o0ooOO0OOooOOOo3 == null ? C0877OooOo0.OooO0o : c3082o0ooOO0OOooOOOo3;
        }

        public final void o0Oo0oo(long j) {
            this._subHead = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean o0ooOO0() {
            C3082o0ooOO0O c3082o0ooOO0O;
            boolean z = false;
            while (true) {
                c3082o0ooOO0O = null;
                if (!o0ooOoO() || !this.OooOo0o.tryLock()) {
                    break;
                }
                try {
                    Object objO0OOO0o = o0OOO0o();
                    if (objO0OOO0o != C0877OooOo0.OooO0o) {
                        if (objO0OOO0o instanceof C3082o0ooOO0O) {
                            c3082o0ooOO0O = (C3082o0ooOO0O) objO0OOO0o;
                        } else {
                            InterfaceC1152Wk<E> interfaceC1152WkOoooOO0 = OoooOO0();
                            if (interfaceC1152WkOoooOO0 != 0 && !(interfaceC1152WkOoooOO0 instanceof C3082o0ooOO0O)) {
                                if (interfaceC1152WkOoooOO0.OoooOoO(objO0OOO0o, null) != null) {
                                    o0Oo0oo(o0ooOOo() + 1);
                                    this.OooOo0o.unlock();
                                    interfaceC1152WkOoooOO0.OoooOoo(objO0OOO0o);
                                    z = true;
                                }
                            }
                        }
                        this.OooOo0o.unlock();
                        break;
                    }
                    this.OooOo0o.unlock();
                } catch (Throwable th) {
                    this.OooOo0o.unlock();
                    throw th;
                }
            }
            if (c3082o0ooOO0O != null) {
                Oooo00o(c3082o0ooOO0O.OooOo0O);
            }
            return z;
        }

        public final long o0ooOOo() {
            return this._subHead;
        }

        public final boolean o0ooOoO() {
            if (OooOOOo() != null) {
                return false;
            }
            return (OoooooO() && this.OooOo0O.OooOOOo() == null) ? false : true;
        }
    }

    public C2554o00ooO0(int i) {
        super(null);
        this.OooOo0O = i;
        if (i < 1) {
            throw new IllegalArgumentException(("ArrayBroadcastChannel capacity must be at least 1, but " + i + " was specified").toString());
        }
        this.OooOo0o = new ReentrantLock();
        this.OooOo = new Object[i];
        this._head = 0L;
        this._tail = 0L;
        this._size = 0;
        this.OooOoO0 = C4566ooOOo0.OooO0Oo();
    }

    private final int OooooOo() {
        return this._size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void o00O0O(C2554o00ooO0 c2554o00ooO0, OooO00o oooO00o, OooO00o oooO00o2, int i, Object obj) {
        if ((i & 1) != 0) {
            oooO00o = null;
        }
        if ((i & 2) != 0) {
            oooO00o2 = null;
        }
        c2554o00ooO0.ooOO(oooO00o, oooO00o2);
    }

    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    public void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
        OooO0OO(cancellationException);
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public String OooOOO() {
        return "(buffer:capacity=" + this.OooOo.length + ",size=" + OooooOo() + ')';
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public boolean OooOooo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public boolean Oooo000() {
        return OooooOo() >= this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO, com.ninja.engine.InterfaceC1157Wp
    public boolean Oooo00o(@InterfaceC0687Ja Throwable th) {
        if (!super.Oooo00o(th)) {
            return false;
        }
        OoooOoo();
        return true;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0O0(E e) {
        ReentrantLock reentrantLock = this.OooOo0o;
        reentrantLock.lock();
        try {
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            int iOooooOo = OooooOo();
            if (iOooooOo >= this.OooOo0O) {
                C1514dx c1514dx = C0877OooOo0.OooO0o0;
                reentrantLock.unlock();
                return c1514dx;
            }
            long jOooooo = Oooooo();
            this.OooOo[(int) (jOooooo % ((long) this.OooOo0O))] = e;
            Ooooooo(iOooooOo + 1);
            o0OoOo0(jOooooo + 1);
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            OoooOoo();
            return C0877OooOo0.OooO0Oo;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0OO(E e, @InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        ReentrantLock reentrantLock = this.OooOo0o;
        reentrantLock.lock();
        try {
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            int iOooooOo = OooooOo();
            if (iOooooOo >= this.OooOo0O) {
                C1514dx c1514dx = C0877OooOo0.OooO0o0;
                reentrantLock.unlock();
                return c1514dx;
            }
            if (!interfaceC0787Mp.OooOooo()) {
                Object objOooO0Oo = C0934Op.OooO0Oo();
                reentrantLock.unlock();
                return objOooO0Oo;
            }
            long jOooooo = Oooooo();
            this.OooOo[(int) (jOooooo % ((long) this.OooOo0O))] = e;
            Ooooooo(iOooooOo + 1);
            o0OoOo0(jOooooo + 1);
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            OoooOoo();
            return C0877OooOo0.OooO0Oo;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    @InterfaceC1993ka
    public InterfaceC1132Vk<E> Oooo0o0() {
        OooO00o oooO00o = new OooO00o(this);
        o00O0O(this, oooO00o, null, 2, null);
        return oooO00o;
    }

    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    /* JADX INFO: renamed from: OoooOoO, reason: merged with bridge method [inline-methods] */
    public final boolean OooO0OO(Throwable th) {
        boolean zOooo00o = Oooo00o(th);
        Iterator<OooO00o<E>> it = this.OooOoO0.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(th);
        }
        return zOooo00o;
    }

    public final void OoooOoo() {
        Iterator<OooO00o<E>> it = this.OooOoO0.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            if (it.next().o0ooOO0()) {
                z = true;
            }
            z2 = true;
        }
        if (z || !z2) {
            o00O0O(this, null, null, 3, null);
        }
    }

    public final long Ooooo00() {
        Iterator<OooO00o<E>> it = this.OooOoO0.iterator();
        long jOooOoo = Long.MAX_VALUE;
        while (it.hasNext()) {
            jOooOoo = C0555Ek.OooOoo(jOooOoo, it.next().o0ooOOo());
        }
        return jOooOoo;
    }

    public final E Ooooo0o(long j) {
        return (E) this.OooOo[(int) (j % ((long) this.OooOo0O))];
    }

    public final int OooooO0() {
        return this.OooOo0O;
    }

    public final long OooooOO() {
        return this._head;
    }

    public final long Oooooo() {
        return this._tail;
    }

    public final void OoooooO(long j) {
        this._head = j;
    }

    public final void Ooooooo(int i) {
        this._size = i;
    }

    public final void o0OoOo0(long j) {
        this._tail = j;
    }

    public final void ooOO(OooO00o<E> oooO00o, OooO00o<E> oooO00o2) {
        AbstractC1137Vp abstractC1137VpO000oOoO;
        while (true) {
            ReentrantLock reentrantLock = this.OooOo0o;
            reentrantLock.lock();
            if (oooO00o != null) {
                try {
                    oooO00o.o0Oo0oo(Oooooo());
                    boolean zIsEmpty = this.OooOoO0.isEmpty();
                    this.OooOoO0.add(oooO00o);
                    if (!zIsEmpty) {
                        reentrantLock.unlock();
                        return;
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (oooO00o2 != null) {
                this.OooOoO0.remove(oooO00o2);
                if (OooooOO() != oooO00o2.o0ooOOo()) {
                    reentrantLock.unlock();
                    return;
                }
            }
            long jOoooo00 = Ooooo00();
            long jOooooo = Oooooo();
            long jOooooOO = OooooOO();
            long jOooOoo = C0555Ek.OooOoo(jOoooo00, jOooooo);
            if (jOooOoo <= jOooooOO) {
                reentrantLock.unlock();
                return;
            }
            int iOooooOo = OooooOo();
            while (true) {
                if (jOooooOO >= jOooOoo) {
                    reentrantLock.unlock();
                    return;
                }
                Object[] objArr = this.OooOo;
                int i = this.OooOo0O;
                objArr[(int) (jOooooOO % ((long) i))] = null;
                boolean z = iOooooOo >= i;
                jOooooOO++;
                OoooooO(jOooooOO);
                int i2 = iOooooOo - 1;
                Ooooooo(i2);
                if (z) {
                    while (true) {
                        abstractC1137VpO000oOoO = o000oOoO();
                        if (abstractC1137VpO000oOoO != null && !(abstractC1137VpO000oOoO instanceof C3082o0ooOO0O)) {
                            C4897ooooo0.OooOOO0(abstractC1137VpO000oOoO);
                            if (abstractC1137VpO000oOoO.o0000OOO(null) != null) {
                                break;
                            }
                        }
                    }
                }
                iOooooOo = i2;
            }
            this.OooOo[(int) (jOooooo % ((long) this.OooOo0O))] = abstractC1137VpO000oOoO.o0000OO0();
            Ooooooo(iOooooOo);
            o0OoOo0(jOooooo + 1);
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            abstractC1137VpO000oOoO.o0000O();
            OoooOoo();
            oooO00o = null;
            oooO00o2 = null;
        }
    }

    public static /* synthetic */ void Oooooo0() {
    }
}
