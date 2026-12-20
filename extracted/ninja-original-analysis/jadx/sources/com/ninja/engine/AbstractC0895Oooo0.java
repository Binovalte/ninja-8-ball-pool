package com.ninja.engine;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public abstract class AbstractC0895Oooo0<K, V> extends AbstractMap<K, V> implements Map<K, V>, InterfaceC4861oooo0oo0 {
    public abstract Set OooO00o();

    public /* bridge */ Set<Object> OooO0O0() {
        return super.keySet();
    }

    public /* bridge */ int OooO0OO() {
        return super.size();
    }

    public /* bridge */ Collection<Object> OooO0o0() {
        return super.values();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return OooO00o();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return (Set<K>) OooO0O0();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @InterfaceC0687Ja
    public abstract V put(K k, V v);

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return OooO0OO();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) OooO0o0();
    }
}
