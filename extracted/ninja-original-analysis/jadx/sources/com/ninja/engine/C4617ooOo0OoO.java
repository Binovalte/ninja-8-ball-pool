package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4617ooOo0OoO<T> implements Iterable<C4615ooOo0Oo<? extends T>>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<Iterator<T>> OooOOoo;

    /* JADX WARN: Multi-variable type inference failed */
    public C4617ooOo0OoO(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends Iterator<? extends T>> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "iteratorFactory");
        this.OooOOoo = interfaceC4236oo0OO00o;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<C4615ooOo0Oo<T>> iterator() {
        return new C4618ooOo0Ooo(this.OooOOoo.OooOO0O());
    }
}
