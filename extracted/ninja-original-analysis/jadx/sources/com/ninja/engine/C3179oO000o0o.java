package com.ninja.engine;

import android.graphics.Color;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.oO000o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3179oO000o0o {
    public static final double OooO00o = 95.047d;
    public static final double OooO0O0 = 100.0d;
    public static final double OooO0OO = 108.883d;
    public static final double OooO0Oo = 0.008856d;
    public static final int OooO0o = 10;
    public static final double OooO0o0 = 903.3d;
    public static final int OooO0oO = 1;
    public static final ThreadLocal<double[]> OooO0oo = new ThreadLocal<>();

    /* JADX INFO: renamed from: com.ninja.engine.oO000o0o$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static Color OooO00o(Color color, Color color2) {
            if (!Objects.equals(color.getModel(), color2.getModel())) {
                throw new IllegalArgumentException("Color models must match (" + color.getModel() + " vs. " + color2.getModel() + C5333v7.OooO0Oo);
            }
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }
            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float fAlpha = color.alpha();
            float fAlpha2 = color2.alpha() * (1.0f - fAlpha);
            int componentCount = color2.getComponentCount() - 1;
            float f = fAlpha + fAlpha2;
            components2[componentCount] = f;
            if (f > 0.0f) {
                fAlpha /= f;
                fAlpha2 /= f;
            }
            for (int i = 0; i < componentCount; i++) {
                components2[i] = (components[i] * fAlpha) + (components2[i] * fAlpha2);
            }
            return Color.valueOf(components2, color2.getColorSpace());
        }
    }

    public static void OooO(@InterfaceC4054oo000OO(from = 0.0d, to = OooO00o) double d, @InterfaceC4054oo000OO(from = 0.0d, to = OooO0O0) double d2, @InterfaceC4054oo000OO(from = 0.0d, to = OooO0OO) double d3, @InterfaceC1485da double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outLab must have a length of 3.");
        }
        double dOooOoo = OooOoo(d / 95.047d);
        double dOooOoo2 = OooOoo(d2 / 100.0d);
        double dOooOoo3 = OooOoo(d3 / 108.883d);
        dArr[0] = Math.max(0.0d, (116.0d * dOooOoo2) - 16.0d);
        dArr[1] = (dOooOoo - dOooOoo2) * 500.0d;
        dArr[2] = (dOooOoo2 - dOooOoo3) * 200.0d;
    }

    @InterfaceC3158oO0000O
    public static int OooO00o(@InterfaceC1485da float[] fArr) {
        int iRound;
        int iRound2;
        int iRound3;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float fAbs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = f3 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f) / 60) {
            case 0:
                iRound = Math.round((fAbs + f4) * 255.0f);
                iRound2 = Math.round((fAbs2 + f4) * 255.0f);
                iRound3 = Math.round(f4 * 255.0f);
                break;
            case 1:
                iRound = Math.round((fAbs2 + f4) * 255.0f);
                iRound2 = Math.round((fAbs + f4) * 255.0f);
                iRound3 = Math.round(f4 * 255.0f);
                break;
            case 2:
                iRound = Math.round(f4 * 255.0f);
                iRound2 = Math.round((fAbs + f4) * 255.0f);
                iRound3 = Math.round((fAbs2 + f4) * 255.0f);
                break;
            case 3:
                iRound = Math.round(f4 * 255.0f);
                iRound2 = Math.round((fAbs2 + f4) * 255.0f);
                iRound3 = Math.round((fAbs + f4) * 255.0f);
                break;
            case 4:
                iRound = Math.round((fAbs2 + f4) * 255.0f);
                iRound2 = Math.round(f4 * 255.0f);
                iRound3 = Math.round((fAbs + f4) * 255.0f);
                break;
            case 5:
            case 6:
                iRound = Math.round((fAbs + f4) * 255.0f);
                iRound2 = Math.round(f4 * 255.0f);
                iRound3 = Math.round((fAbs2 + f4) * 255.0f);
                break;
            default:
                iRound3 = 0;
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return Color.rgb(OooOoO(iRound, 0, 255), OooOoO(iRound2, 0, 255), OooOoO(iRound3, 0, 255));
    }

    @InterfaceC3158oO0000O
    public static int OooO0O0(@InterfaceC4054oo000OO(from = 0.0d, to = OooO0O0) double d, @InterfaceC4054oo000OO(from = -128.0d, to = 127.0d) double d2, @InterfaceC4054oo000OO(from = -128.0d, to = 127.0d) double d3) {
        double[] dArrOooOoo0 = OooOoo0();
        OooO0OO(d, d2, d3, dArrOooOoo0);
        return OooO0oo(dArrOooOoo0[0], dArrOooOoo0[1], dArrOooOoo0[2]);
    }

    public static void OooO0OO(@InterfaceC4054oo000OO(from = 0.0d, to = OooO0O0) double d, @InterfaceC4054oo000OO(from = -128.0d, to = 127.0d) double d2, @InterfaceC4054oo000OO(from = -128.0d, to = 127.0d) double d3, @InterfaceC1485da double[] dArr) {
        double d4 = (d + 16.0d) / 116.0d;
        double d5 = (d2 / 500.0d) + d4;
        double d6 = d4 - (d3 / 200.0d);
        double dPow = Math.pow(d5, 3.0d);
        if (dPow <= 0.008856d) {
            dPow = ((d5 * 116.0d) - 16.0d) / 903.3d;
        }
        double dPow2 = d > 7.9996247999999985d ? Math.pow(d4, 3.0d) : d / 903.3d;
        double dPow3 = Math.pow(d6, 3.0d);
        if (dPow3 <= 0.008856d) {
            dPow3 = ((d6 * 116.0d) - 16.0d) / 903.3d;
        }
        dArr[0] = dPow * 95.047d;
        dArr[1] = dPow2 * 100.0d;
        dArr[2] = dPow3 * 108.883d;
    }

    @InterfaceC3158oO0000O
    public static int OooO0Oo(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d, toInclusive = false) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3585oOOO0ooO.OooO0Oo, toInclusive = false) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = OooO0O0) float f3) {
        return C2885o0o00O0.OooOOo0(f, f2, f3);
    }

    public static void OooO0o(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i3, @InterfaceC1485da double[] dArr) {
        OooO0oO(i, i2, i3, dArr);
        OooO(dArr[0], dArr[1], dArr[2], dArr);
    }

    public static void OooO0o0(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i3, @InterfaceC1485da float[] fArr) {
        float f;
        float fAbs;
        float f2 = i / 255.0f;
        float f3 = i2 / 255.0f;
        float f4 = i3 / 255.0f;
        float fMax = Math.max(f2, Math.max(f3, f4));
        float fMin = Math.min(f2, Math.min(f3, f4));
        float f5 = fMax - fMin;
        float f6 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f2) {
                f = ((f3 - f4) / f5) % 6.0f;
            } else {
                f = fMax == f3 ? ((f4 - f2) / f5) + 2.0f : 4.0f + ((f2 - f3) / f5);
            }
            fAbs = f5 / (1.0f - Math.abs((2.0f * f6) - 1.0f));
        }
        float f7 = (f * 60.0f) % 360.0f;
        if (f7 < 0.0f) {
            f7 += 360.0f;
        }
        fArr[0] = OooOoO0(f7, 0.0f, 360.0f);
        fArr[1] = OooOoO0(fAbs, 0.0f, 1.0f);
        fArr[2] = OooOoO0(f6, 0.0f, 1.0f);
    }

    public static void OooO0oO(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i3, @InterfaceC1485da double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = ((double) i) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) i2) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) i3) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    @InterfaceC3158oO0000O
    public static int OooO0oo(@InterfaceC4054oo000OO(from = 0.0d, to = OooO00o) double d, @InterfaceC4054oo000OO(from = 0.0d, to = OooO0O0) double d2, @InterfaceC4054oo000OO(from = 0.0d, to = OooO0OO) double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / 100.0d;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / 100.0d;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / 100.0d;
        return Color.rgb(OooOoO((int) Math.round((d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d) * 255.0d), 0, 255), OooOoO((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d), 0, 255), OooOoO((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : 12.92d * d6) * 255.0d), 0, 255));
    }

    @InterfaceC3158oO0000O
    public static int OooOO0(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    public static void OooOO0O(@InterfaceC1485da float[] fArr, @InterfaceC1485da float[] fArr2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC1485da float[] fArr3) {
        if (fArr3.length != 3) {
            throw new IllegalArgumentException("result must have a length of 3.");
        }
        float f2 = 1.0f - f;
        fArr3[0] = OooOOOo(fArr[0], fArr2[0], f);
        fArr3[1] = (fArr[1] * f2) + (fArr2[1] * f);
        fArr3[2] = (fArr[2] * f2) + (fArr2[2] * f);
    }

    public static void OooOO0o(@InterfaceC1485da double[] dArr, @InterfaceC1485da double[] dArr2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) double d, @InterfaceC1485da double[] dArr3) {
        if (dArr3.length != 3) {
            throw new IllegalArgumentException("outResult must have a length of 3.");
        }
        double d2 = 1.0d - d;
        dArr3[0] = (dArr[0] * d2) + (dArr2[0] * d);
        dArr3[1] = (dArr[1] * d2) + (dArr2[1] * d);
        dArr3[2] = (dArr[2] * d2) + (dArr2[2] * d);
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public static double OooOOO(@InterfaceC3158oO0000O int i) {
        double[] dArrOooOoo0 = OooOoo0();
        OooOo00(i, dArrOooOoo0);
        return dArrOooOoo0[1] / 100.0d;
    }

    public static double OooOOO0(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        if (Color.alpha(i2) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
        }
        if (Color.alpha(i) < 255) {
            i = OooOo0O(i, i2);
        }
        double dOooOOO = OooOOO(i) + 0.05d;
        double dOooOOO2 = OooOOO(i2) + 0.05d;
        return Math.max(dOooOOO, dOooOOO2) / Math.min(dOooOOO, dOooOOO2);
    }

    public static int OooOOOO(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, float f) {
        int i3 = 255;
        if (Color.alpha(i2) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
        }
        double d = f;
        if (OooOOO0(OooOooO(i, 255), i2) < d) {
            return -1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 <= 10 && i3 - i4 > 1; i5++) {
            int i6 = (i4 + i3) / 2;
            if (OooOOO0(OooOooO(i, i6), i2) < d) {
                i4 = i6;
            } else {
                i3 = i6;
            }
        }
        return i3;
    }

    @PH
    public static float OooOOOo(float f, float f2, float f3) {
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > f) {
                f += 360.0f;
            } else {
                f2 += 360.0f;
            }
        }
        return (f + ((f2 - f) * f3)) % 360.0f;
    }

    public static void OooOOo(@InterfaceC3158oO0000O int i, @InterfaceC1485da double[] dArr) {
        OooO0o(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    public static void OooOOo0(@InterfaceC3158oO0000O int i, @InterfaceC1485da float[] fArr) {
        OooO0o0(Color.red(i), Color.green(i), Color.blue(i), fArr);
    }

    public static void OooOOoo(@InterfaceC3158oO0000O int i, @InterfaceC5572yt(3) @InterfaceC1485da float[] fArr) {
        C2885o0o00O0.OooOOO(i, fArr);
    }

    public static int OooOo(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    public static int OooOo0(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    public static void OooOo00(@InterfaceC3158oO0000O int i, @InterfaceC1485da double[] dArr) {
        OooO0oO(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    public static int OooOo0O(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int iOooOo0 = OooOo0(iAlpha2, iAlpha);
        return Color.argb(iOooOo0, OooOo(Color.red(i), iAlpha2, Color.red(i2), iAlpha, iOooOo0), OooOo(Color.green(i), iAlpha2, Color.green(i2), iAlpha, iOooOo0), OooOo(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, iOooOo0));
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public static Color OooOo0o(@InterfaceC1485da Color color, @InterfaceC1485da Color color2) {
        return OooO00o.OooO00o(color, color2);
    }

    public static int OooOoO(int i, int i2, int i3) {
        return i < i2 ? i2 : Math.min(i, i3);
    }

    public static float OooOoO0(float f, float f2, float f3) {
        return f < f2 ? f2 : Math.min(f, f3);
    }

    public static double OooOoOO(@InterfaceC1485da double[] dArr, @InterfaceC1485da double[] dArr2) {
        return Math.sqrt(Math.pow(dArr[0] - dArr2[0], 2.0d) + Math.pow(dArr[1] - dArr2[1], 2.0d) + Math.pow(dArr[2] - dArr2[2], 2.0d));
    }

    public static double OooOoo(double d) {
        return d > 0.008856d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.3d) + 16.0d) / 116.0d;
    }

    public static double[] OooOoo0() {
        ThreadLocal<double[]> threadLocal = OooO0oo;
        double[] dArr = threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    @InterfaceC3158oO0000O
    public static int OooOooO(@InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & C1864jG.OooOo) | (i2 << 24);
    }
}
