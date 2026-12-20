package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4618ooOo0Ooo<T> implements Iterator<C4615ooOo0Oo<? extends T>>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final Iterator<T> OooOOoo;
    public int OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    public C4618ooOo0Ooo(@InterfaceC1993ka Iterator<? extends T> it) {
        C4897ooooo0.OooOOOo(it, "iterator");
        this.OooOOoo = it;
    }

    @Override // java.util.Iterator
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public final C4615ooOo0Oo<T> next() {
        int i = this.OooOo00;
        this.OooOo00 = i + 1;
        if (i < 0) {
            C3114o0oooOoO.OoooOoO();
        }
        return new C4615ooOo0Oo<>(i, this.OooOOoo.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.OooOOoo.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
