package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0ooooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,3683:1\n288#1,2:3684\n518#1,7:3686\n533#1,6:3693\n857#1,2:3700\n788#1:3702\n1864#1,2:3703\n789#1,2:3705\n1866#1:3707\n791#1:3708\n1864#1,3:3709\n809#1,2:3712\n847#1,2:3714\n1253#1,4:3720\n1222#1,4:3724\n1238#1,4:3728\n1285#1,4:3732\n1446#1,5:3736\n1461#1,5:3741\n1502#1,3:3746\n1505#1,3:3756\n1520#1,3:3759\n1523#1,3:3769\n1620#1,3:3786\n1590#1,4:3789\n1579#1:3793\n1864#1,2:3794\n1866#1:3797\n1580#1:3798\n1864#1,3:3799\n1611#1:3802\n1855#1:3803\n1856#1:3805\n1612#1:3806\n1855#1,2:3807\n1864#1,3:3809\n2847#1,3:3812\n2850#1,6:3816\n2872#1,3:3822\n2875#1,7:3826\n857#1,2:3833\n819#1:3835\n847#1,2:3836\n819#1:3838\n847#1,2:3839\n819#1:3841\n847#1,2:3842\n3405#1,8:3848\n3433#1,7:3856\n3464#1,10:3863\n1#2:3699\n1#2:3796\n1#2:3804\n1#2:3815\n1#2:3825\n37#3,2:3716\n37#3,2:3718\n372#4,7:3749\n372#4,7:3762\n372#4,7:3772\n372#4,7:3779\n32#5,2:3844\n32#5,2:3846\n*S KotlinDebug\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n167#1:3684,2\n177#1:3686,7\n187#1:3693,6\n766#1:3700,2\n777#1:3702\n777#1:3703,2\n777#1:3705,2\n777#1:3707\n777#1:3708\n788#1:3709,3\n800#1:3712,2\n819#1:3714,2\n1180#1:3720,4\n1195#1:3724,4\n1209#1:3728,4\n1272#1:3732,4\n1360#1:3736,5\n1373#1:3741,5\n1477#1:3746,3\n1477#1:3756,3\n1490#1:3759,3\n1490#1:3769,3\n1549#1:3786,3\n1559#1:3789,4\n1569#1:3793\n1569#1:3794,2\n1569#1:3797\n1569#1:3798\n1579#1:3799,3\n1603#1:3802\n1603#1:3803\n1603#1:3805\n1603#1:3806\n1611#1:3807,2\n2645#1:3809,3\n2949#1:3812,3\n2949#1:3816,6\n2967#1:3822,3\n2967#1:3826,7\n3143#1:3833,2\n3151#1:3835\n3151#1:3836,2\n3161#1:3838\n3161#1:3839,2\n3171#1:3841\n3171#1:3842,2\n3394#1:3848,8\n3422#1:3856,7\n3451#1:3863,10\n1569#1:3796\n1603#1:3804\n2949#1:3815\n2967#1:3825\n1032#1:3716,2\n1075#1:3718,2\n1477#1:3749,7\n1490#1:3762,7\n1504#1:3772,7\n1522#1:3779,7\n3339#1:3844,2\n3381#1:3846,2\n*E\n"})
public class C3124o0ooooo0 extends C3122o0ooooOo {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0ooooo0$OooO00o */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,680:1\n3524#2:681\n*E\n"})
    public static final class OooO00o<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ Iterable OooO00o;

        public OooO00o(Iterable iterable) {
            this.OooO00o = iterable;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooO00o.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0ooooo0$OooO0O0 */
    public static final class OooO0O0<T> extends O000OO0O implements InterfaceC4234oo0OO00<Integer, T> {
        public final /* synthetic */ int OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i) {
            super(1);
            this.OooOo00 = i;
        }

        public final T OooO0OO(int i) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.OooOo00 + '.');
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Integer num) {
            return OooO0OO(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* JADX INFO: renamed from: com.ninja.engine.o0ooooo0$OooO0OO */
    @InterfaceC1585eu({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt$groupingBy$1\n*L\n1#1,3683:1\n*E\n"})
    public static final class OooO0OO<K, T> implements InterfaceC4380oo0ooOOO<T, K> {
        public final /* synthetic */ Iterable<T> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = iterable;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        public K OooO00o(T t) {
            return this.OooO0O0.OooOoO(t);
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        @InterfaceC1993ka
        public Iterator<T> OooO0O0() {
            return this.OooO00o.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0ooooo0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3125OooO0Oo<T> extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends T>> {
        public final /* synthetic */ Iterable<T> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3125OooO0Oo(Iterable<? extends T> iterable) {
            super(0);
            this.OooOo00 = iterable;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> OooOO0O() {
            return this.OooOo00.iterator();
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<C1996kd<T, T>> o0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList();
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(MB.OooO00o(next, next2));
            next = next2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super T>, T> C o00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (T t : iterable) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> o000O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(iterable, 10)), 16));
        for (T t : iterable) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return linkedHashMap;
    }

    public static final <T> boolean o000O0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> Iterable<T> o000O0O0(Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable;
    }

    public static final <T> boolean o000O0Oo(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o000O0o0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return new OooO00o(iterable);
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> o000O0oO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(iterable, 10)), 16));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, T> o000O0oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(iterable, 10)), 16));
        for (T t : iterable) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, ? super T>> M o000OO00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : iterable) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return m;
    }

    public static final <T> boolean o000OO0O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M o000OO0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o000OOO(@InterfaceC1993ka Iterable<? extends K> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(iterable, 10)), 16));
        for (K k : iterable) {
            linkedHashMap.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o000OOo0(@InterfaceC1993ka Iterable<? extends K> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (K k : iterable) {
            m.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return m;
    }

    @InterfaceC4821oooOooO0(name = "averageOfByte")
    public static final double o000OOoO(@InterfaceC1993ka Iterable<Byte> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        double dByteValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dByteValue += (double) it.next().byteValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfLong")
    public static final double o000Oo(@InterfaceC1993ka Iterable<Long> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        double dLongValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dLongValue += it.next().longValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfDouble")
    public static final double o000Oo00(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfFloat")
    public static final double o000Oo0O(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfInt")
    public static final double o000Oo0o(@InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        double dIntValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dIntValue += (double) it.next().intValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfShort")
    public static final double o000OoOO(@InterfaceC1993ka Iterable<Short> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        double dShortValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dShortValue += (double) it.next().shortValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<List<T>> o000OoOo(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return o00ooo0O(iterable, i, i, true);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> List<R> o000Ooo0(@InterfaceC1993ka Iterable<? extends T> iterable, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o00ooo0o(iterable, i, i, true, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000OooO(List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(0);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000Oooo(List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(1);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000o00(List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(3);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000o000(List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(2);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000o00O(List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(4);
    }

    public static <T> boolean o000o00o(@InterfaceC1993ka Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t);
        }
        return o00O0o(iterable, t) >= 0;
    }

    @InterfaceC4629ooOoO0
    public static final <T> int o000o0O(Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return collection.size();
    }

    public static final <T> int o000o0O0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return 0;
        }
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue() && (i = i + 1) < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
                C3114o0oooOoO.OoooOo0();
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000o0OO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return o00ooOO(o00ooOoO(iterable));
    }

    @InterfaceC1993ka
    public static final <T, K> List<T> o000o0Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000o0o(@InterfaceC1993ka List<? extends T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (i >= 0) {
            return o00oo0Oo(list, C0555Ek.OooOo0(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static <T> List<T> o000o0o0(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        ArrayList arrayList;
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return o00ooOO(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i;
            if (size <= 0) {
                return C3114o0oooOoO.Oooo00o();
            }
            if (size == 1) {
                return C3112o0oooOo.OooOO0O(o00OO0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i < size2) {
                        arrayList.add(((List) iterable).get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (T t : iterable) {
            if (i2 >= i) {
                arrayList.add(t);
            } else {
                i2++;
            }
        }
        return C3114o0oooOoO.OoooO(arrayList);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000o0oO(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (!interfaceC4234oo0OO00.OooOoO(listIterator.previous()).booleanValue()) {
                    return o00oo0Oo(list, listIterator.nextIndex() + 1);
                }
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000o0oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (T t : iterable) {
            if (z) {
                arrayList.add(t);
            } else if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
                z = true;
            }
        }
        return arrayList;
    }

    public static final <T> T o000oOoo(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i) : (T) o000oo0(iterable, i, new OooO0O0(i));
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000oo(List<? extends T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return (T) o00O0Ooo(list, i);
    }

    public static final <T> T o000oo0(@InterfaceC1993ka Iterable<? extends T> iterable, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i < 0 || i > C3114o0oooOoO.Oooo0O0(list)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : (T) list.get(i);
        }
        if (i >= 0) {
            int i2 = 0;
            for (T t : iterable) {
                int i3 = i2 + 1;
                if (i == i2) {
                    return t;
                }
                i2 = i3;
            }
        }
        return interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000oo00(List<? extends T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.get(i);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o000oo0O(List<? extends T> list, int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C3114o0oooOoO.Oooo0O0(list)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : list.get(i);
    }

    @InterfaceC0687Ja
    public static final <T> T o000oo0o(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) o00O0Ooo((List) iterable, i);
        }
        if (i < 0) {
            return null;
        }
        int i2 = 0;
        for (T t : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return null;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000ooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t).booleanValue()) {
                arrayList.add(t);
            }
            i = i2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000ooO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o000ooOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t).booleanValue()) {
                c.add(t);
            }
            i = i2;
        }
        return c;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C o000ooo(Iterable<?> iterable, C c) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (Object obj : iterable) {
            C4897ooooo0.OooOoO0(3, "R");
            if (obj instanceof Object) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final /* synthetic */ <R> List<R> o000ooo0(Iterable<?> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            C4897ooooo0.OooOoO0(3, "R");
            if (obj instanceof Object) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000oooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o000oooo(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return (List) o00(iterable, new ArrayList());
    }

    @InterfaceC1993ka
    public static final <T, A extends Appendable> A o00O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C1785hw.OooO0O0(a, t, interfaceC4234oo0OO00);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> List<R> o00O0(Iterable<? extends T> iterable, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    public static final <T> T o00O00(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) oOO00O((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o00O000(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        for (T t2 : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o00O0000(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : iterable) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @InterfaceC4629ooOoO0
    public static final <T> T o00O000o(List<? extends T> list, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (interfaceC4234oo0OO00.OooOoO(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static final <T> T o00O00O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00O00OO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO;
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                if (rOooOoO != null) {
                    return rOooOoO;
                }
                throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
            }
        }
        rOooOoO = null;
        if (rOooOoO != null) {
            return rOooOoO;
        }
        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00O00Oo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                return rOooOoO;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @InterfaceC0687Ja
    public static final <T> T o00O00o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static <T> T o00O00o0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @InterfaceC0687Ja
    public static <T> T o00O00oO(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequence")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> List<R> o00O0O0(Iterable<? extends T> iterable, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.o00ooo(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00O0O00(Iterable<? extends T> iterable, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequenceTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00O0O0O(Iterable<? extends T> iterable, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.o00ooo(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequence")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> List<R> o00O0O0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C3115o0oooo.o00ooo(arrayList, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    public static final <T, R> R o00O0OO(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, it.next());
        }
        return r;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequenceTo")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R, C extends Collection<? super R>> C o00O0OO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C3115o0oooo.o00ooo(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    public static final <T, R> R o00O0OOO(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, t);
            i = i2;
        }
        return r;
    }

    public static final <T, R> R o00O0OOo(@InterfaceC1993ka List<? extends T> list, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r = interfaceC4244oo0OO0oo.Ooooo00(listIterator.previous(), r);
            }
        }
        return r;
    }

    public static final <T> void o00O0Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            i = i2;
        }
    }

    public static final <T, R> R o00O0Oo0(@InterfaceC1993ka List<? extends T> list, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), r);
            }
        }
        return r;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o00O0OoO(List<? extends T> list, int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C3114o0oooOoO.Oooo0O0(list)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : list.get(i);
    }

    @InterfaceC0687Ja
    public static final <T> T o00O0Ooo(@InterfaceC1993ka List<? extends T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (i < 0 || i > C3114o0oooOoO.Oooo0O0(list)) {
            return null;
        }
        return list.get(i);
    }

    public static final <T> int o00O0o(@InterfaceC1993ka Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t);
        }
        int i = 0;
        for (T t2 : iterable) {
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            if (C4897ooooo0.OooO0oO(t, t2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, List<T>>> M o00O0o0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : iterable) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, List<T>> o00O0o00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : iterable) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, List<V>>> M o00O0o0O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : iterable) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K> InterfaceC4380oo0ooOOO<T, K> o00O0o0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        return new OooO0OO(iterable, interfaceC4234oo0OO00);
    }

    public static final <T> int o00O0oO(@InterfaceC1993ka List<? extends T> list, T t) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.indexOf(t);
    }

    public static final <T> int o00O0oOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (T t : iterable) {
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int o00O0oOo(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Iterator<? extends T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int o00O0oo(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (interfaceC4234oo0OO00.OooOoO(listIterator.previous()).booleanValue()) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static final <T> int o00O0oo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = -1;
        int i2 = 0;
        for (T t : iterable) {
            if (i2 < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00O0ooo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends T> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "other");
        Set<T> setO00ooOoO = o00ooOoO(iterable);
        C3115o0oooo.o0000oO(setO00ooOoO, iterable2);
        return setO00ooOoO;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @InterfaceC0687Ja
    public static final <T> T o00OO(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (interfaceC4234oo0OO00.OooOoO(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    public static final <T> T o00OO0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        T next;
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) o00OO0O((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @InterfaceC1993ka
    public static final <T> String o00OO00O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) o00O(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String o00OO00o(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return o00OO00O(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static <T> T o00OO0O(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C3114o0oooOoO.Oooo0O0(list));
    }

    public static final <T> T o00OO0O0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static final <T> T o00OO0OO(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (interfaceC4234oo0OO00.OooOoO(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public static final <T> int o00OO0o(@InterfaceC1993ka List<? extends T> list, T t) {
        C4897ooooo0.OooOOOo(list, "<this>");
        return list.lastIndexOf(t);
    }

    public static final <T> int o00OO0o0(@InterfaceC1993ka Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).lastIndexOf(t);
        }
        int i = -1;
        int i2 = 0;
        for (T t2 : iterable) {
            if (i2 < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            if (C4897ooooo0.OooO0oO(t, t2)) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    @InterfaceC0687Ja
    public static final <T> T o00OO0oO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        T next;
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @InterfaceC0687Ja
    public static final <T> T o00OO0oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        for (T t2 : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o00OOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> o00OOO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterable, 10));
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> o00OOO00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> o00OOO0O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            if (rOoooo00 != null) {
                arrayList.add(rOoooo00);
            }
            i = i2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o00OOOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                c.add(rOooOoO);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> o00OOOO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                arrayList.add(rOooOoO);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o00OOOOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o00OOOo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o00OOOo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o00OOOoO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o00OOoo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o00OOooO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o00OOooo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o00Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00Oo00(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00Oo000(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T o00Oo00o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o00Oo0O(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o00Oo0O0(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double o00Oo0Oo(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o00Oo0o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o00Oo0o0(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o00Oo0oO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o00Oo0oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o00OoO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o00OoO0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o00OoO00(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o00OoO0o(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o00OoOO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o00OoOO0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00OoOOO(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o00OoOOo(Iterable<? extends T> iterable, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o00OoOo(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static <T extends Comparable<? super T>> T o00OoOo0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o00OoOoO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o00OoOoo(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o00Ooo0(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double o00Ooo00(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o00Ooo0O(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o00Ooo0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00OooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        List listO00O0o = C1911jq.o00O0o(interfaceC1367bq);
        if (listO00O0o.isEmpty()) {
            return o00ooOO(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!listO00O0o.contains(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o00OooO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00OooOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends T> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "elements");
        Collection collectionO00oO0O = C3115o0oooo.o00oO0O(iterable2);
        if (collectionO00oO0O.isEmpty()) {
            return o00ooOO(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!collectionO00oO0O.contains(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00OooOo(@InterfaceC1993ka Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterable, 10));
        boolean z = false;
        for (T t2 : iterable) {
            boolean z2 = true;
            if (!z && C4897ooooo0.OooO0oO(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final <T> List<T> o00OoooO(Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return o00OooOo(iterable, t);
    }

    public static final <T> boolean o00Ooooo(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    @InterfaceC5048qt(version = "1.3")
    public static final <T> void o00o(@InterfaceC1993ka List<T> list, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iOooo0O0 = C3114o0oooOoO.Oooo0O0(list); iOooo0O0 > 0; iOooo0O0--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iOooo0O0 + 1);
            list.set(iOooOOO0, list.set(iOooo0O0, list.get(iOooOOO0)));
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> List<T> o00o0(Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return o00o00O0(iterable, t);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends T> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "elements");
        if (iterable instanceof Collection) {
            return o00o00o((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        C3115o0oooo.oo000o(arrayList, iterable);
        C3115o0oooo.oo000o(arrayList, iterable2);
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, C extends Iterable<? extends T>> C o00o000(@InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(c, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Iterator<T> it = c.iterator();
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
        return c;
    }

    public static final <T> boolean o00o0000(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, C extends Iterable<? extends T>> C o00o000O(@InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(c, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int i = 0;
        for (T t : c) {
            int i2 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            i = i2;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T> C1996kd<List<T>, List<T>> o00o000o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00O0(@InterfaceC1993ka Iterable<? extends T> iterable, T t) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof Collection) {
            return o00o00oO((Collection) iterable, t);
        }
        ArrayList arrayList = new ArrayList();
        C3115o0oooo.oo000o(arrayList, iterable);
        arrayList.add(t);
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        if (iterable instanceof Collection) {
            return o00o00oo((Collection) iterable, tArr);
        }
        ArrayList arrayList = new ArrayList();
        C3115o0oooo.oo000o(arrayList, iterable);
        C3115o0oooo.o00oO0o(arrayList, tArr);
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00o(@InterfaceC1993ka Collection<? extends T> collection, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C3115o0oooo.oo000o(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00o0(@InterfaceC1993ka Collection<? extends T> collection, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + 10);
        arrayList.addAll(collection);
        C3115o0oooo.o00ooo(arrayList, interfaceC1367bq);
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00oO(@InterfaceC1993ka Collection<? extends T> collection, T t) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o00oo(@InterfaceC1993ka Collection<? extends T> collection, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + tArr.length);
        arrayList.addAll(collection);
        C3115o0oooo.o00oO0o(arrayList, tArr);
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> T o00o0O0(Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return (T) o00o0O0O(collection, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC4629ooOoO0
    public static final <T> List<T> o00o0O00(Collection<? extends T> collection, T t) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return o00o00oO(collection, t);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final <T> T o00o0O0O(@InterfaceC1993ka Collection<? extends T> collection, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) o000oOoo(collection, abstractC5369vk.OooOOO0(collection.size()));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T o00o0OO(@InterfaceC1993ka Collection<? extends T> collection, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (collection.isEmpty()) {
            return null;
        }
        return (T) o000oOoo(collection, abstractC5369vk.OooOOO0(collection.size()));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <T> T o00o0OO0(Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return (T) o00o0OO(collection, AbstractC5369vk.OooOOoo);
    }

    public static final <S, T extends S> S o00o0OOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = interfaceC4244oo0OO0oo.Ooooo00(next, it.next());
        }
        return next;
    }

    public static final <S, T extends S> S o00o0OOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            next = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S o00o0Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        while (it.hasNext()) {
            next = interfaceC4244oo0OO0oo.Ooooo00(next, it.next());
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S o00o0Oo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            next = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    public static final <S, T extends S> S o00o0OoO(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super S, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = interfaceC4244oo0OO0oo.Ooooo00(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    public static final <S, T extends S> S o00o0Ooo(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super S, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> List<T> o00o0o(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + list + '.');
            }
        }
        return list;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S o00o0o00(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super S, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S o00o0o0O(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super S, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = interfaceC4244oo0OO0oo.Ooooo00(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> Iterable<T> o00o0o0o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + iterable + '.');
            }
        }
        return iterable;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> List<R> o00o0oO(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 9);
        if (iOoooo00 == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iOoooo00 + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, it.next());
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00o0oO0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return o00ooOO(iterable);
        }
        List<T> listO00ooOo0 = o00ooOo0(iterable);
        C3122o0ooooOo.o000Ooo(listO00ooOo0);
        return listO00ooOo0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> List<R> o00o0oOO(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 9);
        if (iOoooo00 == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iOoooo00 + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, it.next());
            arrayList.add(r);
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> List<S> o00o0oOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterable, 10));
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = interfaceC4244oo0OO0oo.Ooooo00(next, it.next());
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> List<R> o00o0oo(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 9);
        if (iOoooo00 == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iOoooo00 + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, it.next());
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <S, T extends S> List<S> o00o0oo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterable, 10));
        arrayList.add(next);
        int i = 1;
        while (it.hasNext()) {
            next = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), next, it.next());
            arrayList.add(next);
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> List<R> o00o0ooo(@InterfaceC1993ka Iterable<? extends T> iterable, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 9);
        if (iOoooo00 == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iOoooo00 + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, it.next());
            arrayList.add(r);
            i++;
        }
        return arrayList;
    }

    @InterfaceC0687Ja
    public static <T> T o00oO0(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static final <T> T o00oO000(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final <T> T o00oO00O(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    @InterfaceC0687Ja
    public static final <T> T o00oO00o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00oO0O0(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : o00ooOO(list.subList(c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    public static final <T, R extends Comparable<? super R>> void o00oOO(@InterfaceC1993ka List<T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (list.size() > 1) {
            C3119o0oooo0o.o00o0O(list, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
        }
    }

    public static final <T extends Comparable<? super T>> void o00oOOO0(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C3119o0oooo0o.o00o0O(list, C3187oO00O0o.OooOo());
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> List<T> o00oOOOO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listO00ooOo0 = o00ooOo0(iterable);
            C3119o0oooo0o.o00O0O(listO00ooOo0);
            return listO00ooOo0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return o00ooOO(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        C2602o0O000o0.o00Oo0o((Comparable[]) array);
        return C2602o0O000o0.OooOo00(array);
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> List<T> o00oOOOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return o00oOo00(iterable, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, List<V>> o00oOOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : iterable) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(t));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> List<T> o00oOOo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return o00oOo00(iterable, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> List<T> o00oOOoO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return o00oOo00(iterable, C3187oO00O0o.OooOo());
    }

    @InterfaceC0687Ja
    public static final <T> T o00oOo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        boolean z = false;
        T t = null;
        for (T t2 : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> List<T> o00oOo00(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listO00ooOo0 = o00ooOo0(iterable);
            C3119o0oooo0o.o00o0O(listO00ooOo0, comparator);
            return listO00ooOo0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return o00ooOO(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C2602o0O000o0.o00OoOo0(array, comparator);
        return C2602o0O000o0.OooOo00(array);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> int o00oOo0O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(it.next()).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> double o00oOo0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    public static final double o00oOoO(@InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfByte")
    public static final int o00oOoO0(@InterfaceC1993ka Iterable<Byte> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o00oOoOO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfFloat")
    public static final float o00oOoOo(@InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @InterfaceC4629ooOoO0
    public static final <T> T o00oOoo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    public static final int o00oOoo0(@InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00oOooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends T> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "other");
        Set<T> setO00ooOoO = o00ooOoO(iterable);
        C3115o0oooo.o00000O(setO00ooOoO, iterable2);
        return setO00ooOoO;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> int o00oOooo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(it.next()).intValue();
        }
        return iIntValue;
    }

    @InterfaceC1993ka
    public static final byte[] o00oo(@InterfaceC1993ka Collection<Byte> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = it.next().byteValue();
            i++;
        }
        return bArr;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> long o00oo0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(it.next()).longValue();
        }
        return jLongValue;
    }

    public static <T> T o00oo000(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) o00oO00O((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    public static final long o00oo00O(@InterfaceC1993ka Iterable<Long> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> long o00oo0O(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(it.next()).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> int o00oo0O0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(it.next()).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfShort")
    public static final int o00oo0OO(@InterfaceC1993ka Iterable<Short> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00oo0Oo(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return o00ooOO(iterable);
            }
            if (i == 1) {
                return C3112o0oooOo.OooOO0O(o00O00(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return C3114o0oooOoO.OoooO(arrayList);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00oo0o(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        if (list.isEmpty()) {
            return C3114o0oooOoO.Oooo00o();
        }
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (!interfaceC4234oo0OO00.OooOoO(listIterator.previous()).booleanValue()) {
                listIterator.next();
                int size = list.size() - listIterator.nextIndex();
                if (size == 0) {
                    return C3114o0oooOoO.Oooo00o();
                }
                ArrayList arrayList = new ArrayList(size);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
                return arrayList;
            }
        }
        return o00ooOO(list);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00oo0o0(@InterfaceC1993ka List<? extends T> list, int i) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int size = list.size();
        if (i >= size) {
            return o00ooOO(list);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(o00OO0O(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00oo0oO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                break;
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> HashSet<T> o00ooO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return (HashSet) o00ooO0(iterable, new HashSet(L0.OooOO0(C3117o0oooo00.Ooooo00(iterable, 12))));
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o00ooO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    @InterfaceC1993ka
    public static final char[] o00ooO00(@InterfaceC1993ka Collection<Character> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        char[] cArr = new char[collection.size()];
        Iterator<Character> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            cArr[i] = it.next().charValue();
            i++;
        }
        return cArr;
    }

    @InterfaceC1993ka
    public static final double[] o00ooO0O(@InterfaceC1993ka Collection<Double> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator<Double> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr[i] = it.next().doubleValue();
            i++;
        }
        return dArr;
    }

    @InterfaceC1993ka
    public static final float[] o00ooO0o(@InterfaceC1993ka Collection<Float> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = it.next().floatValue();
            i++;
        }
        return fArr;
    }

    @InterfaceC1993ka
    public static <T> List<T> o00ooOO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C3114o0oooOoO.OoooO(o00ooOo0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (size != 1) {
            return o00ooOo(collection);
        }
        return C3112o0oooOo.OooOO0O(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    @InterfaceC1993ka
    public static final int[] o00ooOO0(@InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    @InterfaceC1993ka
    public static final long[] o00ooOOo(@InterfaceC1993ka Collection<Long> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    @InterfaceC1993ka
    public static <T> List<T> o00ooOo(@InterfaceC1993ka Collection<? extends T> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        return new ArrayList(collection);
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00ooOo0(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof Collection ? o00ooOo((Collection) iterable) : (List) o00ooO0(iterable, new ArrayList());
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00ooOoO(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) o00ooO0(iterable, new LinkedHashSet());
    }

    @InterfaceC1993ka
    public static <T> Set<T> o00ooOoo(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C5433wq.OooOOo((Set) o00ooO0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C5433wq.OooOO0O();
        }
        if (size != 1) {
            return (Set) o00ooO0(iterable, new LinkedHashSet(L0.OooOO0(collection.size())));
        }
        return C5375vq.OooO0o(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00ooo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends T> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "other");
        Set<T> setO00ooOoO = o00ooOoO(iterable);
        C3115o0oooo.oo000o(setO00ooOoO, iterable2);
        return setO00ooOoO;
    }

    @InterfaceC1993ka
    public static final short[] o00ooo00(@InterfaceC1993ka Collection<Short> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        short[] sArr = new short[collection.size()];
        Iterator<Short> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            sArr[i] = it.next().shortValue();
            i++;
        }
        return sArr;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<List<T>> o00ooo0O(@InterfaceC1993ka Iterable<? extends T> iterable, int i, int i2, boolean z) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C0821Nt.OooO00o(i, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itOooO0O0 = C0821Nt.OooO0O0(iterable.iterator(), i, i2, z, false);
            while (itOooO0O0.hasNext()) {
                arrayList.add((List) itOooO0O0.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (i3 >= 0 && i3 < size) {
            int iOooOoo0 = C0555Ek.OooOoo0(i, size - i3);
            if (iOooOoo0 < i && !z) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iOooOoo0);
            for (int i4 = 0; i4 < iOooOoo0; i4++) {
                arrayList3.add(list.get(i4 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> List<R> o00ooo0o(@InterfaceC1993ka Iterable<? extends T> iterable, int i, int i2, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        C0821Nt.OooO00o(i, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itOooO0O0 = C0821Nt.OooO0O0(iterable.iterator(), i, i2, z, true);
            while (itOooO0O0.hasNext()) {
                arrayList.add(interfaceC4234oo0OO00.OooOoO((List) itOooO0O0.next()));
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        int i3 = 0;
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        C5451x7 c5451x7 = new C5451x7(list);
        while (i3 >= 0 && i3 < size) {
            int iOooOoo0 = C0555Ek.OooOoo0(i, size - i3);
            if (!z && iOooOoo0 < i) {
                break;
            }
            c5451x7.OooO0O0(i3, iOooOoo0 + i3);
            arrayList2.add(interfaceC4234oo0OO00.OooOoO(c5451x7));
            i3 += i2;
        }
        return arrayList2;
    }

    public static /* synthetic */ List o00oooO(Iterable iterable, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o00ooo0O(iterable, i, i2, z);
    }

    public static /* synthetic */ List o00oooOO(Iterable iterable, int i, int i2, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o00ooo0o(iterable, i, i2, z, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static <T> Iterable<C4615ooOo0Oo<T>> o00oooOo(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return new C4617ooOo0OoO(new C3125OooO0Oo(iterable));
    }

    @InterfaceC1993ka
    public static final <T, R, V> List<V> o00oooo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends R> iterable2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), C3117o0oooo00.Ooooo00(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(it.next(), it2.next()));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static <T, R> List<C1996kd<T, R>> o00oooo0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Iterable<? extends R> iterable2) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(iterable2, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), C3117o0oooo00.Ooooo00(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(MB.OooO00o(it.next(), it2.next()));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<C1996kd<T, R>> o00ooooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int length = rArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (T t : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(t, rArr[i]));
            i++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, R, V> List<V> o00ooooo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = rArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (T t : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(t, rArr[i]));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> List<R> o0O00000(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList();
        android.R.color next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(next, next2));
            next = next2;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0O00o0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        if (tArr.length == 0) {
            return o00ooOO(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!C2585o0O000o.o0OO0OoO(tArr, t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final boolean[] o0O0o(@InterfaceC1993ka Collection<Boolean> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = it.next().booleanValue();
            i++;
        }
        return zArr;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0O0ooO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : iterable) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M o0OoO0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : iterable) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o0o0Oo(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            if (rOoooo00 != null) {
                c.add(rOoooo00);
            }
            i = i2;
        }
        return c;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T o0oOO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0oOOo(@InterfaceC1993ka List<? extends T> list, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get(it.next().intValue()));
        }
        return arrayList;
    }

    public static final <T, R extends Comparable<? super R>> void o0ooOO(@InterfaceC1993ka List<T> list, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (list.size() > 1) {
            C3119o0oooo0o.o00o0O(list, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
        }
    }

    public static final <T> T oOO00O(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T oOooo0o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> oo00o(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo00oO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        ArrayList arrayList = new ArrayList();
        C3115o0oooo.oo000o(arrayList, iterable);
        C3115o0oooo.o00ooo(arrayList, interfaceC1367bq);
        return arrayList;
    }

    @InterfaceC0687Ja
    public static final <T> T oo0O(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C oo0o0O0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC4467ooO0o000
    public static final <T> void oo0oOO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
    }

    public static final <T> int oooo00o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        return i;
    }
}
