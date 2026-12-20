package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,3112:1\n179#1,2:3113\n316#1,7:3115\n1324#1,3:3123\n739#1,4:3126\n704#1,4:3130\n722#1,4:3134\n775#1,4:3138\n1017#1,3:3142\n1020#1,3:3152\n1037#1,3:3155\n1040#1,3:3165\n1324#1,3:3182\n1313#1,2:3185\n1#2:3122\n372#3,7:3145\n372#3,7:3158\n372#3,7:3168\n372#3,7:3175\n*S KotlinDebug\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n87#1:3113,2\n99#1:3115,7\n458#1:3123,3\n658#1:3126,4\n674#1:3130,4\n689#1:3134,4\n760#1:3138,4\n988#1:3142,3\n988#1:3152,3\n1003#1:3155,3\n1003#1:3165,3\n1106#1:3182,3\n1144#1:3185,2\n988#1:3145,7\n1003#1:3158,7\n1019#1:3168,7\n1039#1:3175,7\n*E\n"})
public class C1911jq extends C1836iq {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO */
    public /* synthetic */ class OooO<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<InterfaceC1367bq<? extends R>, Iterator<? extends R>> {
        public static final OooO OooOoo0 = null;

        static {
            OooOoo0 = new OooO();
        }

        public OooO() {
            super(1, InterfaceC1367bq.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Object r1) {
            return o000OOo((InterfaceC1367bq) r1);
        }

        @InterfaceC1993ka
        public final Iterator<R> o000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends R> r2) {
            C4897ooooo0.OooOOOo(r2, "p0");
            return r2.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO00o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,70:1\n2921#2:71\n*E\n"})
    public static final class OooO00o<T> implements Iterable<T>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ InterfaceC1367bq OooOOoo;

        public OooO00o(InterfaceC1367bq r1) {
            this.OooOOoo = r1;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooOOoo.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0O0 */
    public static final class OooO0O0<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public static final OooO0O0 OooOo00 = null;

        static {
            OooOo00 = new OooO0O0();
        }

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final T OooOoO(T r1) {
            return r1;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0OO */
    public static final class OooO0OO<T> extends O000OO0O implements InterfaceC4234oo0OO00<Integer, T> {
        public final /* synthetic */ int OooOo00;

        public OooO0OO(int r1) {
            this.OooOo00 = r1;
            super(1);
        }

        public final T OooO0OO(int r3) {
            throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + this.OooOo00 + '.');
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Integer r1) {
            return OooO0OO(r1.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1912OooO0Oo<T> extends O000OO0O implements InterfaceC4234oo0OO00<C4615ooOo0Oo<? extends T>, Boolean> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Integer, T, Boolean> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C1912OooO0Oo(InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @InterfaceC1993ka
        public final Boolean OooO0OO(@InterfaceC1993ka C4615ooOo0Oo<? extends T> r3) {
            C4897ooooo0.OooOOOo(r3, "it");
            return this.OooOo00.Ooooo00(Integer.valueOf(r3.OooO0o0()), r3.OooO0o());
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
            return OooO0OO((C4615ooOo0Oo) r1);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0o */
    @InterfaceC1585eu({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$filterIsInstance$1\n*L\n1#1,3112:1\n*E\n"})
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<Object, Boolean> {
        public static final OooO0o OooOo00 = null;

        static {
            OooOo00 = new OooO0o();
        }

        public OooO0o() {
            super(1);
        }

        @InterfaceC1993ka
        public final Boolean OooO0OO(@InterfaceC0687Ja Object r3) {
            C4897ooooo0.OooOoO0(3, "R");
            return Boolean.valueOf(r3 instanceof Object);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
            return OooO0OO(r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0o0, reason: case insensitive filesystem */
    public static final class C1913OooO0o0<T> extends O000OO0O implements InterfaceC4234oo0OO00<C4615ooOo0Oo<? extends T>, T> {
        public static final C1913OooO0o0 OooOo00 = null;

        static {
            OooOo00 = new C1913OooO0o0();
        }

        public C1913OooO0o0() {
            super(1);
        }

        public final T OooO0OO(@InterfaceC1993ka C4615ooOo0Oo<? extends T> r2) {
            C4897ooooo0.OooOOOo(r2, "it");
            return r2.OooO0o();
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Object r1) {
            return OooO0OO((C4615ooOo0Oo) r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0oO, reason: case insensitive filesystem */
    public static final class C1914OooO0oO<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
        public static final C1914OooO0oO OooOo00 = null;

        static {
            OooOo00 = new C1914OooO0oO();
        }

        public C1914OooO0oO() {
            super(1);
        }

        @InterfaceC1993ka
        public final Boolean OooO0OO(@InterfaceC0687Ja T r1) {
            if (r1 != null) goto L4;
            boolean r2 = true;
        L6:
            return Boolean.valueOf(r2);
        L4:
            r2 = false;
            goto L6
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
            return OooO0OO(r1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0oo, reason: case insensitive filesystem */
    public /* synthetic */ class C1915OooO0oo<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Iterable<? extends R>, Iterator<? extends R>> {
        public static final C1915OooO0oo OooOoo0 = null;

        static {
            OooOoo0 = new C1915OooO0oo();
        }

        public C1915OooO0oo() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Object r1) {
            return o000OOo((Iterable) r1);
        }

        @InterfaceC1993ka
        public final Iterator<R> o000OOo(@InterfaceC1993ka Iterable<? extends R> r2) {
            C4897ooooo0.OooOOOo(r2, "p0");
            return r2.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0 */
    public /* synthetic */ class OooOO0<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Iterable<? extends R>, Iterator<? extends R>> {
        public static final OooOO0 OooOoo0 = null;

        static {
            OooOoo0 = new OooOO0();
        }

        public OooOO0() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Object r1) {
            return o000OOo((Iterable) r1);
        }

        @InterfaceC1993ka
        public final Iterator<R> o000OOo(@InterfaceC1993ka Iterable<? extends R> r2) {
            C4897ooooo0.OooOOOo(r2, "p0");
            return r2.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0O */
    public /* synthetic */ class OooOO0O<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<InterfaceC1367bq<? extends R>, Iterator<? extends R>> {
        public static final OooOO0O OooOoo0 = null;

        static {
            OooOoo0 = new OooOO0O();
        }

        public OooOO0O() {
            super(1, InterfaceC1367bq.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Object r1) {
            return o000OOo((InterfaceC1367bq) r1);
        }

        @InterfaceC1993ka
        public final Iterator<R> o000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends R> r2) {
            C4897ooooo0.OooOOOo(r2, "p0");
            return r2.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$groupingBy$1\n*L\n1#1,3112:1\n*E\n"})
    public static final class C1916OooOO0o<K, T> implements InterfaceC4380oo0ooOOO<T, K> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1916OooOO0o(InterfaceC1367bq<? extends T> r1, InterfaceC4234oo0OO00<? super T, ? extends K> r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        public K OooO00o(T r2) {
            return this.OooO0O0.OooOoO(r2);
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        @InterfaceC1993ka
        public Iterator<T> OooO0O0() {
            return this.OooO00o.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOO */
    public static final class OooOOO<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ T[] OooO0O0;

        /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOO$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
            public final /* synthetic */ T[] OooOo00;

            public OooO00o(T[] r1) {
                this.OooOo00 = r1;
                super(1);
            }

            @InterfaceC1993ka
            public final Boolean OooO0OO(T r2) {
                return Boolean.valueOf(C2840o0OoOoOo.o0OO0OoO(this.OooOo00, r2));
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
                return OooO0OO(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOO(InterfaceC1367bq<? extends T> r1, T[] r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return C1911jq.o0ooOO0(this.OooO00o, new OooO00o(this.OooO0O0)).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOO0 */
    public static final class OooOOO0<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ T OooO0O0;

        /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOO0$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
            public final /* synthetic */ T OooOo0;
            public final /* synthetic */ C1702gl.OooO00o OooOo00;

            public OooO00o(C1702gl.OooO00o r1, T r2) {
                this.OooOo00 = r1;
                this.OooOo0 = r2;
                super(1);
            }

            @InterfaceC1993ka
            public final Boolean OooO0OO(T r3) {
                boolean r1 = true;
                if (this.OooOo00.OooOOoo == true) goto L8;
                if (C4897ooooo0.OooO0oO(r3, this.OooOo0) == false) goto L8;
                this.OooOo00.OooOOoo = true;
                r1 = false;
            L8:
                return Boolean.valueOf(r1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
                return OooO0OO(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOO0(InterfaceC1367bq<? extends T> r1, T r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            C1702gl.OooO00o r0 = new C1702gl.OooO00o();
            return C1581eq.o00o0O(this.OooO00o, new OooO00o(r0, this.OooO0O0)).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOOO */
    public static final class OooOOOO<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ Iterable<T> OooO00o;
        public final /* synthetic */ InterfaceC1367bq<T> OooO0O0;

        /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOOO$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
            public final /* synthetic */ Collection<T> OooOo00;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(Collection<? extends T> r1) {
                this.OooOo00 = r1;
                super(1);
            }

            @InterfaceC1993ka
            public final Boolean OooO0OO(T r2) {
                return Boolean.valueOf(this.OooOo00.contains(r2));
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
                return OooO0OO(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOOO(Iterable<? extends T> r1, InterfaceC1367bq<? extends T> r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            Collection r0 = C3113o0oooOo0.o00oO0O(this.OooO00o);
            if (r0.isEmpty() == false) goto L7;
            InterfaceC1367bq<T> r1 = this.OooO0O0;
        L6:
            return r1.iterator();
        L7:
            r1 = C1911jq.o0ooOO0(this.OooO0O0, new OooO00o(r0));
            goto L6
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOOo, reason: case insensitive filesystem */
    public static final class C1917OooOOOo<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ InterfaceC1367bq<T> OooO0O0;

        /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOOo$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
            public final /* synthetic */ List<T> OooOo00;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(List<? extends T> r1) {
                this.OooOo00 = r1;
                super(1);
            }

            @InterfaceC1993ka
            public final Boolean OooO0OO(T r2) {
                return Boolean.valueOf(this.OooOo00.contains(r2));
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ Boolean OooOoO(Object r1) {
                return OooO0OO(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C1917OooOOOo(InterfaceC1367bq<? extends T> r1, InterfaceC1367bq<? extends T> r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List r0 = C1581eq.o00O0o(this.OooO00o);
            if (r0.isEmpty() == false) goto L7;
            InterfaceC1367bq<T> r1 = this.OooO0O0;
        L6:
            return r1.iterator();
        L7:
            r1 = C1911jq.o0ooOO0(this.OooO0O0, new OooO00o(r0));
            goto L6
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOo, reason: case insensitive filesystem */
    public static final class C1918OooOOo<T> extends O000OO0O implements InterfaceC4244oo0OO0oo<Integer, T, T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Integer, T, C1736hE> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C1918OooOOo(InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> r1) {
            this.OooOo00 = r1;
            super(2);
        }

        public final T OooO0OO(int r2, T r3) {
            this.OooOo00.Ooooo00(Integer.valueOf(r2), r3);
            return r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Integer r1, Object r2) {
            return OooO0OO(r1.intValue(), r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOo0, reason: case insensitive filesystem */
    public static final class C1919OooOOo0<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, C1736hE> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C1919OooOOo0(InterfaceC4234oo0OO00<? super T, C1736hE> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final T OooOoO(T r2) {
            this.OooOo00.OooOoO(r2);
            return r2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOoo, reason: case insensitive filesystem */
    public static final class C1920OooOOoo<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C1920OooOOoo(InterfaceC1367bq<? extends T> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        public final T OooOoO(@InterfaceC0687Ja T r3) {
            if (r3 == null) goto L5;
            return r3;
        L5:
            throw new IllegalArgumentException("null element found in " + this.OooOo00 + '.');
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo */
    public static final class OooOo<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooOo(InterfaceC1367bq<? extends T> r1) {
            this.OooO00o = r1;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List r0 = C1911jq.o00O0oO(this.OooO00o);
            C3113o0oooOo0.o00O0O(r0);
            return r0.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", i = {0, 1, 1, 1}, l = {2336, 2341}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator", "index"}, s = {"L$0", "L$0", "L$1", "I$0"})
    public static final class C1921OooOo0<R> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ R OooOoO;
        public /* synthetic */ Object OooOoO0;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoOO;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Integer, R, T, R> OooOoo0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1921OooOo0(R r1, InterfaceC1367bq<? extends T> r2, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> r3, InterfaceC3787oOo00OOO<? super C1921OooOo0> r4) {
            this.OooOoO = r1;
            this.OooOoOO = r2;
            this.OooOoo0 = r3;
            super(2, r4);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r6) {
            C1921OooOo0 r0 = new C1921OooOo0(this.OooOoO, this.OooOoOO, this.OooOoo0, r6);
            r0.OooOoO0 = r5;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r9) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            int r2 = this.OooOo0o;
            Iterator r3 = (Iterator) this.OooOo0O;
            Object r4 = this.OooOo0;
            AbstractC1505dq r5 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r9);
            Object r10 = r4;
            int r6 = r2;
        L15:
            if (r3.hasNext() == false) goto L24;
            Object r7 = r3.next();
            InterfaceC4245oo0OOO00<Integer, R, T, R> r8 = this.OooOoo0;
            int r11 = r6 + 1;
            if (r6 >= 0) goto L19;
            C3113o0oooOo0.OoooOoO();
        L19:
            R r12 = r8.OooOo0o(C2971o0oOo000.OooO0o(r6), (R) r10, (T) r7);
            this.OooOoO0 = r5;
            this.OooOo0 = r12;
            this.OooOo0O = r3;
            this.OooOo0o = r11;
            this.OooOo = 2;
            if (r5.OooO00o(r12, this) == r0) goto L21;
            r10 = r12;
            r6 = r11;
            goto L15
        L21:
            return r0;
        L24:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            AbstractC1505dq r13 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r9);
        L13:
            r10 = this.OooOoO;
            r3 = this.OooOoOO.iterator();
            r6 = 0;
            r5 = r13;
            goto L15
        L10:
            C1301an.OooOOO(r9);
            r13 = (AbstractC1505dq) this.OooOoO0;
            R r14 = this.OooOoO;
            this.OooOoO0 = r13;
            this.OooOo = 1;
            if (r13.OooO00o(r14, this) != r0) goto L13;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C1921OooOo0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo00 */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", i = {0, 1, 1}, l = {2308, 2312}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator"}, s = {"L$0", "L$0", "L$1"})
    public static final class OooOo00<R> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoO;
        public final /* synthetic */ R OooOoO0;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<R, T, R> OooOoOO;

        /* JADX WARN: Multi-variable type inference failed */
        public OooOo00(R r1, InterfaceC1367bq<? extends T> r2, InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> r3, InterfaceC3787oOo00OOO<? super OooOo00> r4) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            this.OooOoOO = r3;
            super(2, r4);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r5, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r6) {
            OooOo00 r0 = new OooOo00(this.OooOoO0, this.OooOoO, this.OooOoOO, r6);
            r0.OooOo = r5;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:7:0x001b). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L11;
            if (r1 == 1) goto L10;
            if (r1 != 2) goto L9;
            Iterator r2 = (Iterator) this.OooOo0O;
            Object r3 = this.OooOo0;
            AbstractC1505dq r4 = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(r7);
        L7:
            Object r8 = r3;
        L16:
            if (r2.hasNext() == false) goto L21;
            Object r5 = r2.next();
            r3 = this.OooOoOO.Ooooo00((R) r8, (T) r5);
            this.OooOo = r4;
            this.OooOo0 = r3;
            this.OooOo0O = r2;
            this.OooOo0o = 2;
            if (r4.OooO00o(r3, this) != r0) goto L7;
            return r0;
        L21:
            return C1736hE.OooO00o;
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            AbstractC1505dq r6 = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(r7);
        L14:
            r8 = this.OooOoO0;
            r4 = r6;
            r2 = this.OooOoO.iterator();
            goto L16
        L11:
            C1301an.OooOOO(r7);
            r6 = (AbstractC1505dq) this.OooOo;
            R r9 = this.OooOoO0;
            this.OooOo = r6;
            this.OooOo0o = 1;
            if (r6.OooO00o(r9, this) != r0) goto L14;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((OooOo00) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1}, l = {2366, 2369}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C1922OooOo0O<S> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super S>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<S, T, S> OooOoO;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1922OooOo0O(InterfaceC1367bq<? extends T> r1, InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> r2, InterfaceC3787oOo00OOO<? super C1922OooOo0O> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C1922OooOo0O r0 = new C1922OooOo0O(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 == 2) goto L9;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            Object r2 = this.OooOo0O;
            Iterator r3 = (Iterator) this.OooOo0;
            AbstractC1505dq r4 = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(r7);
        L17:
            if (r3.hasNext() == false) goto L22;
            r2 = this.OooOoO.Ooooo00((S) r2, (T) r3.next());
            this.OooOo = r4;
            this.OooOo0 = r3;
            this.OooOo0O = r2;
            this.OooOo0o = 2;
            if (r4.OooO00o(r2, this) != r0) goto L17;
            return r0;
        L22:
            return C1736hE.OooO00o;
        L10:
            C1301an.OooOOO(r7);
            r4 = (AbstractC1505dq) this.OooOo;
            Iterator r8 = this.OooOoO0.iterator();
            if (r8.hasNext() == false) goto L22;
            r2 = r8.next();
            this.OooOo = r4;
            this.OooOo0 = r8;
            this.OooOo0O = r2;
            this.OooOo0o = 1;
            if (r4.OooO00o(r2, this) != r0) goto L15;
            return r0;
        L15:
            r3 = r8;
            goto L17
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super S> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C1922OooOo0O) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2395, 2399}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator", "index"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
    public static final class C1923OooOo0o<S> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super S>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoO;
        public /* synthetic */ Object OooOoO0;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Integer, S, T, S> OooOoOO;

        /* JADX WARN: Multi-variable type inference failed */
        public C1923OooOo0o(InterfaceC1367bq<? extends T> r1, InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> r2, InterfaceC3787oOo00OOO<? super C1923OooOo0o> r3) {
            this.OooOoO = r1;
            this.OooOoOO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C1923OooOo0o r0 = new C1923OooOo0o(this.OooOoO, this.OooOoOO, r5);
            r0.OooOoO0 = r4;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r10) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo;
            int r3 = 1;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            int r2 = this.OooOo0o;
            Object r4 = this.OooOo0O;
            Iterator r5 = (Iterator) this.OooOo0;
            AbstractC1505dq r6 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r10);
            r3 = r2;
            Object r7 = r4;
        L16:
            if (r5.hasNext() == false) goto L25;
            InterfaceC4245oo0OOO00<Integer, S, T, S> r11 = this.OooOoOO;
            int r8 = r3 + 1;
            if (r3 >= 0) goto L20;
            C3113o0oooOo0.OoooOoO();
        L20:
            S r9 = r11.OooOo0o(C2971o0oOo000.OooO0o(r3), (S) r7, (T) r5.next());
            this.OooOoO0 = r6;
            this.OooOo0 = r5;
            this.OooOo0O = r9;
            this.OooOo0o = r8;
            this.OooOo = 2;
            if (r6.OooO00o(r9, this) == r0) goto L22;
            r7 = r9;
            r3 = r8;
            goto L16
        L22:
            return r0;
        L25:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            r7 = this.OooOo0O;
            r5 = (Iterator) this.OooOo0;
            r6 = (AbstractC1505dq) this.OooOoO0;
            C1301an.OooOOO(r10);
            goto L16
        L10:
            C1301an.OooOOO(r10);
            r6 = (AbstractC1505dq) this.OooOoO0;
            r5 = this.OooOoO.iterator();
            if (r5.hasNext() == false) goto L25;
            r7 = r5.next();
            this.OooOoO0 = r6;
            this.OooOo0 = r5;
            this.OooOo0O = r7;
            this.OooOo = 1;
            if (r6.OooO00o(r7, this) != r0) goto L16;
            return r0;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super S> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C1923OooOo0o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoO, reason: case insensitive filesystem */
    public static final class C1924OooOoO<R, T> extends O000OO0O implements InterfaceC4244oo0OO0oo<T, R, C1996kd<? extends T, ? extends R>> {
        public static final C1924OooOoO OooOo00 = null;

        static {
            OooOo00 = new C1924OooOoO();
        }

        public C1924OooOoO() {
            super(2);
        }

        @InterfaceC1993ka
        public final C1996kd<T, R> OooO0OO(T r1, R r2) {
            return MB.OooO00o(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, Object r2) {
            return OooO0OO(r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoO0, reason: case insensitive filesystem */
    public static final class C1925OooOoO0<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ Comparator<? super T> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1925OooOoO0(InterfaceC1367bq<? extends T> r1, Comparator<? super T> r2) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List r0 = C1911jq.o00O0oO(this.OooO00o);
            C3113o0oooOo0.o00o0O(r0, this.OooO0O0);
            return r0.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoOO, reason: case insensitive filesystem */
    public static final class C1926OooOoOO<T> extends O000OO0O implements InterfaceC4244oo0OO0oo<T, T, C1996kd<? extends T, ? extends T>> {
        public static final C1926OooOoOO OooOo00 = null;

        static {
            OooOo00 = new C1926OooOoOO();
        }

        public C1926OooOoOO() {
            super(2);
        }

        @InterfaceC1993ka
        public final C1996kd<T, T> OooO0OO(T r1, T r2) {
            return MB.OooO00o(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, Object r2) {
            return OooO0OO(r1, r2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", i = {0, 0, 0}, l = {2873}, m = "invokeSuspend", n = {"$this$result", "iterator", "next"}, s = {"L$0", "L$1", "L$2"})
    public static final class C1927OooOoo0<R> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, T, R> OooOoO;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1927OooOoo0(InterfaceC1367bq<? extends T> r1, InterfaceC4244oo0OO0oo<? super T, ? super T, ? extends R> r2, InterfaceC3787oOo00OOO<? super C1927OooOoo0> r3) {
            this.OooOoO0 = r1;
            this.OooOoO = r2;
            super(2, r3);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
            C1927OooOoo0 r0 = new C1927OooOoo0(this.OooOoO0, this.OooOoO, r5);
            r0.OooOo = r4;
            return r0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:6:0x0018). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L9;
            if (r1 != 1) goto L8;
            Object r2 = this.OooOo0O;
            Iterator r3 = (Iterator) this.OooOo0;
            AbstractC1505dq r4 = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(r7);
        L6:
            Object r8 = r2;
        L15:
            if (r3.hasNext() == false) goto L20;
            r2 = r3.next();
            R r9 = this.OooOoO.Ooooo00((T) r8, (T) r2);
            this.OooOo = r4;
            this.OooOo0 = r3;
            this.OooOo0O = r2;
            this.OooOo0o = 1;
            if (r4.OooO00o(r9, this) != r0) goto L6;
            return r0;
        L20:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            C1301an.OooOOO(r7);
            AbstractC1505dq r10 = (AbstractC1505dq) this.OooOo;
            Iterator r5 = this.OooOoO0.iterator();
            if (r5.hasNext() == false) goto L12;
            r4 = r10;
            r8 = r5.next();
            r3 = r5;
            goto L15
        L12:
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super R> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C1927OooOoo0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo((AbstractC1505dq) r1, r2);
        }
    }

    public C1911jq() {
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> Oooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "transform");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        C1996kd<? extends K, ? extends V> r1 = r4.OooOoO(r5.next());
        r0.put(r1.OooO0o0(), r1.OooO0o());
        goto L4
    L6:
        return r0;
    }

    public static final <T> boolean Oooo0OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "predicate");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r2.OooOoO(r3.next()).booleanValue() == true) goto L4;
        return false;
    L9:
        return true;
    }

    public static final <T> boolean Oooo0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "predicate");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r2.OooOoO(r3.next()).booleanValue() == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static final <T> boolean Oooo0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return r1.iterator().hasNext();
    }

    @InterfaceC1993ka
    public static <T> Iterable<T> Oooo0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return new OooO00o(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> Oooo0oo(InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return r1;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M OoooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka M r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> r5) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "keySelector");
        C4897ooooo0.OooOOOo(r5, "valueTransform");
        Iterator<? extends T> r6 = r2.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        T r0 = r6.next();
        r3.put(r4.OooOoO(r0), r5.OooOoO(r0));
        goto L4
    L6:
        return r3;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> OoooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "keySelector");
        C4897ooooo0.OooOOOo(r5, "valueTransform");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends T> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        T r1 = r6.next();
        r0.put(r4.OooOoO(r1), r5.OooOoO(r1));
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, T> OoooO00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "keySelector");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        T r1 = r5.next();
        r0.put(r4.OooOoO(r1), r1);
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, ? super T>> M OoooO0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka M r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "keySelector");
        Iterator<? extends T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        T r0 = r5.next();
        r3.put(r4.OooOoO(r0), r0);
        goto L4
    L6:
        return r3;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M OoooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka M r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "transform");
        Iterator<? extends T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        C1996kd<? extends K, ? extends V> r0 = r4.OooOoO(r5.next());
        r3.put(r0.OooO0o0(), r0.OooO0o());
        goto L4
    L6:
        return r3;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M OoooOOO(@InterfaceC1993ka InterfaceC1367bq<? extends K> r2, @InterfaceC1993ka M r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "valueSelector");
        Iterator<? extends K> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        K r0 = r5.next();
        r3.put(r0, r4.OooOoO(r0));
        goto L4
    L6:
        return r3;
    }

    @InterfaceC4821oooOooO0(name = "averageOfByte")
    public static final double OoooOOo(@InterfaceC1993ka InterfaceC1367bq<Byte> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Byte> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + ((double) r6.next().byteValue());
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC4821oooOooO0(name = "averageOfDouble")
    public static final double OoooOo0(@InterfaceC1993ka InterfaceC1367bq<Double> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Double> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + r6.next().doubleValue();
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC4821oooOooO0(name = "averageOfFloat")
    public static final double OoooOoO(@InterfaceC1993ka InterfaceC1367bq<Float> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Float> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + ((double) r6.next().floatValue());
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC4821oooOooO0(name = "averageOfInt")
    public static final double OoooOoo(@InterfaceC1993ka InterfaceC1367bq<Integer> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Integer> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + ((double) r6.next().intValue());
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC4821oooOooO0(name = "averageOfLong")
    public static final double Ooooo00(@InterfaceC1993ka InterfaceC1367bq<Long> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Long> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + r6.next().longValue();
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC4821oooOooO0(name = "averageOfShort")
    public static final double Ooooo0o(@InterfaceC1993ka InterfaceC1367bq<Short> r5) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        Iterator<Short> r6 = r5.iterator();
        double r0 = 0.0d;
        int r2 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r0 = r0 + ((double) r6.next().shortValue());
        r2 = r2 + 1;
        if (r2 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        if (r2 != 0) goto L11;
        return Double.NaN;
    L11:
        return r0 / ((double) r2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<List<T>> OooooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return o00O0oo0(r1, r2, r2, true);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> OooooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "transform");
        return o00O0oo(r1, r2, r2, true, r3);
    }

    public static <T> boolean OooooOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, T r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        if (o0000OO(r1, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final <T> int Oooooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "predicate");
        Iterator<? extends T> r6 = r4.iterator();
        int r1 = 0;
    L4:
        if (r6.hasNext() == false) goto L14;
        if (r5.OooOoO(r6.next()).booleanValue() == false) goto L4;
        r1 = r1 + 1;
        if (r1 >= 0) goto L4;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L13;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L13:
        throw new ArithmeticException("Count overflow has happened.");
    L14:
        return r1;
    }

    public static <T> int Oooooo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L8;
        r3.next();
        r0 = r0 + 1;
        if (r0 >= 0) goto L4;
        C3113o0oooOo0.OoooOo0();
        goto L4
    L8:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OoooooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return Ooooooo(r1, OooO0O0.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T, K> InterfaceC1367bq<T> Ooooooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "selector");
        return new C3575oOOO0OoO(r1, r2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S o00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> r7) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "operation");
        Iterator<? extends T> r8 = r6.iterator();
        if (r8.hasNext() == true) goto L6;
        return null;
    L6:
        S r0 = r8.next();
        int r2 = 1;
    L8:
        if (r8.hasNext() == false) goto L17;
        int r3 = r2 + 1;
        if (r2 >= 0) goto L16;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L15;
        C3113o0oooOo0.OoooOoO();
        goto L16
    L15:
        throw new ArithmeticException("Index overflow has happened.");
    L16:
        S r1 = r0;
        r0 = r7.OooOo0o(Integer.valueOf(r2), r1, r8.next());
        r2 = r3;
        goto L8
    L17:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka C r7, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "destination");
        C4897ooooo0.OooOOOo(r8, "transform");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L16;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 < 0) goto L8;
    L12:
        R r4 = r8.Ooooo00(Integer.valueOf(r1), r2);
        if (r4 == null) goto L15;
        r7.add(r4);
    L15:
        r1 = r3;
        goto L4
    L8:
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L16:
        return r7;
    }

    public static final <T, R> R o0000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, R r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        Iterator<? extends T> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        R r5 = r2;
        r2 = r3.Ooooo00(r5, r4.next());
        goto L4
    L6:
        return r2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @InterfaceC0687Ja
    public static final <T> T o00000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "predicate");
        Iterator<? extends T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        T r0 = r4.next();
        if (r3.OooOoO(r0).booleanValue() == false) goto L4;
        return r0;
    L8:
        return null;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000000(InterfaceC1367bq<? extends T> r1, InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        R r0 = r2.OooOoO(r3.next());
        if (r0 == null) goto L4;
    L9:
        if (r0 == null) goto L12;
        return r0;
    L12:
        throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
    L8:
        r0 = null;
        goto L9
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000000O(InterfaceC1367bq<? extends T> r1, InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        R r0 = r2.OooOoO(r3.next());
        if (r0 == null) goto L4;
        return r0;
    L8:
        return null;
    }

    @InterfaceC0687Ja
    public static <T> T o000000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == true) goto L7;
        return null;
    L7:
        return r2.next();
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o00000O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return C1775hq.OooO0oo(r1, r2, OooOO0.OooOoo0);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00000O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "transform");
        return new C3995oOoooO0o(r2, r3, OooO.OooOoo0);
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00000OO(InterfaceC1367bq<? extends T> r6, C r7, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "destination");
        C4897ooooo0.OooOOOo(r8, "transform");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L13;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L12:
        C3113o0oooOo0.oo000o(r7, r8.Ooooo00(Integer.valueOf(r1), r2));
        r1 = r3;
        goto L4
    L13:
        return r7;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequence")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o00000Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return C1775hq.OooO0oo(r1, r2, OooOO0O.OooOoo0);
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequenceTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00000o0(InterfaceC1367bq<? extends T> r6, C r7, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "destination");
        C4897ooooo0.OooOOOo(r8, "transform");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L13;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L12:
        C3113o0oooOo0.o00ooo(r7, r8.Ooooo00(Integer.valueOf(r1), r2));
        r1 = r3;
        goto L4
    L13:
        return r7;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIterableTo")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R, C extends Collection<? super R>> C o00000oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        C4897ooooo0.OooOOOo(r3, "transform");
        Iterator<? extends T> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C3113o0oooOo0.oo000o(r2, r3.OooOoO(r4.next()));
        goto L4
    L6:
        return r2;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o00000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        C4897ooooo0.OooOOOo(r3, "transform");
        Iterator<? extends T> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C3113o0oooOo0.o00ooo(r2, r3.OooOoO(r4.next()));
        goto L4
    L6:
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, List<V>>> M o0000O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka M r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> r6) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "destination");
        C4897ooooo0.OooOOOo(r5, "keySelector");
        C4897ooooo0.OooOOOo(r6, "valueTransform");
        Iterator<? extends T> r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        T r0 = r7.next();
        K r1 = r5.OooOoO(r0);
        Object r2 = r4.get(r1);
        if (r2 != null) goto L8;
        r2 = new ArrayList();
        r4.put(r1, r2);
    L8:
        ((List) r2).add(r6.OooOoO(r0));
        goto L4
    L9:
        return r4;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, List<T>> o0000O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "keySelector");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        T r1 = r6.next();
        K r2 = r5.OooOoO(r1);
        Object r3 = r0.get(r2);
        if (r3 != null) goto L8;
        r3 = new ArrayList();
        r0.put(r2, r3);
    L8:
        ((List) r3).add(r1);
        goto L4
    L9:
        return r0;
    }

    public static final <T, R> R o0000O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, R r7, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r8, "operation");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L13;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L12:
        r7 = r8.OooOo0o(Integer.valueOf(r1), r7, r2);
        r1 = r3;
        goto L4
    L13:
        return r7;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, List<V>> o0000O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> r6) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "keySelector");
        C4897ooooo0.OooOOOo(r6, "valueTransform");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends T> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        T r1 = r7.next();
        K r2 = r5.OooOoO(r1);
        List<V> r3 = r0.get(r2);
        if (r3 != null) goto L8;
        r3 = new ArrayList();
        r0.put(r2, r3);
    L8:
        r3.add(r6.OooOoO(r1));
        goto L4
    L9:
        return r0;
    }

    public static final <T> int o0000OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, T r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r4 = r2.iterator();
        int r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L12;
        T r1 = r4.next();
        if (r0 >= 0) goto L9;
        C3113o0oooOo0.OoooOoO();
    L9:
        if (C4897ooooo0.OooO0oO(r3, r1) == true) goto L10;
        r0 = r0 + 1;
        goto L4
    L10:
        return r0;
    L12:
        return -1;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K> InterfaceC4380oo0ooOOO<T, K> o0000OO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "keySelector");
        return new C1916OooOO0o(r1, r2);
    }

    public static final <T> int o0000OOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "predicate");
        Iterator<? extends T> r7 = r5.iterator();
        int r1 = 0;
    L4:
        if (r7.hasNext() == false) goto L16;
        T r2 = r7.next();
        if (r1 >= 0) goto L13;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L13
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L13:
        if (r6.OooOoO(r2).booleanValue() == true) goto L14;
        r1 = r1 + 1;
        goto L4
    L14:
        return r1;
    L16:
        return -1;
    }

    public static final <T> int o0000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r7) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "predicate");
        Iterator<? extends T> r8 = r6.iterator();
        int r0 = -1;
        int r2 = 0;
    L4:
        if (r8.hasNext() == false) goto L16;
        T r3 = r8.next();
        if (r2 >= 0) goto L13;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L13
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L13:
        if (r7.OooOoO(r3).booleanValue() == false) goto L15;
        r0 = r2;
    L15:
        r2 = r2 + 1;
        goto L4
    L16:
        return r0;
    }

    public static /* synthetic */ Appendable o0000Oo(InterfaceC1367bq r6, Appendable r7, CharSequence r8, CharSequence r9, CharSequence r10, int r11, CharSequence r12, InterfaceC4234oo0OO00 r13, int r14, Object r15) {
        if ((r14 & 2) == 0) goto L5;
        CharSequence r0 = ", ";
    L6:
        CharSequence r2 = "";
        if ((r14 & 4) == 0) goto L9;
        CharSequence r1 = "";
    L11:
        if ((r14 & 8) != 0) goto L15;
        r2 = r10;
    L15:
        if ((r14 & 16) == 0) goto L17;
        int r3 = -1;
    L19:
        if ((r14 & 32) == 0) goto L21;
        CharSequence r4 = "...";
    L23:
        if ((r14 & 64) == 0) goto L25;
        InterfaceC4234oo0OO00 r5 = null;
    L27:
        return o0000Oo0(r6, r7, r0, r1, r2, r3, r4, r5);
    L25:
        r5 = r13;
        goto L27
    L21:
        r4 = r12;
        goto L23
    L17:
        r3 = r11;
        goto L19
    L9:
        r1 = r9;
        goto L11
    L5:
        r0 = r8;
        goto L6
    }

    @InterfaceC1993ka
    public static final <T, A extends Appendable> A o0000Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka A r3, @InterfaceC1993ka CharSequence r4, @InterfaceC1993ka CharSequence r5, @InterfaceC1993ka CharSequence r6, int r7, @InterfaceC1993ka CharSequence r8, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> r9) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "buffer");
        C4897ooooo0.OooOOOo(r4, "separator");
        C4897ooooo0.OooOOOo(r5, "prefix");
        C4897ooooo0.OooOOOo(r6, "postfix");
        C4897ooooo0.OooOOOo(r8, "truncated");
        r3.append(r5);
        Iterator<? extends T> r10 = r2.iterator();
        int r11 = 0;
    L4:
        if (r10.hasNext() == false) goto L11;
        T r0 = r10.next();
        r11 = r11 + 1;
        if (r11 <= 1) goto L8;
        r3.append(r4);
    L8:
        if (r7 < 0) goto L10;
        if (r11 > r7) goto L11;
    L10:
        C1717gw.OooO0O0(r3, r0, r9);
    L11:
        if (r7 < 0) goto L14;
        if (r11 <= r7) goto L14;
        r3.append(r8);
    L14:
        r3.append(r6);
        return r3;
    }

    @InterfaceC1993ka
    public static final <T> String o0000OoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r9, @InterfaceC1993ka CharSequence r10, @InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, int r13, @InterfaceC1993ka CharSequence r14, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> r15) {
        C4897ooooo0.OooOOOo(r9, "<this>");
        C4897ooooo0.OooOOOo(r10, "separator");
        C4897ooooo0.OooOOOo(r11, "prefix");
        C4897ooooo0.OooOOOo(r12, "postfix");
        C4897ooooo0.OooOOOo(r14, "truncated");
        String r16 = ((StringBuilder) o0000Oo0(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
        C4897ooooo0.OooOOOO(r16, "toString(...)");
        return r16;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIterable")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o0000Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "transform");
        return new C3995oOoooO0o(r2, r3, C1915OooO0oo.OooOoo0);
    }

    public static final <T> int o0000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, T r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        Iterator<? extends T> r5 = r3.iterator();
        int r0 = -1;
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L12;
        T r2 = r5.next();
        if (r1 >= 0) goto L9;
        C3113o0oooOo0.OoooOoO();
    L9:
        if (C4897ooooo0.OooO0oO(r4, r2) == false) goto L11;
        r0 = r1;
    L11:
        r1 = r1 + 1;
        goto L4
    L12:
        return r0;
    }

    public static /* synthetic */ String o0000o0(InterfaceC1367bq r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, InterfaceC4234oo0OO00 r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L5;
        r5 = ", ";
    L5:
        CharSequence r0 = "";
        if ((r11 & 2) == 0) goto L8;
        CharSequence r13 = "";
    L10:
        if ((r11 & 4) != 0) goto L14;
        r0 = r7;
    L14:
        if ((r11 & 8) == 0) goto L16;
        int r1 = -1;
    L18:
        if ((r11 & 16) == 0) goto L20;
        r9 = "...";
    L20:
        CharSequence r2 = r9;
        if ((r11 & 32) == 0) goto L23;
        r10 = null;
    L23:
        InterfaceC4234oo0OO00 r3 = r10;
        return o0000OoO(r4, r5, r13, r0, r1, r2, r3);
    L16:
        r1 = r8;
        goto L18
    L8:
        r13 = r6;
        goto L10
    }

    public static <T> T o0000o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L9;
    L4:
        T r0 = r3.next();
        if (r3.hasNext() == true) goto L4;
        return r0;
    L9:
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static final <T> T o0000o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "predicate");
        Iterator<? extends T> r6 = r4.iterator();
        T r0 = null;
        boolean r1 = false;
    L4:
        if (r6.hasNext() == false) goto L8;
        T r2 = r6.next();
        if (r5.OooOoO(r2).booleanValue() == false) goto L4;
        r1 = true;
        r0 = r2;
        goto L4
    L8:
        if (r1 == false) goto L11;
        return r0;
    L11:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final <T> void o0000oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> r7) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "action");
        Iterator<? extends T> r8 = r6.iterator();
        int r1 = 0;
    L4:
        if (r8.hasNext() == false) goto L13;
        T r2 = r8.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L12:
        r7.Ooooo00(Integer.valueOf(r1), r2);
        r1 = r3;
        goto L4
    }

    @InterfaceC0687Ja
    public static final <T> T o0000oO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r3.next();
        if (r3.hasNext() == true) goto L6;
        return r0;
    }

    @InterfaceC0687Ja
    public static final <T> T o0000oOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "predicate");
        Iterator<? extends T> r5 = r3.iterator();
        T r0 = null;
    L4:
        if (r5.hasNext() == false) goto L8;
        T r1 = r5.next();
        if (r4.OooOoO(r1).booleanValue() == false) goto L4;
        r0 = r1;
        goto L4
    L8:
        return r0;
    }

    @InterfaceC1993ka
    public static <T, R> InterfaceC1367bq<R> o0000oOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return new LA(r1, r2);
    }

    public static final <T> void o0000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "action");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.OooOoO(r3.next());
        goto L4
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o0000oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return new KA(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o0000ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return o0ooOOo(new KA(r1, r2));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o000O(@InterfaceC1993ka InterfaceC1367bq<Double> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Double> r5 = r4.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        double r0 = r5.next().doubleValue();
    L8:
        if (r5.hasNext() == false) goto L11;
        r0 = Math.max(r0, r5.next().doubleValue());
        goto L8
    L11:
        return Double.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000O0(InterfaceC1367bq<? extends T> r3, InterfaceC4234oo0OO00<? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "selector");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == false) goto L12;
        R r0 = r4.OooOoO(r5.next());
    L6:
        if (r5.hasNext() == false) goto L10;
        R r1 = r4.OooOoO(r5.next());
        if (r0.compareTo(r1) >= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o000O00(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        if (r6.hasNext() == false) goto L10;
        double r0 = r5.OooOoO(r6.next()).doubleValue();
    L6:
        if (r6.hasNext() == false) goto L8;
        r0 = Math.max(r0, r5.OooOoO(r6.next()).doubleValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000O000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka C r7, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "destination");
        C4897ooooo0.OooOOOo(r8, "transform");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L13;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L12
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L12:
        r7.add(r8.Ooooo00(Integer.valueOf(r1), r2));
        r1 = r3;
        goto L4
    L13:
        return r7;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o000O00O(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Float> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == false) goto L10;
        float r0 = r3.OooOoO(r4.next()).floatValue();
    L6:
        if (r4.hasNext() == false) goto L8;
        r0 = Math.max(r0, r3.OooOoO(r4.next()).floatValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T o000O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "selector");
        Iterator<? extends T> r7 = r5.iterator();
        if (r7.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r7.next();
        if (r7.hasNext() == true) goto L9;
        return r0;
    L9:
        R r1 = r6.OooOoO(r0);
    L10:
        T r2 = r7.next();
        R r3 = r6.OooOoO(r2);
        r0 = r0;
        if (r1.compareTo(r3) >= 0) goto L14;
        r1 = r3;
        r0 = r2;
    L14:
        if (r7.hasNext() == true) goto L10;
        return (T) r0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o000O0O0(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Float> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        float r0 = r3.OooOoO(r4.next()).floatValue();
    L8:
        if (r4.hasNext() == false) goto L11;
        r0 = Math.max(r0, r3.OooOoO(r4.next()).floatValue());
        goto L8
    L11:
        return Float.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000O0Oo(InterfaceC1367bq<? extends T> r3, InterfaceC4234oo0OO00<? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "selector");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        R r0 = r4.OooOoO(r5.next());
    L8:
        if (r5.hasNext() == false) goto L12;
        R r1 = r4.OooOoO(r5.next());
        if (r0.compareTo(r1) >= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        C4897ooooo0.OooOOOo(r3, "transform");
        Iterator<? extends T> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        R r0 = r3.OooOoO(r4.next());
        if (r0 == null) goto L4;
        r2.add(r0);
        goto L4
    L8:
        return r2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000O0o0(InterfaceC1367bq<? extends T> r3, Comparator<? super R> r4, InterfaceC4234oo0OO00<? super T, ? extends R> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r3.iterator();
        if (r6.hasNext() == false) goto L12;
        R r0 = r5.OooOoO(r6.next());
    L6:
        if (r6.hasNext() == false) goto L10;
        R r1 = r5.OooOoO(r6.next());
        if (r4.compare(r0, r1) >= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000O0oO(InterfaceC1367bq<? extends T> r3, Comparator<? super R> r4, InterfaceC4234oo0OO00<? super T, ? extends R> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r3.iterator();
        if (r6.hasNext() == true) goto L6;
        return null;
    L6:
        R r0 = r5.OooOoO(r6.next());
    L8:
        if (r6.hasNext() == false) goto L12;
        R r1 = r5.OooOoO(r6.next());
        if (r4.compare(r0, r1) >= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T o000O0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L12;
        T r1 = r4.next();
        if (r0.compareTo(r1) >= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, List<T>>> M o000OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka M r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "destination");
        C4897ooooo0.OooOOOo(r5, "keySelector");
        Iterator<? extends T> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        T r0 = r6.next();
        K r1 = r5.OooOoO(r0);
        Object r2 = r4.get(r1);
        if (r2 != null) goto L8;
        r2 = new ArrayList();
        r4.put(r1, r2);
    L8:
        ((List) r2).add(r0);
        goto L4
    L9:
        return r4;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o000OO00(@InterfaceC1993ka InterfaceC1367bq<Float> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Float> r3 = r2.iterator();
        if (r3.hasNext() == true) goto L6;
        return null;
    L6:
        float r0 = r3.next().floatValue();
    L8:
        if (r3.hasNext() == false) goto L11;
        r0 = Math.max(r0, r3.next().floatValue());
        goto L8
    L11:
        return Float.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o000OO0O(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        if (r6.hasNext() == true) goto L6;
        return null;
    L6:
        double r0 = r5.OooOoO(r6.next()).doubleValue();
    L8:
        if (r6.hasNext() == false) goto L11;
        r0 = Math.max(r0, r5.OooOoO(r6.next()).doubleValue());
        goto L8
    L11:
        return Double.valueOf(r0);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o000OO0o(@InterfaceC1993ka InterfaceC1367bq<Float> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Float> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L10;
        float r0 = r3.next().floatValue();
    L6:
        if (r3.hasNext() == false) goto L8;
        r0 = Math.max(r0, r3.next().floatValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o000OOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == false) goto L12;
        T r0 = r4.next();
    L6:
        if (r4.hasNext() == false) goto L10;
        T r1 = r4.next();
        if (r0.compareTo(r1) >= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static final <T> T o000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "predicate");
        Iterator<? extends T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        T r0 = r4.next();
        if (r3.OooOoO(r0).booleanValue() == false) goto L4;
        return r0;
    L9:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o000OOo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka Comparator<? super T> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r5.next();
    L8:
        if (r5.hasNext() == false) goto L12;
        T r1 = r5.next();
        if (r4.compare(r0, r1) >= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o000OOoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka Comparator<? super T> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == false) goto L12;
        T r0 = r5.next();
    L6:
        if (r5.hasNext() == false) goto L10;
        T r1 = r5.next();
        if (r4.compare(r0, r1) >= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o000Oo(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Float> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == false) goto L10;
        float r0 = r3.OooOoO(r4.next()).floatValue();
    L6:
        if (r4.hasNext() == false) goto L8;
        r0 = Math.min(r0, r3.OooOoO(r4.next()).floatValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o000Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "selector");
        Iterator<? extends T> r7 = r5.iterator();
        if (r7.hasNext() == false) goto L15;
        T r0 = r7.next();
        if (r7.hasNext() == true) goto L7;
        return r0;
    L7:
        R r1 = r6.OooOoO(r0);
    L8:
        T r2 = r7.next();
        R r3 = r6.OooOoO(r2);
        r0 = r0;
        if (r1.compareTo(r3) >= 0) goto L12;
        r1 = r3;
        r0 = r2;
    L12:
        if (r7.hasNext() == true) goto L8;
        return (T) r0;
    L15:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T o000Oo00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "selector");
        Iterator<? extends T> r7 = r5.iterator();
        if (r7.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r7.next();
        if (r7.hasNext() == true) goto L9;
        return r0;
    L9:
        R r1 = r6.OooOoO(r0);
    L10:
        T r2 = r7.next();
        R r3 = r6.OooOoO(r2);
        r0 = r0;
        if (r1.compareTo(r3) <= 0) goto L14;
        r1 = r3;
        r0 = r2;
    L14:
        if (r7.hasNext() == true) goto L10;
        return (T) r0;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o000Oo0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "selector");
        Iterator<? extends T> r7 = r5.iterator();
        if (r7.hasNext() == false) goto L15;
        T r0 = r7.next();
        if (r7.hasNext() == true) goto L7;
        return r0;
    L7:
        R r1 = r6.OooOoO(r0);
    L8:
        T r2 = r7.next();
        R r3 = r6.OooOoO(r2);
        r0 = r0;
        if (r1.compareTo(r3) <= 0) goto L12;
        r1 = r3;
        r0 = r2;
    L12:
        if (r7.hasNext() == true) goto L8;
        return (T) r0;
    L15:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o000Oo0o(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        if (r6.hasNext() == false) goto L10;
        double r0 = r5.OooOoO(r6.next()).doubleValue();
    L6:
        if (r6.hasNext() == false) goto L8;
        r0 = Math.min(r0, r5.OooOoO(r6.next()).doubleValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    @InterfaceC1993ka
    public static <T, R> InterfaceC1367bq<R> o000OoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "transform");
        return o0ooOOo(new LA(r1, r2));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000OoOO(InterfaceC1367bq<? extends T> r3, InterfaceC4234oo0OO00<? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "selector");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == false) goto L12;
        R r0 = r4.OooOoO(r5.next());
    L6:
        if (r5.hasNext() == false) goto L10;
        R r1 = r4.OooOoO(r5.next());
        if (r0.compareTo(r1) <= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000OoOo(InterfaceC1367bq<? extends T> r3, InterfaceC4234oo0OO00<? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "selector");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        R r0 = r4.OooOoO(r5.next());
    L8:
        if (r5.hasNext() == false) goto L12;
        R r1 = r4.OooOoO(r5.next());
        if (r0.compareTo(r1) <= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        C4897ooooo0.OooOOOo(r3, "transform");
        Iterator<? extends T> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r2.add(r3.OooOoO(r4.next()));
        goto L4
    L6:
        return r2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o000Ooo0(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        if (r6.hasNext() == true) goto L6;
        return null;
    L6:
        double r0 = r5.OooOoO(r6.next()).doubleValue();
    L8:
        if (r6.hasNext() == false) goto L11;
        r0 = Math.min(r0, r5.OooOoO(r6.next()).doubleValue());
        goto L8
    L11:
        return Double.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o000OooO(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Float> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        float r0 = r3.OooOoO(r4.next()).floatValue();
    L8:
        if (r4.hasNext() == false) goto L11;
        r0 = Math.min(r0, r3.OooOoO(r4.next()).floatValue());
        goto L8
    L11:
        return Float.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000Oooo(InterfaceC1367bq<? extends T> r3, Comparator<? super R> r4, InterfaceC4234oo0OO00<? super T, ? extends R> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r3.iterator();
        if (r6.hasNext() == false) goto L12;
        R r0 = r5.OooOoO(r6.next());
    L6:
        if (r6.hasNext() == false) goto L10;
        R r1 = r5.OooOoO(r6.next());
        if (r4.compare(r0, r1) <= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T o000o00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L12;
        T r1 = r4.next();
        if (r0.compareTo(r1) <= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000o000(InterfaceC1367bq<? extends T> r3, Comparator<? super R> r4, InterfaceC4234oo0OO00<? super T, ? extends R> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r3.iterator();
        if (r6.hasNext() == true) goto L6;
        return null;
    L6:
        R r0 = r5.OooOoO(r6.next());
    L8:
        if (r6.hasNext() == false) goto L12;
        R r1 = r5.OooOoO(r6.next());
        if (r4.compare(r0, r1) <= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o000o00O(@InterfaceC1993ka InterfaceC1367bq<Double> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Double> r5 = r4.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        double r0 = r5.next().doubleValue();
    L8:
        if (r5.hasNext() == false) goto L11;
        r0 = Math.min(r0, r5.next().doubleValue());
        goto L8
    L11:
        return Double.valueOf(r0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o000o00o(@InterfaceC1993ka InterfaceC1367bq<Float> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Float> r3 = r2.iterator();
        if (r3.hasNext() == true) goto L6;
        return null;
    L6:
        float r0 = r3.next().floatValue();
    L8:
        if (r3.hasNext() == false) goto L11;
        r0 = Math.min(r0, r3.next().floatValue());
        goto L8
    L11:
        return Float.valueOf(r0);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o000o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        Iterator<? extends T> r4 = r3.iterator();
        if (r4.hasNext() == false) goto L12;
        T r0 = r4.next();
    L6:
        if (r4.hasNext() == false) goto L10;
        T r1 = r4.next();
        if (r0.compareTo(r1) <= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o000o0O0(@InterfaceC1993ka InterfaceC1367bq<Float> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Float> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L10;
        float r0 = r3.next().floatValue();
    L6:
        if (r3.hasNext() == false) goto L8;
        r0 = Math.min(r0, r3.next().floatValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o000o0OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka Comparator<? super T> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == true) goto L6;
        return null;
    L6:
        T r0 = r5.next();
    L8:
        if (r5.hasNext() == false) goto L12;
        T r1 = r5.next();
        if (r4.compare(r0, r1) <= 0) goto L8;
        r0 = r1;
        goto L8
    L12:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o000o0Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka Comparator<? super T> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "comparator");
        Iterator<? extends T> r5 = r3.iterator();
        if (r5.hasNext() == false) goto L12;
        T r0 = r5.next();
    L6:
        if (r5.hasNext() == false) goto L10;
        T r1 = r5.next();
        if (r4.compare(r0, r1) <= 0) goto L6;
        r0 = r1;
        goto L6
    L10:
        return r0;
    L12:
        throw new NoSuchElementException();
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka Iterable<? extends T> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "elements");
        return new OooOOOO(r2, r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "elements");
        return new C1917OooOOOo(r2, r1);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, T r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return new OooOOO0(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka T[] r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "elements");
        if (r2.length != 0) goto L6;
        return r1;
    L6:
        return new OooOOO(r1, r2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o000oOoO(@InterfaceC1993ka InterfaceC1367bq<? extends K> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "valueSelector");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<? extends K> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        K r1 = r5.next();
        r0.put(r1, r4.OooOoO(r1));
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> o000oOoo(InterfaceC1367bq<? extends T> r1, T r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return o000o0oO(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T> C1996kd<List<T>, List<T>> o000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "predicate");
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<? extends T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        T r2 = r6.next();
        if (r5.OooOoO(r2).booleanValue() == true) goto L7;
        r1.add(r2);
        goto L4
    L7:
        r0.add(r2);
        goto L4
    L10:
        return new C1996kd(r0, r1);
    }

    public static final <T> boolean o000oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "predicate");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r2.OooOoO(r3.next()).booleanValue() == false) goto L4;
        return false;
    L9:
        return true;
    }

    public static final <T> boolean o000oo00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return !r1.iterator().hasNext();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000oo0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "action");
        return C1581eq.o0000oOo(r1, new C1919OooOOo0(r2));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000oo0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "action");
        return o0000oo0(r1, new C1918OooOOo(r2));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka Iterable<? extends T> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "elements");
        return C1775hq.OooO(C1581eq.OooOOo0(new InterfaceC1367bq[]{r2, C3113o0oooOo0.o000O0o0(r3)}));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC1367bq<? extends T> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "elements");
        return C1775hq.OooO(C1581eq.OooOOo0(new InterfaceC1367bq[]{r2, r3}));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, T r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        return C1775hq.OooO(C1581eq.OooOOo0(new InterfaceC1367bq[]{r3, C1581eq.OooOOo0(new Object[]{r4})}));
    }

    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> o000ooo(InterfaceC1367bq<? extends T> r1, T r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return o000ooOO(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka T[] r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "elements");
        return o000ooO(r1, C2840o0OoOoOo.OooOo00(r2));
    }

    public static final <S, T extends S> S o000oooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == false) goto L10;
        S r0 = r4.next();
    L6:
        if (r4.hasNext() == false) goto L8;
        S r1 = r0;
        r0 = r3.Ooooo00(r1, r4.next());
        goto L6
    L8:
        return r0;
    L10:
        throw new UnsupportedOperationException("Empty sequence can't be reduced.");
    }

    public static final <S, T extends S> S o000oooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> r7) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "operation");
        Iterator<? extends T> r8 = r6.iterator();
        if (r8.hasNext() == false) goto L17;
        S r0 = r8.next();
        int r2 = 1;
    L6:
        if (r8.hasNext() == false) goto L15;
        int r3 = r2 + 1;
        if (r2 >= 0) goto L14;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L13;
        C3113o0oooOo0.OoooOoO();
        goto L14
    L13:
        throw new ArithmeticException("Index overflow has happened.");
    L14:
        S r1 = r0;
        r0 = r7.OooOo0o(Integer.valueOf(r2), r1, r8.next());
        r2 = r3;
        goto L6
    L15:
        return r0;
    L17:
        throw new UnsupportedOperationException("Empty sequence can't be reduced.");
    }

    public static /* synthetic */ InterfaceC1367bq o00O(InterfaceC1367bq r0, int r1, int r2, boolean r3, InterfaceC4234oo0OO00 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = 1;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = false;
    L9:
        return o00O0oo(r0, r1, r2, r3, r4);
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> InterfaceC1367bq<T> o00O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "selector");
        return C1581eq.o00O0O0(r1, new C3187oO00O0o.OooO0OO(r2));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <S, T extends S> InterfaceC1367bq<S> o00O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        return C1581eq.OooO0O0(new C1923OooOo0o(r2, r3, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00O000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, R r3, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r4, "operation");
        return C1581eq.OooO0O0(new C1921OooOo0(r3, r2, r4, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S o00O0000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        Iterator<? extends T> r4 = r2.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        S r0 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L10;
        S r1 = r0;
        r0 = r3.Ooooo00(r1, r4.next());
        goto L8
    L10:
        return r0;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> InterfaceC1367bq<S> o00O000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        return C1581eq.OooO0O0(new C1922OooOo0O(r2, r3, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> InterfaceC1367bq<R> o00O00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, R r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        return o00oOoo(r1, r2, r3);
    }

    public static final <T> T o00O00OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == false) goto L10;
        T r0 = r2.next();
        if (r2.hasNext() == true) goto L8;
        return r0;
    L8:
        throw new IllegalArgumentException("Sequence has more than one element.");
    L10:
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static final <T> T o00O00Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "predicate");
        Iterator<? extends T> r6 = r4.iterator();
        T r0 = null;
        boolean r1 = false;
    L4:
        if (r6.hasNext() == false) goto L11;
        T r2 = r6.next();
        if (r5.OooOoO(r2).booleanValue() == false) goto L4;
        if (r1 == true) goto L10;
        r1 = true;
        r0 = r2;
        goto L4
    L10:
        throw new IllegalArgumentException("Sequence contains more than one matching element.");
    L11:
        if (r1 == false) goto L14;
        return r0;
    L14:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC0687Ja
    public static final <T> T o00O00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r5, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r6) {
        C4897ooooo0.OooOOOo(r5, "<this>");
        C4897ooooo0.OooOOOo(r6, "predicate");
        Iterator<? extends T> r7 = r5.iterator();
        boolean r1 = false;
        T r2 = null;
    L4:
        if (r7.hasNext() == false) goto L10;
        T r3 = r7.next();
        if (r6.OooOoO(r3).booleanValue() == false) goto L4;
        if (r1 == true) goto L8;
        r1 = true;
        r2 = r3;
        goto L4
    L8:
        return null;
    L10:
        if (r1 == true) goto L12;
        return null;
    L12:
        return r2;
    }

    @InterfaceC0687Ja
    public static final <T> T o00O00o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == true) goto L5;
        return null;
    L5:
        T r0 = r3.next();
        if (r3.hasNext() == false) goto L8;
        return null;
    L8:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC1367bq<T> o00O00oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return new OooOo(r1);
    }

    public static final <T> T o00O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return (T) o00Oo0(r1, r2, new OooO0OO(r2));
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o00O0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka Comparator<? super T> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "comparator");
        return new C1925OooOoO0(r1, r2);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC1367bq<T> o00O0O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return C1581eq.o00O0O0(r1, C3185oO000oo0.OooOo());
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> int o00O0O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Integer> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        int r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 + r3.OooOoO(r4.next()).intValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> double o00O0O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        double r0 = 0.0d;
    L4:
        if (r6.hasNext() == false) goto L6;
        r0 = r0 + r5.OooOoO(r6.next()).doubleValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o00O0OO(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Double> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        double r0 = 0.0d;
    L4:
        if (r6.hasNext() == false) goto L6;
        r0 = r0 + r5.OooOoO(r6.next()).doubleValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfByte")
    public static final int o00O0OO0(@InterfaceC1993ka InterfaceC1367bq<Byte> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Byte> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().byteValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfFloat")
    public static final float o00O0OOO(@InterfaceC1993ka InterfaceC1367bq<Float> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Float> r3 = r2.iterator();
        float r0 = 0.0f;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().floatValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    public static final int o00O0OOo(@InterfaceC1993ka InterfaceC1367bq<Integer> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Integer> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().intValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> long o00O0Oo(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, Long> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        Iterator<? extends T> r6 = r4.iterator();
        long r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        r0 = r0 + r5.OooOoO(r6.next()).longValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> int o00O0Oo0(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Integer> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        Iterator<? extends T> r4 = r2.iterator();
        int r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = r0 + r3.OooOoO(r4.next()).intValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfShort")
    public static final int o00O0OoO(@InterfaceC1993ka InterfaceC1367bq<Short> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<Short> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().shortValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> int o00O0Ooo(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, C4948pD> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "selector");
        int r0 = C4948pD.OooOO0o(0);
        Iterator<? extends T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0 = C4948pD.OooOO0o(r0 + r3.OooOoO(r4.next()).ooOO());
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static <T> List<T> o00O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L5;
        T r0 = r3.next();
        if (r3.hasNext() == false) goto L9;
        ArrayList r1 = new ArrayList();
    L11:
        r1.add(r0);
        if (r3.hasNext() == false) goto L14;
        r0 = r3.next();
        goto L11
    L14:
        return r1;
    L9:
        return C3113o0oooOo0.OooOO0O(r0);
    L5:
        return C3113o0oooOo0.Oooo00o();
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00O0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "predicate");
        return new Lx(r1, r2);
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> long o00O0o00(InterfaceC1367bq<? extends T> r4, InterfaceC4234oo0OO00<? super T, C5399wD> r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        C4897ooooo0.OooOOOo(r5, "selector");
        long r0 = C5399wD.OooOO0o(0);
        Iterator<? extends T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0 = C5399wD.OooOO0o(r0 + r5.OooOoO(r6.next()).ooOO());
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o00O0o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(r3.next());
        goto L4
    L6:
        return r2;
    }

    @InterfaceC1993ka
    public static final <T> HashSet<T> o00O0o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return (HashSet) o00O0o0O(r1, new HashSet());
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00O0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return (List) o00O0o0O(r1, new ArrayList());
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00O0oOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        LinkedHashSet r0 = new LinkedHashSet();
        Iterator<? extends T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(r3.next());
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00O0oOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        Iterator<? extends T> r3 = r2.iterator();
        if (r3.hasNext() == false) goto L5;
        T r0 = r3.next();
        if (r3.hasNext() == false) goto L9;
        LinkedHashSet r1 = new LinkedHashSet();
    L11:
        r1.add(r0);
        if (r3.hasNext() == false) goto L14;
        r0 = r3.next();
        goto L11
    L14:
        return r1;
    L9:
        return C5309uq.OooO0o(r0);
    L5:
        return C5309uq.OooOO0O();
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00O0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2, int r3, boolean r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> r5) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r5, "transform");
        return C1581eq.o0000oOo(C0821Nt.OooO0OO(r1, r2, r3, r4, true), r5);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<List<T>> o00O0oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2, int r3, boolean r4) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return C0821Nt.OooO0OO(r1, r2, r3, r4, false);
    }

    public static /* synthetic */ InterfaceC1367bq o00O0ooo(InterfaceC1367bq r0, int r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 1;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = false;
    L9:
        return o00O0oo0(r0, r1, r2, r3);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<C1996kd<T, T>> o00OO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return o00OO0O0(r1, C1926OooOoOO.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<C4615ooOo0Oo<T>> o00OO000(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return new C4620ooOo0o00(r1);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<C1996kd<T, R>> o00OO00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC1367bq<? extends R> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "other");
        return new C4941p6(r2, r3, C1924OooOoO.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T, R, V> InterfaceC1367bq<V> o00OO00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC1367bq<? extends R> r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "other");
        C4897ooooo0.OooOOOo(r3, "transform");
        return new C4941p6(r1, r2, r3);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00OO0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "transform");
        return C1581eq.OooO0O0(new C1927OooOoo0(r2, r3, null));
    }

    public static final <T> T o00Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, int r4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends T> r5) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r5, "defaultValue");
        if (r4 < 0) goto L5;
        Iterator<? extends T> r6 = r3.iterator();
        int r0 = 0;
    L8:
        if (r6.hasNext() == false) goto L5;
        T r1 = r6.next();
        int r2 = r0 + 1;
        if (r4 == r0) goto L11;
        r0 = r2;
        goto L8
    L11:
        return r1;
    L5:
        return r5.OooOoO(Integer.valueOf(r4));
    }

    @InterfaceC0687Ja
    public static final <T> T o00Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r4, int r5) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        if (r5 >= 0) goto L5;
        return null;
    L5:
        Iterator<? extends T> r6 = r4.iterator();
        int r1 = 0;
    L7:
        if (r6.hasNext() == false) goto L12;
        T r2 = r6.next();
        int r3 = r1 + 1;
        if (r5 == r1) goto L10;
        r1 = r3;
        goto L7
    L10:
        return r2;
    L12:
        return null;
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o00o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "predicate");
        return new C3970oOooOoOO(r2, true, r3);
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C o00oO0O(InterfaceC1367bq<?> r3, C r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "destination");
        Iterator<?> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r0 = r5.next();
        C4897ooooo0.OooOoO0(3, "R");
        if ((r0 instanceof Object) == false) goto L4;
        r4.add(r0);
        goto L4
    L8:
        return r4;
    }

    public static final /* synthetic */ <R> InterfaceC1367bq<R> o00oO0o(InterfaceC1367bq<?> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOo0o();
        InterfaceC1367bq<R> r2 = C1581eq.o00o0O(r1, OooO0o.OooOo00);
        C4897ooooo0.OooOOO(r2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return r2;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00oOOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        if (r2 < 0) goto L12;
        if (r2 != 0) goto L7;
        return C1581eq.OooO0oO();
    L7:
        if ((r1 instanceof InterfaceC3651oOOOooo0) == false) goto L10;
        return ((InterfaceC3651oOOOooo0) r1).OooO00o(r2);
    L10:
        return new Kx(r1, r2);
    L12:
        throw new IllegalArgumentException(("Requested element count " + r2 + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00oOoo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, R r3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r4, "operation");
        return C1581eq.OooO0O0(new OooOo00(r3, r2, r4, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "predicate");
        return new LA(new C3970oOooOoOO(new C4620ooOo0o00(r3), true, new C1912OooO0Oo(r4)), C1913OooO0o0.OooOo00);
    }

    public static final <T> T o0O0O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        Iterator<? extends T> r2 = r1.iterator();
        if (r2.hasNext() == false) goto L7;
        return r2.next();
    L7:
        throw new NoSuchElementException("Sequence is empty.");
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0O0ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        return C1581eq.o0000oOo(r1, new C1920OooOOoo(r1));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @InterfaceC4629ooOoO0
    public static final <T> T o0OO00O(InterfaceC1367bq<? extends T> r2, InterfaceC4234oo0OO00<? super T, Boolean> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "predicate");
        Iterator<? extends T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        T r0 = r4.next();
        if (r3.OooOoO(r0).booleanValue() == false) goto L4;
        return r0;
    L8:
        return null;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0OOO0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka C r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "predicate");
        Iterator<? extends T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        T r0 = r5.next();
        if (r4.OooOoO(r0).booleanValue() == true) goto L4;
        r3.add(r0);
        goto L4
    L8:
        return r3;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0Oo0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka C r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r4) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "destination");
        C4897ooooo0.OooOOOo(r4, "predicate");
        Iterator<? extends T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        T r0 = r5.next();
        if (r4.OooOoO(r0).booleanValue() == false) goto L4;
        r3.add(r0);
        goto L4
    L8:
        return r3;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double o0OoO0o(@InterfaceC1993ka InterfaceC1367bq<Double> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Double> r5 = r4.iterator();
        if (r5.hasNext() == false) goto L10;
        double r0 = r5.next().doubleValue();
    L6:
        if (r5.hasNext() == false) goto L8;
        r0 = Math.max(r0, r5.next().doubleValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0OoOo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, int r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        if (r2 < 0) goto L12;
        if (r2 != 0) goto L7;
        return r1;
    L7:
        if ((r1 instanceof InterfaceC3651oOOOooo0) == false) goto L10;
        return ((InterfaceC3651oOOOooo0) r1).OooO0O0(r2);
    L10:
        return new C3650oOOOooOo(r1, r2);
    L12:
        throw new IllegalArgumentException(("Requested element count " + r2 + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0ooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> r2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r3) {
        C4897ooooo0.OooOOOo(r2, "<this>");
        C4897ooooo0.OooOOOo(r3, "predicate");
        return new C3970oOooOoOO(r2, false, r3);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0ooOOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        InterfaceC1367bq<T> r2 = o0ooOO0(r1, C1914OooO0oO.OooOo00);
        C4897ooooo0.OooOOO(r2, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return r2;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super T>, T> C o0ooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka C r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "destination");
        Iterator<? extends T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        T r0 = r3.next();
        if (r0 == null) goto L4;
        r2.add(r0);
        goto L4
    L8:
        return r2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> InterfaceC1367bq<R> oOO00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, R r2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> r3) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r3, "operation");
        return o00O000(r1, r2, r3);
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C oo000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r6, @InterfaceC1993ka C r7, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> r8) {
        C4897ooooo0.OooOOOo(r6, "<this>");
        C4897ooooo0.OooOOOo(r7, "destination");
        C4897ooooo0.OooOOOo(r8, "predicate");
        Iterator<? extends T> r9 = r6.iterator();
        int r1 = 0;
    L4:
        if (r9.hasNext() == false) goto L16;
        T r2 = r9.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L13;
        if (C1759hg.OooO00o(1, 3, 0) == false) goto L11;
        C3113o0oooOo0.OoooOoO();
        goto L13
    L11:
        throw new ArithmeticException("Index overflow has happened.");
    L13:
        if (r8.Ooooo00(Integer.valueOf(r1), r2).booleanValue() == false) goto L15;
        r7.add(r2);
    L15:
        r1 = r3;
        goto L4
    L16:
        return r7;
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> InterfaceC1367bq<T> oo00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "selector");
        return C1581eq.o00O0O0(r1, new C3187oO00O0o.OooO00o(r2));
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    public static final double oo0o0O0(@InterfaceC1993ka InterfaceC1367bq<Double> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Double> r5 = r4.iterator();
        double r0 = 0.0d;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0 = r0 + r5.next().doubleValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T oo0o0Oo(InterfaceC1367bq<? extends T> r3, InterfaceC4234oo0OO00<? super T, Boolean> r4) {
        C4897ooooo0.OooOOOo(r3, "<this>");
        C4897ooooo0.OooOOOo(r4, "predicate");
        Iterator<? extends T> r5 = r3.iterator();
        T r0 = null;
    L4:
        if (r5.hasNext() == false) goto L8;
        T r1 = r5.next();
        if (r4.OooOoO(r1).booleanValue() == false) goto L4;
        r0 = r1;
        goto L4
    L8:
        return r0;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    public static final long oo0oOO0(@InterfaceC1993ka InterfaceC1367bq<Long> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Long> r5 = r4.iterator();
        long r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r0 = r0 + r5.next().longValue();
        goto L4
    L6:
        return r0;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> ooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> r1, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> r2) {
        C4897ooooo0.OooOOOo(r1, "<this>");
        C4897ooooo0.OooOOOo(r2, "predicate");
        return new C3652oOOOoooO(r1, r2);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oooo00o(@InterfaceC1993ka InterfaceC1367bq<Double> r4) {
        C4897ooooo0.OooOOOo(r4, "<this>");
        Iterator<Double> r5 = r4.iterator();
        if (r5.hasNext() == false) goto L10;
        double r0 = r5.next().doubleValue();
    L6:
        if (r5.hasNext() == false) goto L8;
        r0 = Math.min(r0, r5.next().doubleValue());
        goto L6
    L8:
        return r0;
    L10:
        throw new NoSuchElementException();
    }
}
