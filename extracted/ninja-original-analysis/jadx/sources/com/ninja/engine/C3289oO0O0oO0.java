package com.ninja.engine;

import android.content.Context;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n314#2,11:95\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n*L\n81#1:95,11\n*E\n"})
public final class C3289oO0O0oO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO0$OooO00o */
    @InterfaceC1585eu({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$1\n*L\n1#1,94:1\n*E\n"})
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ OooO0O0 OooOo0;
        public final /* synthetic */ InterfaceC3277oO0O0Oo OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(InterfaceC3277oO0O0Oo interfaceC3277oO0O0Oo, OooO0O0 oooO0O0) {
            super(1);
            this.OooOo00 = interfaceC3277oO0O0Oo;
            this.OooOo0 = oooO0O0;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            this.OooOo00.Oooo00O(this.OooOo0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0oO0$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
    public static final class OooO0O0 implements InterfaceC0799Nb {
        public final /* synthetic */ InterfaceC2898o0o00o00<R> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Context, R> OooO0O0;

        public OooO0O0(InterfaceC2898o0o00o00<R> interfaceC2898o0o00o00, InterfaceC4234oo0OO00<Context, R> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC2898o0o00o00;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC0799Nb
        public void OooO00o(@InterfaceC1993ka Context context) {
            Object objOooO0O0;
            C4897ooooo0.OooOOOo(context, "context");
            InterfaceC3787oOo00OOO interfaceC3787oOo00OOO = this.OooO00o;
            InterfaceC4234oo0OO00<Context, R> interfaceC4234oo0OO00 = this.OooO0O0;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(context));
            } catch (Throwable th) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
            }
            interfaceC3787oOo00OOO.OooOo0O(objOooO0O0);
        }
    }

    @InterfaceC0687Ja
    public static final <R> Object OooO00o(@InterfaceC1993ka InterfaceC3277oO0O0Oo interfaceC3277oO0O0Oo, @InterfaceC1993ka InterfaceC4234oo0OO00<Context, R> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO) {
        Context contextOooOOOO = interfaceC3277oO0O0Oo.OooOOOO();
        if (contextOooOOOO != null) {
            return interfaceC4234oo0OO00.OooOoO(contextOooOOOO);
        }
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        OooO0O0 oooO0O0 = new OooO0O0(c2897o0o00o0, interfaceC4234oo0OO00);
        interfaceC3277oO0O0Oo.OooOOo(oooO0O0);
        c2897o0o00o0.OooOOO(new OooO00o(interfaceC3277oO0O0Oo, oooO0O0));
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO;
    }

    public static final <R> Object OooO0O0(InterfaceC3277oO0O0Oo interfaceC3277oO0O0Oo, InterfaceC4234oo0OO00<Context, R> interfaceC4234oo0OO00, InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO) {
        Context contextOooOOOO = interfaceC3277oO0O0Oo.OooOOOO();
        if (contextOooOOOO != null) {
            return interfaceC4234oo0OO00.OooOoO(contextOooOOOO);
        }
        C4631ooOoO000.OooO0o0(0);
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        OooO0O0 oooO0O0 = new OooO0O0(c2897o0o00o0, interfaceC4234oo0OO00);
        interfaceC3277oO0O0Oo.OooOOo(oooO0O0);
        c2897o0o00o0.OooOOO(new OooO00o(interfaceC3277oO0O0Oo, oooO0O0));
        C1736hE c1736hE = C1736hE.OooO00o;
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        C4631ooOoO000.OooO0o0(1);
        return objOooOoO;
    }
}
