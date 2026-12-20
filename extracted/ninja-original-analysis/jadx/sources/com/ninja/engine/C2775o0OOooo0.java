package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0OOooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2775o0OOooo0 extends AbstractC5552yh<boolean[]> {

    @InterfaceC1993ka
    public final boolean[] OooO0Oo;

    public C2775o0OOooo0(int i) {
        super(i);
        this.OooO0Oo = new boolean[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length;
    }

    public final void OooO0oo(boolean z) {
        boolean[] zArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        zArr[iOooO0O0] = z;
    }

    @InterfaceC1993ka
    public final boolean[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new boolean[OooO0o()]);
    }
}
