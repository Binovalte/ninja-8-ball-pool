package com.ninja.engine;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0899Oooo0O0<E> extends AbstractSet<E> implements Set<E>, InterfaceC4885ooooOOoO {
    public abstract int OooO00o();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean add(E e);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return OooO00o();
    }
}
