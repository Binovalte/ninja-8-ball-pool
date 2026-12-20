package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.Br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0483Br implements Iterator<Short>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Short OooO00o() {
        return Short.valueOf(OooO0O0());
    }

    public abstract short OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Short next() {
        return Short.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
