package com.ninja.engine;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5451x7<E> extends AbstractC0888OooOoo<E> implements RandomAccess {

    @InterfaceC1993ka
    public final List<E> OooOo0;
    public int OooOo0O;
    public int OooOo0o;

    /* JADX WARN: Multi-variable type inference failed */
    public C5451x7(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "list");
        this.OooOo0 = list;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
    public int OooO00o() {
        return this.OooOo0o;
    }

    public final void OooO0O0(int i, int i2) {
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, this.OooOo0.size());
        this.OooOo0O = i;
        this.OooOo0o = i2 - i;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    public E get(int i) {
        AbstractC0888OooOoo.OooOOoo.OooO0O0(i, this.OooOo0o);
        return this.OooOo0.get(this.OooOo0O + i);
    }
}
