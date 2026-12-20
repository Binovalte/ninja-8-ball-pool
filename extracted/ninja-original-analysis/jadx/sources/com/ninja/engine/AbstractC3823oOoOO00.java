package com.ninja.engine;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.ninja.engine.oOoOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3823oOoOO00 extends AbstractC3818oOoO {
    public final void o000O00() {
        C1736hE c1736hE;
        Thread threadO000O0O = o000O0O();
        if (Thread.currentThread() != threadO000O0O) {
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O0 != null) {
                abstractC0915OoooO0OOooO0O0.OooO0oO(threadO000O0O);
                c1736hE = C1736hE.OooO00o;
            } else {
                c1736hE = null;
            }
            if (c1736hE == null) {
                LockSupport.unpark(threadO000O0O);
            }
        }
    }

    @InterfaceC1993ka
    public abstract Thread o000O0O();

    public void o000Oo0(long j, @InterfaceC1993ka AbstractC3824oOoOO000.OooO0OO oooO0OO) {
        oOO00OO0.OooOoO.o000O0oo(j, oooO0OO);
    }
}
