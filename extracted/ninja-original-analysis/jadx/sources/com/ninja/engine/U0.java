package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends C3723oOOoOoO0 {
    public final float OooOOoo;

    public U0(float f) {
        this.OooOOoo = f - 0.001f;
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public boolean OooO0OO() {
        return true;
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public void OooO0Oo(float f, float f2, float f3, @InterfaceC1485da C1084Tq c1084Tq) {
        float fSqrt = (float) ((((double) this.OooOOoo) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.OooOOoo, 2.0d) - Math.pow(fSqrt, 2.0d));
        c1084Tq.OooOOo0(f2 - fSqrt, ((float) (-((((double) this.OooOOoo) * Math.sqrt(2.0d)) - ((double) this.OooOOoo)))) + fSqrt2);
        c1084Tq.OooOOO(f2, (float) (-((((double) this.OooOOoo) * Math.sqrt(2.0d)) - ((double) this.OooOOoo))));
        c1084Tq.OooOOO(f2 + fSqrt, ((float) (-((((double) this.OooOOoo) * Math.sqrt(2.0d)) - ((double) this.OooOOoo)))) + fSqrt2);
    }
}
