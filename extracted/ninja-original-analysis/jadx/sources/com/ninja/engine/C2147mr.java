package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2147mr {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1514dx OooO00o = new C1514dx("NO_VALUE");

    @InterfaceC1993ka
    public static final <T> B8<T> OooO00o(int i, int i2, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        if (i < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i2).toString());
        }
        if (i > 0 || i2 > 0 || enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND) {
            int i3 = i2 + i;
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            return new C2075lr(i, i3, enumC2803o0Oo0oOo);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC2803o0Oo0oOo).toString());
    }

    public static /* synthetic */ B8 OooO0O0(int i, int i2, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            enumC2803o0Oo0oOo = EnumC2803o0Oo0oOo.SUSPEND;
        }
        return OooO00o(i, i2, enumC2803o0Oo0oOo);
    }

    public static final Object OooO0o(Object[] objArr, long j) {
        return objArr[(objArr.length - 1) & ((int) j)];
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return ((i == 0 || i == -3) && enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND) ? interfaceC2012kr : new C2964o0oOOoo(interfaceC2012kr, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    public static final void OooO0oo(Object[] objArr, long j, Object obj) {
        objArr[(objArr.length - 1) & ((int) j)] = obj;
    }

    public static /* synthetic */ void OooO0oO() {
    }
}
