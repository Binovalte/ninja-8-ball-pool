package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: com.ninja.engine.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4994q0 {

    @InterfaceC1993ka
    public static final C4994q0 OooO00o;
    public static final boolean OooO0O0 = false;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final AbstractC2157n0 OooO0OO;

    static {
        C4994q0 c4994q0 = new C4994q0();
        OooO00o = c4994q0;
        C2222nx.OooO0o0(C5058r0.OooO00o, true);
        OooO0OO = c4994q0.OooO00o();
    }

    public final AbstractC2157n0 OooO00o() {
        Object next;
        AbstractC2157n0 abstractC2157n0OooO0o;
        try {
            List listO00O0o = C1911jq.o00O0o(C1775hq.OooO0o0(ServiceLoader.load(InterfaceC4935p0.class, InterfaceC4935p0.class.getClassLoader()).iterator()));
            Iterator it = listO00O0o.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iOooO0OO = ((InterfaceC4935p0) next).OooO0OO();
                    do {
                        Object next2 = it.next();
                        int iOooO0OO2 = ((InterfaceC4935p0) next2).OooO0OO();
                        if (iOooO0OO < iOooO0OO2) {
                            next = next2;
                            iOooO0OO = iOooO0OO2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC4935p0 interfaceC4935p0 = (InterfaceC4935p0) next;
            if (interfaceC4935p0 != null && (abstractC2157n0OooO0o = C5058r0.OooO0o(interfaceC4935p0, listO00O0o)) != null) {
                return abstractC2157n0OooO0o;
            }
            return C5058r0.OooO0O0(null, null, 3, null);
        } catch (Throwable th) {
            return C5058r0.OooO0O0(th, null, 2, null);
        }
    }
}
