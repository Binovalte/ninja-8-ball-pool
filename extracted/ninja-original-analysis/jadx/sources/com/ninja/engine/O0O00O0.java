package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class O0O00O0 extends AbstractC3343oO0Ooo implements Runnable, oOO0O00O {

    @InterfaceC1993ka
    public final OOO0000<Runnable> OooOo;

    @InterfaceC1993ka
    public final AbstractC3343oO0Ooo OooOo0;
    public final int OooOo0O;
    public final /* synthetic */ oOO0O00O OooOo0o;

    @InterfaceC1993ka
    public final Object OooOoO0;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public O0O00O0(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, int i) {
        this.OooOo0 = abstractC3343oO0Ooo;
        this.OooOo0O = i;
        oOO0O00O ooo0o00o = abstractC3343oO0Ooo instanceof oOO0O00O ? (oOO0O00O) abstractC3343oO0Ooo : null;
        this.OooOo0o = ooo0o00o == null ? C3472oOO00OO.OooO00o() : ooo0o00o;
        this.OooOo = new OOO0000<>(false);
        this.OooOoO0 = new Object();
    }

    @Override // com.ninja.engine.oOO0O00O
    public void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        this.OooOo0o.o0000(j, interfaceC2898o0o00o00);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        if (o0000o0O(runnable) || !o0000o()) {
            return;
        }
        this.OooOo0.o0000OOo(this, this);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC4717oooO0000
    public void o0000Oo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        if (o0000o0O(runnable) || !o0000o()) {
            return;
        }
        this.OooOo0.o0000Oo0(this, this);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        o0O00O00.OooO00o(i);
        return i >= this.OooOo0O ? this : super.o0000OoO(i);
    }

    public final boolean o0000o() {
        synchronized (this.OooOoO0) {
            if (this.runningWorkers >= this.OooOo0O) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    public final boolean o0000o0O(Runnable runnable) {
        this.OooOo.OooO00o(runnable);
        return this.runningWorkers >= this.OooOo0O;
    }

    public final void o0000o0o(Runnable runnable, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        if (!o0000o0O(runnable) && o0000o()) {
            interfaceC4236oo0OO00o.OooOO0O();
        }
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    public Object o000oOoO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return this.OooOo0o.o000oOoO(j, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return this.OooOo0o.oo0o0Oo(j, runnable, interfaceC3333oO0OoO);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            int i = 0;
            while (true) {
                Runnable runnableOooO0oO = this.OooOo.OooO0oO();
                if (runnableOooO0oO != null) {
                    try {
                        runnableOooO0oO.run();
                    } catch (Throwable th) {
                        C3361oO0o0000.OooO0O0(C3750oOOooOo.OooOOoo, th);
                    }
                    i++;
                    if (i >= 16 && this.OooOo0.o0000Oo(this)) {
                        this.OooOo0.o0000OOo(this, this);
                        return;
                    }
                }
            }
            synchronized (this.OooOoO0) {
                this.runningWorkers--;
                if (this.OooOo.OooO0OO() == 0) {
                    return;
                }
                this.runningWorkers++;
                C1736hE c1736hE = C1736hE.OooO00o;
            }
        }
    }
}
