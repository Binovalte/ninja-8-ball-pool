package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1216Yn {

    /* JADX INFO: renamed from: com.ninja.engine.Yn$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Integer, InterfaceC3333oO0OoO.OooO0O0, Integer> {
        public final /* synthetic */ C1155Wn<?> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C1155Wn<?> c1155Wn) {
            super(2);
            this.OooOo00 = c1155Wn;
        }

        @InterfaceC1993ka
        public final Integer OooO0OO(int i, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            InterfaceC3333oO0OoO.OooO0OO<?> key = oooO0O0.getKey();
            InterfaceC3333oO0OoO.OooO0O0 OooO0O0 = this.OooOo00.OooOo0o.OooO0O0(key);
            if (key != InterfaceC4709oooO.OooOO0O) {
                return Integer.valueOf(oooO0O0 != OooO0O0 ? Integer.MIN_VALUE : i + 1);
            }
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) OooO0O0;
            InterfaceC4709oooO interfaceC4709oooOOooO0O0 = C1216Yn.OooO0O0((InterfaceC4709oooO) oooO0O0, interfaceC4709oooO);
            if (interfaceC4709oooOOooO0O0 == interfaceC4709oooO) {
                if (interfaceC4709oooO != null) {
                    i++;
                }
                return Integer.valueOf(i);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC4709oooOOooO0O0 + ", expected child of " + interfaceC4709oooO + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Integer Ooooo00(Integer num, InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
            return OooO0OO(num.intValue(), oooO0O0);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.Yn$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.Yn$OooO0O0$OooO00o */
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
                return OooO0O0.this.OooO00o(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOoooo00 = this.OooOOoo.Ooooo00(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
            return objOoooo00 == C4721oooO00O0.OooOO0o() ? objOoooo00 : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            this.OooOOoo.Ooooo00(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC4821oooOooO0(name = "checkContext")
    public static final void OooO00o(@InterfaceC1993ka C1155Wn<?> c1155Wn, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        if (((Number) interfaceC3333oO0OoO.OooOO0o(0, new OooO00o(c1155Wn))).intValue() == c1155Wn.OooOo) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c1155Wn.OooOo0o + ",\n\t\tbut emission happened in " + interfaceC3333oO0OoO + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    @InterfaceC0687Ja
    public static final InterfaceC4709oooO OooO0O0(@InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO, @InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO2) {
        while (interfaceC4709oooO != null) {
            if (interfaceC4709oooO == interfaceC4709oooO2) {
                return interfaceC4709oooO;
            }
            if (!(interfaceC4709oooO instanceof C0852Oo)) {
                return interfaceC4709oooO;
            }
            interfaceC4709oooO = ((C0852Oo) interfaceC4709oooO).o000Oo0o();
        }
        return null;
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final <T> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new OooO0O0(interfaceC4244oo0OO0oo);
    }
}
