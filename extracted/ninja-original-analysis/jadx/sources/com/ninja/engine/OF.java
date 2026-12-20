package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class OF {
    public static String OooO0oO = "VelocityMatrix";
    public float OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;
    public float OooO0o;
    public float OooO0o0;

    public void OooO00o(float f, float f2, int i, int i2, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f - 0.5f) * 2.0f;
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f3 + this.OooO0OO;
        float f8 = f4 + this.OooO0Oo;
        float f9 = f7 + (this.OooO00o * f5);
        float f10 = f8 + (this.OooO0O0 * f6);
        float radians = (float) Math.toRadians(this.OooO0o);
        float radians2 = (float) Math.toRadians(this.OooO0o0);
        double d = radians;
        double d2 = i2 * f6;
        float fSin = f9 + (((float) ((((double) ((-i) * f5)) * Math.sin(d)) - (Math.cos(d) * d2))) * radians2);
        float fCos = f10 + (radians2 * ((float) ((((double) (i * f5)) * Math.cos(d)) - (d2 * Math.sin(d)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void OooO0O0() {
        this.OooO0o0 = 0.0f;
        this.OooO0Oo = 0.0f;
        this.OooO0OO = 0.0f;
        this.OooO0O0 = 0.0f;
        this.OooO00o = 0.0f;
    }

    public void OooO0OO(AbstractC4910oooooOo0 abstractC4910oooooOo0, float f) {
        if (abstractC4910oooooOo0 != null) {
            this.OooO0o0 = abstractC4910oooooOo0.OooO0OO(f);
        }
    }

    public void OooO0Oo(AbstractC0461Au abstractC0461Au, float f) {
        if (abstractC0461Au != null) {
            this.OooO0o0 = abstractC0461Au.OooO0OO(f);
            this.OooO0o = abstractC0461Au.OooO00o(f);
        }
    }

    public void OooO0o(AbstractC0461Au abstractC0461Au, AbstractC0461Au abstractC0461Au2, float f) {
        if (abstractC0461Au != null) {
            this.OooO00o = abstractC0461Au.OooO0OO(f);
        }
        if (abstractC0461Au2 != null) {
            this.OooO0O0 = abstractC0461Au2.OooO0OO(f);
        }
    }

    public void OooO0o0(AbstractC4910oooooOo0 abstractC4910oooooOo0, AbstractC4910oooooOo0 abstractC4910oooooOo1, float f) {
        if (abstractC4910oooooOo0 != null) {
            this.OooO00o = abstractC4910oooooOo0.OooO0OO(f);
        }
        if (abstractC4910oooooOo1 != null) {
            this.OooO0O0 = abstractC4910oooooOo1.OooO0OO(f);
        }
    }

    public void OooO0oO(AbstractC4910oooooOo0 abstractC4910oooooOo0, AbstractC4910oooooOo0 abstractC4910oooooOo1, float f) {
        if (abstractC4910oooooOo0 != null) {
            this.OooO0OO = abstractC4910oooooOo0.OooO0OO(f);
        }
        if (abstractC4910oooooOo1 != null) {
            this.OooO0Oo = abstractC4910oooooOo1.OooO0OO(f);
        }
    }

    public void OooO0oo(AbstractC0461Au abstractC0461Au, AbstractC0461Au abstractC0461Au2, float f) {
        if (abstractC0461Au != null) {
            this.OooO0OO = abstractC0461Au.OooO0OO(f);
        }
        if (abstractC0461Au2 != null) {
            this.OooO0Oo = abstractC0461Au2.OooO0OO(f);
        }
    }
}
