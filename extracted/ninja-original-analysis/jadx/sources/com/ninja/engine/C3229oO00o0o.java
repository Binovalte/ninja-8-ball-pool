package com.ninja.engine;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3229oO00o0o<E> extends AbstractC0878OooOo00<E> {

    @InterfaceC1993ka
    public final ReentrantLock OooOo0O;

    @InterfaceC0687Ja
    public Object OooOo0o;

    public C3229oO00o0o(@InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        super(interfaceC4234oo0OO00);
        this.OooOo0O = new ReentrantLock();
        this.OooOo0o = C0877OooOo0.OooO0OO;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public String OooOOO() {
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            return "(value=" + this.OooOo0o + ')';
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
        return false;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0O0(E e) {
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            if (this.OooOo0o == C0877OooOo0.OooO0OO) {
                while (true) {
                    InterfaceC1152Wk<E> interfaceC1152WkOoooOO0 = OoooOO0();
                    if (interfaceC1152WkOoooOO0 == null) {
                        break;
                    }
                    if (interfaceC1152WkOoooOO0 instanceof C3082o0ooOO0O) {
                        reentrantLock.unlock();
                        return interfaceC1152WkOoooOO0;
                    }
                    C4897ooooo0.OooOOO0(interfaceC1152WkOoooOO0);
                    if (interfaceC1152WkOoooOO0.OoooOoO(e, null) != null) {
                        C1736hE c1736hE = C1736hE.OooO00o;
                        reentrantLock.unlock();
                        interfaceC1152WkOoooOO0.OoooOoo(e);
                        return interfaceC1152WkOoooOO0.OooOo();
                    }
                }
            }
            C1266aE c1266aEO0ooOO0 = o0ooOO0(e);
            if (c1266aEO0ooOO0 != null) {
                throw c1266aEO0ooOO0;
            }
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
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo != null) {
                reentrantLock.unlock();
                return c3082o0ooOO0OOooOOo;
            }
            if (this.OooOo0o == C0877OooOo0.OooO0OO) {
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
                            reentrantLock.unlock();
                            return objOooOO0o;
                        }
                    } else {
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
            if (!interfaceC0787Mp.OooOooo()) {
                Object objOooO0Oo = C0934Op.OooO0Oo();
                reentrantLock.unlock();
                return objOooO0Oo;
            }
            C1266aE c1266aEO0ooOO0 = o0ooOO0(e);
            if (c1266aEO0ooOO0 != null) {
                throw c1266aEO0ooOO0;
            }
            C1514dx c1514dx = C0877OooOo0.OooO0Oo;
            reentrantLock.unlock();
            return c1514dx;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public boolean OooooOO(@InterfaceC1993ka AbstractC1103Uk<? super E> abstractC1103Uk) {
        ReentrantLock reentrantLock = this.OooOo0O;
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
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            return this.OooOo0o == C0877OooOo0.OooO0OO;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00, com.ninja.engine.InterfaceC1132Vk
    public boolean isEmpty() {
        ReentrantLock reentrantLock = this.OooOo0O;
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
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            Object obj = this.OooOo0o;
            C1514dx c1514dx = C0877OooOo0.OooO0OO;
            if (obj != c1514dx) {
                this.OooOo0o = c1514dx;
                C1736hE c1736hE = C1736hE.OooO00o;
                return obj;
            }
            Object objOooOOo = OooOOo();
            if (objOooOOo == null) {
                objOooOOo = C0877OooOo0.OooO0o;
            }
            return objOooOOo;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    @InterfaceC0687Ja
    public Object o00o0O(@InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            Object obj = this.OooOo0o;
            C1514dx c1514dx = C0877OooOo0.OooO0OO;
            if (obj == c1514dx) {
                Object objOooOOo = OooOOo();
                if (objOooOOo == null) {
                    objOooOOo = C0877OooOo0.OooO0o;
                }
                return objOooOOo;
            }
            if (!interfaceC0787Mp.OooOooo()) {
                return C0934Op.OooO0Oo();
            }
            Object obj2 = this.OooOo0o;
            this.OooOo0o = c1514dx;
            C1736hE c1736hE = C1736hE.OooO00o;
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public void o0OoOo0(boolean z) {
        ReentrantLock reentrantLock = this.OooOo0O;
        reentrantLock.lock();
        try {
            C1266aE c1266aEO0ooOO0 = o0ooOO0(C0877OooOo0.OooO0OO);
            C1736hE c1736hE = C1736hE.OooO00o;
            reentrantLock.unlock();
            super.o0OoOo0(z);
            if (c1266aEO0ooOO0 != null) {
                throw c1266aEO0ooOO0;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final C1266aE o0ooOO0(Object obj) {
        InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00;
        Object obj2 = this.OooOo0o;
        C1266aE c1266aEOooO0Oo = null;
        if (obj2 != C0877OooOo0.OooO0OO && (interfaceC4234oo0OO00 = this.OooOOoo) != null) {
            c1266aEOooO0Oo = C1562ec.OooO0Oo(interfaceC4234oo0OO00, obj2, null, 2, null);
        }
        this.OooOo0o = obj;
        return c1266aEOooO0Oo;
    }
}
