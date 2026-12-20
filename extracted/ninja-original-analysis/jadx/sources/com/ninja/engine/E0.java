package com.ninja.engine;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class E0<K, V> implements Map.Entry<K, V>, InterfaceC4855oooo0o0o {
    public final K OooOOoo;
    public final V OooOo00;

    public E0(K k, V v) {
        this.OooOOoo = k;
        this.OooOo00 = v;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.OooOOoo;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.OooOo00;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
