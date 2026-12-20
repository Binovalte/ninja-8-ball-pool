package com.ninja.engine;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Dw<T> implements InterfaceC2012kr<T> {

    @InterfaceC1993ka
    public final InterfaceC2012kr<T> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOo00;

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", i = {}, l = {409}, m = "collect", n = {}, s = {})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public /* synthetic */ Object OooOo0O;
        public final /* synthetic */ Dw<T> OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Dw<T> dw, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOo0o = dw;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0O = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return this.OooOo0o.OooO00o(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dw(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        this.OooOOoo = interfaceC2012kr;
        this.OooOo00 = interfaceC4244oo0OO0oo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ninja.engine.InterfaceC2012kr, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(this, interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo0O;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            InterfaceC2012kr<T> interfaceC2012kr = this.OooOOoo;
            Cw cw = new Cw(interfaceC4070oo000oo0, this.OooOo00);
            oooO00o.OooOo = 1;
            if (interfaceC2012kr.OooO00o(cw, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
        }
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC2012kr
    @InterfaceC1993ka
    public List<T> OooO0O0() {
        return this.OooOOoo.OooO0O0();
    }
}
