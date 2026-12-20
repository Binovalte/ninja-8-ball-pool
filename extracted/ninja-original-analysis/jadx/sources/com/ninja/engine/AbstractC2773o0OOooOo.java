package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0OOooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2773o0OOooOo implements Iterator<Boolean>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Boolean OooO00o() {
        return Boolean.valueOf(OooO0O0());
    }

    public abstract boolean OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Boolean next() {
        return Boolean.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
