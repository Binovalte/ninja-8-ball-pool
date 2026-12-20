package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3584oOOO0oo0 implements Iterator<Double>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Double OooO00o() {
        return Double.valueOf(OooO0O0());
    }

    public abstract double OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Double next() {
        return Double.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
