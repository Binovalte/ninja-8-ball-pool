package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4080oo00O00O {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O00O$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4070oo000oo0<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O00O$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0115OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;

            public C0115OooO00o(InterfaceC3787oOo00OOO<? super C0115OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return OooO00o.this.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
        }

        @InterfaceC0687Ja
        public Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new C0115OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            this.OooOOoo.Ooooo00(t, interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOoooo00 = this.OooOOoo.Ooooo00(t, interfaceC3787oOo00OOO);
            return objOoooo00 == C4721oooO00O0.OooOO0o() ? objOoooo00 : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O00O$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4070oo000oo0<T> {
        public int OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Integer, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O00O$OooO0O0$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;

            public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return OooO0O0.this.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
            this.OooOo00 = interfaceC4245oo0OOO00;
        }

        @InterfaceC0687Ja
        public Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4245oo0OOO00<Integer, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), t, interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            InterfaceC4245oo0OOO00<Integer, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            Object objOooOo0o = interfaceC4245oo0OOO00.OooOo0o(C2971o0oOo000.OooO0o(i), t, interfaceC3787oOo00OOO);
            return objOooOo0o == C4721oooO00O0.OooOO0o() ? objOooOo0o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O00O$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOo;
        public int OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO0OO(this.OooOo, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4066oo000oO<T> interfaceC4066oo000oO = this.OooOo;
                this.OooOo0o = 1;
                if (C4081oo00O00o.OooOo(interfaceC4066oo000oO, this) == objOooOO0o) {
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

    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<?> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = interfaceC4066oo000oO.OooO00o(C1753ha.OooOOoo, interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Backwards compatibility with JS and K/N")
    public static final /* synthetic */ <T> Object OooO0O0(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = interfaceC4066oo000oO.OooO00o(new OooO00o(interfaceC4244oo0OO0oo), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Backwards compatibility with JS and K/N")
    public static final /* synthetic */ <T> Object OooO0OO(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o = new OooO00o(interfaceC4244oo0OO0oo);
        C4631ooOoO000.OooO0o0(0);
        interfaceC4066oo000oO.OooO00o(oooO00o, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        return C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = interfaceC4066oo000oO.OooO00o(new OooO0O0(interfaceC4245oo0OOO00), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooOo = C4081oo00O00o.OooOo(C4082oo00O0O.OooO0Oo(C4081oo00O00o.o0000O(interfaceC4066oo000oO, interfaceC4244oo0OO0oo), 0, null, 2, null), interfaceC3787oOo00OOO);
        return objOooOo == C4721oooO00O0.OooOO0o() ? objOooOo : C1736hE.OooO00o;
    }

    public static final <T> Object OooO0o0(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO0O0 oooO0O0 = new OooO0O0(interfaceC4245oo0OOO00);
        C4631ooOoO000.OooO0o0(0);
        interfaceC4066oo000oO.OooO00o(oooO0O0, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        return C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0oO(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C4081oo00O00o.o00Ooo(interfaceC4070oo000oo0);
        Object objOooO00o = interfaceC4066oo000oO.OooO00o(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4709oooO OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        return C2819o0OoO0oO.OooO0o(interfaceC3366oO0o0O0, null, null, new OooO0OO(interfaceC4066oo000oO, null), 3, null);
    }
}
