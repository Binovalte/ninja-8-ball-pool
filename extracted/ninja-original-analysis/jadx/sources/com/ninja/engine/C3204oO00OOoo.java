package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO00OOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3204oO00OOoo {
    @InterfaceC1993ka
    public static final <T> Object OooO00o(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        if (obj instanceof C3790oOo00Oo0) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            obj = C1301an.OooO00o(((C3790oOo00Oo0) obj).OooO00o);
        } else {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
        }
        return C1241Zm.OooO0O0(obj);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC2898o0o00o00<?> interfaceC2898o0o00o00) {
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        return thOooO0o0 == null ? obj : new C3790oOo00Oo0(thOooO0o0, false, 2, null);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0OO(@InterfaceC1993ka Object obj, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
        if (thOooO0o0 == null) {
            return interfaceC4234oo0OO00 != null ? new C4584ooOOoOOo(obj, interfaceC4234oo0OO00) : obj;
        }
        return new C3790oOo00Oo0(thOooO0o0, false, 2, null);
    }

    public static /* synthetic */ Object OooO0Oo(Object obj, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj2) {
        if ((i & 1) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return OooO0OO(obj, interfaceC4234oo0OO00);
    }
}
