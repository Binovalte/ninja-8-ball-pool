package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.OooOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4140oo00OOOo
public abstract class AbstractC0887OooOoOO<T> implements InterfaceC4066oo000oO<T>, InterfaceC2901o0o00oO0<T> {

    /* JADX INFO: renamed from: com.ninja.engine.OooOoOO$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", i = {0}, l = {230}, m = "collect", n = {"safeCollector"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public final /* synthetic */ AbstractC0887OooOoOO<T> OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;
        public int OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(AbstractC0887OooOoOO<T> abstractC0887OooOoOO, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOo = abstractC0887OooOoOO;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOoO0 |= Integer.MIN_VALUE;
            return this.OooOo.OooO00o(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public final Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
        OooO00o oooO00o;
        Throwable th;
        C1155Wn c1155Wn;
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
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1155Wn = (C1155Wn) oooO00o.OooOo0O;
            try {
                C1301an.OooOOO(obj);
                c1155Wn.Oooo0O0();
                return C1736hE.OooO00o;
            } catch (Throwable th2) {
                th = th2;
                c1155Wn.Oooo0O0();
                throw th;
            }
        }
        C1301an.OooOOO(obj);
        C1155Wn c1155Wn2 = new C1155Wn(interfaceC4070oo000oo0, oooO00o.OooO());
        try {
            oooO00o.OooOo0O = c1155Wn2;
            oooO00o.OooOoO0 = 1;
            if (OooO0o0(c1155Wn2, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            c1155Wn = c1155Wn2;
            c1155Wn.Oooo0O0();
            return C1736hE.OooO00o;
        } catch (Throwable th3) {
            th = th3;
            c1155Wn = c1155Wn2;
            c1155Wn.Oooo0O0();
            throw th;
        }
    }

    @InterfaceC0687Ja
    public abstract Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);
}
