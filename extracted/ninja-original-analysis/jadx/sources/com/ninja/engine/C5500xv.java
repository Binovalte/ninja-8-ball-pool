package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5500xv extends AbstractInterpolatorC1526e7 {
    public C5574yv OooO00o;
    public C0586Fu OooO0O0;
    public InterfaceC5438wv OooO0OO;

    public C5500xv() {
        C5574yv c5574yv = new C5574yv();
        this.OooO00o = c5574yv;
        this.OooO0OO = c5574yv;
    }

    @Override // com.ninja.engine.AbstractInterpolatorC1526e7
    public float OooO00o() {
        return this.OooO0OO.OooO00o();
    }

    public void OooO0O0(float f, float f2, float f3, float f4, float f5, float f6) {
        C5574yv c5574yv = this.OooO00o;
        this.OooO0OO = c5574yv;
        c5574yv.OooO0o(f, f2, f3, f4, f5, f6);
    }

    public String OooO0OO(String str, float f) {
        return this.OooO0OO.OooO0O0(str, f);
    }

    public float OooO0Oo(float f) {
        return this.OooO0OO.OooO0OO(f);
    }

    public void OooO0o(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new C0586Fu();
        }
        C0586Fu c0586Fu = this.OooO0O0;
        this.OooO0OO = c0586Fu;
        c0586Fu.OooO0oo(f, f2, f3, f4, f5, f6, f7, i);
    }

    public boolean OooO0o0() {
        return this.OooO0OO.OooO0Oo();
    }

    @Override // com.ninja.engine.AbstractInterpolatorC1526e7, android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return this.OooO0OO.getInterpolation(f);
    }
}
