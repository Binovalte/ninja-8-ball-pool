package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0508Cr extends AbstractC5552yh<short[]> {

    @InterfaceC1993ka
    public final short[] OooO0Oo;

    public C0508Cr(int i) {
        super(i);
        this.OooO0Oo = new short[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length;
    }

    public final void OooO0oo(short s) {
        short[] sArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        sArr[iOooO0O0] = s;
    }

    @InterfaceC1993ka
    public final short[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new short[OooO0o()]);
    }
}
