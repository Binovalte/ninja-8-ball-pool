package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oooO0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4759oooO0ooo {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oooO0ooo$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super T>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4236oo0OO00o<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4236oo0OO00o;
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
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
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
            return C4759oooO0ooo.OooO0Oo(((InterfaceC3366oO0o0O0) this.OooOo).getCoroutineContext(), this.OooOoO0);
        }
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return C2816o0OoO0Oo.OooO0oo(interfaceC3333oO0OoO, new OooO00o(interfaceC4236oo0OO00o, null), interfaceC3787oOo00OOO);
    }

    public static /* synthetic */ Object OooO0OO(InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        return OooO0O0(interfaceC3333oO0OoO, interfaceC4236oo0OO00o, interfaceC3787oOo00OOO);
    }

    public static final <T> T OooO0Oo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) throws Throwable {
        try {
            C1788hz c1788hz = new C1788hz(C4775oooOO0oo.OooOoo0(interfaceC3333oO0OoO));
            c1788hz.OooO0oO();
            try {
                return interfaceC4236oo0OO00o.OooOO0O();
            } finally {
                c1788hz.OooO0OO();
            }
        } catch (InterruptedException e) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
        }
    }
}
