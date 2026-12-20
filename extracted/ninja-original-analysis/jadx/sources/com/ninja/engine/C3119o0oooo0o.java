package com.ninja.engine;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.o0oooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3119o0oooo0o extends C3118o0oooo0O {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <T> void Ooooooo(List<T> list, T t) {
        C4897ooooo0.OooOOOo(list, "<this>");
        Collections.fill(list, t);
    }

    public static <T extends Comparable<? super T>> void o00O0O(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use sortWith(Comparator(comparison)) instead.", replaceWith = @InterfaceC0661Il(expression = "this.sortWith(Comparator(comparison))", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> void o00Oo0(List<T> list, InterfaceC4244oo0OO0oo<? super T, ? super T, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "comparison");
        throw new C1895ja(null, 1, null);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use sortWith(comparator) instead.", replaceWith = @InterfaceC0661Il(expression = "this.sortWith(comparator)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> void o00Ooo(List<T> list, Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        throw new C1895ja(null, 1, null);
    }

    public static <T> void o00o0O(@InterfaceC1993ka List<T> list, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <T> void o0OoOo0(List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        Collections.shuffle(list);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <T> void ooOO(List<T> list, Random random) {
        C4897ooooo0.OooOOOo(list, "<this>");
        C4897ooooo0.OooOOOo(random, "random");
        Collections.shuffle(list, random);
    }
}
