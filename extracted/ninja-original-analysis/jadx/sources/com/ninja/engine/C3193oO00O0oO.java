package com.ninja.engine;

import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.oO00O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3193oO00O0oO extends C3786oOo00OO0 {
    @InterfaceC5048qt(version = "1.4")
    public static final <T> T o000000(T t, @InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "other");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        for (T t2 : tArr) {
            if (comparator.compare(t, t2) > 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.1")
    public static final <T> T o000OOo(T t, T t2, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return comparator.compare(t, t2) <= 0 ? t : t2;
    }

    @InterfaceC5048qt(version = "1.1")
    public static final <T> T o0O0O00(T t, T t2, T t3, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (T) o000OOo(t, o000OOo(t2, t3, comparator), comparator);
    }

    @InterfaceC5048qt(version = "1.1")
    public static final <T> T o0OO00O(T t, T t2, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return comparator.compare(t, t2) >= 0 ? t : t2;
    }

    @InterfaceC5048qt(version = "1.1")
    public static final <T> T o0Oo0oo(T t, T t2, T t3, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (T) o0OO00O(t, o0OO00O(t2, t3, comparator), comparator);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T> T oo0o0Oo(T t, @InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "other");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        for (T t2 : tArr) {
            if (comparator.compare(t, t2) < 0) {
                t = t2;
            }
        }
        return t;
    }
}
