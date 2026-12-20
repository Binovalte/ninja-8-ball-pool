package com.ninja.engine;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.xq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Sets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n857#2,2:140\n847#2,2:142\n1#3:144\n*S KotlinDebug\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n*L\n28#1:140,2\n52#1:142,2\n*E\n"})
public class C5495xq extends C5433wq {
    @InterfaceC1993ka
    public static final <T> Set<T> OooOo(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        C3115o0oooo.o00000O0(linkedHashSet, interfaceC1367bq);
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOoO(@InterfaceC1993ka Set<? extends T> set, T t) {
        C4897ooooo0.OooOOOo(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(L0.OooOO0(set.size()));
        boolean z = false;
        for (T t2 : set) {
            boolean z2 = true;
            if (!z && C4897ooooo0.OooO0oO(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(t2);
            }
        }
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOoO0(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        Collection<?> collectionO00oO0O = C3115o0oooo.o00oO0O(iterable);
        if (collectionO00oO0O.isEmpty()) {
            return C3124o0ooooo0.o00ooOoo(set);
        }
        if (!(collectionO00oO0O instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionO00oO0O);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t : set) {
            if (!collectionO00oO0O.contains(t)) {
                linkedHashSet2.add(t);
            }
        }
        return linkedHashSet2;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOoOO(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        C3115o0oooo.o00000Oo(linkedHashSet, tArr);
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOoo(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(L0.OooOO0(set.size() * 2));
        linkedHashSet.addAll(set);
        C3115o0oooo.o00ooo(linkedHashSet, interfaceC1367bq);
        return linkedHashSet;
    }

    @InterfaceC4629ooOoO0
    public static final <T> Set<T> OooOoo0(Set<? extends T> set, T t) {
        C4897ooooo0.OooOOOo(set, "<this>");
        return OooOoO(set, t);
    }

    @InterfaceC1993ka
    public static <T> Set<T> OooOooO(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka Iterable<? extends T> iterable) {
        int size;
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        Integer numOoooo0o = C3117o0oooo00.Ooooo0o(iterable);
        if (numOoooo0o != null) {
            size = set.size() + numOoooo0o.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(L0.OooOO0(size));
        linkedHashSet.addAll(set);
        C3115o0oooo.oo000o(linkedHashSet, iterable);
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> OooOooo(@InterfaceC1993ka Set<? extends T> set, T t) {
        C4897ooooo0.OooOOOo(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(L0.OooOO0(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t);
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> Oooo000(@InterfaceC1993ka Set<? extends T> set, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(set, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(L0.OooOO0(set.size() + tArr.length));
        linkedHashSet.addAll(set);
        C3115o0oooo.o00oO0o(linkedHashSet, tArr);
        return linkedHashSet;
    }

    @InterfaceC4629ooOoO0
    public static final <T> Set<T> Oooo00O(Set<? extends T> set, T t) {
        C4897ooooo0.OooOOOo(set, "<this>");
        return OooOooo(set, t);
    }
}
