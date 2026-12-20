package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class C0<E> extends AbstractC0899Oooo0O0<E> implements Set<E>, InterfaceC4885ooooOOoO {

    @InterfaceC1993ka
    public final A0<E, ?> OooOOoo;

    public C0(@InterfaceC1993ka A0<E, ?> a0) {
        C4897ooooo0.OooOOOo(a0, "backing");
        this.OooOOoo = a0;
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0
    public int OooO00o() {
        return this.OooOOoo.size();
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.OooOOoo.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.OooOOoo.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.OooOOoo.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @InterfaceC1993ka
    public Iterator<E> iterator() {
        return this.OooOOoo.Oooo000();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.OooOOoo.Oooo0oO(obj) >= 0;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.retainAll(collection);
    }
}
