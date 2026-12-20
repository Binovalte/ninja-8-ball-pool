package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class B0<K, V> extends AbstractC0896Oooo000<Map.Entry<K, V>, K, V> {

    @InterfaceC1993ka
    public final A0<K, V> OooOOoo;

    public B0(@InterfaceC1993ka A0<K, V> a0) {
        C4897ooooo0.OooOOOo(a0, "backing");
        this.OooOOoo = a0;
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0
    public int OooO00o() {
        return this.OooOOoo.size();
    }

    @Override // com.ninja.engine.AbstractC0896Oooo000
    public boolean OooO0OO(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "element");
        return this.OooOOoo.OooOOo0(entry);
    }

    @Override // com.ninja.engine.AbstractC0896Oooo000
    public boolean OooO0o0(@InterfaceC1993ka Map.Entry entry) {
        C4897ooooo0.OooOOOo(entry, "element");
        return this.OooOOoo.Oooo0o0(entry);
    }

    @Override // com.ninja.engine.AbstractC0899Oooo0O0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public boolean add(@InterfaceC1993ka Map.Entry<K, V> entry) {
        C4897ooooo0.OooOOOo(entry, "element");
        throw new UnsupportedOperationException();
    }

    @InterfaceC1993ka
    public final A0<K, V> OooO0oo() {
        return this.OooOOoo;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@InterfaceC1993ka Collection<? extends Map.Entry<K, V>> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.OooOOoo.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
        C4897ooooo0.OooOOOo(collection, "elements");
        return this.OooOOoo.OooOOOo(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.OooOOoo.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @InterfaceC1993ka
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.OooOOoo.OooOo0();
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
