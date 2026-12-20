package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.ninja.engine.o0ooooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_CollectionsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1963#2,14:169\n2333#2,14:183\n*S KotlinDebug\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n*L\n89#1:169,14\n126#1:183,14\n*E\n"})
public class C3122o0ooooOo extends C3120o0ooooO0 {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Double o000(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00OoOo(iterable);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Comparable o0000o(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00Oo00o(iterable);
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0000o0O(@InterfaceC1993ka Iterable<?> iterable, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(cls, "klass");
        return (List) o0000o0o(iterable, new ArrayList(), cls);
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super R>, R> C o0000o0o(@InterfaceC1993ka Iterable<?> iterable, @InterfaceC1993ka C c, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(cls, "klass");
        for (Object obj : iterable) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Double o0000oO0(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00Oo0O0(iterable);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Float o0000oOO(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00Oo0O(iterable);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T o0000oOo(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
            do {
                T next2 = it.next();
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    next = next2;
                    rOooOoO = rOooOoO2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object o0000oo0(Iterable iterable, Comparator comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C3124o0ooooo0.o00Oo0oO(iterable, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Comparable o0000ooO(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00OoOo0(iterable);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> SortedSet<T> o000O00(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return (SortedSet) C3124o0ooooo0.o00ooO0(iterable, new TreeSet());
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Float o000O000(Iterable iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return C3124o0ooooo0.o00OoOoo(iterable);
    }

    @InterfaceC1993ka
    public static final <T> SortedSet<T> o000O00O(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (SortedSet) C3124o0ooooo0.o00ooO0(iterable, new TreeSet(comparator));
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigDecimal o000O0O(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(it.next()));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object o000O0o(Iterable iterable, Comparator comparator) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C3124o0ooooo0.o00Ooo0o(iterable, comparator);
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigInteger o000Oo0(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(it.next()));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T o000OoO(Iterable<? extends T> iterable, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
            do {
                T next2 = it.next();
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    next = next2;
                    rOooOoO = rOooOoO2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    public static <T> void o000Ooo(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "<this>");
        Collections.reverse(list);
    }
}
