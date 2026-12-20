package com.ninja.engine;

import androidx.lifecycle.LiveData;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3736oOOoo0O0 implements oOOO0OO0 {

    @InterfaceC1993ka
    public final LiveData<?> OooOOoo;
    public boolean OooOo0;

    @InterfaceC1993ka
    public final S5<?> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0O0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return C3736oOOoo0O0.this.new OooO00o(interfaceC3787oOo00OOO);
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
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            C3736oOOoo0O0.this.OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0O0$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0o;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return C3736oOOoo0O0.this.new OooO0O0(interfaceC3787oOo00OOO);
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
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            C3736oOOoo0O0.this.OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    public C3736oOOoo0O0(@InterfaceC1993ka LiveData<?> liveData, @InterfaceC1993ka S5<?> s5) {
        C4897ooooo0.OooOOOo(liveData, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(s5, "mediator");
        this.OooOOoo = liveData;
        this.OooOo00 = s5;
    }

    @InterfaceC0687Ja
    public final Object OooO0O0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
        Object objOooO0oo = C2816o0OoO0Oo.OooO0oo(C3564oOOO00Oo.OooO0o0().o0000o0O(), new OooO0O0(null), interfaceC3787oOo00OOO);
        return objOooO0oo == C4721oooO00O0.OooOO0o() ? objOooO0oo : C1736hE.OooO00o;
    }

    @InterfaceC5202t0
    public final void OooO0OO() {
        if (this.OooOo0) {
            return;
        }
        this.OooOo00.OooOo00(this.OooOOoo);
        this.OooOo0 = true;
    }

    @Override // com.ninja.engine.oOOO0OO0
    public void OooO0Oo() {
        C2819o0OoO0oO.OooO0o(C3368oO0o0O0O.OooO00o(C3564oOOO00Oo.OooO0o0().o0000o0O()), null, null, new OooO00o(null), 3, null);
    }
}
