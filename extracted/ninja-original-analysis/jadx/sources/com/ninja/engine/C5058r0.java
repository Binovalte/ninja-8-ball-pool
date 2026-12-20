package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5058r0 {

    @InterfaceC1993ka
    public static final String OooO00o = "kotlinx.coroutines.fast.service.loader";
    public static final boolean OooO0O0 = false;

    public static final B6 OooO00o(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        OooO0o0();
        throw new O000000O();
    }

    public static /* synthetic */ B6 OooO0O0(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return OooO00o(th, str);
    }

    @InterfaceC4717oooO0000
    public static final boolean OooO0Oo(@InterfaceC1993ka AbstractC2157n0 abstractC2157n0) {
        return abstractC2157n0.o0000o0O() instanceof B6;
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public static final AbstractC2157n0 OooO0o(@InterfaceC1993ka InterfaceC4935p0 interfaceC4935p0, @InterfaceC1993ka List<? extends InterfaceC4935p0> list) {
        try {
            return interfaceC4935p0.OooO0O0(list);
        } catch (Throwable th) {
            return OooO00o(th, interfaceC4935p0.OooO00o());
        }
    }

    @InterfaceC1993ka
    public static final Void OooO0o0() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static /* synthetic */ void OooO0OO() {
    }
}
