package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Kz<U, T extends U> extends C0852Oo<T> implements Runnable {

    @InterfaceC4816oooOoo0
    public final long OooOo0O;

    public Kz(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super U> interfaceC3787oOo00OOO) {
        super(interfaceC3787oOo00OOO.OooO(), interfaceC3787oOo00OOO);
        this.OooOo0O = j;
    }

    @Override // com.ninja.engine.AbstractC0884OooOo0o, com.ninja.engine.C4779oooOOO0O
    @InterfaceC1993ka
    public String o0000oOO() {
        return super.o0000oOO() + "(timeMillis=" + this.OooOo0O + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        ooOO(Lz.OooO00o(this.OooOo0O, this));
    }
}
