package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Eu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0565Eu implements InterfaceC4178oo00oOoo {
    public static final float OooOO0O = 10000.0f;
    public static final float OooOO0o = 1500.0f;
    public static final float OooOOO = 50.0f;
    public static final float OooOOO0 = 200.0f;
    public static final float OooOOOO = 0.2f;
    public static final float OooOOOo = 0.5f;
    public static final float OooOOo = 1.0f;
    public static final float OooOOo0 = 0.75f;
    public static final double OooOOoo = 62.5d;
    public static final double OooOo00 = Double.MAX_VALUE;
    public double OooO;
    public double OooO00o;
    public double OooO0O0;
    public boolean OooO0OO;
    public double OooO0Oo;
    public double OooO0o;
    public double OooO0o0;
    public double OooO0oO;
    public double OooO0oo;
    public final AbstractC3673oOOo0OOO.C3679OooOOOo OooOO0;

    public C0565Eu() {
        this.OooO00o = Math.sqrt(1500.0d);
        this.OooO0O0 = 0.5d;
        this.OooO0OO = false;
        this.OooO = Double.MAX_VALUE;
        this.OooOO0 = new AbstractC3673oOOo0OOO.C3679OooOOOo();
    }

    public C0565Eu OooO(@InterfaceC4054oo000OO(from = 0.0d, fromInclusive = false) float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.OooO00o = Math.sqrt(f);
        this.OooO0OO = false;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4178oo00oOoo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO00o(float f, float f2) {
        return ((double) Math.abs(f2)) < this.OooO0o0 && ((double) Math.abs(f - OooO0Oo())) < this.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC4178oo00oOoo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public float OooO0O0(float f, float f2) {
        float fOooO0Oo = f - OooO0Oo();
        double d = this.OooO00o;
        return (float) (((-(d * d)) * ((double) fOooO0Oo)) - (((d * 2.0d) * this.OooO0O0) * ((double) f2)));
    }

    public float OooO0OO() {
        return (float) this.OooO0O0;
    }

    public float OooO0Oo() {
        return (float) this.OooO;
    }

    public final void OooO0o() {
        if (this.OooO0OO) {
            return;
        }
        if (this.OooO == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.OooO0O0;
        if (d > 1.0d) {
            double d2 = this.OooO00o;
            this.OooO0o = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.OooO0O0;
            double d4 = this.OooO00o;
            this.OooO0oO = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= 0.0d && d < 1.0d) {
            this.OooO0oo = this.OooO00o * Math.sqrt(1.0d - (d * d));
        }
        this.OooO0OO = true;
    }

    public float OooO0o0() {
        double d = this.OooO00o;
        return (float) (d * d);
    }

    public C0565Eu OooO0oO(@InterfaceC4054oo000OO(from = 0.0d) float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.OooO0O0 = f;
        this.OooO0OO = false;
        return this;
    }

    public C0565Eu OooO0oo(float f) {
        this.OooO = f;
        return this;
    }

    public void OooOO0(double d) {
        double dAbs = Math.abs(d);
        this.OooO0Oo = dAbs;
        this.OooO0o0 = dAbs * 62.5d;
    }

    public AbstractC3673oOOo0OOO.C3679OooOOOo OooOO0O(double d, double d2, long j) {
        double dCos;
        double dPow;
        OooO0o();
        double d3 = j / 1000.0d;
        double d4 = d - this.OooO;
        double d5 = this.OooO0O0;
        if (d5 > 1.0d) {
            double d6 = this.OooO0oO;
            double d7 = this.OooO0o;
            double d8 = d4 - (((d6 * d4) - d2) / (d6 - d7));
            double d9 = ((d4 * d6) - d2) / (d6 - d7);
            dPow = (Math.pow(2.718281828459045d, d6 * d3) * d8) + (Math.pow(2.718281828459045d, this.OooO0o * d3) * d9);
            double d10 = this.OooO0oO;
            double dPow2 = d8 * d10 * Math.pow(2.718281828459045d, d10 * d3);
            double d11 = this.OooO0o;
            dCos = dPow2 + (d9 * d11 * Math.pow(2.718281828459045d, d11 * d3));
        } else if (d5 == 1.0d) {
            double d12 = this.OooO00o;
            double d13 = d2 + (d12 * d4);
            double d14 = d4 + (d13 * d3);
            dPow = Math.pow(2.718281828459045d, (-d12) * d3) * d14;
            double dPow3 = d14 * Math.pow(2.718281828459045d, (-this.OooO00o) * d3);
            double d15 = this.OooO00o;
            dCos = (d13 * Math.pow(2.718281828459045d, (-d15) * d3)) + (dPow3 * (-d15));
        } else {
            double d16 = 1.0d / this.OooO0oo;
            double d17 = this.OooO00o;
            double d18 = d16 * ((d5 * d17 * d4) + d2);
            double dPow4 = Math.pow(2.718281828459045d, (-d5) * d17 * d3) * ((Math.cos(this.OooO0oo * d3) * d4) + (Math.sin(this.OooO0oo * d3) * d18));
            double d19 = this.OooO00o;
            double d20 = this.OooO0O0;
            double d21 = (-d19) * dPow4 * d20;
            double dPow5 = Math.pow(2.718281828459045d, (-d20) * d19 * d3);
            double d22 = this.OooO0oo;
            double dSin = (-d22) * d4 * Math.sin(d22 * d3);
            double d23 = this.OooO0oo;
            dCos = d21 + (dPow5 * (dSin + (d18 * d23 * Math.cos(d23 * d3))));
            dPow = dPow4;
        }
        AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOo = this.OooOO0;
        c3679OooOOOo.OooO00o = (float) (dPow + this.OooO);
        c3679OooOOOo.OooO0O0 = (float) dCos;
        return c3679OooOOOo;
    }

    public C0565Eu(float f) {
        this.OooO00o = Math.sqrt(1500.0d);
        this.OooO0O0 = 0.5d;
        this.OooO0OO = false;
        this.OooO = Double.MAX_VALUE;
        this.OooOO0 = new AbstractC3673oOOo0OOO.C3679OooOOOo();
        this.OooO = f;
    }
}
