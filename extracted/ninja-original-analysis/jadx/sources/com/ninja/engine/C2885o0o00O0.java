package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2885o0o00O0 {
    public static final float OooOO0 = 0.2f;
    public static final float OooOO0O = 1.0f;
    public static final float OooOO0o = 0.4f;
    public static final float OooOOO0 = 0.01f;
    public final float OooO;
    public final float OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;
    public final float OooO0Oo;
    public final float OooO0o;
    public final float OooO0o0;
    public final float OooO0oO;
    public final float OooO0oo;

    public C2885o0o00O0(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.OooO00o = f;
        this.OooO0O0 = f2;
        this.OooO0OO = f3;
        this.OooO0Oo = f4;
        this.OooO0o0 = f5;
        this.OooO0o = f6;
        this.OooO0oO = f7;
        this.OooO0oo = f8;
        this.OooO = f9;
    }

    @InterfaceC0711Ka
    public static C2885o0o00O0 OooO0O0(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        C2885o0o00O0 c2885o0o00O0 = null;
        float f6 = 1000.0f;
        float f7 = 0.0f;
        while (Math.abs(f7 - f4) > 0.01f) {
            float f8 = ((f4 - f7) / 2.0f) + f7;
            int iOooOo00 = OooO0o0(f8, f2, f).OooOo00();
            float fOooO0O0 = C2887o0o00O0O.OooO0O0(iOooOo00);
            float fAbs = Math.abs(f3 - fOooO0O0);
            if (fAbs < 0.2f) {
                C2885o0o00O0 c2885o0o00O0OooO0OO = OooO0OO(iOooOo00);
                float fOooO00o = c2885o0o00O0OooO0OO.OooO00o(OooO0o0(c2885o0o00O0OooO0OO.OooOO0O(), c2885o0o00O0OooO0OO.OooO(), f));
                if (fOooO00o <= 1.0f) {
                    c2885o0o00O0 = c2885o0o00O0OooO0OO;
                    f5 = fAbs;
                    f6 = fOooO00o;
                }
            }
            if (f5 == 0.0f && f6 == 0.0f) {
                break;
            }
            if (fOooO0O0 < f3) {
                f7 = f8;
            } else {
                f4 = f8;
            }
        }
        return c2885o0o00O0;
    }

    @InterfaceC1485da
    public static C2885o0o00O0 OooO0OO(@InterfaceC3158oO0000O int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        OooO0Oo(i, HH.OooOO0O, fArr, fArr2);
        return new C2885o0o00O0(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    public static void OooO0Oo(@InterfaceC3158oO0000O int i, @InterfaceC1485da HH hh, @InterfaceC5572yt(7) @InterfaceC0711Ka float[] fArr, @InterfaceC5572yt(3) @InterfaceC1485da float[] fArr2) {
        C2887o0o00O0O.OooO0o(i, fArr2);
        float[][] fArr3 = C2887o0o00O0O.OooO00o;
        float f = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f2 = fArr4[0] * f;
        float f3 = fArr2[1];
        float f4 = f2 + (fArr4[1] * f3);
        float f5 = fArr2[2];
        float f6 = f4 + (fArr4[2] * f5);
        float[] fArr5 = fArr3[1];
        float f7 = (fArr5[0] * f) + (fArr5[1] * f3) + (fArr5[2] * f5);
        float[] fArr6 = fArr3[2];
        float f8 = (f * fArr6[0]) + (f3 * fArr6[1]) + (f5 * fArr6[2]);
        float f9 = hh.OooO()[0] * f6;
        float f10 = hh.OooO()[1] * f7;
        float f11 = hh.OooO()[2] * f8;
        float fPow = (float) Math.pow(((double) (hh.OooO0OO() * Math.abs(f9))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (hh.OooO0OO() * Math.abs(f10))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (hh.OooO0OO() * Math.abs(f11))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f9) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f10) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f11) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f12 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f14 = fSignum2 * 20.0f;
        float f15 = (((fSignum * 20.0f) + f14) + (21.0f * fSignum3)) / 20.0f;
        float f16 = (((fSignum * 40.0f) + f14) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f17 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f16 * hh.OooO0o()) / hh.OooO00o(), hh.OooO0O0() * hh.OooOO0())) * 100.0f;
        float fOooO0O0 = (4.0f / hh.OooO0O0()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (hh.OooO00o() + 4.0f) * hh.OooO0Oo();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, hh.OooO0o0()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * hh.OooO0oO()) * hh.OooO0oo()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fOooO0Oo = hh.OooO0Oo() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * hh.OooO0O0()) / (hh.OooO00o() + 4.0f))) * 50.0f;
        float f18 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fOooO0Oo) + 1.0f)) * 43.85965f;
        double d2 = f17;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fOooO0O0;
            fArr[2] = fOooO0Oo;
            fArr[3] = fSqrt2;
            fArr[4] = f18;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    @InterfaceC1485da
    public static C2885o0o00O0 OooO0o(@InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f3, HH hh) {
        double d = ((double) f) / 100.0d;
        float fOooO0O0 = (4.0f / hh.OooO0O0()) * ((float) Math.sqrt(d)) * (hh.OooO00o() + 4.0f) * hh.OooO0Oo();
        float fOooO0Oo = f2 * hh.OooO0Oo();
        float fSqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(d))) * hh.OooO0O0()) / (hh.OooO00o() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) fOooO0Oo) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new C2885o0o00O0(f3, f2, f, fOooO0O0, fOooO0Oo, fSqrt, f4, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    @InterfaceC1485da
    public static C2885o0o00O0 OooO0o0(@InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f3) {
        return OooO0o(f, f2, f3, HH.OooOO0O);
    }

    public static void OooOOO(@InterfaceC3158oO0000O int i, @InterfaceC5572yt(3) @InterfaceC1485da float[] fArr) {
        OooO0Oo(i, HH.OooOO0O, null, fArr);
        fArr[2] = C2887o0o00O0O.OooO0O0(i);
    }

    @InterfaceC3158oO0000O
    public static int OooOOo(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f3, @InterfaceC1485da HH hh) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return C2887o0o00O0O.OooO00o(f3);
        }
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f4 = f2;
        C2885o0o00O0 c2885o0o00O0 = null;
        float f5 = 0.0f;
        boolean z = true;
        while (Math.abs(f5 - f2) >= 0.4f) {
            C2885o0o00O0 c2885o0o00O0OooO0O0 = OooO0O0(fMin, f4, f3);
            if (!z) {
                if (c2885o0o00O0OooO0O0 == null) {
                    f2 = f4;
                } else {
                    f5 = f4;
                    c2885o0o00O0 = c2885o0o00O0OooO0O0;
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
            } else {
                if (c2885o0o00O0OooO0O0 != null) {
                    return c2885o0o00O0OooO0O0.OooOOoo(hh);
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
                z = false;
            }
        }
        return c2885o0o00O0 == null ? C2887o0o00O0O.OooO00o(f3) : c2885o0o00O0.OooOOoo(hh);
    }

    public static int OooOOo0(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f3) {
        return OooOOo(f, f2, f3, HH.OooOO0O);
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooO() {
        return this.OooO0O0;
    }

    public float OooO00o(@InterfaceC1485da C2885o0o00O0 c2885o0o00O0) {
        float fOooOO0o = OooOO0o() - c2885o0o00O0.OooOO0o();
        float fOooO0oO = OooO0oO() - c2885o0o00O0.OooO0oO();
        float fOooO0oo = OooO0oo() - c2885o0o00O0.OooO0oo();
        return (float) (Math.pow(Math.sqrt((fOooOO0o * fOooOO0o) + (fOooO0oO * fOooO0oO) + (fOooO0oo * fOooO0oo)), 0.63d) * 1.41d);
    }

    @InterfaceC4054oo000OO(from = C3585oOOO0ooO.OooO0o0, fromInclusive = false, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooO0oO() {
        return this.OooO0oo;
    }

    @InterfaceC4054oo000OO(from = C3585oOOO0ooO.OooO0o0, fromInclusive = false, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooO0oo() {
        return this.OooO;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = 360.0d, toInclusive = false)
    public float OooOO0() {
        return this.OooO00o;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0)
    public float OooOO0O() {
        return this.OooO0OO;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0)
    public float OooOO0o() {
        return this.OooO0oO;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooOOO0() {
        return this.OooO0o0;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooOOOO() {
        return this.OooO0Oo;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false)
    public float OooOOOo() {
        return this.OooO0o;
    }

    @InterfaceC3158oO0000O
    public int OooOOoo(@InterfaceC1485da HH hh) {
        float fPow = (float) Math.pow(((double) ((((double) OooO()) == 0.0d || ((double) OooOO0O()) == 0.0d) ? 0.0f : OooO() / ((float) Math.sqrt(((double) OooOO0O()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, hh.OooO0o0()), 0.73d), 1.1111111111111112d);
        double dOooOO0 = (OooOO0() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dOooOO0) + 3.8d)) * 0.25f;
        float fOooO00o = hh.OooO00o() * ((float) Math.pow(((double) OooOO0O()) / 100.0d, (1.0d / ((double) hh.OooO0O0())) / ((double) hh.OooOO0())));
        float fOooO0oO = fCos * 3846.1538f * hh.OooO0oO() * hh.OooO0oo();
        float fOooO0o = fOooO00o / hh.OooO0o();
        float fSin = (float) Math.sin(dOooOO0);
        float fCos2 = (float) Math.cos(dOooOO0);
        float f = (((0.305f + fOooO0o) * 23.0f) * fPow) / (((fOooO0oO * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f2 = fCos2 * f;
        float f3 = f * fSin;
        float f4 = fOooO0o * 460.0f;
        float f5 = (((451.0f * f2) + f4) + (288.0f * f3)) / 1403.0f;
        float f6 = ((f4 - (891.0f * f2)) - (261.0f * f3)) / 1403.0f;
        float f7 = ((f4 - (f2 * 220.0f)) - (f3 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f5) * (100.0f / hh.OooO0OO()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f5)) * 27.13d) / (400.0d - ((double) Math.abs(f5)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f6) * (100.0f / hh.OooO0OO()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f6)) * 27.13d) / (400.0d - ((double) Math.abs(f6)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f7) * (100.0f / hh.OooO0OO()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f7)) * 27.13d) / (400.0d - ((double) Math.abs(f7)))), 2.380952380952381d));
        float f8 = fSignum / hh.OooO()[0];
        float f9 = fSignum2 / hh.OooO()[1];
        float f10 = fSignum3 / hh.OooO()[2];
        float[][] fArr = C2887o0o00O0O.OooO0O0;
        float[] fArr2 = fArr[0];
        float f11 = (fArr2[0] * f8) + (fArr2[1] * f9) + (fArr2[2] * f10);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[0] * f8) + (fArr3[1] * f9) + (fArr3[2] * f10);
        float[] fArr4 = fArr[2];
        return C3179oO000o0o.OooO0oo(f11, f12, (f8 * fArr4[0]) + (f9 * fArr4[1]) + (f10 * fArr4[2]));
    }

    @InterfaceC3158oO0000O
    public int OooOo00() {
        return OooOOoo(HH.OooOO0O);
    }
}
