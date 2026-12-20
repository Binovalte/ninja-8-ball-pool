package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oOOO0O00 implements Iterator<Long>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Long OooO00o() {
        return Long.valueOf(OooO0O0());
    }

    public abstract long OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Long next() {
        return Long.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
