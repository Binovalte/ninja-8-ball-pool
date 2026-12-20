package com.ninja.engine;

import java.io.IOException;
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
        public static final OooO OooOoo0 = new OooO();

        public OooO() {
            super(1, InterfaceC1367bq.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> OooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends R> interfaceC1367bq) {
            C4897ooooo0.OooOOOo(interfaceC1367bq, "p0");
            return interfaceC1367bq.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO00o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,70:1\n2921#2:71\n*E\n"})
    public static final class OooO00o<T> implements Iterable<T>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ InterfaceC1367bq OooOOoo;

        public OooO00o(InterfaceC1367bq interfaceC1367bq) {
            this.OooOOoo = interfaceC1367bq;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooOOoo.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0OO */
    public static final class OooO0OO<T> extends O000OO0O implements InterfaceC4234oo0OO00<Integer, T> {
        public final /* synthetic */ int OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(int i) {
            super(1);
            this.OooOo00 = i;
        }

        public final T OooO0OO(int i) {
            throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + this.OooOo00 + '.');
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ Object OooOoO(Integer num) {
            return OooO0OO(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1912OooO0Oo<T> extends O000OO0O implements InterfaceC4234oo0OO00<C4615ooOo0Oo<? extends T>, Boolean> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Integer, T, Boolean> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1912OooO0Oo(InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
            super(1);
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC1993ka C4615ooOo0Oo<? extends T> c4615ooOo0Oo) {
            C4897ooooo0.OooOOOo(c4615ooOo0Oo, "it");
            return this.OooOo00.Ooooo00(Integer.valueOf(c4615ooOo0Oo.OooO0o0()), c4615ooOo0Oo.OooO0o());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0o */
    @InterfaceC1585eu({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$filterIsInstance$1\n*L\n1#1,3112:1\n*E\n"})
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<Object, Boolean> {
        public static final OooO0o OooOo00 = new OooO0o();

        public OooO0o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC0687Ja Object obj) {
            C4897ooooo0.OooOoO0(3, "R");
            return Boolean.valueOf(obj instanceof Object);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0o0, reason: case insensitive filesystem */
    public static final class C1913OooO0o0<T> extends O000OO0O implements InterfaceC4234oo0OO00<C4615ooOo0Oo<? extends T>, T> {
        public static final C1913OooO0o0 OooOo00 = new C1913OooO0o0();

        public C1913OooO0o0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final T OooOoO(@InterfaceC1993ka C4615ooOo0Oo<? extends T> c4615ooOo0Oo) {
            C4897ooooo0.OooOOOo(c4615ooOo0Oo, "it");
            return c4615ooOo0Oo.OooO0o();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0oO, reason: case insensitive filesystem */
    public static final class C1914OooO0oO<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, Boolean> {
        public static final C1914OooO0oO OooOo00 = new C1914OooO0oO();

        public C1914OooO0oO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC0687Ja T t) {
            return Boolean.valueOf(t == null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0oo, reason: case insensitive filesystem */
    public /* synthetic */ class C1915OooO0oo<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Iterable<? extends R>, Iterator<? extends R>> {
        public static final C1915OooO0oo OooOoo0 = new C1915OooO0oo();

        public C1915OooO0oo() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> OooOoO(@InterfaceC1993ka Iterable<? extends R> iterable) {
            C4897ooooo0.OooOOOo(iterable, "p0");
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0 */
    public /* synthetic */ class OooOO0<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Iterable<? extends R>, Iterator<? extends R>> {
        public static final OooOO0 OooOoo0 = new OooOO0();

        public OooOO0() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> OooOoO(@InterfaceC1993ka Iterable<? extends R> iterable) {
            C4897ooooo0.OooOOOo(iterable, "p0");
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0O */
    public /* synthetic */ class OooOO0O<R> extends C4260oo0OOooo implements InterfaceC4234oo0OO00<InterfaceC1367bq<? extends R>, Iterator<? extends R>> {
        public static final OooOO0O OooOoo0 = new OooOO0O();

        public OooOO0O() {
            super(1, InterfaceC1367bq.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> OooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends R> interfaceC1367bq) {
            C4897ooooo0.OooOOOo(interfaceC1367bq, "p0");
            return interfaceC1367bq.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt$groupingBy$1\n*L\n1#1,3112:1\n*E\n"})
    public static final class C1916OooOO0o<K, T> implements InterfaceC4380oo0ooOOO<T, K> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1916OooOO0o(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC1367bq;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        public K OooO00o(T t) {
            return this.OooO0O0.OooOoO(t);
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(T[] tArr) {
                super(1);
                this.OooOo00 = tArr;
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(T t) {
                return Boolean.valueOf(C2585o0O000o.o0OO0OoO(this.OooOo00, t));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOO(InterfaceC1367bq<? extends T> interfaceC1367bq, T[] tArr) {
            this.OooO00o = interfaceC1367bq;
            this.OooO0O0 = tArr;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(C1702gl.OooO00o oooO00o, T t) {
                super(1);
                this.OooOo00 = oooO00o;
                this.OooOo0 = t;
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(T t) {
                boolean z = true;
                if (!this.OooOo00.OooOOoo && C4897ooooo0.OooO0oO(t, this.OooOo0)) {
                    this.OooOo00.OooOOoo = true;
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOO0(InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
            this.OooO00o = interfaceC1367bq;
            this.OooO0O0 = t;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return C1911jq.o00o0O(this.OooO00o, new OooO00o(new C1702gl.OooO00o(), this.OooO0O0)).iterator();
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(Collection<? extends T> collection) {
                super(1);
                this.OooOo00 = collection;
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(T t) {
                return Boolean.valueOf(this.OooOo00.contains(t));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooOOOO(Iterable<? extends T> iterable, InterfaceC1367bq<? extends T> interfaceC1367bq) {
            this.OooO00o = iterable;
            this.OooO0O0 = interfaceC1367bq;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            Collection collectionO00oO0O = C3115o0oooo.o00oO0O(this.OooO00o);
            return (collectionO00oO0O.isEmpty() ? this.OooO0O0 : C1911jq.o0ooOO0(this.OooO0O0, new OooO00o(collectionO00oO0O))).iterator();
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(List<? extends T> list) {
                super(1);
                this.OooOo00 = list;
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(T t) {
                return Boolean.valueOf(this.OooOo00.contains(t));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C1917OooOOOo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC1367bq<? extends T> interfaceC1367bq2) {
            this.OooO00o = interfaceC1367bq;
            this.OooO0O0 = interfaceC1367bq2;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List listO00O0o = C1911jq.o00O0o(this.OooO00o);
            return (listO00O0o.isEmpty() ? this.OooO0O0 : C1911jq.o0ooOO0(this.OooO0O0, new OooO00o(listO00O0o))).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOo, reason: case insensitive filesystem */
    public static final class C1918OooOOo<T> extends O000OO0O implements InterfaceC4244oo0OO0oo<Integer, T, T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Integer, T, C1736hE> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1918OooOOo(InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
            super(2);
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        public final T OooO0OO(int i, T t) {
            this.OooOo00.Ooooo00(Integer.valueOf(i), t);
            return t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(Integer num, Object obj) {
            return OooO0OO(num.intValue(), obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOo0, reason: case insensitive filesystem */
    public static final class C1919OooOOo0<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, C1736hE> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1919OooOOo0(InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
            super(1);
            this.OooOo00 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final T OooOoO(T t) {
            this.OooOo00.OooOoO(t);
            return t;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOOoo, reason: case insensitive filesystem */
    public static final class C1920OooOOoo<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1920OooOOoo(InterfaceC1367bq<? extends T> interfaceC1367bq) {
            super(1);
            this.OooOo00 = interfaceC1367bq;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        public final T OooOoO(@InterfaceC0687Ja T t) {
            if (t != null) {
                return t;
            }
            throw new IllegalArgumentException("null element found in " + this.OooOo00 + '.');
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOo */
    public static final class OooOo<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooOo(InterfaceC1367bq<? extends T> interfaceC1367bq) {
            this.OooO00o = interfaceC1367bq;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List listO00O0oO = C1911jq.o00O0oO(this.OooO00o);
            C3119o0oooo0o.o00O0O(listO00O0oO);
            return listO00O0oO.iterator();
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1921OooOo0(R r, InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C1921OooOo0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = r;
            this.OooOoOO = interfaceC1367bq;
            this.OooOoo0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C1921OooOo0 c1921OooOo0 = new C1921OooOo0(this.OooOoO, this.OooOoOO, this.OooOoo0, interfaceC3787oOo00OOO);
            c1921OooOo0.OooOoO0 = obj;
            return c1921OooOo0;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0055  */
        /* JADX WARN: Code duplicated, block: B:18:0x005f  */
        /* JADX WARN: Code duplicated, block: B:22:0x007b A[LOOP:0: B:14:0x004f->B:22:0x007b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x007a A[SYNTHETIC] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            AbstractC1505dq abstractC1505dq;
            Object obj2;
            Iterator it;
            int i;
            AbstractC1505dq abstractC1505dq2;
            int i2;
            R rOooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i3 = this.OooOo;
            if (i3 != 0) {
                if (i3 == 1) {
                    abstractC1505dq = (AbstractC1505dq) this.OooOoO0;
                    C1301an.OooOOO(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = this.OooOo0o;
                    it = (Iterator) this.OooOo0O;
                    Object obj3 = this.OooOo0;
                    abstractC1505dq2 = (AbstractC1505dq) this.OooOoO0;
                    C1301an.OooOOO(obj);
                    obj2 = obj3;
                    i = i4;
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    InterfaceC4245oo0OOO00<Integer, R, T, R> interfaceC4245oo0OOO00 = this.OooOoo0;
                    i2 = i + 1;
                    if (i < 0) {
                        C3114o0oooOoO.OoooOoO();
                    }
                    rOooOo0o = interfaceC4245oo0OOO00.OooOo0o(C2971o0oOo000.OooO0o(i), (R) obj2, (T) next);
                    this.OooOoO0 = abstractC1505dq2;
                    this.OooOo0 = rOooOo0o;
                    this.OooOo0O = it;
                    this.OooOo0o = i2;
                    this.OooOo = 2;
                    if (abstractC1505dq2.OooO00o(rOooOo0o, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    obj2 = rOooOo0o;
                    i = i2;
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            abstractC1505dq = (AbstractC1505dq) this.OooOoO0;
            R r = this.OooOoO;
            this.OooOoO0 = abstractC1505dq;
            this.OooOo = 1;
            if (abstractC1505dq.OooO00o(r, this) == objOooOO0o) {
                return objOooOO0o;
            }
            obj2 = this.OooOoO;
            it = this.OooOoOO.iterator();
            i = 0;
            abstractC1505dq2 = abstractC1505dq;
            while (it.hasNext()) {
                Object next2 = it.next();
                InterfaceC4245oo0OOO00<Integer, R, T, R> interfaceC4245oo0OOO01 = this.OooOoo0;
                i2 = i + 1;
                if (i < 0) {
                    C3114o0oooOoO.OoooOoO();
                }
                rOooOo0o = interfaceC4245oo0OOO01.OooOo0o(C2971o0oOo000.OooO0o(i), (R) obj2, (T) next2);
                this.OooOoO0 = abstractC1505dq2;
                this.OooOo0 = rOooOo0o;
                this.OooOo0O = it;
                this.OooOo0o = i2;
                this.OooOo = 2;
                if (abstractC1505dq2.OooO00o(rOooOo0o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                obj2 = rOooOo0o;
                i = i2;
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super R> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C1921OooOo0) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOo00(R r, InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooOo00> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = r;
            this.OooOoO = interfaceC1367bq;
            this.OooOoOO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOo00 oooOo00 = new OooOo00(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooOo00.OooOo = obj;
            return oooOo00;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code duplicated, block: B:19:0x006a A[RETURN] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:7:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo0o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r6.OooOo0O
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r6.OooOo0
                java.lang.Object r4 = r6.OooOo
                com.ninja.engine.dq r4 = (com.ninja.engine.AbstractC1505dq) r4
                com.ninja.engine.C1301an.OooOOO(r7)
            L1b:
                r7 = r3
                goto L4c
            L1d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L25:
                java.lang.Object r1 = r6.OooOo
                com.ninja.engine.dq r1 = (com.ninja.engine.AbstractC1505dq) r1
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L42
            L2d:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOo
                r1 = r7
                com.ninja.engine.dq r1 = (com.ninja.engine.AbstractC1505dq) r1
                R r7 = r6.OooOoO0
                r6.OooOo = r1
                r6.OooOo0o = r3
                java.lang.Object r7 = r1.OooO00o(r7, r6)
                if (r7 != r0) goto L42
                return r0
            L42:
                R r7 = r6.OooOoO0
                com.ninja.engine.bq<T> r3 = r6.OooOoO
                java.util.Iterator r3 = r3.iterator()
                r4 = r1
                r1 = r3
            L4c:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L6b
                java.lang.Object r3 = r1.next()
                com.ninja.engine.oo0OO0oo<R, T, R> r5 = r6.OooOoOO
                java.lang.Object r3 = r5.Ooooo00(r7, r3)
                r6.OooOo = r4
                r6.OooOo0 = r3
                r6.OooOo0O = r1
                r6.OooOo0o = r2
                java.lang.Object r7 = r4.OooO00o(r3, r6)
                if (r7 != r0) goto L1b
                return r0
            L6b:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1911jq.OooOo00.Oooo00O(java.lang.Object):java.lang.Object");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super R> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOo00) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1922OooOo0O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C1922OooOo0O> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC1367bq;
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C1922OooOo0O c1922OooOo0O = new C1922OooOo0O(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c1922OooOo0O.OooOo = obj;
            return c1922OooOo0O;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            AbstractC1505dq abstractC1505dq;
            Object next;
            Iterator it;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                abstractC1505dq = (AbstractC1505dq) this.OooOo;
                Iterator it2 = this.OooOoO0.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    this.OooOo = abstractC1505dq;
                    this.OooOo0 = it2;
                    this.OooOo0O = next;
                    this.OooOo0o = 1;
                    if (abstractC1505dq.OooO00o(next, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    it = it2;
                }
                return C1736hE.OooO00o;
            }
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            next = this.OooOo0O;
            it = (Iterator) this.OooOo0;
            abstractC1505dq = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(obj);
            while (it.hasNext()) {
                next = this.OooOoO.Ooooo00((S) next, (T) it.next());
                this.OooOo = abstractC1505dq;
                this.OooOo0 = it;
                this.OooOo0O = next;
                this.OooOo0o = 2;
                if (abstractC1505dq.OooO00o(next, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super S> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C1922OooOo0O) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1923OooOo0o(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C1923OooOo0o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC1367bq;
            this.OooOoOO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C1923OooOo0o c1923OooOo0o = new C1923OooOo0o(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            c1923OooOo0o.OooOoO0 = obj;
            return c1923OooOo0o;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            AbstractC1505dq abstractC1505dq;
            Iterator it;
            Object next;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo;
            int i2 = 1;
            if (i == 0) {
                C1301an.OooOOO(obj);
                abstractC1505dq = (AbstractC1505dq) this.OooOoO0;
                it = this.OooOoO.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    this.OooOoO0 = abstractC1505dq;
                    this.OooOo0 = it;
                    this.OooOo0O = next;
                    this.OooOo = 1;
                    if (abstractC1505dq.OooO00o(next, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
                return C1736hE.OooO00o;
            }
            if (i == 1) {
                next = this.OooOo0O;
                it = (Iterator) this.OooOo0;
                abstractC1505dq = (AbstractC1505dq) this.OooOoO0;
                C1301an.OooOOO(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.OooOo0o;
                Object obj2 = this.OooOo0O;
                it = (Iterator) this.OooOo0;
                abstractC1505dq = (AbstractC1505dq) this.OooOoO0;
                C1301an.OooOOO(obj);
                i2 = i3;
                next = obj2;
            }
            while (it.hasNext()) {
                InterfaceC4245oo0OOO00<Integer, S, T, S> interfaceC4245oo0OOO00 = this.OooOoOO;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    C3114o0oooOoO.OoooOoO();
                }
                S sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(C2971o0oOo000.OooO0o(i2), (S) next, (T) it.next());
                this.OooOoO0 = abstractC1505dq;
                this.OooOo0 = it;
                this.OooOo0O = sOooOo0o;
                this.OooOo0o = i4;
                this.OooOo = 2;
                if (abstractC1505dq.OooO00o(sOooOo0o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                next = sOooOo0o;
                i2 = i4;
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super S> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C1923OooOo0o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoO, reason: case insensitive filesystem */
    public static final class C1924OooOoO<R, T> extends O000OO0O implements InterfaceC4244oo0OO0oo<T, R, C1996kd<? extends T, ? extends R>> {
        public static final C1924OooOoO OooOo00 = new C1924OooOoO();

        public C1924OooOoO() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1996kd<T, R> Ooooo00(T t, R r) {
            return MB.OooO00o(t, r);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoO0, reason: case insensitive filesystem */
    public static final class C1925OooOoO0<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC1367bq<T> OooO00o;
        public final /* synthetic */ Comparator<? super T> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C1925OooOoO0(InterfaceC1367bq<? extends T> interfaceC1367bq, Comparator<? super T> comparator) {
            this.OooO00o = interfaceC1367bq;
            this.OooO0O0 = comparator;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            List listO00O0oO = C1911jq.o00O0oO(this.OooO00o);
            C3119o0oooo0o.o00o0O(listO00O0oO, this.OooO0O0);
            return listO00O0oO.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooOoOO, reason: case insensitive filesystem */
    public static final class C1926OooOoOO<T> extends O000OO0O implements InterfaceC4244oo0OO0oo<T, T, C1996kd<? extends T, ? extends T>> {
        public static final C1926OooOoOO OooOo00 = new C1926OooOoOO();

        public C1926OooOoOO() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1996kd<T, T> Ooooo00(T t, T t2) {
            return MB.OooO00o(t, t2);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1927OooOoo0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4244oo0OO0oo<? super T, ? super T, ? extends R> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C1927OooOoo0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC1367bq;
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C1927OooOoo0 c1927OooOoo0 = new C1927OooOoo0(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c1927OooOoo0.OooOo = obj;
            return c1927OooOoo0;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:6:0x0018). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo0o
                r2 = 1
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r6.OooOo0O
                java.lang.Object r3 = r6.OooOo0
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r6.OooOo
                com.ninja.engine.dq r4 = (com.ninja.engine.AbstractC1505dq) r4
                com.ninja.engine.C1301an.OooOOO(r7)
            L18:
                r7 = r1
                goto L3f
            L1a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L22:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOo
                com.ninja.engine.dq r7 = (com.ninja.engine.AbstractC1505dq) r7
                com.ninja.engine.bq<T> r1 = r6.OooOoO0
                java.util.Iterator r1 = r1.iterator()
                boolean r3 = r1.hasNext()
                if (r3 != 0) goto L38
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            L38:
                java.lang.Object r3 = r1.next()
                r4 = r7
                r7 = r3
                r3 = r1
            L3f:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L5e
                java.lang.Object r1 = r3.next()
                com.ninja.engine.oo0OO0oo<T, T, R> r5 = r6.OooOoO
                java.lang.Object r7 = r5.Ooooo00(r7, r1)
                r6.OooOo = r4
                r6.OooOo0 = r3
                r6.OooOo0O = r1
                r6.OooOo0o = r2
                java.lang.Object r7 = r4.OooO00o(r7, r6)
                if (r7 != r0) goto L18
                return r0
            L5e:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1911jq.C1927OooOoo0.Oooo00O(java.lang.Object):java.lang.Object");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super R> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C1927OooOoo0) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> Oooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    public static final <T> boolean Oooo0OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            if (!interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean Oooo0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <T> boolean Oooo0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return interfaceC1367bq.iterator().hasNext();
    }

    @InterfaceC1993ka
    public static <T> Iterable<T> Oooo0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return new OooO00o(interfaceC1367bq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> Oooo0oo(InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return interfaceC1367bq;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M OoooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : interfaceC1367bq) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> OoooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : interfaceC1367bq) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, T> OoooO00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : interfaceC1367bq) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, ? super T>> M OoooO0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : interfaceC1367bq) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M OoooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M OoooOOO(@InterfaceC1993ka InterfaceC1367bq<? extends K> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (K k : interfaceC1367bq) {
            m.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return m;
    }

    @InterfaceC4821oooOooO0(name = "averageOfByte")
    public static final double OoooOOo(@InterfaceC1993ka InterfaceC1367bq<Byte> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Byte> it = interfaceC1367bq.iterator();
        double dByteValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dByteValue += (double) it.next().byteValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfDouble")
    public static final double OoooOo0(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfFloat")
    public static final double OoooOoO(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        double dFloatValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfInt")
    public static final double OoooOoo(@InterfaceC1993ka InterfaceC1367bq<Integer> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Integer> it = interfaceC1367bq.iterator();
        double dIntValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dIntValue += (double) it.next().intValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfLong")
    public static final double Ooooo00(@InterfaceC1993ka InterfaceC1367bq<Long> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Long> it = interfaceC1367bq.iterator();
        double dLongValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dLongValue += it.next().longValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfShort")
    public static final double Ooooo0o(@InterfaceC1993ka InterfaceC1367bq<Short> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Short> it = interfaceC1367bq.iterator();
        double dShortValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dShortValue += (double) it.next().shortValue();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<List<T>> OooooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o00O0oo0(interfaceC1367bq, i, i, true);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> OooooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o00O0oo(interfaceC1367bq, i, i, true, interfaceC4234oo0OO00);
    }

    public static <T> boolean OooooOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o0000OO(interfaceC1367bq, t) >= 0;
    }

    public static final <T> int Oooooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue() && (i = i + 1) < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
                C3114o0oooOoO.OoooOo0();
            }
        }
        return i;
    }

    public static <T> int Oooooo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                C3114o0oooOoO.OoooOo0();
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OoooooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return Ooooooo(interfaceC1367bq, OooO0O0.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T, K> InterfaceC1367bq<T> Ooooooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return new C3575oOOO0OoO(interfaceC1367bq, interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S o00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            next = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            if (rOoooo00 != null) {
                c.add(rOoooo00);
            }
            i = i2;
        }
        return c;
    }

    public static final <T, R> R o0000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, it.next());
        }
        return r;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @InterfaceC0687Ja
    public static final <T> T o00000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000000(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO;
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                if (rOooOoO != null) {
                    return rOooOoO;
                }
                throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
            }
        }
        rOooOoO = null;
        if (rOooOoO != null) {
            return rOooOoO;
        }
        throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000000O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                return rOooOoO;
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static <T> T o000000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o00000O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return C1775hq.OooO0oo(interfaceC1367bq, interfaceC4244oo0OO0oo, OooOO0.OooOoo0);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00000O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return new C3995oOoooO0o(interfaceC1367bq, interfaceC4234oo0OO00, OooO.OooOoo0);
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00000OO(InterfaceC1367bq<? extends T> interfaceC1367bq, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequence")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o00000Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return C1775hq.OooO0oo(interfaceC1367bq, interfaceC4244oo0OO0oo, OooOO0O.OooOoo0);
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequenceTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o00000o0(InterfaceC1367bq<? extends T> interfaceC1367bq, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            C3115o0oooo.o00ooo(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIterableTo")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R, C extends Collection<? super R>> C o00000oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o00000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            C3115o0oooo.o00ooo(c, interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, List<V>>> M o0000O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : interfaceC1367bq) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, List<T>> o0000O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : interfaceC1367bq) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    public static final <T, R> R o0000O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, t);
            i = i2;
        }
        return r;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, List<V>> o0000O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : interfaceC1367bq) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(t));
        }
        return linkedHashMap;
    }

    public static final <T> int o0000OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        int i = 0;
        for (T t2 : interfaceC1367bq) {
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            if (C4897ooooo0.OooO0oO(t, t2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K> InterfaceC4380oo0ooOOO<T, K> o0000OO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        return new C1916OooOO0o(interfaceC1367bq, interfaceC4234oo0OO00);
    }

    public static final <T> int o0000OOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (T t : interfaceC1367bq) {
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int o0000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = -1;
        int i2 = 0;
        for (T t : interfaceC1367bq) {
            if (i2 < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    @InterfaceC1993ka
    public static final <T, A extends Appendable> A o0000Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : interfaceC1367bq) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C1785hw.OooO0O0(a, t, interfaceC4234oo0OO00);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <T> String o0000OoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) o0000Oo0(interfaceC1367bq, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIterable")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> InterfaceC1367bq<R> o0000Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return new C3995oOoooO0o(interfaceC1367bq, interfaceC4234oo0OO00, C1915OooO0oo.OooOoo0);
    }

    public static final <T> int o0000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        int i = -1;
        int i2 = 0;
        for (T t2 : interfaceC1367bq) {
            if (i2 < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            if (C4897ooooo0.OooO0oO(t, t2)) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    public static /* synthetic */ String o0000o0(InterfaceC1367bq interfaceC1367bq, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return o0000OoO(interfaceC1367bq, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static <T> T o0000o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        T next;
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static final <T> T o0000o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final <T> void o0000oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t);
            i = i2;
        }
    }

    @InterfaceC0687Ja
    public static final <T> T o0000oO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        T next;
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @InterfaceC0687Ja
    public static final <T> T o0000oOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        for (T t2 : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC1993ka
    public static <T, R> InterfaceC1367bq<R> o0000oOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return new LA(interfaceC1367bq, interfaceC4234oo0OO00);
    }

    public static final <T> void o0000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            interfaceC4234oo0OO00.OooOoO(it.next());
        }
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o0000oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return new KA(interfaceC1367bq, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o0000ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return o0ooOOo(new KA(interfaceC1367bq, interfaceC4244oo0OO0oo));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o000O(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000O0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o000O00(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000O000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o000O00O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return fFloatValue;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T o000O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o000O0O0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000O0Oo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO != null) {
                c.add(rOooOoO);
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000O0o0(InterfaceC1367bq<? extends T> interfaceC1367bq, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000O0oO(InterfaceC1367bq<? extends T> interfaceC1367bq, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T o000O0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, List<T>>> M o000OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : interfaceC1367bq) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o000OO00(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o000OO0O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o000OO0o(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o000OOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static final <T> T o000OOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o000OOo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o000OOoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float o000Oo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return fFloatValue;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o000Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T o000Oo00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T o000Oo0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(next);
        do {
            T next2 = it.next();
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(next2);
            next = next;
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o000Oo0o(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC1993ka
    public static <T, R> InterfaceC1367bq<R> o000OoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o0ooOOo(new LA(interfaceC1367bq, interfaceC4234oo0OO00));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000OoOO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R o000OoOo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o000Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            c.add(interfaceC4234oo0OO00.OooOoO(it.next()));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double o000Ooo0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float o000OooO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000Oooo(InterfaceC1367bq<? extends T> interfaceC1367bq, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T o000o00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R o000o000(InterfaceC1367bq<? extends T> interfaceC1367bq, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(it.next());
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(it.next());
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double o000o00O(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float o000o00o(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T o000o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float o000o0O0(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T o000o0OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T o000o0Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        return new OooOOOO(iterable, interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq2) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq2, "elements");
        return new C1917OooOOOo(interfaceC1367bq2, interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return new OooOOO0(interfaceC1367bq, t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000o0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length == 0 ? interfaceC1367bq : new OooOOO(interfaceC1367bq, tArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o000oOoO(@InterfaceC1993ka InterfaceC1367bq<? extends K> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (K k : interfaceC1367bq) {
            linkedHashMap.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> o000oOoo(InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o000o0oO(interfaceC1367bq, t);
    }

    @InterfaceC1993ka
    public static final <T> C1996kd<List<T>, List<T>> o000oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    public static final <T> boolean o000oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            if (interfaceC4234oo0OO00.OooOoO(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean o000oo00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return !interfaceC1367bq.iterator().hasNext();
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000oo0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        return o0000oOo(interfaceC1367bq, new C1919OooOOo0(interfaceC4234oo0OO00));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000oo0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        return o0000oo0(interfaceC1367bq, new C1918OooOOo(interfaceC4244oo0OO0oo));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(iterable, "elements");
        return C1775hq.OooO(C1775hq.OooOOo0(interfaceC1367bq, C3124o0ooooo0.o000O0o0(iterable)));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq2) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq2, "elements");
        return C1775hq.OooO(C1775hq.OooOOo0(interfaceC1367bq, interfaceC1367bq2));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C1775hq.OooO(C1775hq.OooOOo0(interfaceC1367bq, C1775hq.OooOOo0(t)));
    }

    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> o000ooo(InterfaceC1367bq<? extends T> interfaceC1367bq, T t) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o000ooOO(interfaceC1367bq, t);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o000ooo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(tArr, "elements");
        return o000ooO(interfaceC1367bq, C2602o0O000o0.OooOo00(tArr));
    }

    public static final <S, T extends S> S o000oooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = interfaceC4244oo0OO0oo.Ooooo00(next, it.next());
        }
        return next;
    }

    public static final <S, T extends S> S o000oooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            next = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    public static /* synthetic */ InterfaceC1367bq o00O(InterfaceC1367bq interfaceC1367bq, int i, int i2, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o00O0oo(interfaceC1367bq, i, i2, z, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> InterfaceC1367bq<T> o00O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return o00O0O0(interfaceC1367bq, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <S, T extends S> InterfaceC1367bq<S> o00O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        return C1639fq.OooO0O0(new C1923OooOo0o(interfaceC1367bq, interfaceC4245oo0OOO00, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00O000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        return C1639fq.OooO0O0(new C1921OooOo0(r, interfaceC1367bq, interfaceC4245oo0OOO00, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S o00O0000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        while (it.hasNext()) {
            next = interfaceC4244oo0OO0oo.Ooooo00(next, it.next());
        }
        return next;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> InterfaceC1367bq<S> o00O000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        return C1639fq.OooO0O0(new C1922OooOo0O(interfaceC1367bq, interfaceC4244oo0OO0oo, null));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> InterfaceC1367bq<R> o00O00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        return o00oOoo(interfaceC1367bq, r, interfaceC4244oo0OO0oo);
    }

    public static final <T> T o00O00OO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Sequence has more than one element.");
        }
        return next;
    }

    public static final <T> T o00O00Oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @InterfaceC0687Ja
    public static final <T> T o00O00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        boolean z = false;
        T t = null;
        for (T t2 : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final <T> T o00O00o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC1367bq<T> o00O00oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return new OooOo(interfaceC1367bq);
    }

    public static final <T> T o00O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return (T) o00Oo0(interfaceC1367bq, i, new OooO0OO(i));
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o00O0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return new C1925OooOoO0(interfaceC1367bq, comparator);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> InterfaceC1367bq<T> o00O0O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o00O0O0(interfaceC1367bq, C3187oO00O0o.OooOo());
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> int o00O0O0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(it.next()).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> double o00O0O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double o00O0OO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfByte")
    public static final int o00O0OO0(@InterfaceC1993ka InterfaceC1367bq<Byte> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Byte> it = interfaceC1367bq.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfFloat")
    public static final float o00O0OOO(@InterfaceC1993ka InterfaceC1367bq<Float> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Float> it = interfaceC1367bq.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    public static final int o00O0OOo(@InterfaceC1993ka InterfaceC1367bq<Integer> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Integer> it = interfaceC1367bq.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> long o00O0Oo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(it.next()).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> int o00O0Oo0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(it.next()).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfShort")
    public static final int o00O0OoO(@InterfaceC1993ka InterfaceC1367bq<Short> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Short> it = interfaceC1367bq.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> int o00O0Ooo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(it.next()).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC1993ka
    public static <T> List<T> o00O0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return C3114o0oooOoO.Oooo00o();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C3112o0oooOo.OooOO0O(next);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = it.next();
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00O0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return new Lx(interfaceC1367bq, interfaceC4234oo0OO00);
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> long o00O0o00(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(it.next()).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o00O0o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T> HashSet<T> o00O0o0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return (HashSet) o00O0o0O(interfaceC1367bq, new HashSet());
    }

    @InterfaceC1993ka
    public static final <T> List<T> o00O0oO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return (List) o00O0o0O(interfaceC1367bq, new ArrayList());
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00O0oOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> o00O0oOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            return C5433wq.OooOO0O();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C5375vq.OooO0o(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            linkedHashSet.add(next);
            if (!it.hasNext()) {
                return linkedHashSet;
            }
            next = it.next();
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00O0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i, int i2, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super List<? extends T>, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return o0000oOo(C0821Nt.OooO0OO(interfaceC1367bq, i, i2, z, true), interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<List<T>> o00O0oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i, int i2, boolean z) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return C0821Nt.OooO0OO(interfaceC1367bq, i, i2, z, false);
    }

    public static /* synthetic */ InterfaceC1367bq o00O0ooo(InterfaceC1367bq interfaceC1367bq, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o00O0oo0(interfaceC1367bq, i, i2, z);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<C1996kd<T, T>> o00OO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o00OO0O0(interfaceC1367bq, C1926OooOoOO.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<C4615ooOo0Oo<T>> o00OO000(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return new C4620ooOo0o00(interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<C1996kd<T, R>> o00OO00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC1367bq<? extends R> interfaceC1367bq2) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq2, "other");
        return new C4941p6(interfaceC1367bq, interfaceC1367bq2, C1924OooOoO.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T, R, V> InterfaceC1367bq<V> o00OO00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC1367bq<? extends R> interfaceC1367bq2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return new C4941p6(interfaceC1367bq, interfaceC1367bq2, interfaceC4244oo0OO0oo);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00OO0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        return C1639fq.OooO0O0(new C1927OooOoo0(interfaceC1367bq, interfaceC4244oo0OO0oo, null));
    }

    public static final <T> T o00Oo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        if (i >= 0) {
            int i2 = 0;
            for (T t : interfaceC1367bq) {
                int i3 = i2 + 1;
                if (i == i2) {
                    return t;
                }
                i2 = i3;
            }
        }
        return interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
    }

    @InterfaceC0687Ja
    public static final <T> T o00Ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        if (i < 0) {
            return null;
        }
        int i2 = 0;
        for (T t : interfaceC1367bq) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return null;
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o00o0O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return new C3970oOooOoOO(interfaceC1367bq, true, interfaceC4234oo0OO00);
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C o00oO0O(InterfaceC1367bq<?> interfaceC1367bq, C c) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (Object obj : interfaceC1367bq) {
            C4897ooooo0.OooOoO0(3, "R");
            if (obj instanceof Object) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final /* synthetic */ <R> InterfaceC1367bq<R> o00oO0o(InterfaceC1367bq<?> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOo0o();
        InterfaceC1367bq<R> interfaceC1367bqO00o0O = o00o0O(interfaceC1367bq, OooO0o.OooOo00);
        C4897ooooo0.OooOOO(interfaceC1367bqO00o0O, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return interfaceC1367bqO00o0O;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00oOOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return C1775hq.OooO0oO();
            }
            return interfaceC1367bq instanceof InterfaceC3651oOOOooo0 ? ((InterfaceC3651oOOOooo0) interfaceC1367bq).OooO00o(i) : new Kx(interfaceC1367bq, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> InterfaceC1367bq<R> o00oOoo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        return C1639fq.OooO0O0(new OooOo00(r, interfaceC1367bq, interfaceC4244oo0OO0oo, null));
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o00ooo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        return new LA(new C3970oOooOoOO(new C4620ooOo0o00(interfaceC1367bq), true, new C1912OooO0Oo(interfaceC4244oo0OO0oo)), C1913OooO0o0.OooOo00);
    }

    public static final <T> T o0O0O00(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<? extends T> it = interfaceC1367bq.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0O0ooO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return o0000oOo(interfaceC1367bq, new C1920OooOOoo(interfaceC1367bq));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @InterfaceC4629ooOoO0
    public static final <T> T o0OO00O(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0OOO0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : interfaceC1367bq) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0Oo0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double o0OoO0o(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0OoOo0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return interfaceC1367bq;
            }
            return interfaceC1367bq instanceof InterfaceC3651oOOOooo0 ? ((InterfaceC3651oOOOooo0) interfaceC1367bq).OooO0O0(i) : new C3650oOOOooOo(interfaceC1367bq, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0ooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return new C3970oOooOoOO(interfaceC1367bq, false, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> o0ooOOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        InterfaceC1367bq<T> interfaceC1367bqO0ooOO0 = o0ooOO0(interfaceC1367bq, C1914OooO0oO.OooOo00);
        C4897ooooo0.OooOOO(interfaceC1367bqO0ooOO0, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return interfaceC1367bqO0ooOO0;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super T>, T> C o0ooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (T t : interfaceC1367bq) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> InterfaceC1367bq<R> oOO00O(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        return o00O000(interfaceC1367bq, r, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C oo000o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int i = 0;
        for (T t : interfaceC1367bq) {
            int i2 = i + 1;
            if (i < 0) {
                if (!C1759hg.OooO00o(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                C3114o0oooOoO.OoooOoO();
            }
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), t).booleanValue()) {
                c.add(t);
            }
            i = i2;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> InterfaceC1367bq<T> oo00o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return o00O0O0(interfaceC1367bq, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    public static final double oo0o0O0(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T oo0o0Oo(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        for (T t2 : interfaceC1367bq) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    public static final long oo0oOO0(@InterfaceC1993ka InterfaceC1367bq<Long> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Long> it = interfaceC1367bq.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> ooOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        return new C3652oOOOoooO(interfaceC1367bq, interfaceC4234oo0OO00);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oooo00o(@InterfaceC1993ka InterfaceC1367bq<Double> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<Double> it = interfaceC1367bq.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.jq$OooO0O0 */
    public static final class OooO0O0<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final T OooOoO(T t) {
            return t;
        }
    }
}
