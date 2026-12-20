package androidx.lifecycle;

import com.ninja.engine.AbstractC2157n0;
import com.ninja.engine.AbstractC3343oO0Ooo;
import com.ninja.engine.C1241Zm;
import com.ninja.engine.C1301an;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C2897o0o00o0;
import com.ninja.engine.C3564oOOO00Oo;
import com.ninja.engine.C3750oOOooOo;
import com.ninja.engine.C3773oOo000OO;
import com.ninja.engine.C4631ooOoO000;
import com.ninja.engine.C4711oooO00;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4234oo0OO00;
import com.ninja.engine.InterfaceC4236oo0OO00o;
import com.ninja.engine.InterfaceC5299ui;
import com.ninja.engine.O000OO0O;
import com.ninja.engine.O0O00;
import com.ninja.engine.O0O000O;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,206:1\n154#1,8:207\n154#1,8:215\n154#1,8:223\n154#1,8:231\n43#1,5:239\n154#1,8:244\n43#1,5:252\n154#1,8:257\n154#1,8:265\n154#1,8:273\n154#1,8:281\n314#2,11:289\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n47#1:207,8\n58#1:215,8\n71#1:223,8\n84#1:231,8\n98#1:239,5\n98#1:244,8\n98#1:252,5\n98#1:257,8\n111#1:265,8\n124#1:273,8\n137#1:281,8\n177#1:289,11\n*E\n"})
public final class WithLifecycleStateKt {

    public static final class OooO00o implements Runnable {
        public final /* synthetic */ AbstractC0265OooO0oo OooOOoo;
        public final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 OooOo00;

        public OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) {
            this.OooOOoo = abstractC0265OooO0oo;
            this.OooOo00 = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooO00o(this.OooOo00);
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ AbstractC0265OooO0oo OooOo0;
        public final /* synthetic */ AbstractC3343oO0Ooo OooOo00;
        public final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 OooOo0O;

        public static final class OooO00o implements Runnable {
            public final /* synthetic */ AbstractC0265OooO0oo OooOOoo;
            public final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 OooOo00;

            public OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) {
                this.OooOOoo = abstractC0265OooO0oo;
                this.OooOo00 = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0Oo(this.OooOo00);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(AbstractC3343oO0Ooo abstractC3343oO0Ooo, AbstractC0265OooO0oo abstractC0265OooO0oo, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) {
            super(1);
            this.OooOo00 = abstractC3343oO0Ooo;
            this.OooOo0 = abstractC0265OooO0oo;
            this.OooOo0O = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            AbstractC3343oO0Ooo abstractC3343oO0Ooo = this.OooOo00;
            C3750oOOooOo c3750oOOooOo = C3750oOOooOo.OooOOoo;
            if (abstractC3343oO0Ooo.o0000Oo(c3750oOOooOo)) {
                this.OooOo00.o0000OOo(c3750oOOooOo, new OooO00o(this.OooOo0, this.OooOo0O));
            } else {
                this.OooOo0.OooO0Oo(this.OooOo0O);
            }
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @InterfaceC1585eu({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$withStateAtLeastUnchecked$2\n*L\n1#1,206:1\n*E\n"})
    public static final class OooO0OO<R> extends O000OO0O implements InterfaceC4236oo0OO00o<R> {
        public final /* synthetic */ InterfaceC4236oo0OO00o<R> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
            super(0);
            this.OooOo00 = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public final R OooOO0O() {
            return this.OooOo00.OooOO0O();
        }
    }

    public static final <R> Object OooO(O0O000O o0o000o, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1, com.ninja.engine.o0o0000O] */
    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <R> Object OooO00o(@InterfaceC1993ka final AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka final AbstractC0265OooO0oo.OooO0O0 oooO0O0, boolean z, @InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, @InterfaceC1993ka final InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        final C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        ?? r1 = new OooOO0O() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
                InterfaceC3787oOo00OOO interfaceC3787oOo00OOO2;
                O0O00 th;
                Object objOooO0O0;
                C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
                C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
                if (event == AbstractC0265OooO0oo.OooO00o.Companion.OooO0Oo(oooO0O0)) {
                    abstractC0265OooO0oo.OooO0Oo(this);
                    interfaceC3787oOo00OOO2 = c2897o0o00o0;
                    InterfaceC4236oo0OO00o<R> interfaceC4236oo0OO00o2 = interfaceC4236oo0OO00o;
                    try {
                        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                        objOooO0O0 = C1241Zm.OooO0O0(interfaceC4236oo0OO00o2.OooOO0O());
                    } catch (Throwable th2) {
                        th = th2;
                        C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                        objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
                    }
                    interfaceC3787oOo00OOO2.OooOo0O(objOooO0O0);
                }
                if (event != AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                    return;
                }
                abstractC0265OooO0oo.OooO0Oo(this);
                interfaceC3787oOo00OOO2 = c2897o0o00o0;
                C1241Zm.OooO00o oooO00o3 = C1241Zm.OooOo00;
                th = new O0O00();
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
                interfaceC3787oOo00OOO2.OooOo0O(objOooO0O0);
            }
        };
        if (z) {
            abstractC3343oO0Ooo.o0000OOo(C3750oOOooOo.OooOOoo, new OooO00o(abstractC0265OooO0oo, r1));
        } else {
            abstractC0265OooO0oo.OooO00o(r1);
        }
        c2897o0o00o0.OooOOO(new OooO0O0(abstractC3343oO0Ooo, abstractC0265OooO0oo, r1));
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO0O0(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.CREATED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0oo.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0oo, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO0OO(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.CREATED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0ooOooO00o.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0ooOooO00o, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooO0Oo(AbstractC0265OooO0oo abstractC0265OooO0oo, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.CREATED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO0o(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0oo.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0oo, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooO0o0(O0O000O o0o000o, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.CREATED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO0oO(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0ooOooO00o.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0ooOooO00o, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooO0oo(AbstractC0265OooO0oo abstractC0265OooO0oo, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooOO0(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0oo.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0oo, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    public static final <R> Object OooOO0O(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0ooOooO00o.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0ooOooO00o, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooOO0o(AbstractC0265OooO0oo abstractC0265OooO0oo, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooOOO(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        if (oooO0O0.compareTo(AbstractC0265OooO0oo.OooO0O0.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + oooO0O0).toString());
        }
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0oo.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0oo, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooOOO0(O0O000O o0o000o, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        o0o000o.OooO00o();
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }

    @InterfaceC0687Ja
    public static final <R> Object OooOOOO(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        if (oooO0O0.compareTo(AbstractC0265OooO0oo.OooO0O0.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + oooO0O0).toString());
        }
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0ooOooO00o.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0ooOooO00o, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooOOOo(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        if (oooO0O0.compareTo(AbstractC0265OooO0oo.OooO0O0.CREATED) >= 0) {
            C3564oOOO00Oo.OooO0o0().o0000o0O();
            C4631ooOoO000.OooO0o0(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + oooO0O0).toString());
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <R> Object OooOOo(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
        boolean zO0000Oo = abstractC2157n0O0000o0O.o0000Oo(interfaceC3787oOo00OOO.OooO());
        if (!zO0000Oo) {
            if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                throw new O0O00();
            }
            if (abstractC0265OooO0oo.OooO0O0().compareTo(oooO0O0) >= 0) {
                return interfaceC4236oo0OO00o.OooOO0O();
            }
        }
        return OooO00o(abstractC0265OooO0oo, oooO0O0, zO0000Oo, abstractC2157n0O0000o0O, new OooO0OO(interfaceC4236oo0OO00o), interfaceC3787oOo00OOO);
    }

    public static final <R> Object OooOOo0(O0O000O o0o000o, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        o0o000o.OooO00o();
        if (oooO0O0.compareTo(AbstractC0265OooO0oo.OooO0O0.CREATED) >= 0) {
            C3564oOOO00Oo.OooO0o0().o0000o0O();
            C4631ooOoO000.OooO0o0(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + oooO0O0).toString());
    }

    @InterfaceC5299ui
    public static final <R> Object OooOOoo(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C3564oOOO00Oo.OooO0o0().o0000o0O();
        C4631ooOoO000.OooO0o0(3);
        throw null;
    }
}
