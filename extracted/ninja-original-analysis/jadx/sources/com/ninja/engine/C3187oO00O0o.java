package com.ninja.engine;

import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.oO00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3187oO00O0o {

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenComparator$1\n*L\n1#1,328:1\n*E\n"})
    public static final class OooO<T> implements Comparator {
        public final /* synthetic */ Comparator<T> OooO00o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, T, Integer> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO(Comparator<T> comparator, InterfaceC4244oo0OO0oo<? super T, ? super T, Integer> interfaceC4244oo0OO0oo) {
            this.OooO00o = comparator;
            this.OooO0O0 = interfaceC4244oo0OO0oo;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.OooO00o.compare(t, t2);
            return iCompare != 0 ? iCompare : this.OooO0O0.Ooooo00(t, t2).intValue();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO00o */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
    public static final class OooO00o<T> implements Comparator {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, Comparable<?>> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            InterfaceC4234oo0OO00<T, Comparable<?>> interfaceC4234oo0OO00 = this.OooO00o;
            return C3187oO00O0o.OooOO0o(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO00.OooOoO(t2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$3\n*L\n1#1,328:1\n*E\n"})
    public static final class OooO0O0<T> implements Comparator {
        public final /* synthetic */ Comparator<? super K> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(Comparator<? super K> comparator, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Comparator<? super K> comparator = this.OooO00o;
            InterfaceC4234oo0OO00<T, K> interfaceC4234oo0OO00 = this.OooO0O0;
            return comparator.compare((Object) interfaceC4234oo0OO00.OooOoO(t), (Object) interfaceC4234oo0OO00.OooOoO(t2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0OO */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n*L\n1#1,328:1\n*E\n"})
    public static final class OooO0OO<T> implements Comparator {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, Comparable<?>> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            InterfaceC4234oo0OO00<T, Comparable<?>> interfaceC4234oo0OO00 = this.OooO00o;
            return C3187oO00O0o.OooOO0o(interfaceC4234oo0OO00.OooOoO(t2), interfaceC4234oo0OO00.OooOoO(t));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$2\n*L\n1#1,328:1\n*E\n"})
    public static final class C3188OooO0Oo<T> implements Comparator {
        public final /* synthetic */ Comparator<? super K> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C3188OooO0Oo(Comparator<? super K> comparator, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Comparator<? super K> comparator = this.OooO00o;
            InterfaceC4234oo0OO00<T, K> interfaceC4234oo0OO00 = this.OooO0O0;
            return comparator.compare((Object) interfaceC4234oo0OO00.OooOoO(t2), (Object) interfaceC4234oo0OO00.OooOoO(t));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0o */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n*L\n1#1,328:1\n*E\n"})
    public static final class OooO0o<T> implements Comparator {
        public final /* synthetic */ Comparator<T> OooO00o;
        public final /* synthetic */ Comparator<? super K> OooO0O0;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0OO;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = comparator2;
            this.OooO0OO = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.OooO00o.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.OooO0O0;
            InterfaceC4234oo0OO00<T, K> interfaceC4234oo0OO00 = this.OooO0OO;
            return comparator.compare((Object) interfaceC4234oo0OO00.OooOoO(t), (Object) interfaceC4234oo0OO00.OooOoO(t2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n*L\n1#1,328:1\n*E\n"})
    public static final class C3189OooO0o0<T> implements Comparator {
        public final /* synthetic */ Comparator<T> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, Comparable<?>> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C3189OooO0o0(Comparator<T> comparator, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.OooO00o.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            InterfaceC4234oo0OO00<T, Comparable<?>> interfaceC4234oo0OO00 = this.OooO0O0;
            return C3187oO00O0o.OooOO0o(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO00.OooOoO(t2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$1\n*L\n1#1,328:1\n*E\n"})
    public static final class C3190OooO0oO<T> implements Comparator {
        public final /* synthetic */ Comparator<T> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, Comparable<?>> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C3190OooO0oO(Comparator<T> comparator, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.OooO00o.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            InterfaceC4234oo0OO00<T, Comparable<?>> interfaceC4234oo0OO00 = this.OooO0O0;
            return C3187oO00O0o.OooOO0o(interfaceC4234oo0OO00.OooOoO(t2), interfaceC4234oo0OO00.OooOoO(t));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00O0o$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$2\n*L\n1#1,328:1\n*E\n"})
    public static final class C3191OooO0oo<T> implements Comparator {
        public final /* synthetic */ Comparator<T> OooO00o;
        public final /* synthetic */ Comparator<? super K> OooO0O0;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0OO;

        /* JADX WARN: Multi-variable type inference failed */
        public C3191OooO0oo(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = comparator;
            this.OooO0O0 = comparator2;
            this.OooO0OO = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.OooO00o.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.OooO0O0;
            InterfaceC4234oo0OO00<T, K> interfaceC4234oo0OO00 = this.OooO0OO;
            return comparator.compare((Object) interfaceC4234oo0OO00.OooOoO(t2), (Object) interfaceC4234oo0OO00.OooOoO(t));
        }
    }

    public static final int OooO(InterfaceC4234oo0OO00[] interfaceC4234oo0OO00Arr, Object obj, Object obj2) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00Arr, "$selectors");
        return OooOOOo(obj, obj2, interfaceC4234oo0OO00Arr);
    }

    @InterfaceC4629ooOoO0
    public static final <T> Comparator<T> OooO0o(InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new OooO00o(interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T, K> Comparator<T> OooO0oO(Comparator<? super K> comparator, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new OooO0O0(comparator, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> OooO0oo(@InterfaceC1993ka final InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>>... interfaceC4234oo0OO00Arr) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00Arr, "selectors");
        if (interfaceC4234oo0OO00Arr.length > 0) {
            return new Comparator() { // from class: com.ninja.engine.ooOOooOo
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C3187oO00O0o.OooO(interfaceC4234oo0OO00Arr, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @InterfaceC4629ooOoO0
    public static final <T> Comparator<T> OooOO0(InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new OooO0OO(interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T, K> Comparator<T> OooOO0O(Comparator<? super K> comparator, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new C3188OooO0Oo(comparator, interfaceC4234oo0OO00);
    }

    public static <T extends Comparable<?>> int OooOO0o(@InterfaceC0687Ja T t, @InterfaceC0687Ja T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }

    @InterfaceC4629ooOoO0
    public static final <T, K> int OooOOO(T t, T t2, Comparator<? super K> comparator, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return comparator.compare(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO00.OooOoO(t2));
    }

    @InterfaceC4629ooOoO0
    public static final <T> int OooOOO0(T t, T t2, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return OooOO0o(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO00.OooOoO(t2));
    }

    public static final <T> int OooOOOO(T t, T t2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>>... interfaceC4234oo0OO00Arr) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00Arr, "selectors");
        if (interfaceC4234oo0OO00Arr.length > 0) {
            return OooOOOo(t, t2, interfaceC4234oo0OO00Arr);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final <T> int OooOOOo(T t, T t2, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>>[] interfaceC4234oo0OO00Arr) {
        for (InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00 : interfaceC4234oo0OO00Arr) {
            int iOooOO0o = OooOO0o(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO00.OooOoO(t2));
            if (iOooOO0o != 0) {
                return iOooOO0o;
            }
        }
        return 0;
    }

    @InterfaceC4629ooOoO0
    public static final <T extends Comparable<? super T>> Comparator<T> OooOOo() {
        return OooOOoo(OooOOo0());
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> Comparator<T> OooOOo0() {
        U8 u8 = U8.OooO00o;
        C4897ooooo0.OooOOO(u8, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder> }");
        return u8;
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> OooOOoo(@InterfaceC1993ka final Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return new Comparator() { // from class: com.ninja.engine.oO00O0o0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3187oO00O0o.OooOo00(comparator, obj, obj2);
            }
        };
    }

    @InterfaceC1993ka
    public static <T extends Comparable<? super T>> Comparator<T> OooOo() {
        C2071ln c2071ln = C2071ln.OooO00o;
        C4897ooooo0.OooOOO(c2071ln, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder> }");
        return c2071ln;
    }

    @InterfaceC4629ooOoO0
    public static final <T extends Comparable<? super T>> Comparator<T> OooOo0() {
        return OooOo0O(OooOOo0());
    }

    public static final int OooOo00(Comparator comparator, Object obj, Object obj2) {
        C4897ooooo0.OooOOOo(comparator, "$comparator");
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return comparator.compare(obj, obj2);
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> OooOo0O(@InterfaceC1993ka final Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return new Comparator() { // from class: com.ninja.engine.oO000oo
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3187oO00O0o.OooOo0o(comparator, obj, obj2);
            }
        };
    }

    public static final int OooOo0o(Comparator comparator, Object obj, Object obj2) {
        C4897ooooo0.OooOOOo(comparator, "$comparator");
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return comparator.compare(obj, obj2);
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> OooOoO(@InterfaceC1993ka final Comparator<T> comparator, @InterfaceC1993ka final Comparator<? super T> comparator2) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(comparator2, "comparator");
        return new Comparator() { // from class: com.ninja.engine.oO0O0OoO
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3187oO00O0o.OooOoOO(comparator, comparator2, obj, obj2);
            }
        };
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> OooOoO0(@InterfaceC1993ka Comparator<T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        if (comparator instanceof C2143mn) {
            return ((C2143mn) comparator).OooO00o();
        }
        Comparator<T> c2143mn = U8.OooO00o;
        if (C4897ooooo0.OooO0oO(comparator, c2143mn)) {
            C2071ln c2071ln = C2071ln.OooO00o;
            C4897ooooo0.OooOOO(c2071ln, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed> }");
            return c2071ln;
        }
        if (C4897ooooo0.OooO0oO(comparator, C2071ln.OooO00o)) {
            C4897ooooo0.OooOOO(c2143mn, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed> }");
        } else {
            c2143mn = new C2143mn<>(comparator);
        }
        return c2143mn;
    }

    public static final int OooOoOO(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        C4897ooooo0.OooOOOo(comparator, "$this_then");
        C4897ooooo0.OooOOOo(comparator2, "$comparator");
        int iCompare = comparator.compare(obj, obj2);
        return iCompare != 0 ? iCompare : comparator2.compare(obj, obj2);
    }

    @InterfaceC4629ooOoO0
    public static final <T, K> Comparator<T> OooOoo(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(comparator2, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new OooO0o(comparator, comparator2, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T> Comparator<T> OooOoo0(Comparator<T> comparator, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new C3189OooO0o0(comparator, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T> Comparator<T> OooOooO(Comparator<T> comparator, InterfaceC4234oo0OO00<? super T, ? extends Comparable<?>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new C3190OooO0oO(comparator, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T, K> Comparator<T> OooOooo(Comparator<T> comparator, Comparator<? super K> comparator2, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(comparator2, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new C3191OooO0oo(comparator, comparator2, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final <T> Comparator<T> Oooo000(Comparator<T> comparator, InterfaceC4244oo0OO0oo<? super T, ? super T, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "comparison");
        return new OooO(comparator, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T> Comparator<T> Oooo00O(@InterfaceC1993ka final Comparator<T> comparator, @InterfaceC1993ka final Comparator<? super T> comparator2) {
        C4897ooooo0.OooOOOo(comparator, "<this>");
        C4897ooooo0.OooOOOo(comparator2, "comparator");
        return new Comparator() { // from class: com.ninja.engine.oO0Oo0Oo
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3187oO00O0o.Oooo00o(comparator, comparator2, obj, obj2);
            }
        };
    }

    public static final int Oooo00o(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        C4897ooooo0.OooOOOo(comparator, "$this_thenDescending");
        C4897ooooo0.OooOOOo(comparator2, "$comparator");
        int iCompare = comparator.compare(obj, obj2);
        return iCompare != 0 ? iCompare : comparator2.compare(obj2, obj);
    }
}
