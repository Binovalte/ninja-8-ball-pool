package com.ninja.engine;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMapsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public class L0 extends K0 {
    public static final int OooO00o = 1073741824;

    public static final <K, V> V OooO(@InterfaceC1993ka ConcurrentMap<K, V> concurrentMap, K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(concurrentMap, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V v = concurrentMap.get(k);
        if (v != null) {
            return v;
        }
        V vOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
        V vPutIfAbsent = concurrentMap.putIfAbsent(k, vOooOO0O);
        return vPutIfAbsent == null ? vOooOO0O : vPutIfAbsent;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <K, V> Map<K, V> OooO0Oo(@InterfaceC1993ka Map<K, V> map) {
        C4897ooooo0.OooOOOo(map, "builder");
        return ((A0) map).OooOOO0();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <K, V> Map<K, V> OooO0o(InterfaceC4234oo0OO00<? super Map<K, V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Map mapOooO0oO = OooO0oO();
        interfaceC4234oo0OO00.OooOoO(mapOooO0oO);
        return OooO0Oo(mapOooO0oO);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <K, V> Map<K, V> OooO0o0(int i, InterfaceC4234oo0OO00<? super Map<K, V>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        Map mapOooO0oo = OooO0oo(i);
        interfaceC4234oo0OO00.OooOoO(mapOooO0oo);
        return OooO0Oo(mapOooO0oo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <K, V> Map<K, V> OooO0oO() {
        return new A0();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <K, V> Map<K, V> OooO0oo(int i) {
        return new A0(i);
    }

    @InterfaceC5299ui
    public static int OooOO0(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooOO0O(@InterfaceC1993ka C1996kd<? extends K, ? extends V> c1996kd) {
        C4897ooooo0.OooOOOo(c1996kd, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(c1996kd.OooO0o0(), c1996kd.OooO0o());
        C4897ooooo0.OooOOOO(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <K, V> SortedMap<K, V> OooOO0o(@InterfaceC1993ka Comparator<? super K> comparator, @InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        TreeMap treeMap = new TreeMap(comparator);
        M0.o0Oo0oo(treeMap, c1996kdArr);
        return treeMap;
    }

    @InterfaceC4629ooOoO0
    public static final Properties OooOOO(Map<String, String> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    @InterfaceC1993ka
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> OooOOO0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        TreeMap treeMap = new TreeMap();
        M0.o0Oo0oo(treeMap, c1996kdArr);
        return treeMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooOOOO(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C4897ooooo0.OooOOOO(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, V> OooOOOo(Map<K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return OooOOOO(map);
    }

    @InterfaceC1993ka
    public static final <K, V> SortedMap<K, V> OooOOo(@InterfaceC1993ka Map<? extends K, ? extends V> map, @InterfaceC1993ka Comparator<? super K> comparator) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }

    @InterfaceC1993ka
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> OooOOo0(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return new TreeMap(map);
    }
}
