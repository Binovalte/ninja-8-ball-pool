package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Cw<T> implements InterfaceC4070oo000oo0<T> {

    @InterfaceC1993ka
    public final InterfaceC4070oo000oo0<T> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo00;

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", i = {0, 0}, l = {419, InterfaceC1967kC.OooO0OO.OooOo0}, m = "onSubscription", n = {"this", "safeCollector"}, s = {"L$0", "L$1"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public int OooOoO;
        public final /* synthetic */ Cw<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Cw<T> cw, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOoO0 = cw;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo = obj;
            this.OooOoO |= Integer.MIN_VALUE;
            return this.OooOoO0.OooO00o(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Cw(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        this.OooOOoo = interfaceC4070oo000oo0;
        this.OooOo00 = interfaceC4244oo0OO0oo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.ninja.engine.Wn] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @InterfaceC0687Ja
    public final Object OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        C1155Wn c1155Wn;
        Cw<T> cw;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOoO;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOoO = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        ?? r2 = oooO00o.OooOoO;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    c1155Wn = (C1155Wn) oooO00o.OooOo0o;
                    cw = (Cw) oooO00o.OooOo0O;
                    C1301an.OooOOO(obj);
                } else {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            c1155Wn = new C1155Wn(this.OooOOoo, oooO00o.OooO());
            InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.OooOo00;
            oooO00o.OooOo0O = this;
            oooO00o.OooOo0o = c1155Wn;
            oooO00o.OooOoO = 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(c1155Wn, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            cw = this;
            c1155Wn.Oooo0O0();
            InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = cw.OooOOoo;
            r2 = interfaceC4070oo000oo0 instanceof Cw;
            if (r2 == 0) {
                return C1736hE.OooO00o;
            }
            oooO00o.OooOo0O = null;
            oooO00o.OooOo0o = null;
            oooO00o.OooOoO = 2;
            if (((Cw) interfaceC4070oo000oo0).OooO00o(oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        } catch (Throwable th) {
            r2.Oooo0O0();
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return this.OooOOoo.OooO0Oo(t, interfaceC3787oOo00OOO);
    }
}
