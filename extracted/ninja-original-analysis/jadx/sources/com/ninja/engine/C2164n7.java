package com.ninja.engine;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.ninja.engine.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2164n7 implements Comparable<C2164n7> {
    public static final int Oooo = 1;
    public static final boolean Oooo0o = false;
    public static final String Oooo0o0 = "MotionPaths";
    public static final boolean Oooo0oO = false;
    public static final int Oooo0oo = 0;
    public static final int OoooO = 5;
    public static final int OoooO0 = 3;
    public static final int OoooO00 = 2;
    public static final int OoooO0O = 4;
    public static final int OoooOO0 = 1;
    public static final int OoooOOO = 2;
    public static String[] OoooOOo = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final int o000oOoO = 0;
    public C3699oOOoO OooOOoo;
    public float OooOo;
    public float OooOo0;
    public float OooOo0O;
    public float OooOo0o;
    public float OooOoO;
    public float OooOoO0;
    public int OooOoo;
    public int OooOooO;
    public float OooOooo;
    public int Oooo0;
    public Z6 Oooo000;
    public LinkedHashMap<String, androidx.constraintlayout.widget.OooO0O0> Oooo00O;
    public int Oooo00o;
    public double[] Oooo0O0;
    public double[] Oooo0OO;
    public int OooOo00 = 0;
    public float OooOoOO = Float.NaN;
    public float OooOoo0 = Float.NaN;

    public C2164n7() {
        int i = AbstractC4893ooooOoo.OooO0o;
        this.OooOoo = i;
        this.OooOooO = i;
        this.OooOooo = Float.NaN;
        this.Oooo000 = null;
        this.Oooo00O = new LinkedHashMap<>();
        this.Oooo00o = 0;
        this.Oooo0O0 = new double[18];
        this.Oooo0OO = new double[18];
    }

    public static float OooOoo(float f, float f2, float f3, float f4, float f5, float f6) {
        return ((f5 - f3) * f) + ((f6 - f4) * f2) + f4;
    }

    public static float OooOoo0(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    public void OooO0OO(androidx.constraintlayout.widget.OooO0o.OooO00o oooO00o) {
        this.OooOOoo = C3699oOOoO.OooO0OO(oooO00o.OooO0Oo.OooO0Oo);
        androidx.constraintlayout.widget.OooO0o.OooO0OO oooO0OO = oooO00o.OooO0Oo;
        this.OooOoo = oooO0OO.OooO0o0;
        this.OooOooO = oooO0OO.OooO0O0;
        this.OooOoOO = oooO0OO.OooO;
        this.OooOo00 = oooO0OO.OooO0o;
        this.Oooo0 = oooO0OO.OooO0OO;
        this.OooOoo0 = oooO00o.OooO0OO.OooO0o0;
        this.OooOooo = oooO00o.OooO0o0.OooOooO;
        for (String str : oooO00o.OooO0oO.keySet()) {
            androidx.constraintlayout.widget.OooO0O0 oooO0O0 = oooO00o.OooO0oO.get(str);
            if (oooO0O0 != null && oooO0O0.OooOOO()) {
                this.Oooo00O.put(str, oooO0O0);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public int compareTo(@InterfaceC1485da C2164n7 c2164n7) {
        return Float.compare(this.OooOo0O, c2164n7.OooOo0O);
    }

    public final boolean OooO0o(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public void OooO0o0(Z6 z6) {
        z6.OooOoOO(this.OooOoo0);
    }

    public void OooO0oo(C2164n7 c2164n7, boolean[] zArr, String[] strArr, boolean z) {
        boolean zOooO0o = OooO0o(this.OooOo0o, c2164n7.OooOo0o);
        boolean zOooO0o2 = OooO0o(this.OooOo, c2164n7.OooOo);
        zArr[0] = zArr[0] | OooO0o(this.OooOo0O, c2164n7.OooOo0O);
        boolean z2 = zOooO0o | zOooO0o2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | OooO0o(this.OooOoO0, c2164n7.OooOoO0);
        zArr[4] = OooO0o(this.OooOoO, c2164n7.OooOoO) | zArr[4];
    }

    public void OooOO0(double[] dArr, int[] iArr) {
        float[] fArr = {this.OooOo0O, this.OooOo0o, this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public void OooOO0O(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.OooOoO0;
        float f2 = this.OooOoO;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        fArr[i] = f;
        fArr[i + 1] = f2;
    }

    public void OooOO0o(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.OooOo0o;
        float fCos = this.OooOo;
        float f = this.OooOoO0;
        float f2 = this.OooOoO;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        Z6 z6 = this.Oooo000;
        if (z6 != null) {
            float[] fArr2 = new float[2];
            z6.OooOOO0(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d3 * Math.cos(d4))) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public void OooOOO(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.OooOo0o;
        float fCos = this.OooOo;
        float f = this.OooOoO0;
        float f2 = this.OooOoO;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        Z6 z6 = this.Oooo000;
        if (z6 != null) {
            float[] fArr2 = new float[2];
            z6.OooOOO0(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d3 * Math.cos(d4))) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public void OooOOO0(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f = this.OooOo0o;
        float f2 = this.OooOo;
        float f3 = this.OooOoO0;
        float f4 = this.OooOoO;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f9 = (float) dArr[i];
            float f10 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f = f9;
                f5 = f10;
            } else if (i2 == 2) {
                f2 = f9;
                f7 = f10;
            } else if (i2 == 3) {
                f3 = f9;
                f6 = f10;
            } else if (i2 == 4) {
                f4 = f9;
                f8 = f10;
            }
        }
        float f11 = 2.0f;
        float f12 = (f6 / 2.0f) + f5;
        float fCos = (f8 / 2.0f) + f7;
        Z6 z6 = this.Oooo000;
        if (z6 != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            z6.OooOOO0(d, fArr3, fArr4);
            float f13 = fArr3[0];
            float f14 = fArr3[1];
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            double d2 = f;
            double d3 = f2;
            float fSin = (float) ((((double) f13) + (Math.sin(d3) * d2)) - ((double) (f3 / 2.0f)));
            float fCos2 = (float) ((((double) f14) - (d2 * Math.cos(d3))) - ((double) (f4 / 2.0f)));
            double d4 = f5;
            double d5 = f7;
            float fSin2 = (float) (((double) f15) + (Math.sin(d3) * d4) + (Math.cos(d3) * d5));
            fCos = (float) ((((double) f16) - (d4 * Math.cos(d3))) + (Math.sin(d3) * d5));
            f12 = fSin2;
            f = fSin;
            f2 = fCos2;
            f11 = 2.0f;
        }
        fArr[0] = f + (f3 / f11) + 0.0f;
        fArr[1] = f2 + (f4 / f11) + 0.0f;
        fArr2[0] = f12;
        fArr2[1] = fCos;
    }

    public int OooOOOO(String str, double[] dArr, int i) {
        androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.Oooo00O.get(str);
        int i2 = 0;
        if (oooO0O0 == null) {
            return 0;
        }
        if (oooO0O0.OooOOOo() == 1) {
            dArr[i] = oooO0O0.OooOO0O();
            return 1;
        }
        int iOooOOOo = oooO0O0.OooOOOo();
        float[] fArr = new float[iOooOOOo];
        oooO0O0.OooOO0o(fArr);
        while (i2 < iOooOOOo) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iOooOOOo;
    }

    public int OooOOOo(String str) {
        androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.Oooo00O.get(str);
        if (oooO0O0 == null) {
            return 0;
        }
        return oooO0O0.OooOOOo();
    }

    public boolean OooOOo(String str) {
        return this.Oooo00O.containsKey(str);
    }

    public void OooOOo0(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.OooOo0o;
        float fCos = this.OooOo;
        float f2 = this.OooOoO0;
        float f3 = this.OooOoO;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f4 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f4;
            } else if (i3 == 2) {
                fCos = f4;
            } else if (i3 == 3) {
                f2 = f4;
            } else if (i3 == 4) {
                f3 = f4;
            }
        }
        Z6 z6 = this.Oooo000;
        if (z6 != null) {
            float fOooOOO = z6.OooOOO();
            float fOooOOOO = this.Oooo000.OooOOOO();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((((double) fOooOOO) + (Math.sin(d2) * d)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) fOooOOOO) - (d * Math.cos(d2))) - ((double) (f3 / 2.0f)));
            f = fSin;
        }
        float f5 = f2 + f;
        float f6 = f3 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = fCos + 0.0f;
        fArr[i + 2] = f5 + 0.0f;
        fArr[i + 3] = fCos + 0.0f;
        fArr[i + 4] = f5 + 0.0f;
        fArr[i + 5] = f6 + 0.0f;
        fArr[i + 6] = f + 0.0f;
        fArr[i + 7] = f6 + 0.0f;
    }

    public void OooOOoo(C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        float f = c4919ooooooOO.OooO00o / 100.0f;
        this.OooOo0 = f;
        this.OooOo00 = c4919ooooooOO.Oooo00o;
        float f2 = Float.isNaN(c4919ooooooOO.Oooo0) ? f : c4919ooooooOO.Oooo0;
        float f3 = Float.isNaN(c4919ooooooOO.Oooo0O0) ? f : c4919ooooooOO.Oooo0O0;
        float f4 = c2164n8.OooOoO0;
        float f5 = c2164n7.OooOoO0;
        float f6 = f4 - f5;
        float f7 = c2164n8.OooOoO;
        float f8 = c2164n7.OooOoO;
        float f9 = f7 - f8;
        this.OooOo0O = this.OooOo0;
        float f10 = c2164n7.OooOo0o;
        float f11 = (f5 / 2.0f) + f10;
        float f12 = c2164n7.OooOo;
        float f13 = f12 + (f8 / 2.0f);
        float f14 = c2164n8.OooOo0o + (f4 / 2.0f);
        float f15 = c2164n8.OooOo + (f7 / 2.0f);
        if (f11 > f14) {
            f11 = f14;
            f14 = f11;
        }
        if (f13 <= f15) {
            f13 = f15;
            f15 = f13;
        }
        float f16 = f14 - f11;
        float f17 = f13 - f15;
        float f18 = f6 * f2;
        float f19 = f18 / 2.0f;
        this.OooOo0o = (int) ((f10 + (f16 * f)) - f19);
        float f20 = f9 * f3;
        float f21 = f20 / 2.0f;
        this.OooOo = (int) ((f12 + (f17 * f)) - f21);
        this.OooOoO0 = (int) (f5 + f18);
        this.OooOoO = (int) (f8 + f20);
        float f22 = Float.isNaN(c4919ooooooOO.Oooo0OO) ? f : c4919ooooooOO.Oooo0OO;
        float f23 = Float.isNaN(c4919ooooooOO.Oooo0oO) ? 0.0f : c4919ooooooOO.Oooo0oO;
        if (!Float.isNaN(c4919ooooooOO.Oooo0o0)) {
            f = c4919ooooooOO.Oooo0o0;
        }
        float f24 = Float.isNaN(c4919ooooooOO.Oooo0o) ? 0.0f : c4919ooooooOO.Oooo0o;
        this.Oooo00o = 0;
        this.OooOo0o = (int) (((c2164n7.OooOo0o + (f22 * f16)) + (f24 * f17)) - f19);
        this.OooOo = (int) (((c2164n7.OooOo + (f16 * f23)) + (f17 * f)) - f21);
        this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
        this.OooOoo = c4919ooooooOO.Oooo00O;
    }

    public void OooOo(float f, float f2, float f3, float f4) {
        this.OooOo0o = f;
        this.OooOo = f2;
        this.OooOoO0 = f3;
        this.OooOoO = f4;
    }

    public void OooOo0(C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        float f = c4919ooooooOO.OooO00o / 100.0f;
        this.OooOo0 = f;
        this.OooOo00 = c4919ooooooOO.Oooo00o;
        float f2 = Float.isNaN(c4919ooooooOO.Oooo0) ? f : c4919ooooooOO.Oooo0;
        float f3 = Float.isNaN(c4919ooooooOO.Oooo0O0) ? f : c4919ooooooOO.Oooo0O0;
        float f4 = c2164n8.OooOoO0 - c2164n7.OooOoO0;
        float f5 = c2164n8.OooOoO - c2164n7.OooOoO;
        this.OooOo0O = this.OooOo0;
        if (!Float.isNaN(c4919ooooooOO.Oooo0OO)) {
            f = c4919ooooooOO.Oooo0OO;
        }
        float f6 = c2164n7.OooOo0o;
        float f7 = c2164n7.OooOoO0;
        float f8 = c2164n7.OooOo;
        float f9 = c2164n7.OooOoO;
        float f10 = (c2164n8.OooOo0o + (c2164n8.OooOoO0 / 2.0f)) - ((f7 / 2.0f) + f6);
        float f11 = (c2164n8.OooOo + (c2164n8.OooOoO / 2.0f)) - ((f9 / 2.0f) + f8);
        float f12 = f10 * f;
        float f13 = f4 * f2;
        float f14 = f13 / 2.0f;
        this.OooOo0o = (int) ((f6 + f12) - f14);
        float f15 = f * f11;
        float f16 = f5 * f3;
        float f17 = f16 / 2.0f;
        this.OooOo = (int) ((f8 + f15) - f17);
        this.OooOoO0 = (int) (f7 + f13);
        this.OooOoO = (int) (f9 + f16);
        float f18 = Float.isNaN(c4919ooooooOO.Oooo0o0) ? 0.0f : c4919ooooooOO.Oooo0o0;
        this.Oooo00o = 1;
        float f19 = (int) ((c2164n7.OooOo0o + f12) - f14);
        float f20 = (int) ((c2164n7.OooOo + f15) - f17);
        this.OooOo0o = f19 + ((-f11) * f18);
        this.OooOo = f20 + (f10 * f18);
        this.OooOooO = this.OooOooO;
        this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
        this.OooOoo = c4919ooooooOO.Oooo00O;
    }

    public void OooOo00(C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        float f = c4919ooooooOO.OooO00o / 100.0f;
        this.OooOo0 = f;
        this.OooOo00 = c4919ooooooOO.Oooo00o;
        float f2 = Float.isNaN(c4919ooooooOO.Oooo0) ? f : c4919ooooooOO.Oooo0;
        float f3 = Float.isNaN(c4919ooooooOO.Oooo0O0) ? f : c4919ooooooOO.Oooo0O0;
        float f4 = c2164n8.OooOoO0;
        float f5 = c2164n7.OooOoO0;
        float f6 = c2164n8.OooOoO;
        float f7 = c2164n7.OooOoO;
        this.OooOo0O = this.OooOo0;
        float f8 = c2164n7.OooOo0o;
        float f9 = c2164n7.OooOo;
        float f10 = (c2164n8.OooOo0o + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (c2164n8.OooOo + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.OooOo0o = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.OooOo = (int) ((f9 + (f11 * f)) - f15);
        this.OooOoO0 = (int) (f5 + f12);
        this.OooOoO = (int) (f7 + f14);
        float f16 = Float.isNaN(c4919ooooooOO.Oooo0OO) ? f : c4919ooooooOO.Oooo0OO;
        float f17 = Float.isNaN(c4919ooooooOO.Oooo0oO) ? 0.0f : c4919ooooooOO.Oooo0oO;
        if (!Float.isNaN(c4919ooooooOO.Oooo0o0)) {
            f = c4919ooooooOO.Oooo0o0;
        }
        float f18 = Float.isNaN(c4919ooooooOO.Oooo0o) ? 0.0f : c4919ooooooOO.Oooo0o;
        this.Oooo00o = 0;
        this.OooOo0o = (int) (((c2164n7.OooOo0o + (f16 * f10)) + (f18 * f11)) - f13);
        this.OooOo = (int) (((c2164n7.OooOo + (f10 * f17)) + (f11 * f)) - f15);
        this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
        this.OooOoo = c4919ooooooOO.Oooo00O;
    }

    public void OooOo0O(int i, int i2, C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        float fMin;
        float f;
        float f2 = c4919ooooooOO.OooO00o / 100.0f;
        this.OooOo0 = f2;
        this.OooOo00 = c4919ooooooOO.Oooo00o;
        this.Oooo00o = c4919ooooooOO.Oooo0oo;
        float f3 = Float.isNaN(c4919ooooooOO.Oooo0) ? f2 : c4919ooooooOO.Oooo0;
        float f4 = Float.isNaN(c4919ooooooOO.Oooo0O0) ? f2 : c4919ooooooOO.Oooo0O0;
        float f5 = c2164n8.OooOoO0;
        float f6 = c2164n7.OooOoO0;
        float f7 = c2164n8.OooOoO;
        float f8 = c2164n7.OooOoO;
        this.OooOo0O = this.OooOo0;
        this.OooOoO0 = (int) (f6 + ((f5 - f6) * f3));
        this.OooOoO = (int) (f8 + ((f7 - f8) * f4));
        if (c4919ooooooOO.Oooo0oo == 2) {
            if (Float.isNaN(c4919ooooooOO.Oooo0OO)) {
                float f9 = c2164n8.OooOo0o;
                float f10 = c2164n7.OooOo0o;
                fMin = ((f9 - f10) * f2) + f10;
            } else {
                fMin = Math.min(f4, f3) * c4919ooooooOO.Oooo0OO;
            }
            this.OooOo0o = fMin;
            if (!Float.isNaN(c4919ooooooOO.Oooo0o0)) {
                f = c4919ooooooOO.Oooo0o0;
            }
            this.OooOo = f;
            this.OooOooO = c2164n7.OooOooO;
            this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
            this.OooOoo = c4919ooooooOO.Oooo00O;
        }
        float f11 = Float.isNaN(c4919ooooooOO.Oooo0OO) ? f2 : c4919ooooooOO.Oooo0OO;
        float f12 = c2164n8.OooOo0o;
        float f13 = c2164n7.OooOo0o;
        this.OooOo0o = (f11 * (f12 - f13)) + f13;
        if (!Float.isNaN(c4919ooooooOO.Oooo0o0)) {
            f2 = c4919ooooooOO.Oooo0o0;
        }
        float f14 = c2164n8.OooOo;
        float f15 = c2164n7.OooOo;
        f = (f2 * (f14 - f15)) + f15;
        this.OooOo = f;
        this.OooOooO = c2164n7.OooOooO;
        this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
        this.OooOoo = c4919ooooooOO.Oooo00O;
    }

    public void OooOo0o(int i, int i2, C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        float f = c4919ooooooOO.OooO00o / 100.0f;
        this.OooOo0 = f;
        this.OooOo00 = c4919ooooooOO.Oooo00o;
        float f2 = Float.isNaN(c4919ooooooOO.Oooo0) ? f : c4919ooooooOO.Oooo0;
        float f3 = Float.isNaN(c4919ooooooOO.Oooo0O0) ? f : c4919ooooooOO.Oooo0O0;
        float f4 = c2164n8.OooOoO0;
        float f5 = c2164n7.OooOoO0;
        float f6 = c2164n8.OooOoO;
        float f7 = c2164n7.OooOoO;
        this.OooOo0O = this.OooOo0;
        float f8 = c2164n7.OooOo0o;
        float f9 = c2164n7.OooOo;
        float f10 = c2164n8.OooOo0o + (f4 / 2.0f);
        float f11 = c2164n8.OooOo + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.OooOo0o = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.OooOo = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.OooOoO0 = (int) (f5 + f12);
        this.OooOoO = (int) (f7 + f13);
        this.Oooo00o = 2;
        if (!Float.isNaN(c4919ooooooOO.Oooo0OO)) {
            this.OooOo0o = (int) (c4919ooooooOO.Oooo0OO * (i - ((int) this.OooOoO0)));
        }
        if (!Float.isNaN(c4919ooooooOO.Oooo0o0)) {
            this.OooOo = (int) (c4919ooooooOO.Oooo0o0 * (i2 - ((int) this.OooOoO)));
        }
        this.OooOooO = this.OooOooO;
        this.OooOOoo = C3699oOOoO.OooO0OO(c4919ooooooOO.Oooo000);
        this.OooOoo = c4919ooooooOO.Oooo00O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooOoO(float f, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z) {
        float f2;
        float f3;
        float f4 = this.OooOo0o;
        float f5 = this.OooOo;
        float f6 = this.OooOoO0;
        float f7 = this.OooOoO;
        if (iArr.length != 0 && this.Oooo0O0.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.Oooo0O0 = new double[i];
            this.Oooo0OO = new double[i];
        }
        Arrays.fill(this.Oooo0O0, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.Oooo0O0;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.Oooo0OO[i3] = dArr2[i2];
        }
        float f8 = Float.NaN;
        int i4 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (true) {
            double[] dArr5 = this.Oooo0O0;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f3 = f8;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.Oooo0O0[i4])) {
                    d = this.Oooo0O0[i4] + d;
                }
                f3 = f8;
                float f13 = (float) d;
                float f14 = (float) this.Oooo0OO[i4];
                if (i4 == 1) {
                    f8 = f3;
                    f9 = f14;
                    f4 = f13;
                } else if (i4 == 2) {
                    f8 = f3;
                    f10 = f14;
                    f5 = f13;
                } else if (i4 == 3) {
                    f8 = f3;
                    f11 = f14;
                    f6 = f13;
                } else if (i4 == 4) {
                    f8 = f3;
                    f12 = f14;
                    f7 = f13;
                } else if (i4 == 5) {
                    f8 = f13;
                }
                i4++;
            }
            f8 = f3;
            i4++;
        }
        float f15 = f8;
        Z6 z6 = this.Oooo000;
        if (z6 != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            z6.OooOOO0(f, fArr, fArr2);
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr2[0];
            float f19 = fArr2[1];
            double d2 = f4;
            double d3 = f5;
            float fSin = (float) ((((double) f16) + (Math.sin(d3) * d2)) - ((double) (f6 / 2.0f)));
            f2 = f7;
            float fCos = (float) ((((double) f17) - (Math.cos(d3) * d2)) - ((double) (f7 / 2.0f)));
            double d4 = f9;
            double d5 = f10;
            float fSin2 = (float) (((double) f18) + (Math.sin(d3) * d4) + (Math.cos(d3) * d2 * d5));
            float fCos2 = (float) ((((double) f19) - (d4 * Math.cos(d3))) + (d2 * Math.sin(d3) * d5));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f15)) {
                view.setRotation((float) (((double) f15) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f4 = fSin;
            f5 = fCos;
        } else {
            f2 = f7;
            if (!Float.isNaN(f15)) {
                view.setRotation(f15 + ((float) Math.toDegrees(Math.atan2(f10 + (f12 / 2.0f), f9 + (f11 / 2.0f)))) + 0.0f);
            }
        }
        if (view instanceof InterfaceC4045oo0000Oo) {
            ((InterfaceC4045oo0000Oo) view).OooO00o(f4, f5, f6 + f4, f5 + f2);
            return;
        }
        float f20 = f4 + 0.5f;
        int i5 = (int) f20;
        float f21 = f5 + 0.5f;
        int i6 = (int) f21;
        int i7 = (int) (f20 + f6);
        int i8 = (int) (f21 + f2);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight() || z) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }

    public void OooOoO0(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    public void OooOoOO(Z6 z6, C2164n7 c2164n7) {
        double d = ((this.OooOo0o + (this.OooOoO0 / 2.0f)) - c2164n7.OooOo0o) - (c2164n7.OooOoO0 / 2.0f);
        double d2 = ((this.OooOo + (this.OooOoO / 2.0f)) - c2164n7.OooOo) - (c2164n7.OooOoO / 2.0f);
        this.Oooo000 = z6;
        this.OooOo0o = (float) Math.hypot(d2, d);
        this.OooOo = (float) (Float.isNaN(this.OooOooo) ? Math.atan2(d2, d) + 1.5707963267948966d : Math.toRadians(this.OooOooo));
    }

    public C2164n7(int i, int i2, C4919ooooooOO c4919ooooooOO, C2164n7 c2164n7, C2164n7 c2164n8) {
        int i3 = AbstractC4893ooooOoo.OooO0o;
        this.OooOoo = i3;
        this.OooOooO = i3;
        this.OooOooo = Float.NaN;
        this.Oooo000 = null;
        this.Oooo00O = new LinkedHashMap<>();
        this.Oooo00o = 0;
        this.Oooo0O0 = new double[18];
        this.Oooo0OO = new double[18];
        if (c2164n7.OooOooO != AbstractC4893ooooOoo.OooO0o) {
            OooOo0O(i, i2, c4919ooooooOO, c2164n7, c2164n8);
            return;
        }
        int i4 = c4919ooooooOO.Oooo0oo;
        if (i4 == 1) {
            OooOo0(c4919ooooooOO, c2164n7, c2164n8);
            return;
        }
        if (i4 == 2) {
            OooOo0o(i, i2, c4919ooooooOO, c2164n7, c2164n8);
        } else if (i4 != 3) {
            OooOo00(c4919ooooooOO, c2164n7, c2164n8);
        } else {
            OooOOoo(c4919ooooooOO, c2164n7, c2164n8);
        }
    }
}
