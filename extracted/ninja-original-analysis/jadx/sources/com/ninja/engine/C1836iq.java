package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.ninja.engine.iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_SequencesJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,172:1\n1433#2,14:173\n1839#2,14:187\n*S KotlinDebug\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n*L\n89#1:173,14\n126#1:187,14\n*E\n"})
public class C1836iq extends C1775hq {

    /* JADX INFO: renamed from: com.ninja.engine.iq$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Object, Boolean> {
        public final /* synthetic */ Class<R> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Class<R> cls) {
            super(1);
            this.OooOo00 = cls;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC0687Ja Object obj) {
            return Boolean.valueOf(this.OooOo00.isInstance(obj));
        }
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Double OooOo(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000O(interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <R> InterfaceC1367bq<R> OooOo0(@InterfaceC1993ka InterfaceC1367bq<?> interfaceC1367bq, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(cls, "klass");
        InterfaceC1367bq<R> interfaceC1367bqO00o0O = C1911jq.o00o0O(interfaceC1367bq, new OooO00o(cls));
        C4897ooooo0.OooOOO(interfaceC1367bqO00o0O, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesJvmKt.filterIsInstance>");
        return interfaceC1367bqO00o0O;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super R>, R> C OooOo0O(@InterfaceC1993ka InterfaceC1367bq<?> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka Class<R> cls) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(cls, "klass");
        for (Object obj : interfaceC1367bq) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Comparable OooOo0o(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000O0oo(interfaceC1367bq);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T OooOoO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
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

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Float OooOoO0(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000OO00(interfaceC1367bq);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object OooOoOO(InterfaceC1367bq interfaceC1367bq, Comparator comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C1911jq.o000OOo0(interfaceC1367bq, comparator);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Double OooOoo(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000o00O(interfaceC1367bq);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Comparable OooOoo0(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000o00(interfaceC1367bq);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Float OooOooO(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1911jq.o000o00o(interfaceC1367bq);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T OooOooo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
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

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> SortedSet<T> Oooo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return (SortedSet) C1911jq.o00O0o0O(interfaceC1367bq, new TreeSet());
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Object Oooo000(InterfaceC1367bq interfaceC1367bq, Comparator comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C1911jq.o000o0OO(interfaceC1367bq, comparator);
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigDecimal Oooo00O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(it.next()));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> BigInteger Oooo00o(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(it.next()));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC1993ka
    public static final <T> SortedSet<T> Oooo0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return (SortedSet) C1911jq.o00O0o0O(interfaceC1367bq, new TreeSet(comparator));
    }
}
