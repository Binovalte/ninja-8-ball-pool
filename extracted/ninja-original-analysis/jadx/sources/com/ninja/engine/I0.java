package com.ninja.engine;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n341#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapWithDefaultImpl\n*L\n80#1:105,6\n*E\n"})
public final class I0<K, V> implements H0<K, V> {

    @InterfaceC1993ka
    public final Map<K, V> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<K, V> OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    public I0(@InterfaceC1993ka Map<K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "map");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "default");
        this.OooOOoo = map;
        this.OooOo00 = interfaceC4234oo0OO00;
    }

    @InterfaceC1993ka
    public Set<Map.Entry<K, V>> OooO00o() {
        return OooO0Oo().entrySet();
    }

    @InterfaceC1993ka
    public Set<K> OooO0O0() {
        return OooO0Oo().keySet();
    }

    public int OooO0OO() {
        return OooO0Oo().size();
    }

    @Override // com.ninja.engine.H0
    @InterfaceC1993ka
    public Map<K, V> OooO0Oo() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.H0
    public V OooO0o(K k) {
        Map<K, V> mapOooO0Oo = OooO0Oo();
        V v = mapOooO0Oo.get(k);
        return (v != null || mapOooO0Oo.containsKey(k)) ? v : this.OooOo00.OooOoO(k);
    }

    @InterfaceC1993ka
    public Collection<V> OooO0o0() {
        return OooO0Oo().values();
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return OooO0Oo().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return OooO0Oo().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return OooO00o();
    }

    @Override // java.util.Map
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return OooO0Oo().equals(obj);
    }

    @Override // java.util.Map
    @InterfaceC0687Ja
    public V get(Object obj) {
        return OooO0Oo().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return OooO0Oo().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return OooO0Oo().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return OooO0O0();
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return OooO0OO();
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO0Oo().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return OooO0o0();
    }
}
