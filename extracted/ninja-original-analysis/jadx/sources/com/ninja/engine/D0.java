package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class D0<V> extends AbstractC0897Oooo00O<V> implements Collection<V>, InterfaceC4852oooo0o {

    @InterfaceC1993ka
    public final A0<?, V> OooOOoo;

    public D0(@InterfaceC1993ka A0<?, V> a0) {
        C4897ooooo0.OooOOOo(a0, "backing");
        this.OooOOoo = a0;
    }

    @Override // com.ninja.engine.AbstractC0897Oooo00O
    public int OooO00o() {
        return this.OooOOoo.size();
    }

    @InterfaceC1993ka
    public final A0<?, V> OooO0O0() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC0897Oooo00O, java.util.AbstractCollection, java.util.Collection
    public boolean add(V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(@InterfaceC1993ka Collection<? extends V> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.OooOOoo.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.OooOOoo.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.OooOOoo.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<V> iterator() {
        return this.OooOOoo.OoooO0();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.OooOOoo.Oooo(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        this.OooOOoo.OooOOO();
        return super.retainAll(collection);
    }
}
