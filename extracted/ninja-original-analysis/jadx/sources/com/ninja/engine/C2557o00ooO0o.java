package com.ninja.engine;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.ninja.engine.o00ooO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2557o00ooO0o<E> extends AbstractC0878OooOo00<E> {

    @InterfaceC1993ka
    public final ReentrantLock OooOo;
    public final int OooOo0O;

    @InterfaceC1993ka
    public final EnumC2803o0Oo0oOo OooOo0o;
    public int OooOoO;

    @InterfaceC1993ka
    public Object[] OooOoO0;

    @InterfaceC1993ka
    private volatile /* synthetic */ int size;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooO0o$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC2803o0Oo0oOo.values().length];
            iArr[EnumC2803o0Oo0oOo.SUSPEND.ordinal()] = 1;
            iArr[EnumC2803o0Oo0oOo.DROP_LATEST.ordinal()] = 2;
            iArr[EnumC2803o0Oo0oOo.DROP_OLDEST.ordinal()] = 3;
            OooO00o = iArr;
        }
    }

    public C2557o00ooO0o(int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        super(interfaceC4234oo0OO00);
        this.OooOo0O = i;
        this.OooOo0o = enumC2803o0Oo0oOo;
        if (i < 1) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i + " was specified").toString());
        }
        this.OooOo = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i, 8)];
        C2602o0O000o0.o000o00O(objArr, C0877OooOo0.OooO0OO, 0, 0, 6, null);
        this.OooOoO0 = objArr;
        this.size = 0;
    }

    private final void o0ooOOo(int i) {
        Object[] objArr = this.OooOoO0;
        if (i >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.OooOo0O);
            Object[] objArr2 = new Object[iMin];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.OooOoO0;
                objArr2[i2] = objArr3[(this.OooOoO + i2) % objArr3.length];
            }
            C2602o0O000o0.o000Oo0o(objArr2, C0877OooOo0.OooO0OO, i, iMin);
            this.OooOoO0 = objArr2;
            this.OooOoO = 0;
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00, com.ninja.engine.InterfaceC1132Vk
    public boolean OooO0oO() {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            return super.OooO0oO();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public String OooOOO() {
        return "(buffer:capacity=" + this.OooOo0O + ",size=" + this.size + ')';
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC0687Ja
    public Object OooOOO0(@InterfaceC1993ka AbstractC1137Vp abstractC1137Vp) {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            return super.OooOOO0(abstractC1137Vp);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public final boolean OooOooo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public final boolean Oooo000() {
        return this.size == this.OooOo0O && this.OooOo0o == EnumC2803o0Oo0oOo.SUSPEND;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0O0(E e) {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            int i = this.size;
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            C1514dx c1514dxO0ooOoO = o0ooOoO(i);
            if (c1514dxO0ooOoO != null) {
                reentrantLock.unlock();
                return c1514dxO0ooOoO;
            }
            if (i == 0) {
                while (true) {
                    InterfaceC1152Wk<E> interfaceC1152WkOoooOO0 = OoooOO0();
                    if (interfaceC1152WkOoooOO0 == null) {
                        break;
                    }
                    if (interfaceC1152WkOoooOO0 instanceof C3082o0ooOO0O) {
                        this.size = i;
                        reentrantLock.unlock();
                        return interfaceC1152WkOoooOO0;
                    }
                    C4897ooooo0.OooOOO0(interfaceC1152WkOoooOO0);
                    if (interfaceC1152WkOoooOO0.OoooOoO(e, null) != null) {
                        this.size = i;
                        C1736hE c1736hE = C1736hE.OooO00o;
                        reentrantLock.unlock();
                        interfaceC1152WkOoooOO0.OoooOoo(e);
                        return interfaceC1152WkOoooOO0.OooOo();
                    }
                }
            }
            o0ooOO0(i, e);
            C1514dx c1514dx = C0877OooOo0.OooO0Oo;
            reentrantLock.unlock();
            return c1514dx;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0OO(E e, @InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            int i = this.size;
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            C1514dx c1514dxO0ooOoO = o0ooOoO(i);
            if (c1514dxO0ooOoO != null) {
                reentrantLock.unlock();
                return c1514dxO0ooOoO;
            }
            if (i == 0) {
                while (true) {
                    AbstractC0908Oooo0oO.C0909OooO0Oo<E> c0909OooO0OoOooOO0o = OooOO0o(e);
                    Object objOooOO0o = interfaceC0787Mp.OooOO0o(c0909OooO0OoOooOO0o);
                    if (objOooOO0o != null) {
                        if (objOooOO0o == C0877OooOo0.OooO0o0) {
                            break;
                        }
                        if (objOooOO0o != C2954o0oO0Ooo.OooO0O0) {
                            if (objOooOO0o != C0934Op.OooO0Oo() && !(objOooOO0o instanceof C3082o0ooOO0O)) {
                                throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + objOooOO0o).toString());
                            }
                            this.size = i;
                            reentrantLock.unlock();
                            return objOooOO0o;
                        }
                    } else {
                        this.size = i;
                        InterfaceC1152Wk<? super E> interfaceC1152WkOooOOOO = c0909OooO0OoOooOO0o.OooOOOO();
                        C1736hE c1736hE = C1736hE.OooO00o;
                        reentrantLock.unlock();
                        C4897ooooo0.OooOOO0(interfaceC1152WkOooOOOO);
                        InterfaceC1152Wk<? super E> interfaceC1152Wk = interfaceC1152WkOooOOOO;
                        interfaceC1152Wk.OoooOoo(e);
                        return interfaceC1152Wk.OooOo();
                    }
                }
            }
            if (interfaceC0787Mp.OooOooo()) {
                o0ooOO0(i, e);
                C1514dx c1514dx = C0877OooOo0.OooO0Oo;
                reentrantLock.unlock();
                return c1514dx;
            }
            this.size = i;
            Object objOooO0Oo = C0934Op.OooO0Oo();
            reentrantLock.unlock();
            return objOooO0Oo;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public boolean OooooOO(@InterfaceC1993ka AbstractC1103Uk<? super E> abstractC1103Uk) {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            return super.OooooOO(abstractC1103Uk);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public final boolean Oooooo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public final boolean OoooooO() {
        return this.size == 0;
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00, com.ninja.engine.InterfaceC1132Vk
    public boolean isEmpty() {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            return Ooooooo();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    @InterfaceC0687Ja
    public Object o00Ooo() {
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objOooOOo = OooOOo();
                if (objOooOOo == null) {
                    objOooOOo = C0877OooOo0.OooO0o;
                }
                reentrantLock.unlock();
                return objOooOOo;
            }
            Object[] objArr = this.OooOoO0;
            int i2 = this.OooOoO;
            Object obj = objArr[i2];
            AbstractC1137Vp abstractC1137Vp = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objO0000OO0 = C0877OooOo0.OooO0o;
            boolean z = false;
            if (i == this.OooOo0O) {
                AbstractC1137Vp abstractC1137Vp2 = null;
                while (true) {
                    AbstractC1137Vp abstractC1137VpO000oOoO = o000oOoO();
                    if (abstractC1137VpO000oOoO == null) {
                        abstractC1137Vp = abstractC1137Vp2;
                        break;
                    }
                    C4897ooooo0.OooOOO0(abstractC1137VpO000oOoO);
                    if (abstractC1137VpO000oOoO.o0000OOO(null) != null) {
                        objO0000OO0 = abstractC1137VpO000oOoO.o0000OO0();
                        abstractC1137Vp = abstractC1137VpO000oOoO;
                        z = true;
                        break;
                    }
                    abstractC1137VpO000oOoO.o0000OOo();
                    abstractC1137Vp2 = abstractC1137VpO000oOoO;
                }
            }
            if (objO0000OO0 != C0877OooOo0.OooO0o && !(objO0000OO0 instanceof C3082o0ooOO0O)) {
                this.size = i;
                Object[] objArr2 = this.OooOoO0;
                objArr2[(this.OooOoO + i) % objArr2.length] = objO0000OO0;
            }
            this.OooOoO = (this.OooOoO + 1) % this.OooOoO0.length;
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            if (z) {
                C4897ooooo0.OooOOO0(abstractC1137Vp);
                abstractC1137Vp.o0000O();
            }
            return obj;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    @InterfaceC0687Ja
    public Object o00o0O(@InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        boolean z;
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objOooOOo = OooOOo();
                if (objOooOOo == null) {
                    objOooOOo = C0877OooOo0.OooO0o;
                }
                reentrantLock.unlock();
                return objOooOOo;
            }
            Object[] objArr = this.OooOoO0;
            int i2 = this.OooOoO;
            Object obj = objArr[i2];
            Object objOooOOOO = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objO0000OO0 = C0877OooOo0.OooO0o;
            if (i == this.OooOo0O) {
                while (true) {
                    AbstractC0878OooOo00.C0881OooO0oO<E> c0881OooO0oOOoooo0o = Ooooo0o();
                    Object objOooOO0o = interfaceC0787Mp.OooOO0o(c0881OooO0oOOoooo0o);
                    if (objOooOO0o == null) {
                        objOooOOOO = c0881OooO0oOOoooo0o.OooOOOO();
                        C4897ooooo0.OooOOO0(objOooOOOO);
                        objO0000OO0 = ((AbstractC1137Vp) objOooOOOO).o0000OO0();
                    } else if (objOooOO0o == C0877OooOo0.OooO0o) {
                        z = false;
                    } else if (objOooOO0o != C2954o0oO0Ooo.OooO0O0) {
                        if (objOooOO0o == C0934Op.OooO0Oo()) {
                            this.size = i;
                            this.OooOoO0[this.OooOoO] = obj;
                            reentrantLock.unlock();
                            return objOooOO0o;
                        }
                        if (!(objOooOO0o instanceof C3082o0ooOO0O)) {
                            throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + objOooOO0o).toString());
                        }
                        objO0000OO0 = objOooOO0o;
                        objOooOOOO = objO0000OO0;
                    }
                    z = true;
                }
            } else {
                z = false;
            }
            if (objO0000OO0 != C0877OooOo0.OooO0o && !(objO0000OO0 instanceof C3082o0ooOO0O)) {
                this.size = i;
                Object[] objArr2 = this.OooOoO0;
                objArr2[(this.OooOoO + i) % objArr2.length] = objO0000OO0;
            } else if (!interfaceC0787Mp.OooOooo()) {
                this.size = i;
                this.OooOoO0[this.OooOoO] = obj;
                Object objOooO0Oo = C0934Op.OooO0Oo();
                reentrantLock.unlock();
                return objOooO0Oo;
            }
            this.OooOoO = (this.OooOoO + 1) % this.OooOoO0.length;
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            if (z) {
                C4897ooooo0.OooOOO0(objOooOOOO);
                ((AbstractC1137Vp) objOooOOOO).o0000O();
            }
            return obj;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public void o0OoOo0(boolean z) {
        InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOOoo;
        ReentrantLock reentrantLock = this.OooOo;
        reentrantLock.lock();
        try {
            int i = this.size;
            C1266aE c1266aEOooO0OO = null;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = this.OooOoO0[this.OooOoO];
                if (interfaceC4234oo0OO00 != null && obj != C0877OooOo0.OooO0OO) {
                    c1266aEOooO0OO = C1562ec.OooO0OO(interfaceC4234oo0OO00, obj, c1266aEOooO0OO);
                }
                Object[] objArr = this.OooOoO0;
                int i3 = this.OooOoO;
                objArr[i3] = C0877OooOo0.OooO0OO;
                this.OooOoO = (i3 + 1) % objArr.length;
            }
            this.size = 0;
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            super.o0OoOo0(z);
            if (c1266aEOooO0OO != null) {
                throw c1266aEOooO0OO;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void o0ooOO0(int i, E e) {
        if (i < this.OooOo0O) {
            o0ooOOo(i);
            Object[] objArr = this.OooOoO0;
            objArr[(this.OooOoO + i) % objArr.length] = e;
        } else {
            Object[] objArr2 = this.OooOoO0;
            int i2 = this.OooOoO;
            objArr2[i2 % objArr2.length] = null;
            objArr2[(i + i2) % objArr2.length] = e;
            this.OooOoO = (i2 + 1) % objArr2.length;
        }
    }

    public final C1514dx o0ooOoO(int i) {
        if (i < this.OooOo0O) {
            this.size = i + 1;
            return null;
        }
        int i2 = OooO00o.OooO00o[this.OooOo0o.ordinal()];
        if (i2 == 1) {
            return C0877OooOo0.OooO0o0;
        }
        if (i2 == 2) {
            return C0877OooOo0.OooO0Oo;
        }
        if (i2 == 3) {
            return null;
        }
        throw new Y9();
    }
}
