package com.ninja.engine;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n341#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n*L\n101#1:105,6\n*E\n"})
public final class C2098m8<K, V> implements InterfaceC2030l8<K, V> {

    @InterfaceC1993ka
    public final Map<K, V> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<K, V> OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    public C2098m8(@InterfaceC1993ka Map<K, V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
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

    @Override // com.ninja.engine.InterfaceC2030l8, com.ninja.engine.H0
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
        OooO0Oo().clear();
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
    @InterfaceC0687Ja
    public V put(K k, V v) {
        return OooO0Oo().put(k, v);
    }

    @Override // java.util.Map
    public void putAll(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooO0Oo().putAll(map);
    }

    @Override // java.util.Map
    @InterfaceC0687Ja
    public V remove(Object obj) {
        return OooO0Oo().remove(obj);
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
