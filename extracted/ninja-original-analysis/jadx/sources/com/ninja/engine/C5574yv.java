package com.ninja.engine;

import com.app.framework.utils.ShellUtils;

/* JADX INFO: renamed from: com.ninja.engine.yv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5574yv implements InterfaceC5438wv {
    public static final float OooOOo0 = 1.0E-5f;
    public float OooO;
    public float OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;
    public float OooO0o;
    public float OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public int OooOO0;
    public String OooOO0O;
    public float OooOOO;
    public float OooOOO0;
    public float OooOOOO;
    public boolean OooOO0o = false;
    public boolean OooOOOo = false;

    /* JADX INFO: renamed from: com.ninja.engine.yv$OooO00o */
    public static class OooO00o implements InterfaceC5438wv {
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public float OooO0o;
        public float OooO0o0;
        public boolean OooO0oO = false;

        @Override // com.ninja.engine.InterfaceC5438wv
        public float OooO00o() {
            return this.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC5438wv
        public String OooO0O0(String str, float f) {
            return this.OooO0o0 + " " + this.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC5438wv
        public float OooO0OO(float f) {
            if (f > this.OooO0o0) {
                return 0.0f;
            }
            float f2 = this.OooO0O0 + (this.OooO0OO * f);
            this.OooO0Oo = f2;
            return f2;
        }

        @Override // com.ninja.engine.InterfaceC5438wv
        public boolean OooO0Oo() {
            return this.OooO0oO;
        }

        public void OooO0o0(float f, float f2, float f3) {
            this.OooO0oO = false;
            this.OooO00o = f2;
            this.OooO0O0 = f3;
            this.OooO0o = f;
            float f4 = (f2 - f) / (f3 / 2.0f);
            this.OooO0o0 = f4;
            this.OooO0OO = (-f3) / f4;
        }

        @Override // com.ninja.engine.InterfaceC5438wv
        public float getInterpolation(float f) {
            if (f > this.OooO0o0) {
                this.OooO0oO = true;
                return this.OooO00o;
            }
            OooO0OO(f);
            return this.OooO0o + ((this.OooO0O0 + ((this.OooO0OO * f) / 2.0f)) * f);
        }
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public float OooO00o() {
        return this.OooOO0o ? -OooO0OO(this.OooOOOO) : OooO0OO(this.OooOOOO);
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public String OooO0O0(String str, float f) {
        StringBuilder sb;
        String str2;
        String str3 = str + " ===== " + this.OooOO0O + ShellUtils.COMMAND_LINE_END;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append(str);
        sb2.append(this.OooOO0o ? "backwards" : "forward ");
        sb2.append(" time = ");
        sb2.append(f);
        sb2.append("  stages ");
        sb2.append(this.OooOO0);
        sb2.append(ShellUtils.COMMAND_LINE_END);
        String str4 = sb2.toString() + str + " dur " + this.OooO0Oo + " vel " + this.OooO00o + " pos " + this.OooO0oO + ShellUtils.COMMAND_LINE_END;
        if (this.OooOO0 > 1) {
            str4 = str4 + str + " dur " + this.OooO0o0 + " vel " + this.OooO0O0 + " pos " + this.OooO0oo + ShellUtils.COMMAND_LINE_END;
        }
        if (this.OooOO0 > 2) {
            str4 = str4 + str + " dur " + this.OooO0o + " vel " + this.OooO0OO + " pos " + this.OooO + ShellUtils.COMMAND_LINE_END;
        }
        float f2 = this.OooO0Oo;
        if (f <= f2) {
            sb = new StringBuilder();
            sb.append(str4);
            sb.append(str);
            str2 = "stage 0\n";
        } else {
            int i = this.OooOO0;
            if (i == 1) {
                sb = new StringBuilder();
                sb.append(str4);
                sb.append(str);
                str2 = "end stage 0\n";
            } else {
                float f3 = f - f2;
                float f4 = this.OooO0o0;
                if (f3 < f4) {
                    sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(str);
                    str2 = " stage 1\n";
                } else if (i == 2) {
                    sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(str);
                    str2 = "end stage 1\n";
                } else if (f3 - f4 < this.OooO0o) {
                    sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(str);
                    str2 = " stage 2\n";
                } else {
                    sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(str);
                    str2 = " end stage 2\n";
                }
            }
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public float OooO0OO(float f) {
        float f2 = this.OooO0Oo;
        if (f <= f2) {
            float f3 = this.OooO00o;
            return f3 + (((this.OooO0O0 - f3) * f) / f2);
        }
        int i = this.OooOO0;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.OooO0o0;
        if (f4 < f5) {
            float f6 = this.OooO0O0;
            return f6 + (((this.OooO0OO - f6) * f4) / f5);
        }
        if (i == 2) {
            return 0.0f;
        }
        float f7 = f4 - f5;
        float f8 = this.OooO0o;
        if (f7 >= f8) {
            return 0.0f;
        }
        float f9 = this.OooO0OO;
        return f9 - ((f7 * f9) / f8);
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public boolean OooO0Oo() {
        return OooO00o() < 1.0E-5f && Math.abs(this.OooO - this.OooOOO) < 1.0E-5f;
    }

    public void OooO0o(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        this.OooOOOo = false;
        this.OooOOO0 = f;
        boolean z = f > f2;
        this.OooOO0o = z;
        if (z) {
            f8 = -f3;
            f7 = f - f2;
        } else {
            f7 = f2 - f;
            f8 = f3;
        }
        OooO0oO(f8, f7, f5, f6, f4);
    }

    public final float OooO0o0(float f) {
        this.OooOOOo = false;
        float f2 = this.OooO0Oo;
        if (f <= f2) {
            float f3 = this.OooO00o;
            return (f3 * f) + ((((this.OooO0O0 - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.OooOO0;
        if (i == 1) {
            return this.OooO0oO;
        }
        float f4 = f - f2;
        float f5 = this.OooO0o0;
        if (f4 < f5) {
            float f6 = this.OooO0oO;
            float f7 = this.OooO0O0;
            return f6 + (f7 * f4) + ((((this.OooO0OO - f7) * f4) * f4) / (f5 * 2.0f));
        }
        if (i == 2) {
            return this.OooO0oo;
        }
        float f8 = f4 - f5;
        float f9 = this.OooO0o;
        if (f8 > f9) {
            this.OooOOOo = true;
            return this.OooO;
        }
        float f10 = this.OooO0oo;
        float f11 = this.OooO0OO;
        return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
    }

    public final void OooO0oO(float f, float f2, float f3, float f4, float f5) {
        this.OooOOOo = false;
        this.OooO = f2;
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float fSqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (fSqrt < f4) {
                this.OooOO0O = "backward accelerate, decelerate";
                this.OooOO0 = 2;
                this.OooO00o = f;
                this.OooO0O0 = fSqrt;
                this.OooO0OO = 0.0f;
                float f8 = (fSqrt - f) / f3;
                this.OooO0Oo = f8;
                this.OooO0o0 = fSqrt / f3;
                this.OooO0oO = ((f + fSqrt) * f8) / 2.0f;
                this.OooO0oo = f2;
                this.OooO = f2;
                return;
            }
            this.OooOO0O = "backward accelerate cruse decelerate";
            this.OooOO0 = 3;
            this.OooO00o = f;
            this.OooO0O0 = f4;
            this.OooO0OO = f4;
            float f9 = (f4 - f) / f3;
            this.OooO0Oo = f9;
            float f10 = f4 / f3;
            this.OooO0o = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.OooO0o0 = ((f2 - f11) - f12) / f4;
            this.OooO0oO = f11;
            this.OooO0oo = f2 - f12;
            this.OooO = f2;
            return;
        }
        if (f7 >= f2) {
            this.OooOO0O = "hard stop";
            this.OooOO0 = 1;
            this.OooO00o = f;
            this.OooO0O0 = 0.0f;
            this.OooO0oO = f2;
            this.OooO0Oo = (2.0f * f2) / f;
            return;
        }
        float f13 = f2 - f7;
        float f14 = f13 / f;
        if (f14 + f6 < f5) {
            this.OooOO0O = "cruse decelerate";
            this.OooOO0 = 2;
            this.OooO00o = f;
            this.OooO0O0 = f;
            this.OooO0OO = 0.0f;
            this.OooO0oO = f13;
            this.OooO0oo = f2;
            this.OooO0Oo = f14;
            this.OooO0o0 = f6;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
        float f15 = (fSqrt2 - f) / f3;
        this.OooO0Oo = f15;
        float f16 = fSqrt2 / f3;
        this.OooO0o0 = f16;
        if (fSqrt2 < f4) {
            this.OooOO0O = "accelerate decelerate";
            this.OooOO0 = 2;
            this.OooO00o = f;
            this.OooO0O0 = fSqrt2;
            this.OooO0OO = 0.0f;
            this.OooO0Oo = f15;
            this.OooO0o0 = f16;
            this.OooO0oO = ((f + fSqrt2) * f15) / 2.0f;
            this.OooO0oo = f2;
            return;
        }
        this.OooOO0O = "accelerate cruse decelerate";
        this.OooOO0 = 3;
        this.OooO00o = f;
        this.OooO0O0 = f4;
        this.OooO0OO = f4;
        float f17 = (f4 - f) / f3;
        this.OooO0Oo = f17;
        float f18 = f4 / f3;
        this.OooO0o = f18;
        float f19 = ((f + f4) * f17) / 2.0f;
        float f20 = (f18 * f4) / 2.0f;
        this.OooO0o0 = ((f2 - f19) - f20) / f4;
        this.OooO0oO = f19;
        this.OooO0oo = f2 - f20;
        this.OooO = f2;
    }

    @Override // com.ninja.engine.InterfaceC5438wv
    public float getInterpolation(float f) {
        float fOooO0o0 = OooO0o0(f);
        this.OooOOO = fOooO0o0;
        this.OooOOOO = f;
        return this.OooOO0o ? this.OooOOO0 - fOooO0o0 : this.OooOOO0 + fOooO0o0;
    }
}
