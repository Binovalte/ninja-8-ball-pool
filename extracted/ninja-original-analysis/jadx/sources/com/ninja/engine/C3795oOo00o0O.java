package com.ninja.engine;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.ninja.engine.oOo00o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3795oOo00o0O {

    @InterfaceC1993ka
    public static final AtomicLong OooO;

    @InterfaceC1993ka
    public static final String OooO00o = "kotlinx.coroutines.debug";

    @InterfaceC1993ka
    public static final String OooO0O0 = "kotlinx.coroutines.stacktrace.recovery";

    @InterfaceC1993ka
    public static final String OooO0OO = "auto";

    @InterfaceC1993ka
    public static final String OooO0Oo = "on";
    public static final boolean OooO0o = false;

    @InterfaceC1993ka
    public static final String OooO0o0 = "off";
    public static final boolean OooO0oO;
    public static final boolean OooO0oo;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals(com.ninja.engine.C3795oOo00o0O.OooO0Oo) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if (r0.equals("") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        r0 = true;
     */
    static {
        boolean z;
        String strOooO0Oo = C2222nx.OooO0Oo(OooO00o);
        if (strOooO0Oo == null) {
            z = false;
        } else {
            int iHashCode = strOooO0Oo.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3551) {
                    if (iHashCode == 109935) {
                    }
                }
                throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + strOooO0Oo + '\'').toString());
            }
        }
        OooO0oO = z;
        OooO0oo = z && C2222nx.OooO0o0(OooO0O0, true);
        OooO = new AtomicLong(0L);
    }

    public static final boolean OooO0O0() {
        return OooO0o;
    }

    @InterfaceC1993ka
    public static final AtomicLong OooO0OO() {
        return OooO;
    }

    public static final boolean OooO0Oo() {
        return OooO0oO;
    }

    public static final void OooO0o() {
        OooO.set(0L);
    }

    public static final boolean OooO0o0() {
        return OooO0oo;
    }

    @InterfaceC4629ooOoO0
    public static final void OooO00o(InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
    }
}
