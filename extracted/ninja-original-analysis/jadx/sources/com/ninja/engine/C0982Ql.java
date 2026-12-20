package com.ninja.engine;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.ninja.engine.Ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0982Ql<R> implements InterfaceFutureC4263oo0Oo00<R>, InterfaceC1008Rl<R> {
    public static final OooO00o OooOoo = new OooO00o();
    public final int OooOOoo;

    @InterfaceC4385oo0ooo("this")
    @InterfaceC0711Ka
    public InterfaceC0751Ll OooOo;
    public final boolean OooOo0;
    public final int OooOo00;
    public final OooO00o OooOo0O;

    @InterfaceC4385oo0ooo("this")
    @InterfaceC0711Ka
    public R OooOo0o;

    @InterfaceC4385oo0ooo("this")
    public boolean OooOoO;

    @InterfaceC4385oo0ooo("this")
    public boolean OooOoO0;

    @InterfaceC4385oo0ooo("this")
    public boolean OooOoOO;

    @InterfaceC4385oo0ooo("this")
    @InterfaceC0711Ka
    public C4316oo0o0OO0 OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.Ql$OooO00o */
    @PH
    public static class OooO00o {
        public void OooO00o(Object obj) {
            obj.notifyAll();
        }

        public void OooO0O0(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public C0982Ql(int i, int i2) {
        this(i, i2, true, OooOoo);
    }

    @Override // com.ninja.engine.InterfaceC1008Rl
    public synchronized boolean OooO00o(@InterfaceC0711Ka C4316oo0o0OO0 c4316oo0o0OO0, Object obj, @InterfaceC1485da Nx<R> nx, boolean z) {
        this.OooOoOO = true;
        this.OooOoo0 = c4316oo0o0OO0;
        this.OooOo0O.OooO00o(this);
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1008Rl
    public synchronized boolean OooO0Oo(@InterfaceC1485da R r, @InterfaceC1485da Object obj, Nx<R> nx, @InterfaceC1485da EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        this.OooOoO = true;
        this.OooOo0o = r;
        this.OooOo0O.OooO00o(this);
        return false;
    }

    public final synchronized R OooO0o0(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.OooOo0 && !isDone()) {
                C1465dF.OooO00o();
            }
            if (this.OooOoO0) {
                throw new CancellationException();
            }
            if (this.OooOoOO) {
                throw new ExecutionException(this.OooOoo0);
            }
            if (this.OooOoO) {
                return this.OooOo0o;
            }
            if (l == null) {
                this.OooOo0O.OooO0O0(this, 0L);
            } else if (l.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.OooOo0O.OooO0O0(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.OooOoOO) {
                throw new ExecutionException(this.OooOoo0);
            }
            if (this.OooOoO0) {
                throw new CancellationException();
            }
            if (!this.OooOoO) {
                throw new TimeoutException();
            }
            return this.OooOo0o;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.Nx
    public synchronized void OooOO0O(@InterfaceC1485da R r, @InterfaceC0711Ka InterfaceC1733hB<? super R> interfaceC1733hB) {
    }

    @Override // com.ninja.engine.Nx
    public synchronized void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
    }

    @Override // com.ninja.engine.Nx
    public synchronized void OooOOOO(@InterfaceC0711Ka InterfaceC0751Ll interfaceC0751Ll) {
        this.OooOo = interfaceC0751Ll;
    }

    @Override // com.ninja.engine.Nx
    public void OooOOo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        interfaceC0531Dt.OooO0o0(this.OooOOoo, this.OooOo00);
    }

    @Override // com.ninja.engine.Nx
    @InterfaceC0711Ka
    public synchronized InterfaceC0751Ll OooOOoo() {
        return this.OooOo;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.OooOoO0 = true;
                this.OooOo0O.OooO00o(this);
                InterfaceC0751Ll interfaceC0751Ll = null;
                if (z) {
                    InterfaceC0751Ll interfaceC0751Ll2 = this.OooOo;
                    this.OooOo = null;
                    interfaceC0751Ll = interfaceC0751Ll2;
                }
                if (interfaceC0751Ll != null) {
                    interfaceC0751Ll.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return OooO0o0(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.OooOoO0;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.OooOoO0 || this.OooOoO || this.OooOoOO;
    }

    public String toString() {
        InterfaceC0751Ll interfaceC0751Ll;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC0751Ll = null;
                if (this.OooOoO0) {
                    str = "CANCELLED";
                } else if (this.OooOoOO) {
                    str = "FAILURE";
                } else if (this.OooOoO) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC0751Ll = this.OooOo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC0751Ll == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC0751Ll + "]]";
    }

    public C0982Ql(int i, int i2, boolean z, OooO00o oooO00o) {
        this.OooOOoo = i;
        this.OooOo00 = i2;
        this.OooOo0 = z;
        this.OooOo0O = oooO00o;
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @InterfaceC1485da TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return OooO0o0(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooO0O0() {
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOO0() {
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOOO0() {
    }

    @Override // com.ninja.engine.Nx
    public void OooO0oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
    }

    @Override // com.ninja.engine.Nx
    public void OooOOo0(@InterfaceC0711Ka Drawable drawable) {
    }

    @Override // com.ninja.engine.Nx
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
    }
}
