package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3371oO0o0OO0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0OO0$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC3371oO0o0OO0.values().length];
            iArr[EnumC3371oO0o0OO0.DEFAULT.ordinal()] = 1;
            iArr[EnumC3371oO0o0OO0.ATOMIC.ordinal()] = 2;
            iArr[EnumC3371oO0o0OO0.UNDISPATCHED.ordinal()] = 3;
            iArr[EnumC3371oO0o0OO0.LAZY.ordinal()] = 4;
            OooO00o = iArr;
        }
    }

    @InterfaceC4717oooO0000
    public final <T> void OooO0Oo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) throws Throwable {
        int i = OooO00o.OooO00o[ordinal()];
        if (i == 1) {
            C2902o0o00oOO.OooO0Oo(interfaceC4234oo0OO00, interfaceC3787oOo00OOO);
            return;
        }
        if (i == 2) {
            C4703ooo0o.OooO0oo(interfaceC4234oo0OO00, interfaceC3787oOo00OOO);
        } else if (i == 3) {
            C1464dE.OooO00o(interfaceC4234oo0OO00, interfaceC3787oOo00OOO);
        } else if (i != 4) {
            throw new Y9();
        }
    }

    public final boolean OooO0o() {
        return this == LAZY;
    }

    @InterfaceC4717oooO0000
    public final <R, T> void OooO0o0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, R r, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) throws Throwable {
        int i = OooO00o.OooO00o[ordinal()];
        if (i == 1) {
            C2902o0o00oOO.OooO0o(interfaceC4244oo0OO0oo, r, interfaceC3787oOo00OOO, null, 4, null);
            return;
        }
        if (i == 2) {
            C4703ooo0o.OooO(interfaceC4244oo0OO0oo, r, interfaceC3787oOo00OOO);
        } else if (i == 3) {
            C1464dE.OooO0O0(interfaceC4244oo0OO0oo, r, interfaceC3787oOo00OOO);
        } else if (i != 4) {
            throw new Y9();
        }
    }

    @InterfaceC4717oooO0000
    public static /* synthetic */ void OooO0oo() {
    }
}
