package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class JB extends C3723oOOoOoO0 {
    public final float OooOOoo;
    public final boolean OooOo00;

    public JB(float f, boolean z) {
        this.OooOOoo = f;
        this.OooOo00 = z;
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public void OooO0Oo(float f, float f2, float f3, @InterfaceC1485da C1084Tq c1084Tq) {
        if (!this.OooOo00) {
            float f4 = this.OooOOoo;
            c1084Tq.OooOOOO(f2 - (f4 * f3), 0.0f, f2, (-f4) * f3);
            c1084Tq.OooOOOO(f2 + (this.OooOOoo * f3), 0.0f, f, 0.0f);
        } else {
            c1084Tq.OooOOO(f2 - (this.OooOOoo * f3), 0.0f);
            float f5 = this.OooOOoo;
            c1084Tq.OooOOOO(f2, f5 * f3, (f5 * f3) + f2, 0.0f);
            c1084Tq.OooOOO(f, 0.0f);
        }
    }
}
