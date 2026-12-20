package com.ninja.engine;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nGrouping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n1#1,291:1\n80#1,6:292\n53#1:298\n80#1,6:299\n80#1,6:305\n53#1:311\n80#1,6:312\n80#1,6:318\n53#1:324\n80#1,6:325\n80#1,6:331\n189#1:337\n80#1,6:338\n*S KotlinDebug\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n53#1:292,6\n112#1:298\n112#1:299,6\n143#1:305,6\n164#1:311\n164#1:312,6\n189#1:318,6\n211#1:324\n211#1:325,6\n239#1:331,6\n257#1:337\n257#1:338,6\n*E\n"})
public class C4384oo0ooOoo extends C4382oo0ooOo {
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R, M extends Map<? super K, R>> M OooO(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka M m, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            K kOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            android.R.color colorVar = (Object) m.get(kOooO00o);
            if (colorVar == null && !m.containsKey(kOooO00o)) {
                colorVar = (Object) r;
            }
            m.put(kOooO00o, interfaceC4244oo0OO0oo.Ooooo00(colorVar, next));
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R> Map<K, R> OooO0OO(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super K, ? super R, ? super T, ? super Boolean, ? extends R> interfaceC4247oo0OOOo) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4247oo0OOOo, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            android.R.bool boolVar = (Object) linkedHashMap.get(objOooO00o);
            linkedHashMap.put(objOooO00o, interfaceC4247oo0OOOo.Oooo0o0(objOooO00o, boolVar, next, Boolean.valueOf(boolVar == null && !linkedHashMap.containsKey(objOooO00o))));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R, M extends Map<? super K, R>> M OooO0Oo(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super K, ? super R, ? super T, ? super Boolean, ? extends R> interfaceC4247oo0OOOo) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4247oo0OOOo, "operation");
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            android.R.bool boolVar = (Object) m.get(objOooO00o);
            m.put(objOooO00o, interfaceC4247oo0OOOo.Oooo0o0(objOooO00o, boolVar, next, Boolean.valueOf(boolVar == null && !m.containsKey(objOooO00o))));
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R> Map<K, R> OooO0o(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super T, ? extends R> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super K, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "initialValueSelector");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            R rOoooo00 = (Object) linkedHashMap.get(objOooO00o);
            if (rOoooo00 == null && !linkedHashMap.containsKey(objOooO00o)) {
                rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(objOooO00o, next);
            }
            linkedHashMap.put(objOooO00o, interfaceC4245oo0OOO00.OooOo0o(objOooO00o, rOoooo00, next));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, Integer>> M OooO0o0(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka M m) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            K kOooO00o = interfaceC4380oo0ooOOO.OooO00o(itOooO0O0.next());
            Object obj = m.get(kOooO00o);
            if (obj == null && !m.containsKey(kOooO00o)) {
                obj = 0;
            }
            m.put(kOooO00o, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R> Map<K, R> OooO0oO(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            K kOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            android.R.color colorVar = (Object) linkedHashMap.get(kOooO00o);
            if (colorVar == null && !linkedHashMap.containsKey(kOooO00o)) {
                colorVar = (Object) r;
            }
            linkedHashMap.put(kOooO00o, interfaceC4244oo0OO0oo.Ooooo00(colorVar, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K, R, M extends Map<? super K, R>> M OooO0oo(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super T, ? extends R> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super K, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "initialValueSelector");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<T> itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            ?? next = itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(next);
            R rOoooo00 = (Object) m.get(objOooO00o);
            if (rOoooo00 == null && !m.containsKey(objOooO00o)) {
                rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(objOooO00o, next);
            }
            m.put(objOooO00o, interfaceC4245oo0OOO00.OooOo0o(objOooO00o, rOoooo00, next));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <S, T extends S, K> Map<K, S> OooOO0(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super K, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            S sOooOo0o = (Object) itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(sOooOo0o);
            android.R.bool boolVar = (Object) linkedHashMap.get(objOooO00o);
            if (!(boolVar == null && !linkedHashMap.containsKey(objOooO00o))) {
                sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(objOooO00o, boolVar, sOooOo0o);
            }
            linkedHashMap.put(objOooO00o, sOooOo0o);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <S, T extends S, K, M extends Map<? super K, S>> M OooOO0O(@InterfaceC1993ka InterfaceC4380oo0ooOOO<T, ? extends K> interfaceC4380oo0ooOOO, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super K, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4380oo0ooOOO, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator itOooO0O0 = interfaceC4380oo0ooOOO.OooO0O0();
        while (itOooO0O0.hasNext()) {
            S sOooOo0o = (Object) itOooO0O0.next();
            Object objOooO00o = interfaceC4380oo0ooOOO.OooO00o(sOooOo0o);
            android.R.bool boolVar = (Object) m.get(objOooO00o);
            if (!(boolVar == null && !m.containsKey(objOooO00o))) {
                sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(objOooO00o, boolVar, sOooOo0o);
            }
            m.put(objOooO00o, sOooOo0o);
        }
        return m;
    }
}
