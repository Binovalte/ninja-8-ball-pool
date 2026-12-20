package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o000o0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2335o000o0O0 {
    @InterfaceC1993ka
    @InterfaceC5546yb
    public static final <E> InterfaceC1157Wp<E> OooO00o(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC2334o000o0O<E>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0o0 = C3344oO0Ooo0.OooO0o0(interfaceC3366oO0o0O0, interfaceC3333oO0OoO);
        InterfaceC2944o0o0OoO interfaceC2944o0o0OoOOooO0Oo = C2970o0oOo00.OooO0Oo(i, null, null, 6, null);
        C4837oooo00o o00o0o00 = enumC3371oO0o0OO0.OooO0o() ? new O00O0O00(interfaceC3333oO0OoOOooO0o0, interfaceC2944o0o0OoOOooO0Oo, interfaceC4244oo0OO0oo) : new C4837oooo00o(interfaceC3333oO0OoOOooO0o0, interfaceC2944o0o0OoOOooO0Oo, true);
        if (interfaceC4234oo0OO00 != null) {
            ((C4779oooOOO0O) o00o0o00).OoooOo0(interfaceC4234oo0OO00);
        }
        ((AbstractC0884OooOo0o) o00o0o00).o000Oo0O(enumC3371oO0o0OO0, o00o0o00, interfaceC4244oo0OO0oo);
        return (InterfaceC1157Wp<E>) o00o0o00;
    }

    public static /* synthetic */ InterfaceC1157Wp OooO0O0(InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC3371oO0o0OO0 enumC3371oO0o0OO0, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
        }
        InterfaceC3333oO0OoO interfaceC3333oO0OoO2 = interfaceC3333oO0OoO;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            enumC3371oO0o0OO0 = EnumC3371oO0o0OO0.DEFAULT;
        }
        EnumC3371oO0o0OO0 enumC3371oO0o0OO1 = enumC3371oO0o0OO0;
        if ((i2 & 8) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO00o(interfaceC3366oO0o0O0, interfaceC3333oO0OoO2, i3, enumC3371oO0o0OO1, interfaceC4234oo0OO00, interfaceC4244oo0OO0oo);
    }
}
