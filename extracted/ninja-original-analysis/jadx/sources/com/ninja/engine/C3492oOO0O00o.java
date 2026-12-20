package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3492oOO0O00o {

    /* JADX INFO: renamed from: com.ninja.engine.oOO0O00o$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.DelayKt", f = "Delay.kt", i = {}, l = {148}, m = "awaitCancellation", n = {}, s = {})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public /* synthetic */ Object OooOo0O;
        public int OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0O = obj;
            this.OooOo0o |= Integer.MIN_VALUE;
            return C3492oOO0O00o.OooO00o(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOo0o;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOo0o = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo0O;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOo0o;
        if (i2 == 0) {
            C1301an.OooOOO(obj);
            oooO00o.OooOo0o = 1;
            C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(oooO00o), 1);
            c2897o0o00o0.OoooO();
            Object objOooOoO = c2897o0o00o0.OooOoO();
            if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(oooO00o);
            }
            if (objOooOoO == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
        }
        throw new O000000O();
    }

    @InterfaceC0687Ja
    public static final Object OooO0O0(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (j <= 0) {
            return C1736hE.OooO00o;
        }
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        if (j < Long.MAX_VALUE) {
            OooO0Oo(c2897o0o00o0.OooO()).o0000(j, c2897o0o00o0);
        }
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public static final Object OooO0OO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0O0 = OooO0O0(OooO0o0(j), interfaceC3787oOo00OOO);
        return objOooO0O0 == C4721oooO00O0.OooOO0o() ? objOooO0O0 : C1736hE.OooO00o;
    }

    @InterfaceC1993ka
    public static final oOO0O00O OooO0Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        InterfaceC3333oO0OoO.OooO0O0 OooO0O0 = interfaceC3333oO0OoO.OooO0O0(InterfaceC3294oO0O0ooo.OooO);
        oOO0O00O ooo0o00o = OooO0O0 instanceof oOO0O00O ? (oOO0O00O) OooO0O0 : null;
        return ooo0o00o == null ? C3472oOO00OO.OooO00o() : ooo0o00o;
    }

    public static final long OooO0o0(long j) {
        if (C3664oOOo00o0.OooOO0o(j, C3664oOOo00o0.OooOo00.OoooOOO()) > 0) {
            return C0555Ek.OooOo0O(C3664oOOo00o0.Oooo0o(j), 1L);
        }
        return 0L;
    }
}
