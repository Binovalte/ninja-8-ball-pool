package com.ninja.engine;

import java.util.AbstractCollection;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.Oooo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0897Oooo00O<E> extends AbstractCollection<E> implements Collection<E>, InterfaceC4852oooo0o {
    public abstract int OooO00o();

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean add(E e);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return OooO00o();
    }
}
