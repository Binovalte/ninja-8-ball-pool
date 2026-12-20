package com.ninja.engine;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.ninja.engine.oOoOo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public class C3873oOoOo0O0 extends AbstractC3848oOoOOOoO {
    public final long OooOo;
    public final int OooOo0O;
    public final int OooOo0o;

    @InterfaceC1993ka
    public ExecutorC3363oO0o000o OooOoO;

    @InterfaceC1993ka
    public final String OooOoO0;

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility for Ktor 1.0-beta")
    public /* synthetic */ C3873oOoOo0O0(int i, int i2) {
        this(i, i2, C1443cy.OooO0o0, null, 8, null);
    }

    public static /* synthetic */ AbstractC3343oO0Ooo o0000o(C3873oOoOo0O0 c3873oOoOo0O0, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: blocking");
        }
        if ((i2 & 1) != 0) {
            i = 16;
        }
        return c3873oOoOo0O0.o0000o0o(i);
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.OooOoO.close();
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        try {
            ExecutorC3363oO0o000o.OooOOoo(this.OooOoO, runnable, null, false, 6, null);
        } catch (RejectedExecutionException unused) {
            oOO00OO0.OooOoO.o0000OOo(interfaceC3333oO0OoO, runnable);
        }
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        try {
            ExecutorC3363oO0o000o.OooOOoo(this.OooOoO, runnable, null, true, 2, null);
        } catch (RejectedExecutionException unused) {
            oOO00OO0.OooOoO.o0000Oo0(interfaceC3333oO0OoO, runnable);
        }
    }

    @Override // com.ninja.engine.AbstractC3848oOoOOOoO
    @InterfaceC1993ka
    public Executor o0000o0O() {
        return this.OooOoO;
    }

    @InterfaceC1993ka
    public final AbstractC3343oO0Ooo o0000o0o(int i) {
        if (i > 0) {
            return new o0O00O0O(this, i, null, 1);
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i).toString());
    }

    public final ExecutorC3363oO0o000o o0000oO0() {
        return new ExecutorC3363oO0o000o(this.OooOo0O, this.OooOo0o, this.OooOo, this.OooOoO0);
    }

    public final void o0000oOO(@InterfaceC1993ka Runnable runnable, @InterfaceC1993ka Rx rx, boolean z) {
        try {
            this.OooOoO.OooOOo(runnable, rx, z);
        } catch (RejectedExecutionException unused) {
            oOO00OO0.OooOoO.o000OO0O(this.OooOoO.OooO0o0(runnable, rx));
        }
    }

    @InterfaceC1993ka
    public final AbstractC3343oO0Ooo o0000oOo(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but have " + i).toString());
        }
        if (i <= this.OooOo0O) {
            return new o0O00O0O(this, i, null, 0);
        }
        throw new IllegalArgumentException(("Expected parallelism level lesser than core pool size (" + this.OooOo0O + "), but have " + i).toString());
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        return super.toString() + "[scheduler = " + this.OooOoO + ']';
    }

    public /* synthetic */ C3873oOoOo0O0(int i, int i2, int i3, C3469oOO000oo c3469oOO000oo) {
        this((i3 & 1) != 0 ? C1443cy.OooO0OO : i, (i3 & 2) != 0 ? C1443cy.OooO0Oo : i2);
    }

    public C3873oOoOo0O0(int i, int i2, long j, @InterfaceC1993ka String str) {
        this.OooOo0O = i;
        this.OooOo0o = i2;
        this.OooOo = j;
        this.OooOoO0 = str;
        this.OooOoO = o0000oO0();
    }

    public /* synthetic */ C3873oOoOo0O0(int i, int i2, long j, String str, int i3, C3469oOO000oo c3469oOO000oo) {
        this(i, i2, j, (i3 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public C3873oOoOo0O0(int i, int i2, @InterfaceC1993ka String str) {
        this(i, i2, C1443cy.OooO0o0, str);
    }

    public /* synthetic */ C3873oOoOo0O0(int i, int i2, String str, int i3, C3469oOO000oo c3469oOO000oo) {
        this((i3 & 1) != 0 ? C1443cy.OooO0OO : i, (i3 & 2) != 0 ? C1443cy.OooO0Oo : i2, (i3 & 4) != 0 ? C1443cy.OooO00o : str);
    }
}
