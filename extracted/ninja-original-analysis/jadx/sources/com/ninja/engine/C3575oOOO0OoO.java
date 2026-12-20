package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3575oOOO0OoO<T, K> implements InterfaceC1367bq<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, K> OooO0O0;

    /* JADX WARN: Multi-variable type inference failed */
    public C3575oOOO0OoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new C3573oOOO0Oo(this.OooO00o.iterator(), this.OooO0O0);
    }
}
