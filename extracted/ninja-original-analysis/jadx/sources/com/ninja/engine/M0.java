package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,804:1\n403#1:814\n414#1:819\n511#1,6:824\n536#1,6:830\n1#2:805\n1238#3,4:806\n1238#3,4:810\n1238#3,4:815\n1238#3,4:820\n*S KotlinDebug\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n453#1:814\n468#1:819\n526#1:824,6\n551#1:830,6\n403#1:806,4\n414#1:810,4\n453#1:815,4\n468#1:820,4\n*E\n"})
public class M0 extends L0 {
    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> OooOOoo(int i, @InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super Map<K, V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Map mapOooO0oo = L0.OooO0oo(i);
        interfaceC4234oo0OO00.OooOoO(mapOooO0oo);
        return L0.OooO0Oo(mapOooO0oo);
    }

    @InterfaceC4629ooOoO0
    public static final <K> boolean OooOo(Map<? extends K, ?> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.containsKey(k);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> K OooOo0(Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "<this>");
        return entry.getKey();
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> OooOo00(@InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super Map<K, V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Map mapOooO0oO = L0.OooO0oO();
        interfaceC4234oo0OO00.OooOoO(mapOooO0oO);
        return L0.OooO0Oo(mapOooO0oO);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> V OooOo0O(Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "<this>");
        return entry.getValue();
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> boolean OooOo0o(Map<? extends K, ? extends V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.containsKey(k);
    }

    @InterfaceC1993ka
    public static <K, V> Map<K, V> OooOoO() {
        C3755oOOooo0 c3755oOOooo0 = C3755oOOooo0.OooOOoo;
        C4897ooooo0.OooOOO(c3755oOOooo0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c3755oOOooo0;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> boolean OooOoO0(Map<K, ? extends V> map, V v) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.containsValue(v);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooOoOO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (interfaceC4234oo0OO00.OooOoO(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooOoo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!interfaceC4234oo0OO00.OooOoO(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooOoo0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (interfaceC4234oo0OO00.OooOoO(entry.getKey()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M OooOooO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!interfaceC4234oo0OO00.OooOoO(entry).booleanValue()) {
                m.put(entry.getKey(), entry.getValue());
            }
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M OooOooo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (interfaceC4234oo0OO00.OooOoO(entry).booleanValue()) {
                m.put(entry.getKey(), entry.getValue());
            }
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <K, V> boolean Oooo(Map<? extends K, ? extends V> map) {
        return map == null || map.isEmpty();
    }

    public static final <K, V> V Oooo0(@InterfaceC1993ka Map<K, ? extends V> map, K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V v = map.get(k);
        return (v != null || map.containsKey(k)) ? v : interfaceC4236oo0OO00o.OooOO0O();
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> Oooo000(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super V, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (interfaceC4234oo0OO00.OooOoO(entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> V Oooo00O(Map<? extends K, ? extends V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.get(k);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> V Oooo00o(Map<K, ? extends V> map, K k, InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V v = map.get(k);
        return v == null ? interfaceC4236oo0OO00o.OooOO0O() : v;
    }

    public static final <K, V> V Oooo0O0(@InterfaceC1993ka Map<K, V> map, K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V v = map.get(k);
        if (v != null) {
            return v;
        }
        V vOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
        map.put(k, vOooOO0O);
        return vOooOO0O;
    }

    @InterfaceC5048qt(version = "1.1")
    public static final <K, V> V Oooo0OO(@InterfaceC1993ka Map<K, ? extends V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return (V) K0.OooO00o(map, k);
    }

    @InterfaceC1993ka
    public static final <K, V> HashMap<K, V> Oooo0o(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        HashMap<K, V> map = new HashMap<>(L0.OooOO0(c1996kdArr.length));
        o0Oo0oo(map, c1996kdArr);
        return map;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> HashMap<K, V> Oooo0o0() {
        return new HashMap<>();
    }

    /* JADX WARN: Incorrect types in method signature: <M::Ljava/util/Map<**>;:TR;R:Ljava/lang/Object;>(TM;Lcom/ninja/engine/oo0OO00o<+TR;>;)TR; */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final Object Oooo0oO(Map map, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return map.isEmpty() ? interfaceC4236oo0OO00o.OooOO0O() : map;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> boolean Oooo0oo(Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return !map.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, R> Map<R, V> OoooO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(L0.OooOO0(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(entry), entry.getValue());
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> LinkedHashMap<K, V> OoooO0() {
        return new LinkedHashMap<>();
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> Iterator<Map.Entry<K, V>> OoooO00(Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.entrySet().iterator();
    }

    @InterfaceC1993ka
    public static final <K, V> LinkedHashMap<K, V> OoooO0O(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        return (LinkedHashMap) o00000O(c1996kdArr, new LinkedHashMap(L0.OooOO0(c1996kdArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, R, M extends Map<? super R, ? super V>> M OoooOO0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            m.put(interfaceC4234oo0OO00.OooOoO(entry), entry.getValue());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OoooOOO(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        return c1996kdArr.length > 0 ? o00000O(c1996kdArr, new LinkedHashMap(L0.OooOO0(c1996kdArr.length))) : OooOoO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, R> Map<K, R> OoooOOo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(L0.OooOO0(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(entry.getKey(), interfaceC4234oo0OO00.OooOoO(entry));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, R, M extends Map<? super K, ? super R>> M OoooOo0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            m.put(entry.getKey(), interfaceC4234oo0OO00.OooOoO(entry));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OoooOoO(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC1367bq<? extends K> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, C0269OooOOo.OooO0oo);
        Map mapO00000OO = o00000OO(map);
        C3115o0oooo.o00000O0(mapO00000OO.keySet(), interfaceC1367bq);
        return o0OoOo0(mapO00000OO);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OoooOoo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka Iterable<? extends K> iterable) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(iterable, C0269OooOOo.OooO0oo);
        Map mapO00000OO = o00000OO(map);
        C3115o0oooo.o00000O(mapO00000OO.keySet(), iterable);
        return o0OoOo0(mapO00000OO);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> Ooooo00(@InterfaceC1993ka Map<? extends K, ? extends V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        Map mapO00000OO = o00000OO(map);
        mapO00000OO.remove(k);
        return o0OoOo0(mapO00000OO);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> Ooooo0o(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka K[] kArr) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(kArr, C0269OooOOo.OooO0oo);
        Map mapO00000OO = o00000OO(map);
        C3115o0oooo.o00000Oo(mapO00000OO.keySet(), kArr);
        return o0OoOo0(mapO00000OO);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> void OooooO0(Map<K, V> map, InterfaceC1367bq<? extends K> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, C0269OooOOo.OooO0oo);
        C3115o0oooo.o00000O0(map.keySet(), interfaceC1367bq);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> void OooooOO(Map<K, V> map, Iterable<? extends K> iterable) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(iterable, C0269OooOOo.OooO0oo);
        C3115o0oooo.o00000O(map.keySet(), iterable);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> void OooooOo(Map<K, V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        map.remove(k);
    }

    @InterfaceC4821oooOooO0(name = "mutableIterator")
    @InterfaceC4629ooOoO0
    public static final <K, V> Iterator<Map.Entry<K, V>> Oooooo(Map<K, V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return map.entrySet().iterator();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> void Oooooo0(Map<K, V> map, K[] kArr) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(kArr, C0269OooOOo.OooO0oo);
        C3115o0oooo.o00000Oo(map.keySet(), kArr);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> OoooooO() {
        return new LinkedHashMap();
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> Ooooooo(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(L0.OooOO0(c1996kdArr.length));
        o0Oo0oo(linkedHashMap, c1996kdArr);
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o00000(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka M m) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        m.putAll(map);
        return m;
    }

    @InterfaceC1993ka
    public static <K, V> Map<K, V> o000000(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o0OoOo0(o000000O(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return OooOoO();
        }
        if (size != 1) {
            return o000000O(iterable, new LinkedHashMap(L0.OooOO0(collection.size())));
        }
        return L0.OooOO0O(iterable instanceof List ? (C1996kd<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o000000O(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable, @InterfaceC1993ka M m) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        o0OOO0o(m, iterable);
        return m;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static <K, V> Map<K, V> o000000o(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? o00000OO(map) : L0.OooOOOO(map);
        }
        return OooOoO();
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o00000O(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr, @InterfaceC1993ka M m) {
        C4897ooooo0.OooOOOo(c1996kdArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        o0Oo0oo(m, c1996kdArr);
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00000O0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "<this>");
        int length = c1996kdArr.length;
        if (length != 0) {
            return length != 1 ? o00000O(c1996kdArr, new LinkedHashMap(L0.OooOO0(c1996kdArr.length))) : L0.OooOO0O(c1996kdArr[0]);
        }
        return OooOoO();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00000OO(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return new LinkedHashMap(map);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> C1996kd<K, V> o00000Oo(Map.Entry<? extends K, ? extends V> entry) {
        C4897ooooo0.OooOOOo(entry, "<this>");
        return new C1996kd<>(entry.getKey(), entry.getValue());
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq, @InterfaceC1993ka M m) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        o0ooOoO(m, interfaceC1367bq);
        return m;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> o000oOoO() {
        return OooOoO();
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00O0O(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C1996kd<? extends K, ? extends V> c1996kd) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c1996kd, "pair");
        if (map.isEmpty()) {
            return L0.OooOO0O(c1996kd);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(c1996kd.OooO0o0(), c1996kd.OooO0o());
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00Oo0(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        o0ooOoO(linkedHashMap, interfaceC1367bq);
        return o0OoOo0(linkedHashMap);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00Ooo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(iterable, "pairs");
        if (map.isEmpty()) {
            return o000000(iterable);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        o0OOO0o(linkedHashMap, iterable);
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00o0O(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka Map<? extends K, ? extends V> map2) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> void o00oO0O(Map<? super K, ? super V> map, Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(iterable, "pairs");
        o0OOO0o(map, iterable);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> void o00oO0o(Map<? super K, ? super V> map, InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "pairs");
        o0ooOoO(map, interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        if (map.isEmpty()) {
            return o00000O0(c1996kdArr);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        o0Oo0oo(linkedHashMap, c1996kdArr);
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o0O0O00(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o0OoOo0(o000OOo(interfaceC1367bq, new LinkedHashMap()));
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> V o0OO00O(Map<? extends K, V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return (V) YB.OooOO0O(map).remove(k);
    }

    public static final <K, V> void o0OOO0o(@InterfaceC1993ka Map<? super K, ? super V> map, @InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(iterable, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : iterable) {
            map.put(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    public static final <K, V> void o0Oo0oo(@InterfaceC1993ka Map<? super K, ? super V> map, @InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : c1996kdArr) {
            map.put(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o0OoOo0(@InterfaceC1993ka Map<K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : L0.OooOOOO(map);
        }
        return OooOoO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <K, V> void o0ooOO0(Map<? super K, ? super V> map, Map<K, ? extends V> map2) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(map2, "map");
        map.putAll(map2);
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> void o0ooOOo(Map<? super K, ? super V> map, C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        o0Oo0oo(map, c1996kdArr);
    }

    public static final <K, V> void o0ooOoO(@InterfaceC1993ka Map<? super K, ? super V> map, @InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : interfaceC1367bq) {
            map.put(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> void oo000o(Map<? super K, ? super V> map, C1996kd<? extends K, ? extends V> c1996kd) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(c1996kd, "pair");
        map.put(c1996kd.OooO0o0(), c1996kd.OooO0o());
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> void oo0o0Oo(Map<K, V> map, K k, V v) {
        C4897ooooo0.OooOOOo(map, "<this>");
        map.put(k, v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> ooOO(Map<K, ? extends V> map) {
        return map == 0 ? OooOoO() : map;
    }
}
