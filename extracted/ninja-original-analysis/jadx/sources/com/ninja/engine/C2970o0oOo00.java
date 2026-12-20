package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2970o0oOo00 {
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ InterfaceC2944o0o0OoO OooO00o(int i) {
        return OooO0Oo(i, null, null, 6, null);
    }

    @InterfaceC1993ka
    public static final <E> InterfaceC2944o0o0OoO<E> OooO0O0(int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        if (i == -2) {
            return new C2557o00ooO0o(enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND ? InterfaceC2944o0o0OoO.OooO0O0.OooO00o() : 1, enumC2803o0Oo0oOo, interfaceC4234oo0OO00);
        }
        if (i == -1) {
            if (enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND) {
                return new C3229oO00o0o(interfaceC4234oo0OO00);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == 0) {
            return enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.SUSPEND ? new C0502Cl(interfaceC4234oo0OO00) : new C2557o00ooO0o(1, enumC2803o0Oo0oOo, interfaceC4234oo0OO00);
        }
        if (i != Integer.MAX_VALUE) {
            return (i == 1 && enumC2803o0Oo0oOo == EnumC2803o0Oo0oOo.DROP_OLDEST) ? new C3229oO00o0o(interfaceC4234oo0OO00) : new C2557o00ooO0o(i, enumC2803o0Oo0oOo, interfaceC4234oo0OO00);
        }
        return new o0OO000O(interfaceC4234oo0OO00);
    }

    public static /* synthetic */ InterfaceC2944o0o0OoO OooO0OO(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return OooO00o(i);
    }

    public static /* synthetic */ InterfaceC2944o0o0OoO OooO0Oo(int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            enumC2803o0Oo0oOo = EnumC2803o0Oo0oOo.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO0O0(i, enumC2803o0Oo0oOo, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <T> Object OooO0o(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        if (obj instanceof C2969o0oOo0.OooO00o) {
            interfaceC4234oo0OO00.OooOoO(C2969o0oOo0.OooO0o(obj));
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T OooO0o0(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, ? extends T> interfaceC4234oo0OO00) {
        return obj instanceof C2969o0oOo0.OooO0OO ? interfaceC4234oo0OO00.OooOoO(C2969o0oOo0.OooO0o(obj)) : obj;
    }

    @InterfaceC1993ka
    public static final <T> Object OooO0oO(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        if (obj instanceof C2969o0oOo0.OooO0OO) {
            interfaceC4234oo0OO00.OooOoO(C2969o0oOo0.OooO0o(obj));
        }
        return obj;
    }

    @InterfaceC1993ka
    public static final <T> Object OooO0oo(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        if (!(obj instanceof C2969o0oOo0.OooO0OO)) {
            interfaceC4234oo0OO00.OooOoO(obj);
        }
        return obj;
    }
}
