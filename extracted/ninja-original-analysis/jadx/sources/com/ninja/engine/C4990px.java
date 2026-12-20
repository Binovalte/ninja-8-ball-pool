package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.px, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4990px {
    public static final int OooO00o(@InterfaceC1993ka String str, int i, int i2, int i3) {
        return (int) C2222nx.OooO0OO(str, i, i2, i3);
    }

    public static final long OooO0O0(@InterfaceC1993ka String str, long j, long j2, long j3) {
        String strOooO0Oo = C2222nx.OooO0Oo(str);
        if (strOooO0Oo == null) {
            return j;
        }
        Long lO0000OOO = C4930ow.o0000OOO(strOooO0Oo);
        if (lO0000OOO == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strOooO0Oo + '\'').toString());
        }
        long jLongValue = lO0000OOO.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final boolean OooO0OO(@InterfaceC1993ka String str, boolean z) {
        String strOooO0Oo = C2222nx.OooO0Oo(str);
        return strOooO0Oo != null ? Boolean.parseBoolean(strOooO0Oo) : z;
    }

    public static /* synthetic */ int OooO0Oo(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return C2222nx.OooO0O0(str, i, i2, i3);
    }

    public static /* synthetic */ long OooO0o0(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return C2222nx.OooO0OO(str, j, j4, j3);
    }
}
