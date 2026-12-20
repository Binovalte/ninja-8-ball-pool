package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2965o0oOOoo0<S, T> extends AbstractC2948o0o0Ooo0<T> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC4066oo000oO<S> OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOOoo0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ AbstractC2965o0oOOoo0<S, T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(AbstractC2965o0oOOoo0<S, T> abstractC2965o0oOOoo0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = abstractC2965o0oOOoo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                AbstractC2965o0oOOoo0<S, T> abstractC2965o0oOOoo0 = this.OooOoO0;
                this.OooOo0o = 1;
                if (abstractC2965o0oOOoo0.OooOo00(interfaceC4070oo000oo0, this) == objOooOO0o) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2965o0oOOoo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends S> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0O = interfaceC4066oo000oO;
    }

    public static /* synthetic */ Object OooOOo(AbstractC2965o0oOOoo0 abstractC2965o0oOOoo0, InterfaceC0950Ph interfaceC0950Ph, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        Object objOooOo00 = abstractC2965o0oOOoo0.OooOo00(new C1244Zp(interfaceC0950Ph), interfaceC3787oOo00OOO);
        return objOooOo00 == C4721oooO00O0.OooOO0o() ? objOooOo00 : C1736hE.OooO00o;
    }

    public static /* synthetic */ Object OooOOo0(AbstractC2965o0oOOoo0 abstractC2965o0oOOoo0, InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        if (abstractC2965o0oOOoo0.OooOo00 == -3) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOoooOO0 = interfaceC3333oO0OoOOooO.OoooOO0(abstractC2965o0oOOoo0.OooOOoo);
            if (C4897ooooo0.OooO0oO(interfaceC3333oO0OoOOoooOO0, interfaceC3333oO0OoOOooO)) {
                Object objOooOo00 = abstractC2965o0oOOoo0.OooOo00(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
                return objOooOo00 == C4721oooO00O0.OooOO0o() ? objOooOo00 : C1736hE.OooO00o;
            }
            InterfaceC3294oO0O0ooo.OooO0O0 oooO0O0 = InterfaceC3294oO0O0ooo.OooO;
            if (C4897ooooo0.OooO0oO(interfaceC3333oO0OoOOoooOO0.OooO0O0(oooO0O0), interfaceC3333oO0OoOOooO.OooO0O0(oooO0O0))) {
                Object objOooOOoo = abstractC2965o0oOOoo0.OooOOoo(interfaceC4070oo000oo0, interfaceC3333oO0OoOOoooOO0, interfaceC3787oOo00OOO);
                return objOooOOoo == C4721oooO00O0.OooOO0o() ? objOooOOoo : C1736hE.OooO00o;
            }
        }
        Object objOooO00o = super.OooO00o(interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return OooOOo(this, interfaceC0950Ph, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return OooOOo0(this, interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
    }

    public final Object OooOOoo(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0Oo = C3021o0oOooOO.OooO0Oo(interfaceC3333oO0OoO, C3021o0oOooOO.OooO0o0(interfaceC4070oo000oo0, interfaceC3787oOo00OOO.OooO()), null, new OooO00o(this, null), interfaceC3787oOo00OOO, 4, null);
        return objOooO0Oo == C4721oooO00O0.OooOO0o() ? objOooO0Oo : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public abstract Object OooOo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public String toString() {
        return this.OooOo0O + " -> " + super.toString();
    }
}
