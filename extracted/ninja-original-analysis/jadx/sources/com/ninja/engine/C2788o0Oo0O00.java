package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2788o0Oo0O00 extends C3723oOOoOoO0 implements Cloneable {
    public static final int OooOoO = 180;
    public static final int OooOoO0 = 90;
    public static final int OooOoOO = 270;
    public static final float OooOoo = 1.75f;
    public static final int OooOoo0 = 180;
    public float OooOOoo;
    public float OooOo = -1.0f;
    public float OooOo0;
    public float OooOo00;
    public float OooOo0O;
    public float OooOo0o;

    public C2788o0Oo0O00(float f, float f2, float f3) {
        this.OooOo00 = f;
        this.OooOOoo = f2;
        OooOOOo(f3);
        this.OooOo0o = 0.0f;
    }

    public float OooO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public void OooO0Oo(float f, float f2, float f3, @InterfaceC1485da C1084Tq c1084Tq) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12 = this.OooOo0;
        if (f12 == 0.0f) {
            c1084Tq.OooOOO(f, 0.0f);
            return;
        }
        float f13 = ((this.OooOo00 * 2.0f) + f12) / 2.0f;
        float f14 = f3 * this.OooOOoo;
        float f15 = f2 + this.OooOo0o;
        float f16 = (this.OooOo0O * f3) + ((1.0f - f3) * f13);
        if (f16 / f13 >= 1.0f) {
            c1084Tq.OooOOO(f, 0.0f);
            return;
        }
        float f17 = this.OooOo;
        float f18 = f17 * f3;
        boolean z = f17 == -1.0f || Math.abs((f17 * 2.0f) - f12) < 0.1f;
        if (z) {
            f4 = f16;
            f5 = 0.0f;
        } else {
            f5 = 1.75f;
            f4 = 0.0f;
        }
        float f19 = f13 + f14;
        float f20 = f4 + f14;
        float fSqrt = (float) Math.sqrt((f19 * f19) - (f20 * f20));
        float f21 = f15 - fSqrt;
        float f22 = f15 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f20));
        float f23 = (90.0f - degrees) + f5;
        c1084Tq.OooOOO(f21, 0.0f);
        float f24 = f14 * 2.0f;
        c1084Tq.OooO00o(f21 - f14, 0.0f, f21 + f14, f24, 270.0f, degrees);
        if (z) {
            f7 = f15 - f13;
            f8 = (-f13) - f4;
            f6 = f15 + f13;
            f9 = f13 - f4;
            f11 = 180.0f - f23;
            f10 = (f23 * 2.0f) - 180.0f;
        } else {
            float f25 = this.OooOo00;
            float f26 = f18 * 2.0f;
            float f27 = f15 - f13;
            c1084Tq.OooO00o(f27, -(f18 + f25), f27 + f25 + f26, f25 + f18, 180.0f - f23, ((f23 * 2.0f) - 180.0f) / 2.0f);
            f6 = f15 + f13;
            float f28 = this.OooOo00;
            c1084Tq.OooOOO(f6 - ((f28 / 2.0f) + f18), f28 + f18);
            float f29 = this.OooOo00;
            f7 = f6 - (f26 + f29);
            f8 = -(f18 + f29);
            f9 = f29 + f18;
            f10 = f23 - 90.0f;
            f11 = 90.0f;
        }
        c1084Tq.OooO00o(f7, f8, f6, f9, f11, f10);
        c1084Tq.OooO00o(f22 - f14, 0.0f, f22 + f14, f24, 270.0f - degrees, degrees);
        c1084Tq.OooOOO(f, 0.0f);
    }

    public float OooO0o() {
        return this.OooOo0O;
    }

    public float OooO0oO() {
        return this.OooOo;
    }

    public float OooOO0() {
        return this.OooOOoo;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public float OooOOO() {
        return this.OooOo0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public float OooOOOO() {
        return this.OooOo0o;
    }

    public void OooOOOo(@InterfaceC4054oo000OO(from = 0.0d) float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.OooOo0O = f;
    }

    public void OooOOo0(float f) {
        this.OooOo = f;
    }

    public void OooOOoo(float f) {
        this.OooOo00 = f;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooOo0(float f) {
        this.OooOo0 = f;
    }

    public void OooOo00(float f) {
        this.OooOOoo = f;
    }

    public void OooOo0O(float f) {
        this.OooOo0o = f;
    }
}
