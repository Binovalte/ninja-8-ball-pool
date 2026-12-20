package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2847o0Ooo000 extends AbstractC5552yh<byte[]> {

    @InterfaceC1993ka
    public final byte[] OooO0Oo;

    public C2847o0Ooo000(int i) {
        super(i);
        this.OooO0Oo = new byte[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length;
    }

    public final void OooO0oo(byte b) {
        byte[] bArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        bArr[iOooO0O0] = b;
    }

    @InterfaceC1993ka
    public final byte[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new byte[OooO0o()]);
    }
}
