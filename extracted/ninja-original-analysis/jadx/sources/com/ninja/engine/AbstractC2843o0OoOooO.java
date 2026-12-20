package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2843o0OoOooO implements Iterator<Byte>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Byte OooO00o() {
        return Byte.valueOf(OooO0O0());
    }

    public abstract byte OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Byte next() {
        return Byte.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
