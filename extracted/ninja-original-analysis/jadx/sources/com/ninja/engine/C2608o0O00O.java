package com.ninja.engine;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.o0O00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2608o0O00O extends Iz {
    public static final long OooO;
    public static final int OooO0oo = 65536;
    public static final long OooOO0;

    @Nullable
    public static C2608o0O00O OooOO0O;

    @Nullable
    public C2608o0O00O OooO0o;
    public boolean OooO0o0;
    public long OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O$OooO00o */
    public class OooO00o implements InterfaceC5498xt {
        public final /* synthetic */ InterfaceC5498xt OooOOoo;

        public OooO00o(InterfaceC5498xt interfaceC5498xt) {
            this.OooOOoo = interfaceC5498xt;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public Iz OooO0oO() {
            return C2608o0O00O.this;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
                while (j2 < 65536) {
                    j2 += (long) (c0481Bp.OooO0OO - c0481Bp.OooO0O0);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    c0481Bp = c0481Bp.OooO0o;
                }
                C2608o0O00O.this.OooOOO();
                try {
                    try {
                        this.OooOOoo.OooOOO(c2794o0Oo0Oo, j2);
                        j -= j2;
                        C2608o0O00O.this.OooOOOo(true);
                    } catch (IOException e) {
                        throw C2608o0O00O.this.OooOOOO(e);
                    }
                } catch (Throwable th) {
                    C2608o0O00O.this.OooOOOo(false);
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C2608o0O00O.this.OooOOO();
            try {
                try {
                    this.OooOOoo.close();
                    C2608o0O00O.this.OooOOOo(true);
                } catch (IOException e) {
                    throw C2608o0O00O.this.OooOOOO(e);
                }
            } catch (Throwable th) {
                C2608o0O00O.this.OooOOOo(false);
                throw th;
            }
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
        public void flush() throws IOException {
            C2608o0O00O.this.OooOOO();
            try {
                try {
                    this.OooOOoo.flush();
                    C2608o0O00O.this.OooOOOo(true);
                } catch (IOException e) {
                    throw C2608o0O00O.this.OooOOOO(e);
                }
            } catch (Throwable th) {
                C2608o0O00O.this.OooOOOo(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.OooOOoo + C5333v7.OooO0Oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O$OooO0O0 */
    public class OooO0O0 implements InterfaceC1509du {
        public final /* synthetic */ InterfaceC1509du OooOOoo;

        public OooO0O0(InterfaceC1509du interfaceC1509du) {
            this.OooOOoo = interfaceC1509du;
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public Iz OooO0oO() {
            return C2608o0O00O.this;
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            C2608o0O00O.this.OooOOO();
            try {
                try {
                    long jOooo0 = this.OooOOoo.Oooo0(c2794o0Oo0Oo, j);
                    C2608o0O00O.this.OooOOOo(true);
                    return jOooo0;
                } catch (IOException e) {
                    throw C2608o0O00O.this.OooOOOO(e);
                }
            } catch (Throwable th) {
                C2608o0O00O.this.OooOOOo(false);
                throw th;
            }
        }

        @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C2608o0O00O.this.OooOOO();
            try {
                try {
                    this.OooOOoo.close();
                    C2608o0O00O.this.OooOOOo(true);
                } catch (IOException e) {
                    throw C2608o0O00O.this.OooOOOO(e);
                }
            } catch (Throwable th) {
                C2608o0O00O.this.OooOOOo(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.OooOOoo + C5333v7.OooO0Oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O$OooO0OO */
    public static final class OooO0OO extends Thread {
        public OooO0OO() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r1.OooOo0o();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                try {
                    synchronized (C2608o0O00O.class) {
                        try {
                            C2608o0O00O c2608o0O00OOooOO0o = C2608o0O00O.OooOO0o();
                            if (c2608o0O00OOooOO0o != null) {
                                if (c2608o0O00OOooOO0o == C2608o0O00O.OooOO0O) {
                                    C2608o0O00O.OooOO0O = null;
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        OooO = millis;
        OooOO0 = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    public static C2608o0O00O OooOO0o() throws InterruptedException {
        C2608o0O00O c2608o0O00O = OooOO0O.OooO0o;
        long jNanoTime = System.nanoTime();
        if (c2608o0O00O == null) {
            C2608o0O00O.class.wait(OooO);
            if (OooOO0O.OooO0o != null || System.nanoTime() - jNanoTime < OooOO0) {
                return null;
            }
            return OooOO0O;
        }
        long jOooOOoo = c2608o0O00O.OooOOoo(jNanoTime);
        if (jOooOOoo > 0) {
            long j = jOooOOoo / C3827oOoOO00o.OooO0o0;
            C2608o0O00O.class.wait(j, (int) (jOooOOoo - (C3827oOoOO00o.OooO0o0 * j)));
            return null;
        }
        OooOO0O.OooO0o = c2608o0O00O.OooO0o;
        c2608o0O00O.OooO0o = null;
        return c2608o0O00O;
    }

    public static synchronized boolean OooOOO0(C2608o0O00O c2608o0O00O) {
        C2608o0O00O c2608o0O00O2 = OooOO0O;
        while (c2608o0O00O2 != null) {
            C2608o0O00O c2608o0O00O3 = c2608o0O00O2.OooO0o;
            if (c2608o0O00O3 == c2608o0O00O) {
                c2608o0O00O2.OooO0o = c2608o0O00O.OooO0o;
                c2608o0O00O.OooO0o = null;
                return false;
            }
            c2608o0O00O2 = c2608o0O00O3;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x0019, B:12:0x0025, B:13:0x002e, B:18:0x003d, B:19:0x0043, B:21:0x0047, B:24:0x0050, B:25:0x0053, B:27:0x005d, B:17:0x0037, B:30:0x0064, B:31:0x0069), top: B:34:0x0003 }] */
    public static synchronized void OooOo00(C2608o0O00O c2608o0O00O, long j, boolean z) {
        C2608o0O00O c2608o0O00O2;
        C2608o0O00O c2608o0O00O3;
        try {
            if (OooOO0O == null) {
                OooOO0O = new C2608o0O00O();
                new OooO0OO().start();
            }
            long jNanoTime = System.nanoTime();
            if (j == 0 || !z) {
                if (j == 0) {
                    if (!z) {
                        throw new AssertionError();
                    }
                    c2608o0O00O.OooO0oO = c2608o0O00O.OooO0Oo();
                }
                long jOooOOoo = c2608o0O00O.OooOOoo(jNanoTime);
                c2608o0O00O2 = OooOO0O;
                while (true) {
                    c2608o0O00O3 = c2608o0O00O2.OooO0o;
                    if (c2608o0O00O3 != null || jOooOOoo < c2608o0O00O3.OooOOoo(jNanoTime)) {
                        break;
                        break;
                    }
                    c2608o0O00O2 = c2608o0O00O2.OooO0o;
                }
                c2608o0O00O.OooO0o = c2608o0O00O2.OooO0o;
                c2608o0O00O2.OooO0o = c2608o0O00O;
                if (c2608o0O00O2 == OooOO0O) {
                    C2608o0O00O.class.notify();
                }
            } else {
                j = Math.min(j, c2608o0O00O.OooO0Oo() - jNanoTime);
            }
            c2608o0O00O.OooO0oO = j + jNanoTime;
            long jOooOOoo2 = c2608o0O00O.OooOOoo(jNanoTime);
            c2608o0O00O2 = OooOO0O;
            while (true) {
                c2608o0O00O3 = c2608o0O00O2.OooO0o;
                if (c2608o0O00O3 != null) {
                    break;
                } else {
                    c2608o0O00O2 = c2608o0O00O2.OooO0o;
                }
            }
            c2608o0O00O.OooO0o = c2608o0O00O2.OooO0o;
            c2608o0O00O2.OooO0o = c2608o0O00O;
            if (c2608o0O00O2 == OooOO0O) {
                C2608o0O00O.class.notify();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void OooOOO() {
        if (this.OooO0o0) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jOooOO0 = OooOO0();
        boolean zOooO0o = OooO0o();
        if (jOooOO0 != 0 || zOooO0o) {
            this.OooO0o0 = true;
            OooOo00(this, jOooOO0, zOooO0o);
        }
    }

    public final IOException OooOOOO(IOException iOException) throws IOException {
        return !OooOOo0() ? iOException : OooOOo(iOException);
    }

    public final void OooOOOo(boolean z) throws IOException {
        if (OooOOo0() && z) {
            throw OooOOo(null);
        }
    }

    public IOException OooOOo(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final boolean OooOOo0() {
        if (!this.OooO0o0) {
            return false;
        }
        this.OooO0o0 = false;
        return OooOOO0(this);
    }

    public final long OooOOoo(long j) {
        return this.OooO0oO - j;
    }

    public final InterfaceC5498xt OooOo0(InterfaceC5498xt interfaceC5498xt) {
        return new OooO00o(interfaceC5498xt);
    }

    public final InterfaceC1509du OooOo0O(InterfaceC1509du interfaceC1509du) {
        return new OooO0O0(interfaceC1509du);
    }

    public void OooOo0o() {
    }
}
