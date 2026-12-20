package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Yy<T> implements Vy<T> {
    public final T OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO.OooO0OO<?> OooOo0;

    @InterfaceC1993ka
    public final ThreadLocal<T> OooOo00;

    public Yy(T t, @InterfaceC1993ka ThreadLocal<T> threadLocal) {
        this.OooOOoo = t;
        this.OooOo00 = threadLocal;
        this.OooOo0 = new C1313az(threadLocal);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        return C4897ooooo0.OooO0oO(getKey(), oooO0OO) ? C3750oOOooOo.OooOOoo : this;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        if (C4897ooooo0.OooO0oO(getKey(), oooO0OO)) {
            return this;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    public <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
        return (R) Vy.OooO00o.OooO00o(this, r, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return Vy.OooO00o.OooO0Oo(this, interfaceC3333oO0OoO);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO.OooO0OO<?> getKey() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.Vy
    public void o00000oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, T t) {
        this.OooOo00.set(t);
    }

    @Override // com.ninja.engine.Vy
    public T o0000O(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        T t = this.OooOo00.get();
        this.OooOo00.set(this.OooOOoo);
        return t;
    }

    @InterfaceC1993ka
    public String toString() {
        return "ThreadLocal(value=" + this.OooOOoo + ", threadLocal = " + this.OooOo00 + ')';
    }
}
