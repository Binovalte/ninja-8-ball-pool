package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4652ooOoOOoO implements Iterator<Integer>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Integer OooO00o() {
        return Integer.valueOf(OooO0O0());
    }

    public abstract int OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
