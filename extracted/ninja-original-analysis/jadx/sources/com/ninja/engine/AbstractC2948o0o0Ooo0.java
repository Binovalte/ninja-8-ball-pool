package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o0o0Ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public abstract class AbstractC2948o0o0Ooo0<T> implements InterfaceC4264oo0Oo000<T> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC3333oO0OoO OooOOoo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final EnumC2803o0Oo0oOo OooOo0;

    @InterfaceC4816oooOoo0
    public final int OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Ooo0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ AbstractC2948o0o0Ooo0<T> OooOoO;
        public final /* synthetic */ InterfaceC4070oo000oo0<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, AbstractC2948o0o0Ooo0<T> abstractC2948o0o0Ooo0, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4070oo000oo0;
            this.OooOoO = abstractC2948o0o0Ooo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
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
                InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
                InterfaceC4070oo000oo0<T> interfaceC4070oo000oo0 = this.OooOoO0;
                InterfaceC1132Vk<T> interfaceC1132VkOooOOOO = this.OooOoO.OooOOOO(interfaceC3366oO0o0O0);
                this.OooOo0o = 1;
                if (C4081oo00O00o.o00O0O(interfaceC4070oo000oo0, interfaceC1132VkOooOOOO, this) == objOooOO0o) {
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

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Ooo0$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ AbstractC2948o0o0Ooo0<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(AbstractC2948o0o0Ooo0<T> abstractC2948o0o0Ooo0, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = abstractC2948o0o0Ooo0;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO0, interfaceC3787oOo00OOO);
            oooO0O0.OooOo = obj;
            return oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC0950Ph<? super T> interfaceC0950Ph = (InterfaceC0950Ph) this.OooOo;
                AbstractC2948o0o0Ooo0<T> abstractC2948o0o0Ooo0 = this.OooOoO0;
                this.OooOo0o = 1;
                if (abstractC2948o0o0Ooo0.OooO(interfaceC0950Ph, this) == objOooOO0o) {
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

    public AbstractC2948o0o0Ooo0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        this.OooOOoo = interfaceC3333oO0OoO;
        this.OooOo00 = i;
        this.OooOo0 = enumC2803o0Oo0oOo;
    }

    public static /* synthetic */ Object OooO0o(AbstractC2948o0o0Ooo0 abstractC2948o0o0Ooo0, InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        Object objOooO0oO = C3368oO0o0O0O.OooO0oO(new OooO00o(interfaceC4070oo000oo0, abstractC2948o0o0Ooo0, null), interfaceC3787oOo00OOO);
        return objOooO0oO == C4721oooO00O0.OooOO0o() ? objOooO0oO : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public abstract Object OooO(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    @Override // com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return OooO0o(this, interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // com.ninja.engine.InterfaceC4264oo0Oo000
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOoooOO0 = interfaceC3333oO0OoO.OoooOO0(this.OooOOoo);
        if (enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND) {
            int i2 = this.OooOo00;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC2803o0Oo0oOo = this.OooOo0;
        }
        return (C4897ooooo0.OooO0oO(interfaceC3333oO0OoOOoooOO0, this.OooOOoo) && i == this.OooOo00 && enumC2803o0Oo0oOo == this.OooOo0) ? this : OooOO0(interfaceC3333oO0OoOOoooOO0, i, enumC2803o0Oo0oOo);
    }

    @InterfaceC0687Ja
    public String OooO0o0() {
        return null;
    }

    @InterfaceC1993ka
    public abstract AbstractC2948o0o0Ooo0<T> OooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo);

    @InterfaceC0687Ja
    public InterfaceC4066oo000oO<T> OooOO0O() {
        return null;
    }

    public final int OooOOO() {
        int i = this.OooOo00;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOOO0() {
        return new OooO0O0(this, null);
    }

    @InterfaceC1993ka
    public InterfaceC1132Vk<T> OooOOOO(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0) {
        return C0805Nh.OooO0o(interfaceC3366oO0o0O0, this.OooOOoo, OooOOO(), this.OooOo0, EnumC3371oO0o0OO0.ATOMIC, null, OooOOO0(), 16, null);
    }

    @InterfaceC1993ka
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strOooO0o0 = OooO0o0();
        if (strOooO0o0 != null) {
            arrayList.add(strOooO0o0);
        }
        if (this.OooOOoo != C3750oOOooOo.OooOOoo) {
            arrayList.add("context=" + this.OooOOoo);
        }
        if (this.OooOo00 != -3) {
            arrayList.add("capacity=" + this.OooOo00);
        }
        if (this.OooOo0 != EnumC2803o0Oo0oOo.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.OooOo0);
        }
        return C3453oO0oooo0.OooO00o(this) + '[' + C3124o0ooooo0.o00OO00o(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
