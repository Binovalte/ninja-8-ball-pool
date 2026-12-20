package androidx.lifecycle;

import com.ninja.engine.AbstractC2157n0;
import com.ninja.engine.C1241Zm;
import com.ninja.engine.C1301an;
import com.ninja.engine.C1702gl;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C2816o0OoO0Oo;
import com.ninja.engine.C2819o0OoO0oO;
import com.ninja.engine.C2897o0o00o0;
import com.ninja.engine.C3368oO0o0O0O;
import com.ninja.engine.C3564oOOO00Oo;
import com.ninja.engine.C3773oOo000OO;
import com.ninja.engine.C4711oooO00;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.D8;
import com.ninja.engine.F8;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC2898o0o00o00;
import com.ninja.engine.InterfaceC3366oO0o0O0;
import com.ninja.engine.InterfaceC3445oO0oooO0;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4244oo0OO0oo;
import com.ninja.engine.InterfaceC4709oooO;
import com.ninja.engine.O0O000O;
import com.ninja.engine.Zw;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC3445oO0oooO0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
    public /* synthetic */ Object OooOo;
    public int OooOo0o;
    public final /* synthetic */ AbstractC0265OooO0oo.OooO0O0 OooOoO;
    public final /* synthetic */ AbstractC0265OooO0oo OooOoO0;
    public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoOO;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    @InterfaceC1585eu({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,165:1\n314#2,11:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n97#1:166,11\n*E\n"})
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {166}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public Object OooOo;
        public Object OooOo0o;
        public Object OooOoO;
        public Object OooOoO0;
        public Object OooOoOO;
        public int OooOoo;
        public Object OooOoo0;
        public final /* synthetic */ AbstractC0265OooO0oo OooOooO;
        public final /* synthetic */ AbstractC0265OooO0oo.OooO0O0 OooOooo;
        public final /* synthetic */ InterfaceC3366oO0o0O0 Oooo000;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> Oooo00O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super AnonymousClass1> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOooO = abstractC0265OooO0oo;
            this.OooOooo = oooO0O0;
            this.Oooo000 = interfaceC3366oO0o0O0;
            this.Oooo00O = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new AnonymousClass1(this.OooOooO, this.OooOooo, this.Oooo000, this.Oooo00O, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((AnonymousClass1) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
        /* JADX WARN: Type inference failed for: r10v0, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1, java.lang.Object] */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
            C1702gl.C1706OooO0oo c1706OooO0oo;
            C1702gl.C1706OooO0oo c1706OooO0oo2;
            InterfaceC4709oooO interfaceC4709oooO;
            OooOO0O oooOO0O;
            InterfaceC4709oooO interfaceC4709oooO2;
            OooOO0O oooOO0O2;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOoo;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1706OooO0oo2 = (C1702gl.C1706OooO0oo) this.OooOo;
                c1706OooO0oo = (C1702gl.C1706OooO0oo) this.OooOo0o;
                try {
                    C1301an.OooOOO(obj);
                    interfaceC4709oooO2 = (InterfaceC4709oooO) c1706OooO0oo.OooOOoo;
                    if (interfaceC4709oooO2 != null) {
                        InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO2, null, 1, null);
                    }
                    oooOO0O2 = (OooOO0O) c1706OooO0oo2.OooOOoo;
                    if (oooOO0O2 != null) {
                        this.OooOooO.OooO0Oo(oooOO0O2);
                    }
                    return C1736hE.OooO00o;
                } catch (Throwable th) {
                    th = th;
                    interfaceC4709oooO = (InterfaceC4709oooO) c1706OooO0oo.OooOOoo;
                    if (interfaceC4709oooO != null) {
                        InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
                    }
                    oooOO0O = (OooOO0O) c1706OooO0oo2.OooOOoo;
                    if (oooOO0O != null) {
                        this.OooOooO.OooO0Oo(oooOO0O);
                    }
                    throw th;
                }
            }
            C1301an.OooOOO(obj);
            if (this.OooOooO.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                return C1736hE.OooO00o;
            }
            final C1702gl.C1706OooO0oo c1706OooO0oo3 = new C1702gl.C1706OooO0oo();
            C1702gl.C1706OooO0oo c1706OooO0oo4 = new C1702gl.C1706OooO0oo();
            try {
                AbstractC0265OooO0oo.OooO0O0 oooO0O0 = this.OooOooo;
                AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooOooO;
                final InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = this.Oooo000;
                final InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.Oooo00O;
                this.OooOo0o = c1706OooO0oo3;
                this.OooOo = c1706OooO0oo4;
                this.OooOoO0 = oooO0O0;
                this.OooOoO = abstractC0265OooO0oo;
                this.OooOoOO = interfaceC3366oO0o0O0;
                this.OooOoo0 = interfaceC4244oo0OO0oo;
                this.OooOoo = 1;
                final C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(this), 1);
                c2897o0o00o0.OoooO();
                AbstractC0265OooO0oo.OooO00o.C0018OooO00o c0018OooO00o = AbstractC0265OooO0oo.OooO00o.Companion;
                final AbstractC0265OooO0oo.OooO00o oooO00oOooO0Oo = c0018OooO00o.OooO0Oo(oooO0O0);
                final AbstractC0265OooO0oo.OooO00o OooO00o = c0018OooO00o.OooO00o(oooO0O0);
                final D8 d8OooO0O0 = F8.OooO0O0(false, 1, null);
                ?? r10 = new OooOO0O() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                    @InterfaceC1585eu({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,165:1\n107#2,10:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n109#1:166,10\n*E\n"})
                    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {171, 110}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
                    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                        public Object OooOo;
                        public Object OooOo0o;
                        public final /* synthetic */ D8 OooOoO;
                        public int OooOoO0;
                        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoOO;

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$OooO00o$OooO00o, reason: collision with other inner class name */
                        @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
                        public static final class C0023OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                            public /* synthetic */ Object OooOo;
                            public int OooOo0o;
                            public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public C0023OooO00o(InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C0023OooO00o> interfaceC3787oOo00OOO) {
                                super(2, interfaceC3787oOo00OOO);
                                this.OooOoO0 = interfaceC4244oo0OO0oo;
                            }

                            @Override // com.ninja.engine.AbstractC2685o0O0oooo
                            @InterfaceC1993ka
                            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                                C0023OooO00o c0023OooO00o = new C0023OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
                                c0023OooO00o.OooOo = obj;
                                return c0023OooO00o;
                            }

                            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                            @InterfaceC0687Ja
                            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
                            public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                                return ((C0023OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                            }

                            @Override // com.ninja.engine.AbstractC2685o0O0oooo
                            @InterfaceC0687Ja
                            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                                int i = this.OooOo0o;
                                if (i == 0) {
                                    C1301an.OooOOO(obj);
                                    InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
                                    InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.OooOoO0;
                                    this.OooOo0o = 1;
                                    if (interfaceC4244oo0OO0oo.Ooooo00(interfaceC3366oO0o0O0, this) == objOooOO0o) {
                                        return objOooOO0o;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    C1301an.OooOOO(obj);
                                }
                                return C1736hE.OooO00o;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public OooO00o(D8 d8, InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                            super(2, interfaceC3787oOo00OOO);
                            this.OooOoO = d8;
                            this.OooOoOO = interfaceC4244oo0OO0oo;
                        }

                        @Override // com.ninja.engine.AbstractC2685o0O0oooo
                        @InterfaceC1993ka
                        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                            return new OooO00o(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
                        }

                        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                        @InterfaceC0687Ja
                        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
                        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                        }

                        @Override // com.ninja.engine.AbstractC2685o0O0oooo
                        @InterfaceC0687Ja
                        public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
                            D8 d8;
                            InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo;
                            D8 d9;
                            Throwable th;
                            Object objOooOO0o = C4721oooO00O0.OooOO0o();
                            int i = this.OooOoO0;
                            try {
                                if (i == 0) {
                                    C1301an.OooOOO(obj);
                                    d8 = this.OooOoO;
                                    interfaceC4244oo0OO0oo = this.OooOoOO;
                                    this.OooOo0o = d8;
                                    this.OooOo = interfaceC4244oo0OO0oo;
                                    this.OooOoO0 = 1;
                                    if (d8.OooO0O0(null, this) == objOooOO0o) {
                                        return objOooOO0o;
                                    }
                                } else {
                                    if (i != 1) {
                                        if (i != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        d9 = (D8) this.OooOo0o;
                                        try {
                                            C1301an.OooOOO(obj);
                                            C1736hE c1736hE = C1736hE.OooO00o;
                                            d9.OooO0Oo(null);
                                            return c1736hE;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            d9.OooO0Oo(null);
                                            throw th;
                                        }
                                    }
                                    interfaceC4244oo0OO0oo = (InterfaceC4244oo0OO0oo) this.OooOo;
                                    D8 d10 = (D8) this.OooOo0o;
                                    C1301an.OooOOO(obj);
                                    d8 = d10;
                                }
                                C0023OooO00o c0023OooO00o = new C0023OooO00o(interfaceC4244oo0OO0oo, null);
                                this.OooOo0o = d8;
                                this.OooOo = null;
                                this.OooOoO0 = 2;
                                if (C3368oO0o0O0O.OooO0oO(c0023OooO00o, this) == objOooOO0o) {
                                    return objOooOO0o;
                                }
                                d9 = d8;
                                C1736hE c1736hE2 = C1736hE.OooO00o;
                                d9.OooO0Oo(null);
                                return c1736hE2;
                            } catch (Throwable th3) {
                                d9 = d8;
                                th = th3;
                                d9.OooO0Oo(null);
                                throw th;
                            }
                        }
                    }

                    /* JADX WARN: Type inference failed for: r9v5, types: [T, com.ninja.engine.oooO] */
                    @Override // androidx.lifecycle.OooOO0O
                    public final void OooO0Oo(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o oooO00o) {
                        C4897ooooo0.OooOOOo(o0o000o, "<anonymous parameter 0>");
                        C4897ooooo0.OooOOOo(oooO00o, C5090ra.o00000O);
                        if (oooO00o == oooO00oOooO0Oo) {
                            c1706OooO0oo3.OooOOoo = C2819o0OoO0oO.OooO0o(interfaceC3366oO0o0O0, null, null, new OooO00o(d8OooO0O0, interfaceC4244oo0OO0oo, null), 3, null);
                            return;
                        }
                        if (oooO00o == OooO00o) {
                            InterfaceC4709oooO interfaceC4709oooO3 = c1706OooO0oo3.OooOOoo;
                            if (interfaceC4709oooO3 != null) {
                                InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO3, null, 1, null);
                            }
                            c1706OooO0oo3.OooOOoo = null;
                        }
                        if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                            InterfaceC2898o0o00o00<C1736hE> interfaceC2898o0o00o00 = c2897o0o00o0;
                            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                            interfaceC2898o0o00o00.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                        }
                    }
                };
                c1706OooO0oo4.OooOOoo = r10;
                C4897ooooo0.OooOOO(r10, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                abstractC0265OooO0oo.OooO00o((OooOO0O) r10);
                Object objOooOoO = c2897o0o00o0.OooOoO();
                if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                    C3773oOo000OO.OooO0OO(this);
                }
                if (objOooOoO == objOooOO0o) {
                    return objOooOO0o;
                }
                c1706OooO0oo = c1706OooO0oo3;
                c1706OooO0oo2 = c1706OooO0oo4;
                interfaceC4709oooO2 = (InterfaceC4709oooO) c1706OooO0oo.OooOOoo;
                if (interfaceC4709oooO2 != null) {
                    InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO2, null, 1, null);
                }
                oooOO0O2 = (OooOO0O) c1706OooO0oo2.OooOOoo;
                if (oooOO0O2 != null) {
                    this.OooOooO.OooO0Oo(oooOO0O2);
                }
                return C1736hE.OooO00o;
            } catch (Throwable th2) {
                th = th2;
                c1706OooO0oo = c1706OooO0oo3;
                c1706OooO0oo2 = c1706OooO0oo4;
                interfaceC4709oooO = (InterfaceC4709oooO) c1706OooO0oo.OooOOoo;
                if (interfaceC4709oooO != null) {
                    InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
                }
                oooOO0O = (OooOO0O) c1706OooO0oo2.OooOOoo;
                if (oooOO0O != null) {
                    this.OooOooO.OooO0Oo(oooOO0O);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> interfaceC3787oOo00OOO) {
        super(2, interfaceC3787oOo00OOO);
        this.OooOoO0 = abstractC0265OooO0oo;
        this.OooOoO = oooO0O0;
        this.OooOoOO = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo
    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
        repeatOnLifecycleKt$repeatOnLifecycle$3.OooOo = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
    @InterfaceC0687Ja
    /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
    public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo
    @InterfaceC0687Ja
    public final Object Oooo00O(@InterfaceC1993ka Object obj) {
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i = this.OooOo0o;
        if (i == 0) {
            C1301an.OooOOO(obj);
            InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
            AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.OooOoO0, this.OooOoO, interfaceC3366oO0o0O0, this.OooOoOO, null);
            this.OooOo0o = 1;
            if (C2816o0OoO0Oo.OooO0oo(abstractC2157n0O0000o0O, anonymousClass1, this) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
        }
        return C1736hE.OooO00o;
    }
}
