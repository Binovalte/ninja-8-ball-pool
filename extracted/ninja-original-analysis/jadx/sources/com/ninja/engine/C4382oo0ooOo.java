package com.ninja.engine;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nGroupingJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n+ 2 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n143#2:53\n80#2,4:54\n85#2:59\n1#3:58\n1855#4,2:60\n*S KotlinDebug\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n*L\n22#1:53\n22#1:54,4\n22#1:59\n48#1:60,2\n*E\n"})
public class C4382oo0ooOo {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K> Map<K, Integer> OooO00o(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            K kOooO00o = interfaceC4380oo0ooOOO.OooO00o(itOooO0O0.next());
            Object oooO0o = linkedHashMap.get(kOooO00o);
            if (oooO0o == null && !linkedHashMap.containsKey(kOooO00o)) {
                oooO0o = new C1702gl.OooO0o();
            }
            C1702gl.OooO0o oooO0o2 = (C1702gl.OooO0o) oooO0o;
            oooO0o2.OooOOoo++;
            linkedHashMap.put(kOooO00o, oooO0o2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C4897ooooo0.OooOOO(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4>");
            YB.OooOOO0(entry).setValue(Integer.valueOf(((C1702gl.OooO0o) entry.getValue()).OooOOoo));
        }
        return YB.OooOO0O(linkedHashMap);
    }

    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <K, V, R> Map<K, R> OooO0O0(Map<K, V> map, InterfaceC4234oo0OO00<? super Map.Entry<? extends K, ? extends V>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "f");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C4897ooooo0.OooOOO(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4>");
            YB.OooOOO0(entry).setValue(interfaceC4234oo0OO00.OooOoO(entry));
        }
        return YB.OooOO0O(map);
    }
}
