package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3008o0oOoOO0 implements Iterator<Character>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Character OooO00o() {
        return Character.valueOf(OooO0O0());
    }

    public abstract char OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Character next() {
        return Character.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
