package com.ninja.engine;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Iz {
    public static final Iz OooO0Oo = new OooO00o();
    public boolean OooO00o;
    public long OooO0O0;
    public long OooO0OO;

    public static long OooO0oO(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        return (j2 != 0 && j >= j2) ? j2 : j;
    }

    public Iz OooO(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.OooO0OO = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    public Iz OooO00o() {
        this.OooO00o = false;
        return this;
    }

    public Iz OooO0O0() {
        this.OooO0OO = 0L;
        return this;
    }

    public final Iz OooO0OO(long j, TimeUnit timeUnit) {
        if (j > 0) {
            if (timeUnit != null) {
                return OooO0o0(System.nanoTime() + timeUnit.toNanos(j));
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException("duration <= 0: " + j);
    }

    public long OooO0Oo() {
        if (this.OooO00o) {
            return this.OooO0O0;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean OooO0o() {
        return this.OooO00o;
    }

    public Iz OooO0o0(long j) {
        this.OooO00o = true;
        this.OooO0O0 = j;
        return this;
    }

    public void OooO0oo() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.OooO00o && this.OooO0O0 - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long OooOO0() {
        return this.OooO0OO;
    }

    public final void OooOO0O(Object obj) throws InterruptedIOException {
        try {
            boolean zOooO0o = OooO0o();
            long jOooOO0 = OooOO0();
            long jNanoTime = 0;
            if (!zOooO0o && jOooOO0 == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zOooO0o && jOooOO0 != 0) {
                jOooOO0 = Math.min(jOooOO0, OooO0Oo() - jNanoTime2);
            } else if (zOooO0o) {
                jOooOO0 = OooO0Oo() - jNanoTime2;
            }
            if (jOooOO0 > 0) {
                long j = jOooOO0 / C3827oOoOO00o.OooO0o0;
                Long.signum(j);
                obj.wait(j, (int) (jOooOO0 - (C3827oOoOO00o.OooO0o0 * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jOooOO0) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public class OooO00o extends Iz {
        @Override // com.ninja.engine.Iz
        public Iz OooO0o0(long j) {
            return this;
        }

        @Override // com.ninja.engine.Iz
        public Iz OooO(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.ninja.engine.Iz
        public void OooO0oo() throws IOException {
        }
    }
}
