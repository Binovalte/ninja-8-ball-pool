package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1775hq extends C1711gq {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {}, l = {69, 71}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO<T> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ InterfaceC4236oo0OO00o<InterfaceC1367bq<T>> OooOo;
        public int OooOo0;
        public /* synthetic */ Object OooOo0O;
        public final /* synthetic */ InterfaceC1367bq<T> OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4236oo0OO00o<? extends InterfaceC1367bq<? extends T>> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super OooO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo0o = interfaceC1367bq;
            this.OooOo = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO oooO = new OooO(this.OooOo0o, this.OooOo, interfaceC3787oOo00OOO);
            oooO.OooOo0O = obj;
            return oooO;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0;
            if (i == 0) {
                C1301an.OooOOO(obj);
                AbstractC1505dq abstractC1505dq = (AbstractC1505dq) this.OooOo0O;
                Iterator<? extends T> it = this.OooOo0o.iterator();
                if (it.hasNext()) {
                    this.OooOo0 = 1;
                    if (abstractC1505dq.OooO0oo(it, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    InterfaceC1367bq<T> interfaceC1367bqOooOO0O = this.OooOo.OooOO0O();
                    this.OooOo0 = 2;
                    if (abstractC1505dq.OooO0O0(interfaceC1367bqOooOO0O, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super T> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO00o */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n*L\n1#1,680:1\n*E\n"})
    public static final class OooO00o<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ InterfaceC4236oo0OO00o<Iterator<T>> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4236oo0OO00o<? extends Iterator<? extends T>> interfaceC4236oo0OO00o) {
            this.OooO00o = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooO00o.OooOO0O();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt\n*L\n1#1,680:1\n30#2:681\n*E\n"})
    public static final class OooO0O0<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ Iterator OooO00o;

        public OooO0O0(Iterator it) {
            this.OooO00o = it;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0}, l = {332}, m = "invokeSuspend", n = {"$this$sequence", "index"}, s = {"L$0", "I$0"})
    public static final class OooO0OO<R> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public int OooOo0O;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<Integer, T, C> OooOoO;
        public final /* synthetic */ InterfaceC1367bq<T> OooOoO0;
        public final /* synthetic */ InterfaceC4234oo0OO00<C, Iterator<R>> OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends C> interfaceC4244oo0OO0oo, InterfaceC4234oo0OO00<? super C, ? extends Iterator<? extends R>> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC1367bq;
            this.OooOoO = interfaceC4244oo0OO0oo;
            this.OooOoOO = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0OO oooO0OO = new OooO0OO(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooO0OO.OooOo = obj;
            return oooO0OO;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            AbstractC1505dq abstractC1505dq;
            Iterator it;
            int i;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = this.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                abstractC1505dq = (AbstractC1505dq) this.OooOo;
                it = this.OooOoO0.iterator();
                i = 0;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.OooOo0O;
                it = (Iterator) this.OooOo0;
                abstractC1505dq = (AbstractC1505dq) this.OooOo;
                C1301an.OooOOO(obj);
                i = i3;
            }
            while (it.hasNext()) {
                Object next = it.next();
                InterfaceC4244oo0OO0oo<Integer, T, C> interfaceC4244oo0OO0oo = this.OooOoO;
                int i4 = i + 1;
                if (i < 0) {
                    C3114o0oooOoO.OoooOoO();
                }
                Iterator<R> itOooOoO = this.OooOoOO.OooOoO((C) interfaceC4244oo0OO0oo.Ooooo00(C2971o0oOo000.OooO0o(i), (T) next));
                this.OooOo = abstractC1505dq;
                this.OooOo0 = it;
                this.OooOo0O = i4;
                this.OooOo0o = 1;
                if (abstractC1505dq.OooO0oo(itOooOoO, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                i = i4;
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super R> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1776OooO0Oo<T> extends O000OO0O implements InterfaceC4234oo0OO00<InterfaceC1367bq<? extends T>, Iterator<? extends T>> {
        public static final C1776OooO0Oo OooOo00 = new C1776OooO0Oo();

        public C1776OooO0Oo() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> OooOoO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
            C4897ooooo0.OooOOOo(interfaceC1367bq, "it");
            return interfaceC1367bq.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0o0, reason: case insensitive filesystem */
    public static final class C1777OooO0o0<T> extends O000OO0O implements InterfaceC4234oo0OO00<Iterable<? extends T>, Iterator<? extends T>> {
        public static final C1777OooO0o0 OooOo00 = new C1777OooO0o0();

        public C1777OooO0o0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> OooOoO(@InterfaceC1993ka Iterable<? extends T> iterable) {
            C4897ooooo0.OooOOOo(iterable, "it");
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0oO, reason: case insensitive filesystem */
    public static final class C1778OooO0oO<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public final /* synthetic */ InterfaceC4236oo0OO00o<T> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1778OooO0oO(InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
            super(1);
            this.OooOo00 = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        public final T OooOoO(@InterfaceC1993ka T t) {
            C4897ooooo0.OooOOOo(t, "it");
            return this.OooOo00.OooOO0O();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0oo, reason: case insensitive filesystem */
    public static final class C1779OooO0oo<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T> {
        public final /* synthetic */ T OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1779OooO0oo(T t) {
            super(0);
            this.OooOo00 = t;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC0687Ja
        public final T OooOO0O() {
            return this.OooOo00;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", i = {0, 0}, l = {145}, m = "invokeSuspend", n = {"$this$sequence", "buffer"}, s = {"L$0", "L$1"})
    public static final class OooOO0<T> extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ InterfaceC1367bq<T> OooOo;
        public Object OooOo0;
        public int OooOo0O;
        public /* synthetic */ Object OooOo0o;
        public final /* synthetic */ AbstractC5369vk OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0(InterfaceC1367bq<? extends T> interfaceC1367bq, AbstractC5369vk abstractC5369vk, InterfaceC3787oOo00OOO<? super OooOO0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = interfaceC1367bq;
            this.OooOoO0 = abstractC5369vk;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOO0 oooOO0 = new OooOO0(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
            oooOO0.OooOo0o = obj;
            return oooOO0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            List listO00O0oO;
            AbstractC1505dq abstractC1505dq;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0O;
            if (i == 0) {
                C1301an.OooOOO(obj);
                AbstractC1505dq abstractC1505dq2 = (AbstractC1505dq) this.OooOo0o;
                listO00O0oO = C1911jq.o00O0oO(this.OooOo);
                abstractC1505dq = abstractC1505dq2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                listO00O0oO = (List) this.OooOo0;
                AbstractC1505dq abstractC1505dq3 = (AbstractC1505dq) this.OooOo0o;
                C1301an.OooOOO(obj);
                abstractC1505dq = abstractC1505dq3;
            }
            while (!listO00O0oO.isEmpty()) {
                int iOooOOO0 = this.OooOoO0.OooOOO0(listO00O0oO.size());
                Object objO00000oo = C3115o0oooo.o00000oo(listO00O0oO);
                if (iOooOOO0 < listO00O0oO.size()) {
                    objO00000oo = listO00O0oO.set(iOooOOO0, objO00000oo);
                }
                this.OooOo0o = abstractC1505dq;
                this.OooOo0 = listO00O0oO;
                this.OooOo0O = 1;
                if (abstractC1505dq.OooO00o(objO00000oo, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super T> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOO0) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooO(@InterfaceC1993ka InterfaceC1367bq<? extends InterfaceC1367bq<? extends T>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return OooOO0(interfaceC1367bq, C1776OooO0Oo.OooOo00);
    }

    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> OooO0Oo(InterfaceC4236oo0OO00o<? extends Iterator<? extends T>> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "iterator");
        return new OooO00o(interfaceC4236oo0OO00o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooO0o(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return interfaceC1367bq instanceof C3235oO00oO0 ? interfaceC1367bq : new C3235oO00oO0(interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooO0o0(@InterfaceC1993ka Iterator<? extends T> it) {
        C4897ooooo0.OooOOOo(it, "<this>");
        return OooO0o(new OooO0O0(it));
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooO0oO() {
        return C3754oOOooo.OooO00o;
    }

    @InterfaceC1993ka
    public static final <T, C, R> InterfaceC1367bq<R> OooO0oo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends C> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4234oo0OO00<? super C, ? extends Iterator<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "iterator");
        return C1639fq.OooO0O0(new OooO0OO(interfaceC1367bq, interfaceC4244oo0OO0oo, interfaceC4234oo0OO00, null));
    }

    public static final <T, R> InterfaceC1367bq<R> OooOO0(InterfaceC1367bq<? extends T> interfaceC1367bq, InterfaceC4234oo0OO00<? super T, ? extends Iterator<? extends R>> interfaceC4234oo0OO00) {
        return interfaceC1367bq instanceof LA ? ((LA) interfaceC1367bq).OooO0o0(interfaceC4234oo0OO00) : new C3995oOoooO0o(interfaceC1367bq, OooO0o.OooOo00, interfaceC4234oo0OO00);
    }

    @InterfaceC4821oooOooO0(name = "flattenSequenceOfIterable")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooOO0O(@InterfaceC1993ka InterfaceC1367bq<? extends Iterable<? extends T>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return OooOO0(interfaceC1367bq, C1777OooO0o0.OooOo00);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooOO0o(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "nextFunction");
        return OooO0o(new C4284oo0OoOoO(interfaceC4236oo0OO00o, new C1778OooO0oO(interfaceC4236oo0OO00o)));
    }

    @G
    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooOOO(@InterfaceC0687Ja T t, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "nextFunction");
        return t == null ? C3754oOOooo.OooO00o : new C4284oo0OoOoO(new C1779OooO0oo(t), interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooOOO0(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "seedFunction");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "nextFunction");
        return new C4284oo0OoOoO(interfaceC4236oo0OO00o, interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooOOOO(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends InterfaceC1367bq<? extends T>> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return C1639fq.OooO0O0(new OooO(interfaceC1367bq, interfaceC4236oo0OO00o, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC1367bq<T> OooOOOo(InterfaceC1367bq<? extends T> interfaceC1367bq) {
        return interfaceC1367bq == 0 ? OooO0oO() : interfaceC1367bq;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooOOo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        return OooOOoo(interfaceC1367bq, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> OooOOo0(@InterfaceC1993ka T... tArr) {
        C4897ooooo0.OooOOOo(tArr, "elements");
        return tArr.length == 0 ? OooO0oO() : C2585o0O000o.o00oo0o0(tArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooOOoo(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        return C1639fq.OooO0O0(new OooOO0(interfaceC1367bq, abstractC5369vk, null));
    }

    @InterfaceC1993ka
    public static final <T, R> C1996kd<List<T>, List<R>> OooOo00(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends T, ? extends R>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1996kd<? extends T, ? extends R> c1996kd : interfaceC1367bq) {
            arrayList.add(c1996kd.OooO0o0());
            arrayList2.add(c1996kd.OooO0o());
        }
        return MB.OooO00o(arrayList, arrayList2);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.hq$OooO0o */
    public static final class OooO0o<T> extends O000OO0O implements InterfaceC4234oo0OO00<T, T> {
        public static final OooO0o OooOo00 = new OooO0o();

        public OooO0o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final T OooOoO(T t) {
            return t;
        }
    }
}
