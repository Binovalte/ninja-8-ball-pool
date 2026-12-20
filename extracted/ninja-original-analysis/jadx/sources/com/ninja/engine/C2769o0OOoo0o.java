package com.ninja.engine;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2769o0OOoo0o<T> extends AbstractC0884OooOo0o<T> {

    @InterfaceC1993ka
    public final Thread OooOo0;

    @InterfaceC0687Ja
    public final AbstractC3818oOoO OooOo0O;

    public C2769o0OOoo0o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Thread thread, @InterfaceC0687Ja AbstractC3818oOoO abstractC3818oOoO) {
        super(interfaceC3333oO0OoO, true, true);
        this.OooOo0 = thread;
        this.OooOo0O = abstractC3818oOoO;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void OoooooO(@InterfaceC0687Ja Object obj) {
        C1736hE c1736hE;
        if (C4897ooooo0.OooO0oO(Thread.currentThread(), this.OooOo0)) {
            return;
        }
        Thread thread = this.OooOo0;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0oO(thread);
            c1736hE = C1736hE.OooO00o;
        } else {
            c1736hE = null;
        }
        if (c1736hE == null) {
            LockSupport.unpark(thread);
        }
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public boolean o0000Oo0() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T o000Oo0o() throws Throwable {
        C1736hE c1736hE;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0Oo();
        }
        try {
            AbstractC3818oOoO abstractC3818oOoO = this.OooOo0O;
            if (abstractC3818oOoO != null) {
                AbstractC3818oOoO.o0000oo0(abstractC3818oOoO, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC3818oOoO abstractC3818oOoO2 = this.OooOo0O;
                    long jO000OoO = abstractC3818oOoO2 != null ? abstractC3818oOoO2.o000OoO() : Long.MAX_VALUE;
                    if (OooOOO0()) {
                        AbstractC3818oOoO abstractC3818oOoO3 = this.OooOo0O;
                        if (abstractC3818oOoO3 != null) {
                            AbstractC3818oOoO.o0000o0o(abstractC3818oOoO3, false, 1, null);
                        }
                        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O1 = C0912OoooO.OooO0O0();
                        if (abstractC0915OoooO0OOooO0O1 != null) {
                            abstractC0915OoooO0OOooO0O1.OooO0oo();
                        }
                        T t = (T) C4782oooOOO0o.OooOOOO(o0000O0O());
                        C3790oOo00Oo0 c3790oOo00Oo0 = t instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) t : null;
                        if (c3790oOo00Oo0 == null) {
                            return t;
                        }
                        throw c3790oOo00Oo0.OooO00o;
                    }
                    AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O2 = C0912OoooO.OooO0O0();
                    if (abstractC0915OoooO0OOooO0O2 != null) {
                        abstractC0915OoooO0OOooO0O2.OooO0OO(this, jO000OoO);
                        c1736hE = C1736hE.OooO00o;
                    } else {
                        c1736hE = null;
                    }
                    if (c1736hE == null) {
                        LockSupport.parkNanos(this, jO000OoO);
                    }
                } catch (Throwable th) {
                    AbstractC3818oOoO abstractC3818oOoO4 = this.OooOo0O;
                    if (abstractC3818oOoO4 != null) {
                        AbstractC3818oOoO.o0000o0o(abstractC3818oOoO4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            ooOO(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O3 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O3 != null) {
                abstractC0915OoooO0OOooO0O3.OooO0oo();
            }
            throw th2;
        }
    }
}
