package com.ninja.engine;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3573oOOO0Oo<T, K> extends AbstractC0890OooOoo0<T> {

    @InterfaceC1993ka
    public final Iterator<T> OooOo0;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, K> OooOo0O;

    @InterfaceC1993ka
    public final HashSet<K> OooOo0o;

    /* JADX WARN: Multi-variable type inference failed */
    public C3573oOOO0Oo(@InterfaceC1993ka Iterator<? extends T> it, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(it, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        this.OooOo0 = it;
        this.OooOo0O = interfaceC4234oo0OO00;
        this.OooOo0o = new HashSet<>();
    }

    @Override // com.ninja.engine.AbstractC0890OooOoo0
    public void OooO00o() {
        while (this.OooOo0.hasNext()) {
            T next = this.OooOo0.next();
            if (this.OooOo0o.add(this.OooOo0O.OooOoO(next))) {
                OooO0OO(next);
                return;
            }
        }
        OooO0O0();
    }
}
