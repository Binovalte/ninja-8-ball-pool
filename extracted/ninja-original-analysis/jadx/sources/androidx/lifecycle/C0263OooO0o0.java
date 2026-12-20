package androidx.lifecycle;

import com.ninja.engine.C1301an;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C4081oo00O00o;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC0950Ph;
import com.ninja.engine.InterfaceC1157Wp;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3366oO0o0O0;
import com.ninja.engine.InterfaceC3445oO0oooO0;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4066oo000oO;
import com.ninja.engine.InterfaceC4070oo000oo0;
import com.ninja.engine.InterfaceC4244oo0OO0oo;
import com.ninja.engine.Zw;

/* JADX INFO: renamed from: androidx.lifecycle.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0263OooO0o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.OooO0o0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    public static final class OooO00o<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ AbstractC0265OooO0oo.OooO0O0 OooOoO;
        public final /* synthetic */ AbstractC0265OooO0oo OooOoO0;
        public final /* synthetic */ InterfaceC4066oo000oO<T> OooOoOO;

        /* JADX INFO: renamed from: androidx.lifecycle.OooO0o0$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0016OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public final /* synthetic */ InterfaceC4066oo000oO<T> OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC0950Ph<T> OooOoO0;

            /* JADX INFO: renamed from: androidx.lifecycle.OooO0o0$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0017OooO00o<T> implements InterfaceC4070oo000oo0 {
                public final /* synthetic */ InterfaceC0950Ph<T> OooOOoo;

                /* JADX WARN: Multi-variable type inference failed */
                public C0017OooO00o(InterfaceC0950Ph<? super T> interfaceC0950Ph) {
                    this.OooOOoo = interfaceC0950Ph;
                }

                @Override // com.ninja.engine.InterfaceC4070oo000oo0
                @InterfaceC0687Ja
                public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    Object objOoooOOo = this.OooOOoo.OoooOOo(t, interfaceC3787oOo00OOO);
                    return objOoooOOo == C4721oooO00O0.OooOO0o() ? objOoooOOo : C1736hE.OooO00o;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0016OooO00o(InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC0950Ph<? super T> interfaceC0950Ph, InterfaceC3787oOo00OOO<? super C0016OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOo = interfaceC4066oo000oO;
                this.OooOoO0 = interfaceC0950Ph;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                return new C0016OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0016OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4066oo000oO<T> interfaceC4066oo000oO = this.OooOo;
                    C0017OooO00o c0017OooO00o = new C0017OooO00o(this.OooOoO0);
                    this.OooOo0o = 1;
                    if (interfaceC4066oo000oO.OooO00o(c0017OooO00o, this) == objOooOO0o) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = abstractC0265OooO0oo;
            this.OooOoO = oooO0O0;
            this.OooOoOO = interfaceC4066oo000oO;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC0950Ph<? super T> interfaceC0950Ph, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC0950Ph interfaceC0950Ph;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC0950Ph interfaceC0950Ph2 = (InterfaceC0950Ph) this.OooOo;
                AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooOoO0;
                AbstractC0265OooO0oo.OooO0O0 oooO0O0 = this.OooOoO;
                C0016OooO00o c0016OooO00o = new C0016OooO00o(this.OooOoOO, interfaceC0950Ph2, null);
                this.OooOo = interfaceC0950Ph2;
                this.OooOo0o = 1;
                if (RepeatOnLifecycleKt.OooO00o(abstractC0265OooO0oo, oooO0O0, c0016OooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                interfaceC0950Ph = interfaceC0950Ph2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC0950Ph = (InterfaceC0950Ph) this.OooOo;
                C1301an.OooOOO(obj);
            }
            InterfaceC1157Wp.OooO00o.OooO00o(interfaceC0950Ph, null, 1, null);
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        C4897ooooo0.OooOOOo(interfaceC4066oo000oO, "<this>");
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        C4897ooooo0.OooOOOo(oooO0O0, "minActiveState");
        return C4081oo00O00o.OooOOoo(new OooO00o(abstractC0265OooO0oo, oooO0O0, interfaceC4066oo000oO, null));
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0O0(InterfaceC4066oo000oO interfaceC4066oo000oO, AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, int i, Object obj) {
        if ((i & 2) != 0) {
            oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
        }
        return OooO00o(interfaceC4066oo000oO, abstractC0265OooO0oo, oooO0O0);
    }
}
