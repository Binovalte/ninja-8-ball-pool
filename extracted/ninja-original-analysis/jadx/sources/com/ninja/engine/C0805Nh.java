package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0805Nh {

    /* JADX INFO: renamed from: com.ninja.engine.Nh$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", i = {0, 0}, l = {153}, m = "awaitClose", n = {"$this$awaitClose", "block"}, s = {"L$0", "L$1"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO0;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return C0805Nh.OooO00o(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Nh$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ InterfaceC2898o0o00o00<C1736hE> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
            super(1);
            this.OooOo00 = interfaceC2898o0o00o00;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            InterfaceC2898o0o00o00<C1736hE> interfaceC2898o0o00o00 = this.OooOo00;
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            interfaceC2898o0o00o00.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka InterfaceC0950Ph<?> interfaceC0950Ph, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOoO0;
        try {
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                if (oooO00o.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O) != interfaceC0950Ph) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                oooO00o.OooOo0O = interfaceC0950Ph;
                oooO00o.OooOo0o = interfaceC4236oo0OO00o;
                oooO00o.OooOoO0 = 1;
                C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(oooO00o), 1);
                c2897o0o00o0.OoooO();
                interfaceC0950Ph.OooOOOO(new OooO0OO(c2897o0o00o0));
                Object objOooOoO = c2897o0o00o0.OooOoO();
                if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                    C3773oOo000OO.OooO0OO(oooO00o);
                }
                if (objOooOoO == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4236oo0OO00o = (InterfaceC4236oo0OO00o) oooO00o.OooOo0o;
                C1301an.OooOOO(obj);
            }
            interfaceC4236oo0OO00o.OooOO0O();
            return C1736hE.OooO00o;
        } catch (Throwable th) {
            interfaceC4236oo0OO00o.OooOO0O();
            throw th;
        }
    }

    public static /* synthetic */ Object OooO0O0(InterfaceC0950Ph interfaceC0950Ph, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4236oo0OO00o = OooO0O0.OooOo00;
        }
        return OooO00o(interfaceC0950Ph, interfaceC4236oo0OO00o, interfaceC3787oOo00OOO);
    }

    @InterfaceC1993ka
    public static final <E> InterfaceC1132Vk<E> OooO0OO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, @InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C0845Oh c0845Oh = new C0845Oh(C3344oO0Ooo0.OooO0o0(interfaceC3366oO0o0O0, interfaceC3333oO0OoO), C2970o0oOo00.OooO0Oo(i, enumC2803o0Oo0oOo, null, 4, null));
        if (interfaceC4234oo0OO00 != null) {
            c0845Oh.OoooOo0(interfaceC4234oo0OO00);
        }
        c0845Oh.o000Oo0O(enumC3371oO0o0OO0, c0845Oh, interfaceC4244oo0OO0oo);
        return c0845Oh;
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public static final <E> InterfaceC1132Vk<E> OooO0Oo(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return OooO0OO(interfaceC3366oO0o0O0, interfaceC3333oO0OoO, i, EnumC2803o0Oo0oOo.SUSPEND, enumC3371oO0o0OO0, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0o(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, EnumC3371oO0o0OO0 enumC3371oO0o0OO0, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        InterfaceC3333oO0OoO interfaceC3333oO0OoO2 = interfaceC3333oO0OoO;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            enumC2803o0Oo0oOo = EnumC2803o0Oo0oOo.SUSPEND;
        }
        EnumC2803o0Oo0oOo enumC2803o0Oo0oOo2 = enumC2803o0Oo0oOo;
        if ((i2 & 8) != 0) {
            enumC3371oO0o0OO0 = EnumC3371oO0o0OO0.DEFAULT;
        }
        EnumC3371oO0o0OO0 enumC3371oO0o0OO1 = enumC3371oO0o0OO0;
        if ((i2 & 16) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO0OO(interfaceC3366oO0o0O0, interfaceC3333oO0OoO2, i3, enumC2803o0Oo0oOo2, enumC3371oO0o0OO1, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    @InterfaceC3872oOoOo0O
    public static final <E> InterfaceC1132Vk<E> OooO0o0(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return OooO0OO(interfaceC3366oO0o0O0, interfaceC3333oO0OoO, i, EnumC2803o0Oo0oOo.SUSPEND, EnumC3371oO0o0OO0.DEFAULT, null, interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0oO(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC3371oO0o0OO0 enumC3371oO0o0OO0, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        InterfaceC3333oO0OoO interfaceC3333oO0OoO2 = interfaceC3333oO0OoO;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            enumC3371oO0o0OO0 = EnumC3371oO0o0OO0.DEFAULT;
        }
        EnumC3371oO0o0OO0 enumC3371oO0o0OO1 = enumC3371oO0o0OO0;
        if ((i2 & 8) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO0Oo(interfaceC3366oO0o0O0, interfaceC3333oO0OoO2, i3, enumC3371oO0o0OO1, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }

    public static /* synthetic */ InterfaceC1132Vk OooO0oo(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return OooO0o0(interfaceC3366oO0o0O0, interfaceC3333oO0OoO, i, interfaceC4244oo0OO0oo);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Nh$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }

        public final void OooO0OO() {
        }
    }
}
