package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo000OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4059oo000OoO extends AbstractC5552yh<float[]> {

    @InterfaceC1993ka
    public final float[] OooO0Oo;

    public C4059oo000OoO(int i) {
        super(i);
        this.OooO0Oo = new float[i];
    }

    @Override // com.ninja.engine.AbstractC5552yh
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public int OooO0OO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length;
    }

    public final void OooO0oo(float f) {
        float[] fArr = this.OooO0Oo;
        int iOooO0O0 = OooO0O0();
        OooO0o0(iOooO0O0 + 1);
        fArr[iOooO0O0] = f;
    }

    @InterfaceC1993ka
    public final float[] OooOO0() {
        return OooO0oO(this.OooO0Oo, new float[OooO0o()]);
    }
}
