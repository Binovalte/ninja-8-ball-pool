package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3453oO0oooo0 {
    @InterfaceC1993ka
    public static final String OooO00o(@InterfaceC1993ka Object obj) {
        return obj.getClass().getSimpleName();
    }

    @InterfaceC1993ka
    public static final String OooO0O0(@InterfaceC1993ka Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @InterfaceC1993ka
    public static final String OooO0OO(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        Object objOooO0O0;
        if (interfaceC3787oOo00OOO instanceof C3455oOO) {
            return interfaceC3787oOo00OOO.toString();
        }
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(interfaceC3787oOo00OOO + '@' + OooO0O0(interfaceC3787oOo00OOO));
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        if (C1241Zm.OooO0o0(objOooO0O0) != null) {
            objOooO0O0 = interfaceC3787oOo00OOO.getClass().getName() + '@' + OooO0O0(interfaceC3787oOo00OOO);
        }
        return (String) objOooO0O0;
    }
}
