package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class ZD extends AbstractC3343oO0Ooo {

    @InterfaceC1993ka
    public static final ZD OooOo0 = new ZD();

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        WK wk = (WK) interfaceC3333oO0OoO.OooO0O0(WK.OooOo0);
        if (wk == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        wk.OooOo00 = true;
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public boolean o0000Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return false;
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public AbstractC3343oO0Ooo o0000OoO(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
