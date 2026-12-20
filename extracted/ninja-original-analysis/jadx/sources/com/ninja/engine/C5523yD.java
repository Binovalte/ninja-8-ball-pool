package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.yD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5523yD {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] OooO00o(int i, InterfaceC4234oo0OO00<? super Integer, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        long[] jArr = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).ooOO();
        }
        return C5457xD.OooO0o0(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] OooO0O0(long... jArr) {
        C4897ooooo0.OooOOOo(jArr, "elements");
        return jArr;
    }
}
