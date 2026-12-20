package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Zu implements InterfaceC5188sr {

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super EnumC5046qr>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC1644fv<Integer> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.Zu$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0077OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ C1702gl.OooO00o OooOOoo;
            public final /* synthetic */ InterfaceC4070oo000oo0<EnumC5046qr> OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.Zu$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", i = {}, l = {158}, m = "emit", n = {}, s = {})
            public static final class C0078OooO00o extends AbstractC3293oO0O0ooO {
                public int OooOo;
                public /* synthetic */ Object OooOo0O;
                public final /* synthetic */ C0077OooO00o<T> OooOo0o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0078OooO00o(C0077OooO00o<? super T> c0077OooO00o, InterfaceC3787oOo00OOO<? super C0078OooO00o> interfaceC3787oOo00OOO) {
                    super(interfaceC3787oOo00OOO);
                    this.OooOo0o = c0077OooO00o;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    this.OooOo0O = obj;
                    this.OooOo |= Integer.MIN_VALUE;
                    return this.OooOo0o.OooO00o(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0077OooO00o(C1702gl.OooO00o oooO00o, InterfaceC4070oo000oo0<? super EnumC5046qr> interfaceC4070oo000oo0) {
                this.OooOOoo = oooO00o;
                this.OooOo00 = interfaceC4070oo000oo0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @InterfaceC0687Ja
            public final Object OooO00o(int i, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0078OooO00o c0078OooO00o;
                if (interfaceC3787oOo00OOO instanceof C0078OooO00o) {
                    c0078OooO00o = (C0078OooO00o) interfaceC3787oOo00OOO;
                    int i2 = c0078OooO00o.OooOo;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0078OooO00o.OooOo = i2 - Integer.MIN_VALUE;
                    } else {
                        c0078OooO00o = new C0078OooO00o(this, interfaceC3787oOo00OOO);
                    }
                } else {
                    c0078OooO00o = new C0078OooO00o(this, interfaceC3787oOo00OOO);
                }
                Object obj = c0078OooO00o.OooOo0O;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i3 = c0078OooO00o.OooOo;
                if (i3 == 0) {
                    C1301an.OooOOO(obj);
                    if (i > 0) {
                        C1702gl.OooO00o oooO00o = this.OooOOoo;
                        if (!oooO00o.OooOOoo) {
                            oooO00o.OooOOoo = true;
                            InterfaceC4070oo000oo0<EnumC5046qr> interfaceC4070oo000oo0 = this.OooOo00;
                            EnumC5046qr enumC5046qr = EnumC5046qr.START;
                            c0078OooO00o.OooOo = 1;
                            if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr, c0078OooO00o) == objOooOO0o) {
                                return objOooOO0o;
                            }
                        }
                    }
                    return C1736hE.OooO00o;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                return C1736hE.OooO00o;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            public /* bridge */ /* synthetic */ Object OooO0Oo(Object obj, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                return OooO00o(((Number) obj).intValue(), interfaceC3787oOo00OOO);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(InterfaceC1644fv<Integer> interfaceC1644fv, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC1644fv;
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
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super EnumC5046qr> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                C1702gl.OooO00o oooO00o = new C1702gl.OooO00o();
                InterfaceC1644fv<Integer> interfaceC1644fv = this.OooOoO0;
                C0077OooO00o c0077OooO00o = new C0077OooO00o(oooO00o, interfaceC4070oo000oo0);
                this.OooOo0o = 1;
                if (interfaceC1644fv.OooO00o(c0077OooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            throw new O000000O();
        }
    }

    @Override // com.ninja.engine.InterfaceC5188sr
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<EnumC5046qr> OooO00o(@InterfaceC1993ka InterfaceC1644fv<Integer> interfaceC1644fv) {
        return C4081oo00O00o.o00000O(new OooO00o(interfaceC1644fv, null));
    }

    @InterfaceC1993ka
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
