package com.ninja.engine;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
public final class o0OO0O00 {
    public static final <T> int OooO(T[] tArr, int i, int i2) {
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            T t = tArr[i + i3];
            iHashCode = (iHashCode * 31) + (t != null ? t.hashCode() : 0);
        }
        return iHashCode;
    }

    @InterfaceC1993ka
    public static final <E> E[] OooO0Oo(int i) {
        if (i >= 0) {
            return (E[]) new Object[i];
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    public static final <E> void OooO0o(@InterfaceC1993ka E[] eArr, int i) {
        C4897ooooo0.OooOOOo(eArr, "<this>");
        eArr[i] = null;
    }

    @InterfaceC1993ka
    public static final <T> T[] OooO0o0(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        C4897ooooo0.OooOOOO(tArr2, "copyOf(...)");
        return tArr2;
    }

    public static final <E> void OooO0oO(@InterfaceC1993ka E[] eArr, int i, int i2) {
        C4897ooooo0.OooOOOo(eArr, "<this>");
        while (i < i2) {
            OooO0o(eArr, i);
            i++;
        }
    }

    public static final <T> boolean OooO0oo(T[] tArr, int i, int i2, List<?> list) {
        if (i2 != list.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!C4897ooooo0.OooO0oO(tArr[i + i3], list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static final <T> String OooOO0(T[] tArr, int i, int i2, Collection<? extends T> collection) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            T t = tArr[i + i3];
            if (t == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(t);
            }
        }
        sb.append("]");
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }
}
