package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.hD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1735hD {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] OooO00o(int i, InterfaceC4234oo0OO00<? super Integer, C1605fD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "init");
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).Ooooooo();
        }
        return C1667gD.OooO0o0(bArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] OooO0O0(byte... bArr) {
        C4897ooooo0.OooOOOo(bArr, "elements");
        return bArr;
    }
}
