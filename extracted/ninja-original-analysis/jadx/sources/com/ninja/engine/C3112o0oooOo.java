package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.o0oooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nCollectionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsJVM.kt\nkotlin/collections/CollectionsKt__CollectionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public class C3112o0oooOo {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <E> List<E> OooO() {
        return new O0OO0O0();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <E> List<E> OooO00o(@InterfaceC1993ka List<E> list) {
        C4897ooooo0.OooOOOo(list, "builder");
        return ((O0OO0O0) list).OooOO0O();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <E> List<E> OooO0O0(int i, InterfaceC4234oo0OO00<? super List<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        List listOooOO0 = OooOO0(i);
        interfaceC4234oo0OO00.OooOoO(listOooOO0);
        return OooO00o(listOooOO0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final <E> List<E> OooO0OO(InterfaceC4234oo0OO00<? super List<E>, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        List listOooO = OooO();
        interfaceC4234oo0OO00.OooOoO(listOooO);
        return OooO00o(listOooO);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final int OooO0Oo(int i) {
        if (i < 0) {
            if (!C1759hg.OooO00o(1, 3, 0)) {
                throw new ArithmeticException("Count overflow has happened.");
            }
            C3114o0oooOoO.OoooOo0();
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final Object[] OooO0o(Collection<?> collection) {
        C4897ooooo0.OooOOOo(collection, "collection");
        return C3107o0oooO0O.OooO00o(collection);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    @InterfaceC5299ui
    public static final int OooO0o0(int i) {
        if (i < 0) {
            if (!C1759hg.OooO00o(1, 3, 0)) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            C3114o0oooOoO.OoooOoO();
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T[] OooO0oO(Collection<?> collection, T[] tArr) {
        C4897ooooo0.OooOOOo(collection, "collection");
        C4897ooooo0.OooOOOo(tArr, "array");
        return (T[]) C3107o0oooO0O.OooO0O0(collection, tArr);
    }

    @InterfaceC1993ka
    public static final <T> Object[] OooO0oo(@InterfaceC1993ka T[] tArr, boolean z) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (z && C4897ooooo0.OooO0oO(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <E> List<E> OooOO0(int i) {
        return new O0OO0O0(i);
    }

    @InterfaceC1993ka
    public static <T> List<T> OooOO0O(T t) {
        List<T> listSingletonList = Collections.singletonList(t);
        C4897ooooo0.OooOOOO(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<T> OooOO0o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        List<T> listO00ooOo0 = C3124o0ooooo0.o00ooOo0(iterable);
        Collections.shuffle(listO00ooOo0);
        return listO00ooOo0;
    }

    @InterfaceC1993ka
    public static <T> T[] OooOOO(int i, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        if (i < tArr.length) {
            tArr[i] = null;
        }
        return tArr;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<T> OooOOO0(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Random random) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(random, "random");
        List<T> listO00ooOo0 = C3124o0ooooo0.o00ooOo0(iterable);
        Collections.shuffle(listO00ooOo0, random);
        return listO00ooOo0;
    }

    @InterfaceC4629ooOoO0
    public static final <T> List<T> OooOOOO(Enumeration<T> enumeration) {
        C4897ooooo0.OooOOOo(enumeration, "<this>");
        ArrayList list = Collections.list(enumeration);
        C4897ooooo0.OooOOOO(list, "list(...)");
        return list;
    }
}
