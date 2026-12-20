package com.ninja.engine;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.ninja.engine.OoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0912OoooO {

    @InterfaceC0687Ja
    public static AbstractC0915OoooO0O OooO00o;

    @InterfaceC4629ooOoO0
    public static final void OooO(Thread thread) {
        C1736hE c1736hE;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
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

    @InterfaceC4629ooOoO0
    public static final long OooO00o() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        return abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO00o() : System.currentTimeMillis();
    }

    @InterfaceC0687Ja
    public static final AbstractC0915OoooO0O OooO0O0() {
        return OooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final long OooO0OO() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        return abstractC0915OoooO0OOooO0O0 != null ? abstractC0915OoooO0OOooO0O0.OooO0O0() : System.nanoTime();
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0Oo(Object obj, long j) {
        C1736hE c1736hE;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0OO(obj, j);
            c1736hE = C1736hE.OooO00o;
        } else {
            c1736hE = null;
        }
        if (c1736hE == null) {
            LockSupport.parkNanos(obj, j);
        }
    }

    public static final void OooO0o(@InterfaceC0687Ja AbstractC0915OoooO0O abstractC0915OoooO0O) {
        OooO00o = abstractC0915OoooO0O;
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0o0() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0Oo();
        }
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oO() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0o0();
        }
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oo() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0o();
        }
    }

    @InterfaceC4629ooOoO0
    public static final void OooOO0() {
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0oo();
        }
    }

    @InterfaceC4629ooOoO0
    public static final Runnable OooOO0O(Runnable runnable) {
        Runnable runnableOooO;
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = OooO0O0();
        return (abstractC0915OoooO0OOooO0O0 == null || (runnableOooO = abstractC0915OoooO0OOooO0O0.OooO(runnable)) == null) ? runnable : runnableOooO;
    }
}
