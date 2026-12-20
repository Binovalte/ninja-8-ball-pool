package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,1618:1\n1#2:1619\n948#3,2:1620\n948#3,2:1622\n948#3,2:1624\n948#3,2:1626\n948#3,2:1628\n948#3,2:1630\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n*L\n1587#1:1620,2\n1596#1:1622,2\n1597#1:1624,2\n1607#1:1626,2\n1608#1:1628,2\n1609#1:1630,2\n*E\n"})
public final class C5030qb {

    @InterfaceC1993ka
    public static final Object[] OooO00o = new Object[0];

    @InterfaceC1993ka
    public static final AbstractC4967pb<Object> OooO0O0 = new C4943p8(0);

    @InterfaceC1993ka
    public static final <E> C4943p8<E> OooO(E e, E e2) {
        C4943p8<E> c4943p8 = new C4943p8<>(2);
        c4943p8.OoooOoO(e);
        c4943p8.OoooOoO(e2);
        return c4943p8;
    }

    public static final void OooO0Oo(List<?> list, int i) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + size + " elements.");
        }
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooO0o() {
        AbstractC4967pb<E> abstractC4967pb = (AbstractC4967pb<E>) OooO0O0;
        C4897ooooo0.OooOOO(abstractC4967pb, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return abstractC4967pb;
    }

    public static final void OooO0o0(List<?> list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i + ") is less than 0.");
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    @InterfaceC1993ka
    public static final <E> C4943p8<E> OooO0oO() {
        return new C4943p8<>(0, 1, null);
    }

    @InterfaceC1993ka
    public static final <E> C4943p8<E> OooO0oo(E e) {
        C4943p8<E> c4943p8 = new C4943p8<>(1);
        c4943p8.OoooOoO(e);
        return c4943p8;
    }

    @InterfaceC1993ka
    public static final <E> C4943p8<E> OooOO0(E e, E e2, E e3) {
        C4943p8<E> c4943p8 = new C4943p8<>(3);
        c4943p8.OoooOoO(e);
        c4943p8.OoooOoO(e2);
        c4943p8.OoooOoO(e3);
        return c4943p8;
    }

    @InterfaceC1993ka
    public static final <E> C4943p8<E> OooOO0O(@InterfaceC1993ka E... eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        C4943p8<E> c4943p8 = new C4943p8<>(eArr.length);
        c4943p8.oo0o0Oo(eArr);
        return c4943p8;
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooOO0o() {
        AbstractC4967pb<E> abstractC4967pb = (AbstractC4967pb<E>) OooO0O0;
        C4897ooooo0.OooOOO(abstractC4967pb, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return abstractC4967pb;
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooOOO(E e, E e2) {
        return OooO(e, e2);
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooOOO0(E e) {
        return OooO0oo(e);
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooOOOO(E e, E e2, E e3) {
        return OooOO0(e, e2, e3);
    }

    @InterfaceC1993ka
    public static final <E> AbstractC4967pb<E> OooOOOo(@InterfaceC1993ka E... eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        C4943p8 c4943p8 = new C4943p8(eArr.length);
        c4943p8.oo0o0Oo(eArr);
        return c4943p8;
    }
}
