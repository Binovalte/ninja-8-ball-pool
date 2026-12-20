package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5625zn extends C3334oO0OoO0 {
    public float OooO00o;

    public C5625zn() {
        this.OooO00o = -1.0f;
    }

    @Override // com.ninja.engine.C3334oO0OoO0
    public void OooO0O0(@InterfaceC1485da C1084Tq c1084Tq, float f, float f2, float f3) {
        c1084Tq.OooOOo(0.0f, f3 * f2, 180.0f, 180.0f - f);
        float f4 = f3 * 2.0f * f2;
        c1084Tq.OooO00o(0.0f, 0.0f, f4, f4, 180.0f, f);
    }

    @Deprecated
    public C5625zn(float f) {
        this.OooO00o = f;
    }
}
