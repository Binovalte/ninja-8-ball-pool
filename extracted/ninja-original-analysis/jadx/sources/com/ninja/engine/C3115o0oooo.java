package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.ninja.engine.o0oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3115o0oooo extends C3119o0oooo0o {
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T o0000(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(C3114o0oooOoO.Oooo0O0(list));
    }

    public static final <T> boolean o00000(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return o0ooOO0(iterable, interfaceC4234oo0OO00, true);
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o000000(Collection<? super T> collection, T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        o00oO0o(collection, tArr);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use removeAt(index) instead.", replaceWith = @InterfaceC0661Il(expression = "removeAt(index)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> T o000000O(List<T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.remove(i);
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean o000000o(Collection<? extends T> collection, T t) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return YB.OooO00o(collection).remove(t);
    }

    public static final <T> boolean o00000O(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        return collection.removeAll(o00oO0O(iterable));
    }

    public static final <T> boolean o00000O0(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        List listO00O0o = C1911jq.o00O0o(interfaceC1367bq);
        return (listO00O0o.isEmpty() ^ true) && collection.removeAll(listO00O0o);
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean o00000OO(Collection<? extends T> collection, Collection<? extends T> collection2) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(collection2, "elements");
        return YB.OooO00o(collection).removeAll(collection2);
    }

    public static final <T> boolean o00000Oo(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return ((tArr.length == 0) ^ true) && collection.removeAll(C2602o0O000o0.OooOo00(tArr));
    }

    public static final <T> boolean o00000o0(@InterfaceC1993ka List<T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return o0ooOOo(list, interfaceC4234oo0OO00, true);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T o00000oO(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static <T> T o00000oo(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(C3114o0oooOoO.Oooo0O0(list));
    }

    public static final boolean o0000O(Collection<?> collection) {
        boolean z = !collection.isEmpty();
        collection.clear();
        return z;
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean o0000O0(Collection<? extends T> collection, Collection<? extends T> collection2) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(collection2, "elements");
        return YB.OooO00o(collection).retainAll(collection2);
    }

    public static <T> boolean o0000O00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return o0ooOO0(iterable, interfaceC4234oo0OO00, false);
    }

    public static final <T> boolean o0000O0O(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return (tArr.length == 0) ^ true ? collection.retainAll(C2602o0O000o0.OooOo00(tArr)) : o0000O(collection);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T o0000Ooo(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static final <T> boolean o0000oO(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        return collection.retainAll(o00oO0O(iterable));
    }

    public static final <T> boolean o0000oo(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        List listO00O0o = C1911jq.o00O0o(interfaceC1367bq);
        return listO00O0o.isEmpty() ^ true ? collection.retainAll(listO00O0o) : o0000O(collection);
    }

    public static final <T> boolean o000OO(@InterfaceC1993ka List<T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return o0ooOOo(list, interfaceC4234oo0OO00, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> void o000OOo(Collection<? super T> collection, T t) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        collection.add(t);
    }

    @InterfaceC1993ka
    public static <T> Collection<T> o00oO0O(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = C3124o0ooooo0.o00ooOO(iterable);
        }
        return (Collection) iterable;
    }

    public static final <T> boolean o00oO0o(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return collection.addAll(C2602o0O000o0.OooOo00(tArr));
    }

    public static <T> boolean o00ooo(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o0O0O00(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        oo000o(collection, iterable);
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o0OO00O(Collection<? super T> collection, T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        o00000Oo(collection, tArr);
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o0OOO0o(Collection<? super T> collection, Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        o00000O(collection, iterable);
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o0Oo0oo(Collection<? super T> collection, T t) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        collection.remove(t);
    }

    public static final <T> boolean o0ooOO0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00, boolean z) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static final <T> boolean o0ooOOo(List<T> list, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00, boolean z) {
        if (!(list instanceof RandomAccess)) {
            C4897ooooo0.OooOOO(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return o0ooOO0(YB.OooO0OO(list), interfaceC4234oo0OO00, z);
        }
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, C3114o0oooOoO.Oooo0O0(list)).iterator();
        int i = 0;
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            T t = list.get(iOooO0O0);
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue() != z) {
                if (i != iOooO0O0) {
                    list.set(i, t);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int iOooo0O0 = C3114o0oooOoO.Oooo0O0(list);
        if (i > iOooo0O0) {
            return true;
        }
        while (true) {
            list.remove(iOooo0O0);
            if (iOooo0O0 == i) {
                return true;
            }
            iOooo0O0--;
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> void o0ooOoO(Collection<? super T> collection, InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        o00000O0(collection, interfaceC1367bq);
    }

    public static <T> boolean oo000o(@InterfaceC1993ka Collection<? super T> collection, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @InterfaceC4629ooOoO0
    public static final <T> void oo0o0Oo(Collection<? super T> collection, InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        o00ooo(collection, interfaceC1367bq);
    }
}
