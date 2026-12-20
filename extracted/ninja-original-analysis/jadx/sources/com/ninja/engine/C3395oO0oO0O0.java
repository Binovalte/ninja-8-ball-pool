package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0oO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3395oO0oO0O0 extends C3334oO0OoO0 {
    public float OooO00o;

    public C3395oO0oO0O0() {
        this.OooO00o = -1.0f;
    }

    @Override // com.ninja.engine.C3334oO0OoO0
    public void OooO0O0(@InterfaceC1485da C1084Tq c1084Tq, float f, float f2, float f3) {
        c1084Tq.OooOOo(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = f3;
        double d2 = f2;
        c1084Tq.OooOOO((float) (Math.sin(Math.toRadians(f)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d2));
    }

    @Deprecated
    public C3395oO0oO0O0(float f) {
        this.OooO00o = f;
    }
}
