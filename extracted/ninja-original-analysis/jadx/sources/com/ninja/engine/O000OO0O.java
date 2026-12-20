package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O000OO0O<R> implements InterfaceC4250oo0OOo<R>, Serializable {
    public final int OooOOoo;

    public O000OO0O(int i) {
        this.OooOOoo = i;
    }

    @Override // com.ninja.engine.InterfaceC4250oo0OOo
    public int OooO0o() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public String toString() {
        String strOooOo = C1906jl.OooOo(this);
        C4897ooooo0.OooOOOO(strOooOo, "renderLambdaToString(...)");
        return strOooOo;
    }
}
