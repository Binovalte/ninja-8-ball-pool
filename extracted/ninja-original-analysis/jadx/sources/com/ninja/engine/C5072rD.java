package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.rD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5072rD {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] OooO00o(int i, InterfaceC4234oo0OO00<? super Integer, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).ooOO();
        }
        return C5008qD.OooO0o0(iArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] OooO0O0(int... iArr) {
        C4897ooooo0.OooOOOo(iArr, "elements");
        return iArr;
    }
}
