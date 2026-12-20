package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o000Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2879o0o000Oo<T> extends C2962o0oOOoOO<T> {

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.o0o000Oo$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", i = {0}, l = {336}, m = "collectTo", n = {"scope"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public final /* synthetic */ C2879o0o000Oo<T> OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;
        public int OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C2879o0o000Oo<T> c2879o0o000Oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOo = c2879o0o000Oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return this.OooOo.OooO(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2879o0o000Oo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC4244oo0OO0oo, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0o = interfaceC4244oo0OO0oo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ninja.engine.C2962o0oOOoOO, com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOoO0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOoO0 = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOoO0;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            oooO00o.OooOo0O = interfaceC0950Ph;
            oooO00o.OooOoO0 = 1;
            if (super.OooO(interfaceC0950Ph, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0950Ph = (InterfaceC0950Ph) oooO00o.OooOo0O;
            C1301an.OooOOO(obj);
        }
        if (interfaceC0950Ph.Oooo()) {
            return C1736hE.OooO00o;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // com.ninja.engine.C2962o0oOOoOO, com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2879o0o000Oo(this.OooOo0o, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    public /* synthetic */ C2879o0o000Oo(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4244oo0OO0oo, (i2 & 2) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
