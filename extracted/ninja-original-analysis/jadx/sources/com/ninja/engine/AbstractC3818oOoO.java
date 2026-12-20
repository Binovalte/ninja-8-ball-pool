package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3818oOoO extends AbstractC3343oO0Ooo {
    public long OooOo0;
    public boolean OooOo0O;

    @InterfaceC0687Ja
    public C2574o00oooOo<AbstractC3623oOOOoO<?>> OooOo0o;

    public static /* synthetic */ void o0000o0o(AbstractC3818oOoO abstractC3818oOoO, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC3818oOoO.o0000o0O(z);
    }

    public static /* synthetic */ void o0000oo0(AbstractC3818oOoO abstractC3818oOoO, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        abstractC3818oOoO.o0000oOo(z);
    }

    public final boolean OooO0o0() {
        return this.OooOo0 > 0;
    }

    public final boolean o000() {
        return this.OooOo0 >= o0000o(true);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public final AbstractC3343oO0Ooo o0000OoO(int i) {
        o0O00O00.OooO00o(i);
        return this;
    }

    public final long o0000o(boolean z) {
        if (z) {
            return C2388o00O0o00.OooO0OO.Oooo0o;
        }
        return 1L;
    }

    public final void o0000o0O(boolean z) {
        long jO0000o = this.OooOo0 - o0000o(z);
        this.OooOo0 = jO0000o;
        if (jO0000o <= 0 && this.OooOo0O) {
            shutdown();
        }
    }

    public final void o0000oO0(@InterfaceC1993ka AbstractC3623oOOOoO<?> abstractC3623oOOOoO) {
        C2574o00oooOo<AbstractC3623oOOOoO<?>> c2574o00oooOo = this.OooOo0o;
        if (c2574o00oooOo == null) {
            c2574o00oooOo = new C2574o00oooOo<>();
            this.OooOo0o = c2574o00oooOo;
        }
        c2574o00oooOo.OooO00o(abstractC3623oOOOoO);
    }

    public long o0000oOO() {
        C2574o00oooOo<AbstractC3623oOOOoO<?>> c2574o00oooOo = this.OooOo0o;
        return (c2574o00oooOo == null || c2574o00oooOo.OooO0Oo()) ? Long.MAX_VALUE : 0L;
    }

    public final void o0000oOo(boolean z) {
        this.OooOo0 += o0000o(z);
        if (z) {
            return;
        }
        this.OooOo0O = true;
    }

    public boolean o0000ooO() {
        return o000O000();
    }

    public final boolean o000O000() {
        C2574o00oooOo<AbstractC3623oOOOoO<?>> c2574o00oooOo = this.OooOo0o;
        if (c2574o00oooOo != null) {
            return c2574o00oooOo.OooO0Oo();
        }
        return true;
    }

    public final boolean o000O0o() {
        AbstractC3623oOOOoO<?> abstractC3623oOOOoOOooO0o0;
        C2574o00oooOo<AbstractC3623oOOOoO<?>> c2574o00oooOo = this.OooOo0o;
        if (c2574o00oooOo == null || (abstractC3623oOOOoOOooO0o0 = c2574o00oooOo.OooO0o0()) == null) {
            return false;
        }
        abstractC3623oOOOoOOooO0o0.run();
        return true;
    }

    public long o000OoO() {
        return !o000O0o() ? Long.MAX_VALUE : 0L;
    }

    public boolean o000Ooo() {
        return false;
    }

    public void shutdown() {
    }
}
