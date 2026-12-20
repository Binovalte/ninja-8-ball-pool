package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2972o0oOo00O<T> extends AbstractC2948o0o0Ooo0<T> {

    @InterfaceC1993ka
    public final Iterable<InterfaceC4066oo000oO<T>> OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo00O$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOo;
        public int OooOo0o;
        public final /* synthetic */ C1244Zp<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, C1244Zp<T> c1244Zp, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = interfaceC4066oo000oO;
            this.OooOoO0 = c1244Zp;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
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
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2972o0oOo00O(@InterfaceC1993ka Iterable<? extends InterfaceC4066oo000oO<? extends T>> iterable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        super(interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        this.OooOo0O = iterable;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC0687Ja
    public Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C1244Zp c1244Zp = new C1244Zp(interfaceC0950Ph);
        Iterator<InterfaceC4066oo000oO<T>> it = this.OooOo0O.iterator();
        while (it.hasNext()) {
            C2819o0OoO0oO.OooO0o(interfaceC0950Ph, null, null, new OooO00o(it.next(), c1244Zp, null), 3, null);
        }
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return new C2972o0oOo00O(this.OooOo0O, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.AbstractC2948o0o0Ooo0
    @InterfaceC1993ka
    public InterfaceC1132Vk<T> OooOOOO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        return C0805Nh.OooO0o0(interfaceC3366oO0o0O0, this.OooOOoo, this.OooOo00, OooOOO0());
    }

    public /* synthetic */ C2972o0oOo00O(Iterable iterable, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, C3469oOO000oo c3469oOO000oo) {
        this(iterable, (i2 & 2) != 0 ? C3750oOOooOo.OooOOoo : interfaceC3333oO0OoO, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? EnumC2803o0Oo0oOo.SUSPEND : enumC2803o0Oo0oOo);
    }
}
