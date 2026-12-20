package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class OD {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] OooO00o(int i, InterfaceC4234oo0OO00<? super Integer, MD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        short[] sArr = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            sArr[i2] = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).Ooooooo();
        }
        return ND.OooO0o0(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] OooO0O0(short... sArr) {
        C4897ooooo0.OooOOOo(sArr, "elements");
        return sArr;
    }
}
