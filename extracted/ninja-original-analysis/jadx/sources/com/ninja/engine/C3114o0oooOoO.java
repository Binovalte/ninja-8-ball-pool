package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0oooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,522:1\n1#2:523\n26#3:524\n*S KotlinDebug\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n*L\n484#1:524\n*E\n"})
public class C3114o0oooOoO extends C3112o0oooOo {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oooOoO$OooO00o */
    @InterfaceC1585eu({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1\n*L\n1#1,522:1\n*E\n"})
    public static final class OooO00o<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Integer> {

        /* JADX INFO: Incorrect field signature: TK; */
        public final /* synthetic */ Comparable OooOo0;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lcom/ninja/engine/oo0OO00<-TT;+TK;>;TK;)V */
        public OooO00o(InterfaceC4234oo0OO00 interfaceC4234oo0OO00, Comparable comparable) {
            super(1);
            this.OooOo00 = interfaceC4234oo0OO00;
            this.OooOo0 = comparable;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Integer OooOoO(T t) {
            return Integer.valueOf(C3187oO00O0o.OooOO0o((Comparable) this.OooOo00.OooOoO(t), this.OooOo0));
        }
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> List<T> OooOOOo(int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> ArrayList<T> OooOOo() {
        return new ArrayList<>();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> List<T> OooOOo0(int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> ArrayList<T> OooOOoo(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new C2542o00oo(tArr, true));
    }

    public static /* synthetic */ int OooOo(List list, int i, int i2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = list.size();
        }
        return OooOo0(list, i, i2, interfaceC4234oo0OO00);
    }

    public static final <T> int OooOo0(@InterfaceC1993ka List<? extends T> list, int i, int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "comparison");
        OoooOOO(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iIntValue = interfaceC4234oo0OO00.OooOoO(list.get(i4)).intValue();
            if (iIntValue < 0) {
                i = i4 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    @InterfaceC1993ka
    public static final <T> Collection<T> OooOo00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return new C2542o00oo(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int OooOo0O(@InterfaceC1993ka List<? extends T> list, @InterfaceC0687Ja T t, int i, int i2) {
        C4897ooooo0.OooOOOo(list, "<this>");
        OoooOOO(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iOooOO0o = C3187oO00O0o.OooOO0o(list.get(i4), t);
            if (iOooOO0o < 0) {
                i = i4 + 1;
            } else {
                if (iOooOO0o <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static final <T> int OooOo0o(@InterfaceC1993ka List<? extends T> list, T t, @InterfaceC1993ka Comparator<? super T> comparator, int i, int i2) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        OoooOOO(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iCompare = comparator.compare(list.get(i4), t);
            if (iCompare < 0) {
                i = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int OooOoO(List list, Object obj, Comparator comparator, int i, int i2, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = list.size();
        }
        return OooOo0o(list, obj, comparator, i, i2);
    }

    public static /* synthetic */ int OooOoO0(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return OooOo0O(list, comparable, i, i2);
    }

    public static final <T, K extends Comparable<? super K>> int OooOoOO(@InterfaceC1993ka List<? extends T> list, @InterfaceC0687Ja K k, int i, int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return OooOo0(list, i, i2, new OooO00o(interfaceC4234oo0OO00, k));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <E> List<E> OooOoo(int i, @InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super List<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        List listOooOO0 = C3112o0oooOo.OooOO0(i);
        interfaceC4234oo0OO00.OooOoO(listOooOO0);
        return C3112o0oooOo.OooO00o(listOooOO0);
    }

    public static /* synthetic */ int OooOoo0(List list, Comparable comparable, int i, int i2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return OooOo0(list, i, i2, new OooO00o(interfaceC4234oo0OO00, comparable));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <E> List<E> OooOooO(@InterfaceC3084o0ooOOO0 InterfaceC4234oo0OO00<? super List<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        List listOooO = C3112o0oooOo.OooO();
        interfaceC4234oo0OO00.OooOoO(listOooO);
        return C3112o0oooOo.OooO00o(listOooO);
    }

    @InterfaceC1993ka
    public static final Object[] OooOooo(@InterfaceC1993ka Collection<?> collection) {
        C4897ooooo0.OooOOOo(collection, "collection");
        int i = 0;
        if (collection.isEmpty()) {
            return new Object[0];
        }
        Object[] objArr = new Object[collection.size()];
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    @InterfaceC1993ka
    public static final <T> List<T> Oooo(@InterfaceC0687Ja T t) {
        return t != null ? C3112o0oooOo.OooOO0O(t) : Oooo00o();
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo Oooo0(@InterfaceC1993ka Collection<?> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return new C4661ooOoOoo(0, collection.size() - 1);
    }

    @InterfaceC1993ka
    public static final <T> T[] Oooo000(@InterfaceC1993ka Collection<?> collection, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "collection");
        C4897ooooo0.OooOOOo(tArr, "array");
        int i = 0;
        if (collection.isEmpty()) {
            return (T[]) C3112o0oooOo.OooOOO(0, tArr);
        }
        int length = tArr.length;
        Object[] objArr = tArr;
        if (length < collection.size()) {
            objArr = (T[]) C2584o0O000Oo.OooO00o(tArr, collection.size());
        }
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return (T[]) C3112o0oooOo.OooOOO(collection.size(), objArr);
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean Oooo00O(Collection<? extends T> collection, Collection<? extends T> collection2) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(collection2, "elements");
        return collection.containsAll(collection2);
    }

    @InterfaceC1993ka
    public static <T> List<T> Oooo00o() {
        return C3756oOOooo00.OooOOoo;
    }

    public static <T> int Oooo0O0(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.size() - 1;
    }

    /* JADX WARN: Incorrect types in method signature: <C::Ljava/util/Collection<*>;:TR;R:Ljava/lang/Object;>(TC;Lcom/ninja/engine/oo0OO00o<+TR;>;)TR; */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final Object Oooo0OO(Collection collection, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return collection.isEmpty() ? interfaceC4236oo0OO00o.OooOO0O() : collection;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> boolean Oooo0o(Collection<? extends T> collection) {
        return collection == null || collection.isEmpty();
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean Oooo0o0(Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return !collection.isEmpty();
    }

    @InterfaceC4629ooOoO0
    public static final <T> List<T> Oooo0oO() {
        return Oooo00o();
    }

    @InterfaceC1993ka
    public static <T> List<T> Oooo0oo(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length > 0 ? C2602o0O000o0.OooOo00(tArr) : Oooo00o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> List<T> OoooO(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C3112o0oooOo.OooOO0O(list.get(0));
        }
        return Oooo00o();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final <T> List<T> OoooO0() {
        return new ArrayList();
    }

    @InterfaceC1993ka
    public static final <T> List<T> OoooO00(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return C2585o0O000o.o0OoOOOO(tArr);
    }

    @InterfaceC1993ka
    public static final <T> List<T> OoooO0O(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new C2542o00oo(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> Collection<T> OoooOO0(Collection<? extends T> collection) {
        return collection == 0 ? Oooo00o() : collection;
    }

    public static final void OoooOOO(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <T> List<T> OoooOOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        List<T> listO00ooOo0 = C3124o0ooooo0.o00ooOo0(iterable);
        C3124o0ooooo0.o00o(listO00ooOo0, abstractC5369vk);
        return listO00ooOo0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static void OoooOo0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC5299ui
    public static void OoooOoO() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> List<T> o000oOoO(List<? extends T> list) {
        return list == 0 ? Oooo00o() : list;
    }
}
