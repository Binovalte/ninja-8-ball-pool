package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4082oo00O0O {
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ InterfaceC4066oo000oO OooO00o(InterfaceC4066oo000oO interfaceC4066oo000oO, int i) {
        return OooO0Oo(interfaceC4066oo000oO, i, null, 2, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        int i2;
        EnumC2803o0Oo0oOo enumC2803o0Oo0oOo2;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && enumC2803o0Oo0oOo != EnumC2803o0Oo0oOo.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == -1) {
            enumC2803o0Oo0oOo2 = EnumC2803o0Oo0oOo.DROP_OLDEST;
            i2 = 0;
        } else {
            i2 = i;
            enumC2803o0Oo0oOo2 = enumC2803o0Oo0oOo;
        }
        if (interfaceC4066oo000oO instanceof InterfaceC4264oo0Oo000) {
            return InterfaceC4264oo0Oo000.OooO00o.OooO00o((InterfaceC4264oo0Oo000) interfaceC4066oo000oO, null, i2, enumC2803o0Oo0oOo2, 1, null);
        }
        return new C2964o0oOOoo(interfaceC4066oo000oO, null, i2, enumC2803o0Oo0oOo2, 2, null);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        return OooO00o(interfaceC4066oo000oO, i);
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooO0Oo(InterfaceC4066oo000oO interfaceC4066oo000oO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            enumC2803o0Oo0oOo = EnumC2803o0Oo0oOo.SUSPEND;
        }
        return C4081oo00O00o.OooOOOO(interfaceC4066oo000oO, i, enumC2803o0Oo0oOo);
    }

    public static final void OooO0o(InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        if (interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + interfaceC3333oO0OoO).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        return interfaceC4066oo000oO instanceof InterfaceC2901o0o00oO0 ? interfaceC4066oo000oO : new C2900o0o00oO(interfaceC4066oo000oO);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        return OooO0Oo(interfaceC4066oo000oO, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        OooO0o(interfaceC3333oO0OoO);
        if (C4897ooooo0.OooO0oO(interfaceC3333oO0OoO, C3750oOOooOo.OooOOoo)) {
            return interfaceC4066oo000oO;
        }
        if (interfaceC4066oo000oO instanceof InterfaceC4264oo0Oo000) {
            return InterfaceC4264oo0Oo000.OooO00o.OooO00o((InterfaceC4264oo0Oo000) interfaceC4066oo000oO, interfaceC3333oO0OoO, 0, null, 6, null);
        }
        return new C2964o0oOOoo(interfaceC4066oo000oO, interfaceC3333oO0OoO, 0, null, 12, null);
    }
}
