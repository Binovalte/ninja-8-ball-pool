package com.ninja.engine;

import androidx.lifecycle.LiveData;
import java.time.Duration;

/* JADX INFO: renamed from: com.ninja.engine.oo00OOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "FlowLiveDataConversions")
public final class C4139oo00OOOO {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 0}, l = {110, 114}, m = "invokeSuspend", n = {"$this$callbackFlow", "observer"}, s = {"L$0", "L$1"})
    public static final class OooO00o<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo;
        public Object OooOo0o;
        public final /* synthetic */ LiveData<T> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0133OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ LiveData<T> OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC5480xb<T> OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0133OooO00o(LiveData<T> liveData, InterfaceC5480xb<T> interfaceC5480xb, InterfaceC3787oOo00OOO<? super C0133OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOo = liveData;
                this.OooOoO0 = interfaceC5480xb;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new C0133OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0133OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                C4721oooO00O0.OooOO0o();
                if (this.OooOo0o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
                this.OooOo.OooOO0o((InterfaceC5480xb<? super T>) this.OooOoO0);
                return C1736hE.OooO00o;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO00o$OooO0O0 */
        public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
            public final /* synthetic */ InterfaceC5480xb<T> OooOo0;
            public final /* synthetic */ LiveData<T> OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO00o$OooO0O0$OooO00o, reason: collision with other inner class name */
            @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0134OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public final /* synthetic */ LiveData<T> OooOo;
                public int OooOo0o;
                public final /* synthetic */ InterfaceC5480xb<T> OooOoO0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0134OooO00o(LiveData<T> liveData, InterfaceC5480xb<T> interfaceC5480xb, InterfaceC3787oOo00OOO<? super C0134OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOo = liveData;
                    this.OooOoO0 = interfaceC5480xb;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    return new C0134OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0134OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                    C4721oooO00O0.OooOO0o();
                    if (this.OooOo0o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                    this.OooOo.OooOOOo((InterfaceC5480xb<? super T>) this.OooOoO0);
                    return C1736hE.OooO00o;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO0O0(LiveData<T> liveData, InterfaceC5480xb<T> interfaceC5480xb) {
                super(0);
                this.OooOo00 = liveData;
                this.OooOo0 = interfaceC5480xb;
            }

            public final void OooO0OO() {
                C2819o0OoO0oO.OooO0o(C4335oo0o0ooO.OooOOoo, C3564oOOO00Oo.OooO0o0().o0000o0O(), null, new C0134OooO00o(this.OooOo00, this.OooOo0, null), 2, null);
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
                OooO0OO();
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(LiveData<T> liveData, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO = liveData;
        }

        public static final void OoooOoo(InterfaceC0950Ph interfaceC0950Ph, Object obj) {
            interfaceC0950Ph.Oooo0oo(obj);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO, interfaceC3787oOo00OOO);
            oooO00o.OooOoO0 = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC5480xb interfaceC5480xb;
            InterfaceC0950Ph interfaceC0950Ph;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo;
            if (i != 0) {
                if (i == 1) {
                    interfaceC5480xb = (InterfaceC5480xb) this.OooOo0o;
                    interfaceC0950Ph = (InterfaceC0950Ph) this.OooOoO0;
                    C1301an.OooOOO(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            final InterfaceC0950Ph interfaceC0950Ph2 = (InterfaceC0950Ph) this.OooOoO0;
            interfaceC5480xb = new InterfaceC5480xb() { // from class: com.ninja.engine.oo00OOO
                @Override // com.ninja.engine.InterfaceC5480xb
                public final void OooO0O0(Object obj2) {
                    C4139oo00OOOO.OooO00o.OoooOoo(interfaceC0950Ph2, obj2);
                }
            };
            AbstractC2157n0 abstractC2157n0O0000o0O = C3564oOOO00Oo.OooO0o0().o0000o0O();
            C0133OooO00o c0133OooO00o = new C0133OooO00o(this.OooOoO, interfaceC5480xb, null);
            this.OooOoO0 = interfaceC0950Ph2;
            this.OooOo0o = interfaceC5480xb;
            this.OooOo = 1;
            if (C2816o0OoO0Oo.OooO0oo(abstractC2157n0O0000o0O, c0133OooO00o, this) == objOooOO0o) {
                return objOooOO0o;
            }
            interfaceC0950Ph = interfaceC0950Ph2;
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, interfaceC5480xb);
            this.OooOoO0 = null;
            this.OooOo0o = null;
            this.OooOo = 2;
            if (C0805Nh.OooO00o(interfaceC0950Ph, oooO0O0, this) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OoooOoO, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3099o0ooo0O0<T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OOOO$OooO0O0$OooO00o */
        public static final class OooO00o<T> implements InterfaceC4070oo000oo0 {
            public final /* synthetic */ InterfaceC3099o0ooo0O0<T> OooOOoo;

            public OooO00o(InterfaceC3099o0ooo0O0<T> interfaceC3099o0ooo0O0) {
                this.OooOOoo = interfaceC3099o0ooo0O0;
            }

            @Override // com.ninja.engine.InterfaceC4070oo000oo0
            @InterfaceC0687Ja
            public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                Object objOooO0Oo = this.OooOOoo.OooO0Oo(t, interfaceC3787oOo00OOO);
                return objOooO0Oo == C4721oooO00O0.OooOO0o() ? objOooO0Oo : C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oO;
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
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3099o0ooo0O0<T> interfaceC3099o0ooo0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC3099o0ooo0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC3099o0ooo0O0 interfaceC3099o0ooo0O0 = (InterfaceC3099o0ooo0O0) this.OooOo;
                InterfaceC4066oo000oO<T> interfaceC4066oo000oO = this.OooOoO0;
                OooO00o oooO00o = new OooO00o(interfaceC3099o0ooo0O0);
                this.OooOo0o = 1;
                if (interfaceC4066oo000oO.OooO00o(oooO00o, this) == objOooOO0o) {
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

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka LiveData<T> liveData) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        return C4081oo00O00o.OoooOOO(C4081oo00O00o.OooOOoo(new OooO00o(liveData, null)));
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        C4897ooooo0.OooOOOo(interfaceC4066oo000oO, "<this>");
        return OooO0o(interfaceC4066oo000oO, null, 0L, 3, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4897ooooo0.OooOOOo(interfaceC4066oo000oO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        return OooO0o(interfaceC4066oo000oO, interfaceC3333oO0OoO, 0L, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, long j) {
        C4897ooooo0.OooOOOo(interfaceC4066oo000oO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        S5 s5 = (LiveData<T>) C3362oO0o000O.OooO0O0(interfaceC3333oO0OoO, j, new OooO0O0(interfaceC4066oo000oO, null));
        if (interfaceC4066oo000oO instanceof InterfaceC1644fv) {
            boolean zOooO0OO = C2549o00oo0Oo.OooO0oo().OooO0OO();
            Object value = ((InterfaceC1644fv) interfaceC4066oo000oO).getValue();
            if (zOooO0OO) {
                s5.OooOOo(value);
            } else {
                s5.OooOOOO(value);
            }
        }
        return s5;
    }

    public static /* synthetic */ LiveData OooO0o(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC3333oO0OoO interfaceC3333oO0OoO, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return OooO0Oo(interfaceC4066oo000oO, interfaceC3333oO0OoO, j);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final <T> LiveData<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Duration duration) {
        C4897ooooo0.OooOOOo(interfaceC4066oo000oO, "<this>");
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        C4897ooooo0.OooOOOo(duration, "timeout");
        return OooO0Oo(interfaceC4066oo000oO, interfaceC3333oO0OoO, C2412o00OO0o0.OooO00o.OooO00o(duration));
    }

    public static /* synthetic */ LiveData OooO0oO(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC3333oO0OoO interfaceC3333oO0OoO, Duration duration, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        return OooO0o0(interfaceC4066oo000oO, interfaceC3333oO0OoO, duration);
    }
}
