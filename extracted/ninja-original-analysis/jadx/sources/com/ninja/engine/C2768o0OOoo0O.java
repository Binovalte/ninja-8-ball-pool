package com.ninja.engine;

import androidx.lifecycle.C0262OooO0Oo;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2768o0OOoo0O<T> {

    @InterfaceC1993ka
    public final C0262OooO0Oo<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<InterfaceC3099o0ooo0O0<T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooO0O0;
    public final long OooO0OO;

    @InterfaceC1993ka
    public final InterfaceC3366oO0o0O0 OooO0Oo;

    @InterfaceC0687Ja
    public InterfaceC4709oooO OooO0o;

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<C1736hE> OooO0o0;

    @InterfaceC0687Ja
    public InterfaceC4709oooO OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoo0O$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ C2768o0OOoo0O<T> OooOo;
        public int OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C2768o0OOoo0O<T> c2768o0OOoo0O, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = c2768o0OOoo0O;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, interfaceC3787oOo00OOO);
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
                long j = this.OooOo.OooO0OO;
                this.OooOo0o = 1;
                if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            if (!this.OooOo.OooO00o.OooO0oo()) {
                InterfaceC4709oooO interfaceC4709oooO = this.OooOo.OooO0o;
                if (interfaceC4709oooO != null) {
                    InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
                }
                this.OooOo.OooO0o = null;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoo0O$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ C2768o0OOoo0O<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(C2768o0OOoo0O<T> c2768o0OOoo0O, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = c2768o0OOoo0O;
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
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                C3100o0ooo0Oo c3100o0ooo0Oo = new C3100o0ooo0Oo(this.OooOoO0.OooO00o, ((InterfaceC3366oO0o0O0) this.OooOo).getCoroutineContext());
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOoO0.OooO0O0;
                this.OooOo0o = 1;
                if (interfaceC4244oo0OO0oo.Ooooo00(c3100o0ooo0Oo, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            this.OooOoO0.OooO0o0.OooOO0O();
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2768o0OOoo0O(@InterfaceC1993ka C0262OooO0Oo<T> c0262OooO0Oo, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3099o0ooo0O0<T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, long j, @InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(c0262OooO0Oo, "liveData");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        C4897ooooo0.OooOOOo(interfaceC3366oO0o0O0, "scope");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "onDone");
        this.OooO00o = c0262OooO0Oo;
        this.OooO0O0 = interfaceC4244oo0OO0oo;
        this.OooO0OO = j;
        this.OooO0Oo = interfaceC3366oO0o0O0;
        this.OooO0o0 = interfaceC4236oo0OO00o;
    }

    @InterfaceC5202t0
    public final void OooO0oO() {
        if (this.OooO0oO != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun".toString());
        }
        this.OooO0oO = C2819o0OoO0oO.OooO0o(this.OooO0Oo, C3564oOOO00Oo.OooO0o0().o0000o0O(), null, new OooO00o(this, null), 2, null);
    }

    @InterfaceC5202t0
    public final void OooO0oo() {
        InterfaceC4709oooO interfaceC4709oooO = this.OooO0oO;
        if (interfaceC4709oooO != null) {
            InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
        }
        this.OooO0oO = null;
        if (this.OooO0o != null) {
            return;
        }
        this.OooO0o = C2819o0OoO0oO.OooO0o(this.OooO0Oo, null, null, new OooO0O0(this, null), 3, null);
    }
}
