package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2900o0o00oO<T> implements InterfaceC2901o0o00oO0<T> {

    @InterfaceC1993ka
    public final InterfaceC4066oo000oO<T> OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.o0o00oO$OooO00o */
    public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.o0o00oO$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", f = "Context.kt", i = {}, l = {275}, m = "emit", n = {}, s = {})
        public static final class C0089OooO00o extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public /* synthetic */ Object OooOo0O;
            public final /* synthetic */ OooO00o<T> OooOo0o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0089OooO00o(OooO00o<? super T> oooO00o, InterfaceC3787oOo00OOO<? super C0089OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
                this.OooOo0o = oooO00o;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return this.OooOo0o.OooO0Oo(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0) {
            this.OooOOoo = interfaceC4070oo000oo0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C0089OooO00o c0089OooO00o;
            if (interfaceC3787oOo00OOO instanceof C0089OooO00o) {
                c0089OooO00o = (C0089OooO00o) interfaceC3787oOo00OOO;
                int i = c0089OooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0089OooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    c0089OooO00o = new C0089OooO00o(this, interfaceC3787oOo00OOO);
                }
            } else {
                c0089OooO00o = new C0089OooO00o(this, interfaceC3787oOo00OOO);
            }
            Object obj = c0089OooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = c0089OooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                C4775oooOO0oo.OooOoO(c0089OooO00o.OooO());
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOOoo;
                c0089OooO00o.OooOo = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(t, c0089OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2900o0o00oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        this.OooOOoo = interfaceC4066oo000oO;
    }

    @Override // com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = this.OooOOoo.OooO00o(new OooO00o(interfaceC4070oo000oo0), interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }
}
