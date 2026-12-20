package com.ninja.engine;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Oooo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0898Oooo00o<E> extends AbstractList<E> implements List<E>, InterfaceC4858oooo0oOO {
    public abstract int OooO00o();

    public abstract E OooO0O0(int i);

    @Override // java.util.AbstractList, java.util.List
    public abstract void add(int i, E e);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return OooO0O0(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract E set(int i, E e);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return OooO00o();
    }
}
