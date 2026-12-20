package com.ninja.engine;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n341#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n*L\n24#1:105,6\n*E\n"})
public class K0 {
    @InterfaceC4821oooOooO0(name = "getOrImplicitDefaultNullable")
    @InterfaceC5299ui
    public static final <K, V> V OooO00o(@InterfaceC1993ka Map<K, ? extends V> map, K k) {
        C4897ooooo0.OooOOOo(map, "<this>");
        if (map instanceof H0) {
            return (V) ((H0) map).OooO0o(k);
        }
        V v = map.get(k);
        if (v != null || map.containsKey(k)) {
            return v;
        }
        throw new NoSuchElementException("Key " + k + " is missing in the map.");
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooO0O0(@InterfaceC1993ka Map<K, ? extends V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return map instanceof H0 ? OooO0O0(((H0) map).OooO0Oo(), interfaceC4234oo0OO00) : new I0(map, interfaceC4234oo0OO00);
    }

    @InterfaceC4821oooOooO0(name = "withDefaultMutable")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> OooO0OO(@InterfaceC1993ka Map<K, V> map, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return map instanceof InterfaceC2030l8 ? OooO0OO(((InterfaceC2030l8) map).OooO0Oo(), interfaceC4234oo0OO00) : new C2098m8(map, interfaceC4234oo0OO00);
    }
}
