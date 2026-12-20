package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2963o0oOOoOo<T> extends AbstractC2948o0o0Ooo0<T> {

    @InterfaceC1993ka
    public final InterfaceC4066oo000oO<InterfaceC4066oo000oO<T>> OooOo0O;
    public final int OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOOoOo$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4709oooO OooOOoo;
        public final /* synthetic */ InterfaceC0950Ph<T> OooOo0;
        public final /* synthetic */ InterfaceC1012Rp OooOo00;
        public final /* synthetic */ C1244Zp<T> OooOo0O;

        /* JADX INFO: renamed from: com.ninja.engine.o0oOOoOo$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0091OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ InterfaceC4066oo000oO<T> OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC1012Rp OooOoO;
            public final /* synthetic */ C1244Zp<T> OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0091OooO00o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, C1244Zp<T> c1244Zp, InterfaceC1012Rp interfaceC1012Rp, InterfaceC3787oOo00OOO<? super C0091OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOo = interfaceC4066oo000oO;
                this.OooOoO0 = c1244Zp;
                this.OooOoO = interfaceC1012Rp;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new C0091OooO00o(this.OooOo, this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0091OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                try {
                    if (i == 0) {
                        C1301an.OooOOO(obj);
                        InterfaceC4066oo000oO<T> interfaceC4066oo000oO = this.OooOo;
                        C1244Zp<T> c1244Zp = this.OooOoO0;
                        this.OooOo0o = 1;
                        if (interfaceC4066oo000oO.OooO00o(c1244Zp, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    this.OooOoO.OooO00o();
                    return C1736hE.OooO00o;
                } catch (Throwable th) {
                    this.OooOoO.OooO00o();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.o0oOOoOo$OooO00o$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", f = "Merge.kt", i = {0, 0}, l = {66}, m = "emit", n = {"this", "inner"}, s = {"L$0", "L$1"})
        public static final class OooO0O0 extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo;
            public Object OooOo0O;
            public Object OooOo0o;
            public int OooOoO;
            public final /* synthetic */ OooO00o<T> OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOoO0 = oooO00o;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo = obj;
                this.OooOoO |= Integer.MIN_VALUE;
                return this.OooOoO0.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4709oooO interfaceC4709oooO, InterfaceC1012Rp interfaceC1012Rp, InterfaceC0950Ph<? super T> interfaceC0950Ph, C1244Zp<T> c1244Zp) {
            this.OooOOoo = interfaceC4709oooO;
            this.OooOo00 = interfaceC1012Rp;
            this.OooOo0 = interfaceC0950Ph;
            this.OooOo0O = c1244Zp;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public final Object OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0;
            OooO00o<T> oooO00o;
            if (interfaceC3787oOo00OOO instanceof OooO0O0) {
                oooO0O0 = (OooO0O0) interfaceC3787oOo00OOO;
                int i = oooO0O0.OooOoO;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO0O0.OooOoO = i - Integer.MIN_VALUE;
                } else {
                    oooO0O0 = new OooO0O0(this, interfaceC3787oOo00OOO);
                }
            } else {
                oooO0O0 = new OooO0O0(this, interfaceC3787oOo00OOO);
            }
            Object obj = oooO0O0.OooOo;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO0O0.OooOoO;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4709oooO interfaceC4709oooO = this.OooOOoo;
                if (interfaceC4709oooO != null) {
                    C4775oooOO0oo.OooOoOO(interfaceC4709oooO);
                }
                InterfaceC1012Rp interfaceC1012Rp = this.OooOo00;
                oooO0O0.OooOo0O = this;
                oooO0O0.OooOo0o = interfaceC4066oo000oO;
                oooO0O0.OooOoO = 1;
                if (interfaceC1012Rp.OooO0OO(oooO0O0) == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO00o = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4066oo000oO = (InterfaceC4066oo000oO) oooO0O0.OooOo0o;
                oooO00o = (OooO00o) oooO0O0.OooOo0O;
                C1301an.OooOOO(obj);
            }
            C2819o0OoO0oO.OooO0o(oooO00o.OooOo0, null, null, new C0091OooO00o(interfaceC4066oo000oO, oooO00o.OooOo0O, oooO00o.OooOo00, null), 3, null);
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2963o0oOOoOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> interfaceC4066oo000oO, int i, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i2, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC3333oO0OoO, i2, enumC2803o0Oo0oOo);
        this.OooOo0O = interfaceC4066oo000oO;
        this.OooOo0o = i;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = this.OooOo0O.OooO00o(new OooO00o((InterfaceC4709oooO) interfaceC3787oOo00OOO.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O), C1083Tp.OooO0O0(this.OooOo0o, 0, 2, null), interfaceC0950Ph, new C1244Zp(interfaceC0950Ph)), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public String OooO0o0() {
        return "concurrency=" + this.OooOo0o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2963o0oOOoOo(this.OooOo0O, this.OooOo0o, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public InterfaceC1132Vk<T> OooOOOO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        return C0805Nh.OooO0o0(interfaceC3366oO0o0O0, this.OooOOoo, this.OooOo00, OooOOO0());
    }

    public /* synthetic */ C2963o0oOOoOo(InterfaceC4066oo000oO interfaceC4066oo000oO, int i, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i2, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i3, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4066oo000oO, i, (i3 & 4) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i3 & 8) != 0 ? -2 : i2, (i3 & 16) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
