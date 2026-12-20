package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOoo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4667ooOoo00 extends AbstractC5552yh<int[]> {

    @InterfaceC1993ka
    public final int[] OooO0Oo;

    public C4667ooOoo00(int i) {
        super(i);
        this.OooO0Oo = new int[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length;
    }

    public final void OooO0oo(int i) {
        int[] iArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        iArr[iOooO0O0] = i;
    }

    @InterfaceC1993ka
    public final int[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new int[OooO0o()]);
    }
}
