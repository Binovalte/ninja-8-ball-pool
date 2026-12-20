package com.ninja.engine;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class oOO00OO0 extends AbstractC3824oOoOO000 implements Runnable {

    @InterfaceC1993ka
    public static final oOO00OO0 OooOoO;

    @InterfaceC1993ka
    public static final String OooOoOO = "kotlinx.coroutines.DefaultExecutor";
    public static final long OooOoo;
    public static final long OooOoo0 = 1000;
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 3;
    public static final int Oooo00o = 4;

    @InterfaceC0687Ja
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        oOO00OO0 ooo00oo0 = new oOO00OO0();
        OooOoO = ooo00oo0;
        AbstractC3818oOoO.o0000oo0(ooo00oo0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        OooOoo = timeUnit.toNanos(l.longValue());
    }

    @Override // com.ninja.engine.AbstractC3823oOoOO00
    @InterfaceC1993ka
    public Thread o000O0O() {
        Thread thread = _thread;
        return thread == null ? o000OOo0() : thread;
    }

    @Override // com.ninja.engine.AbstractC3824oOoOO000
    public void o000OO0O(@InterfaceC1993ka Runnable runnable) {
        if (o000Oo0O()) {
            o000OoOo();
        }
        super.o000OO0O(runnable);
    }

    public final synchronized void o000OOO() {
        if (o000Oo0o()) {
            debugStatus = 3;
            o000O0oO();
            notifyAll();
        }
    }

    public final synchronized Thread o000OOo0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, OooOoOO);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final synchronized void o000OOoO() {
        debugStatus = 0;
        o000OOo0();
        while (debugStatus == 0) {
            wait();
        }
    }

    public final boolean o000Oo() {
        return _thread != null;
    }

    @Override // com.ninja.engine.AbstractC3823oOoOO00
    public void o000Oo0(long j, @InterfaceC1993ka AbstractC3824oOoOO000.OooO0OO oooO0OO) {
        o000OoOo();
    }

    public final boolean o000Oo0O() {
        return debugStatus == 4;
    }

    public final boolean o000Oo0o() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    public final synchronized boolean o000OoOO() {
        if (o000Oo0o()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    public final void o000OoOo() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void o000Ooo0(long j) {
        C1736hE c1736hE;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            if (!o000Oo0o()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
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
                if (jCurrentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                } else {
                    wait(j);
                }
            }
            debugStatus = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.AbstractC3824oOoOO000, com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return o000OO00(j, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO0000ooO;
        C1736hE c1736hE;
        Zy.OooO00o.OooO0Oo(this);
        AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O0 = C0912OoooO.OooO0O0();
        if (abstractC0915OoooO0OOooO0O0 != null) {
            abstractC0915OoooO0OOooO0O0.OooO0Oo();
        }
        try {
            if (!o000OoOO()) {
                if (zO0000ooO) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jO000OoO = o000OoO();
                if (jO000OoO == Long.MAX_VALUE) {
                    AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O1 = C0912OoooO.OooO0O0();
                    long jOooO0O0 = abstractC0915OoooO0OOooO0O1 != null ? abstractC0915OoooO0OOooO0O1.OooO0O0() : System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = OooOoo + jOooO0O0;
                    }
                    long j2 = j - jOooO0O0;
                    if (j2 <= 0) {
                        if (zO0000ooO) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jO000OoO = C0555Ek.OooOoo(jO000OoO, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jO000OoO > 0) {
                    if (o000Oo0o()) {
                        if (zO0000ooO) {
                            return;
                        } else {
                            return;
                        }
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
                }
            }
        } finally {
            _thread = null;
            o000OOO();
            AbstractC0915OoooO0O abstractC0915OoooO0OOooO0O3 = C0912OoooO.OooO0O0();
            if (abstractC0915OoooO0OOooO0O3 != null) {
                abstractC0915OoooO0OOooO0O3.OooO0oo();
            }
            if (!o0000ooO()) {
                o000O0O();
            }
        }
    }

    @Override // com.ninja.engine.AbstractC3824oOoOO000, com.ninja.engine.AbstractC3818oOoO
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public static /* synthetic */ void o000Oo00() {
    }
}
