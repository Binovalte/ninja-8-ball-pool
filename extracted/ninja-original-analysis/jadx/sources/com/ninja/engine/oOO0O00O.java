package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public interface oOO0O00O {

    public static final class OooO00o {
        @InterfaceC0687Ja
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        public static Object OooO00o(@InterfaceC1993ka oOO0O00O ooo0o00o, long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            if (j <= 0) {
                return C1736hE.OooO00o;
            }
            C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
            c2897o0o00o0.OoooO();
            ooo0o00o.o0000(j, c2897o0o00o0);
            Object objOooOoO = c2897o0o00o0.OooOoO();
            if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
        }

        @InterfaceC1993ka
        public static oOOO0OO0 OooO0O0(@InterfaceC1993ka oOO0O00O ooo0o00o, long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
            return C3472oOO00OO.OooO00o().oo0o0Oo(j, runnable, interfaceC3333oO0OoO);
        }
    }

    void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00);

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    Object o000oOoO(long j, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    @InterfaceC1993ka
    oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO);
}
