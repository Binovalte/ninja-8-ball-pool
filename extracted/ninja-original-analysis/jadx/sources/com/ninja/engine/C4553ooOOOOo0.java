package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4553ooOOOOo0 extends AbstractC5552yh<long[]> {

    @InterfaceC1993ka
    public final long[] OooO0Oo;

    public C4553ooOOOOo0(int i) {
        super(i);
        this.OooO0Oo = new long[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length;
    }

    public final void OooO0oo(long j) {
        long[] jArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        jArr[iOooO0O0] = j;
    }

    @InterfaceC1993ka
    public final long[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new long[OooO0o()]);
    }
}
