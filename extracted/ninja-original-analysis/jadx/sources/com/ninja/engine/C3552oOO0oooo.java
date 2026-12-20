package com.ninja.engine;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3552oOO0oooo {
    public boolean OooO0O0;
    public boolean OooO0OO;
    public boolean OooO00o = true;

    @InterfaceC1993ka
    public final Queue<Runnable> OooO0Oo = new ArrayDeque();

    public static final void OooO0Oo(C3552oOO0oooo c3552oOO0oooo, Runnable runnable) {
        C4897ooooo0.OooOOOo(c3552oOO0oooo, "this$0");
        C4897ooooo0.OooOOOo(runnable, "$runnable");
        c3552oOO0oooo.OooO0o(runnable);
    }

    @InterfaceC5202t0
    public final void OooO() {
        if (this.OooO00o) {
            if (!(!this.OooO0O0)) {
                throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
            }
            this.OooO00o = false;
            OooO0o0();
        }
    }

    @InterfaceC5202t0
    public final boolean OooO0O0() {
        return this.OooO0O0 || !this.OooO00o;
    }

    @InterfaceC2410o00OO0OO
    public final void OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka final Runnable runnable) {
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        C4897ooooo0.OooOOOo(runnable, "runnable");
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        if (abstractC2157n0O0000o0O.o0000Oo(interfaceC3333oO0OoO) || OooO0O0()) {
            abstractC2157n0O0000o0O.o0000OOo(interfaceC3333oO0OoO, new Runnable() { // from class: com.ninja.engine.oOO0oooO
                @Override // java.lang.Runnable
                public final void run() {
                    C3552oOO0oooo.OooO0Oo(this.OooOOoo, runnable);
                }
            });
        } else {
            OooO0o(runnable);
        }
    }

    @InterfaceC5202t0
    public final void OooO0o(Runnable runnable) {
        if (!this.OooO0Oo.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables".toString());
        }
        OooO0o0();
    }

    @InterfaceC5202t0
    public final void OooO0o0() {
        if (this.OooO0OO) {
            return;
        }
        try {
            this.OooO0OO = true;
            while ((!this.OooO0Oo.isEmpty()) && OooO0O0()) {
                Runnable runnablePoll = this.OooO0Oo.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            }
            this.OooO0OO = false;
        } catch (Throwable th) {
            this.OooO0OO = false;
            throw th;
        }
    }

    @InterfaceC5202t0
    public final void OooO0oO() {
        this.OooO0O0 = true;
        OooO0o0();
    }

    @InterfaceC5202t0
    public final void OooO0oo() {
        this.OooO00o = true;
    }
}
