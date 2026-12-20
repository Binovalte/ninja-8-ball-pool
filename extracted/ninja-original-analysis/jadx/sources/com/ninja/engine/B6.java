package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class B6 extends AbstractC2157n0 implements oOO0O00O {

    @InterfaceC0687Ja
    public final Throwable OooOo0;

    @InterfaceC0687Ja
    public final String OooOo0O;

    public B6(@InterfaceC0687Ja Throwable th, @InterfaceC0687Ja String str) {
        this.OooOo0 = th;
        this.OooOo0O = str;
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public boolean o0000Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        o0000oO0();
        throw new O000000O();
    }

    @Override // com.ninja.engine.AbstractC2157n0, com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        o0000oO0();
        throw new O000000O();
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    /* JADX INFO: renamed from: o0000o, reason: merged with bridge method [inline-methods] */
    public Void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        o0000oO0();
        throw new O000000O();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public final Void o0000oO0() {
        String str;
        if (this.OooOo0 == null) {
            C5058r0.OooO0o0();
            throw new O000000O();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.OooOo0O;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.OooOo0);
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: o0000oOO, reason: merged with bridge method [inline-methods] */
    public Void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        o0000oO0();
        throw new O000000O();
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC0687Ja
    public Object o000oOoO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        o0000oO0();
        throw new O000000O();
    }

    @Override // com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        o0000oO0();
        throw new O000000O();
    }

    @Override // com.ninja.engine.AbstractC2157n0, com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.OooOo0 != null) {
            str = ", cause=" + this.OooOo0;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }

    public /* synthetic */ B6(Throwable th, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(th, (i & 2) != 0 ? null : str);
    }

    @Override // com.ninja.engine.AbstractC2157n0
    @InterfaceC1993ka
    public AbstractC2157n0 o0000o0O() {
        return this;
    }
}
