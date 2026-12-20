package com.ninja.engine;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.o7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3134o7 implements Comparable<C3134o7> {
    public static final int Oooo = 0;
    public static final String Oooo0o = "MotionPaths";
    public static final boolean Oooo0oO = false;
    public static final boolean Oooo0oo = false;
    public static final int OoooO = 4;
    public static final int OoooO0 = 2;
    public static final int OoooO00 = 1;
    public static final int OoooO0O = 3;
    public static final int OoooOO0 = 5;
    public static final int OoooOOO = 0;
    public static final int OoooOOo = 2;
    public static String[] OoooOo0 = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final int o000oOoO = 1;
    public String OooOOoo;
    public float OooOo;
    public int OooOo0;
    public C3699oOOoO OooOo00;
    public float OooOo0O;
    public float OooOo0o;
    public float OooOoO;
    public float OooOoO0;
    public float OooOoOO;
    public float OooOoo;
    public float OooOoo0;
    public int OooOooO;
    public String OooOooo;
    public int Oooo0;
    public float Oooo000;
    public U6 Oooo00O;
    public HashMap<String, C3392oO0oO00o> Oooo00o;
    public int Oooo0O0;
    public double[] Oooo0OO;
    public double[] Oooo0o0;

    public C3134o7() {
        this.OooOo0 = 0;
        this.OooOoo0 = Float.NaN;
        this.OooOoo = Float.NaN;
        this.OooOooO = -1;
        this.OooOooo = null;
        this.Oooo000 = Float.NaN;
        this.Oooo00O = null;
        this.Oooo00o = new HashMap<>();
        this.Oooo0 = 0;
        this.Oooo0OO = new double[18];
        this.Oooo0o0 = new double[18];
    }

    public static float OooOoOO(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    public static float OooOoo0(float f, float f2, float f3, float f4, float f5, float f6) {
        return ((f5 - f3) * f) + ((f6 - f4) * f2) + f4;
    }

    public void OooO0OO(C5393w7 c5393w7) {
        C3243oO00oOO0 c3243oO00oOO0;
        this.OooOo00 = C3699oOOoO.OooO0OO(c5393w7.OooO.OooO0OO);
        C5393w7.OooO00o oooO00o = c5393w7.OooO;
        this.OooOooO = oooO00o.OooO0Oo;
        this.OooOooo = oooO00o.OooO00o;
        this.OooOoo0 = oooO00o.OooO0oo;
        this.OooOo0 = oooO00o.OooO0o0;
        this.Oooo0O0 = oooO00o.OooO0O0;
        this.OooOoo = c5393w7.OooOO0.OooO0Oo;
        CI ci = c5393w7.OooO0oo;
        if (ci != null && (c3243oO00oOO0 = ci.OooO00o) != null) {
            this.Oooo000 = c3243oO00oOO0.Oooo0OO;
        }
        for (String str : c5393w7.OooOO0()) {
            C3392oO0oO00o c3392oO0oO00oOooO = c5393w7.OooO(str);
            if (c3392oO0oO00oOooO != null && c3392oO0oO00oOooO.OooOOo0()) {
                this.Oooo00o.put(str, c3392oO0oO00oOooO);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public int compareTo(C3134o7 c3134o7) {
        return Float.compare(this.OooOo0o, c3134o7.OooOo0o);
    }

    public final boolean OooO0o(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public void OooO0o0(U6 u6) {
        u6.Oooo00O(this.OooOoo);
    }

    public void OooO0oo(C3134o7 c3134o7, boolean[] zArr, String[] strArr, boolean z) {
        boolean zOooO0o = OooO0o(this.OooOo, c3134o7.OooOo);
        boolean zOooO0o2 = OooO0o(this.OooOoO0, c3134o7.OooOoO0);
        zArr[0] = zArr[0] | OooO0o(this.OooOo0o, c3134o7.OooOo0o);
        zArr[1] = zArr[1] | (zOooO0o || zOooO0o2 || z);
        zArr[2] = zArr[2] | (zOooO0o || zOooO0o2 || z);
        zArr[3] = zArr[3] | OooO0o(this.OooOoO, c3134o7.OooOoO);
        zArr[4] = OooO0o(this.OooOoOO, c3134o7.OooOoOO) | zArr[4];
    }

    public void OooOO0(double[] dArr, int[] iArr) {
        float[] fArr = {this.OooOo0o, this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public void OooOO0O(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.OooOoO;
        float f2 = this.OooOoOO;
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
        float fSin = this.OooOo;
        float fCos = this.OooOoO0;
        float f = this.OooOoO;
        float f2 = this.OooOoOO;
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
        U6 u6 = this.Oooo00O;
        if (u6 != null) {
            float[] fArr2 = new float[2];
            u6.OooOOo(d, fArr2, new float[2]);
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
        float fSin = this.OooOo;
        float fCos = this.OooOoO0;
        float f = this.OooOoO;
        float f2 = this.OooOoOO;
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
        U6 u6 = this.Oooo00O;
        if (u6 != null) {
            float[] fArr2 = new float[2];
            u6.OooOOo(d, fArr2, new float[2]);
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
        float f = this.OooOo;
        float f2 = this.OooOoO0;
        float f3 = this.OooOoO;
        float f4 = this.OooOoOO;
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
        U6 u6 = this.Oooo00O;
        if (u6 != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            u6.OooOOo(d, fArr3, fArr4);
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
        C3392oO0oO00o c3392oO0oO00o = this.Oooo00o.get(str);
        int i2 = 0;
        if (c3392oO0oO00o == null) {
            return 0;
        }
        if (c3392oO0oO00o.OooOOo() == 1) {
            dArr[i] = c3392oO0oO00o.OooOOO();
            return 1;
        }
        int iOooOOo = c3392oO0oO00o.OooOOo();
        float[] fArr = new float[iOooOOo];
        c3392oO0oO00o.OooOOOO(fArr);
        while (i2 < iOooOOo) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iOooOOo;
    }

    public int OooOOOo(String str) {
        C3392oO0oO00o c3392oO0oO00o = this.Oooo00o.get(str);
        if (c3392oO0oO00o == null) {
            return 0;
        }
        return c3392oO0oO00o.OooOOo();
    }

    public boolean OooOOo(String str) {
        return this.Oooo00o.containsKey(str);
    }

    public void OooOOo0(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.OooOo;
        float fCos = this.OooOoO0;
        float f2 = this.OooOoO;
        float f3 = this.OooOoOO;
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
        U6 u6 = this.Oooo00O;
        if (u6 != null) {
            float fOooOOoo = u6.OooOOoo();
            float fOooOo00 = this.Oooo00O.OooOo00();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((((double) fOooOOoo) + (Math.sin(d2) * d)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) fOooOo00) - (d * Math.cos(d2))) - ((double) (f3 / 2.0f)));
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

    public void OooOOoo(C1797i7 c1797i7, C3134o7 c3134o7, C3134o7 c3134o8) {
        float f = c1797i7.OooO0oo / 100.0f;
        this.OooOo0O = f;
        this.OooOo0 = c1797i7.OooOoo0;
        float f2 = Float.isNaN(c1797i7.OooOoo) ? f : c1797i7.OooOoo;
        float f3 = Float.isNaN(c1797i7.OooOooO) ? f : c1797i7.OooOooO;
        float f4 = c3134o8.OooOoO;
        float f5 = c3134o7.OooOoO;
        float f6 = c3134o8.OooOoOO;
        float f7 = c3134o7.OooOoOO;
        this.OooOo0o = this.OooOo0O;
        float f8 = c3134o7.OooOo;
        float f9 = c3134o7.OooOoO0;
        float f10 = (c3134o8.OooOo + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (c3134o8.OooOoO0 + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.OooOo = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.OooOoO0 = (int) ((f9 + (f11 * f)) - f15);
        this.OooOoO = (int) (f5 + f12);
        this.OooOoOO = (int) (f7 + f14);
        float f16 = Float.isNaN(c1797i7.OooOooo) ? f : c1797i7.OooOooo;
        float f17 = Float.isNaN(c1797i7.Oooo00o) ? 0.0f : c1797i7.Oooo00o;
        if (!Float.isNaN(c1797i7.Oooo000)) {
            f = c1797i7.Oooo000;
        }
        float f18 = Float.isNaN(c1797i7.Oooo00O) ? 0.0f : c1797i7.Oooo00O;
        this.Oooo0 = 0;
        this.OooOo = (int) (((c3134o7.OooOo + (f16 * f10)) + (f18 * f11)) - f13);
        this.OooOoO0 = (int) (((c3134o7.OooOoO0 + (f10 * f17)) + (f11 * f)) - f15);
        this.OooOo00 = C3699oOOoO.OooO0OO(c1797i7.OooOoO);
        this.OooOooO = c1797i7.OooOoOO;
    }

    public void OooOo(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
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

    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    public void OooOo0(int i, int i2, C1797i7 c1797i7, C3134o7 c3134o7, C3134o7 c3134o8) {
        float f;
        float fMin;
        float f2 = c1797i7.OooO0oo / 100.0f;
        this.OooOo0O = f2;
        this.OooOo0 = c1797i7.OooOoo0;
        this.Oooo0 = c1797i7.Oooo0;
        float f3 = Float.isNaN(c1797i7.OooOoo) ? f2 : c1797i7.OooOoo;
        float f4 = Float.isNaN(c1797i7.OooOooO) ? f2 : c1797i7.OooOooO;
        float f5 = c3134o8.OooOoO;
        float f6 = c3134o7.OooOoO;
        float f7 = c3134o8.OooOoOO;
        float f8 = c3134o7.OooOoOO;
        this.OooOo0o = this.OooOo0O;
        this.OooOoO = (int) (f6 + ((f5 - f6) * f3));
        this.OooOoOO = (int) (f8 + ((f7 - f8) * f4));
        int i3 = c1797i7.Oooo0;
        if (i3 != 1) {
            if (i3 != 2) {
                float f9 = Float.isNaN(c1797i7.OooOooo) ? f2 : c1797i7.OooOooo;
                float f10 = c3134o8.OooOo;
                float f11 = c3134o7.OooOo;
                this.OooOo = (f9 * (f10 - f11)) + f11;
                if (!Float.isNaN(c1797i7.Oooo000)) {
                    f2 = c1797i7.Oooo000;
                }
            } else {
                if (Float.isNaN(c1797i7.OooOooo)) {
                    float f12 = c3134o8.OooOo;
                    float f13 = c3134o7.OooOo;
                    fMin = ((f12 - f13) * f2) + f13;
                } else {
                    fMin = Math.min(f4, f3) * c1797i7.OooOooo;
                }
                this.OooOo = fMin;
                if (!Float.isNaN(c1797i7.Oooo000)) {
                    f = c1797i7.Oooo000;
                }
            }
            float f14 = c3134o8.OooOoO0;
            float f15 = c3134o7.OooOoO0;
            f = (f2 * (f14 - f15)) + f15;
        } else {
            float f16 = Float.isNaN(c1797i7.OooOooo) ? f2 : c1797i7.OooOooo;
            float f17 = c3134o8.OooOo;
            float f18 = c3134o7.OooOo;
            this.OooOo = (f16 * (f17 - f18)) + f18;
            if (!Float.isNaN(c1797i7.Oooo000)) {
                f2 = c1797i7.Oooo000;
            }
            float f19 = c3134o8.OooOoO0;
            float f110 = c3134o7.OooOoO0;
            f = (f2 * (f19 - f110)) + f110;
        }
        this.OooOoO0 = f;
        this.OooOooo = c3134o7.OooOooo;
        this.OooOo00 = C3699oOOoO.OooO0OO(c1797i7.OooOoO);
        this.OooOooO = c1797i7.OooOoOO;
    }

    public void OooOo00(C1797i7 c1797i7, C3134o7 c3134o7, C3134o7 c3134o8) {
        float f = c1797i7.OooO0oo / 100.0f;
        this.OooOo0O = f;
        this.OooOo0 = c1797i7.OooOoo0;
        float f2 = Float.isNaN(c1797i7.OooOoo) ? f : c1797i7.OooOoo;
        float f3 = Float.isNaN(c1797i7.OooOooO) ? f : c1797i7.OooOooO;
        float f4 = c3134o8.OooOoO - c3134o7.OooOoO;
        float f5 = c3134o8.OooOoOO - c3134o7.OooOoOO;
        this.OooOo0o = this.OooOo0O;
        if (!Float.isNaN(c1797i7.OooOooo)) {
            f = c1797i7.OooOooo;
        }
        float f6 = c3134o7.OooOo;
        float f7 = c3134o7.OooOoO;
        float f8 = c3134o7.OooOoO0;
        float f9 = c3134o7.OooOoOO;
        float f10 = (c3134o8.OooOo + (c3134o8.OooOoO / 2.0f)) - ((f7 / 2.0f) + f6);
        float f11 = (c3134o8.OooOoO0 + (c3134o8.OooOoOO / 2.0f)) - ((f9 / 2.0f) + f8);
        float f12 = f10 * f;
        float f13 = f4 * f2;
        float f14 = f13 / 2.0f;
        this.OooOo = (int) ((f6 + f12) - f14);
        float f15 = f * f11;
        float f16 = f5 * f3;
        float f17 = f16 / 2.0f;
        this.OooOoO0 = (int) ((f8 + f15) - f17);
        this.OooOoO = (int) (f7 + f13);
        this.OooOoOO = (int) (f9 + f16);
        float f18 = Float.isNaN(c1797i7.Oooo000) ? 0.0f : c1797i7.Oooo000;
        this.Oooo0 = 1;
        float f19 = (int) ((c3134o7.OooOo + f12) - f14);
        float f20 = (int) ((c3134o7.OooOoO0 + f15) - f17);
        this.OooOo = f19 + ((-f11) * f18);
        this.OooOoO0 = f20 + (f10 * f18);
        this.OooOooo = this.OooOooo;
        this.OooOo00 = C3699oOOoO.OooO0OO(c1797i7.OooOoO);
        this.OooOooO = c1797i7.OooOoOO;
    }

    public void OooOo0O(int i, int i2, C1797i7 c1797i7, C3134o7 c3134o7, C3134o7 c3134o8) {
        float f = c1797i7.OooO0oo / 100.0f;
        this.OooOo0O = f;
        this.OooOo0 = c1797i7.OooOoo0;
        float f2 = Float.isNaN(c1797i7.OooOoo) ? f : c1797i7.OooOoo;
        float f3 = Float.isNaN(c1797i7.OooOooO) ? f : c1797i7.OooOooO;
        float f4 = c3134o8.OooOoO;
        float f5 = c3134o7.OooOoO;
        float f6 = c3134o8.OooOoOO;
        float f7 = c3134o7.OooOoOO;
        this.OooOo0o = this.OooOo0O;
        float f8 = c3134o7.OooOo;
        float f9 = c3134o7.OooOoO0;
        float f10 = c3134o8.OooOo + (f4 / 2.0f);
        float f11 = c3134o8.OooOoO0 + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.OooOo = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.OooOoO0 = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.OooOoO = (int) (f5 + f12);
        this.OooOoOO = (int) (f7 + f13);
        this.Oooo0 = 2;
        if (!Float.isNaN(c1797i7.OooOooo)) {
            this.OooOo = (int) (c1797i7.OooOooo * (i - ((int) this.OooOoO)));
        }
        if (!Float.isNaN(c1797i7.Oooo000)) {
            this.OooOoO0 = (int) (c1797i7.Oooo000 * (i2 - ((int) this.OooOoOO)));
        }
        this.OooOooo = this.OooOooo;
        this.OooOo00 = C3699oOOoO.OooO0OO(c1797i7.OooOoO);
        this.OooOooO = c1797i7.OooOoOO;
    }

    public void OooOo0o(float f, float f2, float f3, float f4) {
        this.OooOo = f;
        this.OooOoO0 = f2;
        this.OooOoO = f3;
        this.OooOoOO = f4;
    }

    public void OooOoO(U6 u6, C3134o7 c3134o7) {
        double d = ((this.OooOo + (this.OooOoO / 2.0f)) - c3134o7.OooOo) - (c3134o7.OooOoO / 2.0f);
        double d2 = ((this.OooOoO0 + (this.OooOoOO / 2.0f)) - c3134o7.OooOoO0) - (c3134o7.OooOoOO / 2.0f);
        this.Oooo00O = u6;
        this.OooOo = (float) Math.hypot(d2, d);
        this.OooOoO0 = (float) (Float.isNaN(this.Oooo000) ? Math.atan2(d2, d) + 1.5707963267948966d : Math.toRadians(this.Oooo000));
    }

    public void OooOoO0(float f, C5393w7 c5393w7, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f2;
        float f3;
        float f4 = this.OooOo;
        float f5 = this.OooOoO0;
        float f6 = this.OooOoO;
        float f7 = this.OooOoOO;
        if (iArr.length != 0 && this.Oooo0OO.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.Oooo0OO = new double[i];
            this.Oooo0o0 = new double[i];
        }
        Arrays.fill(this.Oooo0OO, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.Oooo0OO;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.Oooo0o0[i3] = dArr2[i2];
        }
        float f8 = Float.NaN;
        int i4 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (true) {
            double[] dArr5 = this.Oooo0OO;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f3 = f8;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.Oooo0OO[i4])) {
                    d = this.Oooo0OO[i4] + d;
                }
                f3 = f8;
                float f13 = (float) d;
                float f14 = (float) this.Oooo0o0[i4];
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
        U6 u6 = this.Oooo00O;
        if (u6 != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            u6.OooOOo(f, fArr, fArr2);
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
                c5393w7.OoooO0((float) (((double) f15) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f4 = fSin;
            f5 = fCos;
        } else {
            f2 = f7;
            if (!Float.isNaN(f15)) {
                c5393w7.OoooO0(((float) (((double) f15) + Math.toDegrees(Math.atan2(f10 + (f12 / 2.0f), f9 + (f11 / 2.0f))))) + 0.0f);
            }
        }
        float f20 = f4 + 0.5f;
        float f21 = f5 + 0.5f;
        c5393w7.Oooo00O((int) f20, (int) f21, (int) (f20 + f6), (int) (f21 + f2));
    }

    public C3134o7(int i, int i2, C1797i7 c1797i7, C3134o7 c3134o7, C3134o7 c3134o8) {
        this.OooOo0 = 0;
        this.OooOoo0 = Float.NaN;
        this.OooOoo = Float.NaN;
        this.OooOooO = -1;
        this.OooOooo = null;
        this.Oooo000 = Float.NaN;
        this.Oooo00O = null;
        this.Oooo00o = new HashMap<>();
        this.Oooo0 = 0;
        this.Oooo0OO = new double[18];
        this.Oooo0o0 = new double[18];
        if (c3134o7.OooOooo != null) {
            OooOo0(i, i2, c1797i7, c3134o7, c3134o8);
            return;
        }
        int i3 = c1797i7.Oooo0;
        if (i3 == 1) {
            OooOo00(c1797i7, c3134o7, c3134o8);
        } else if (i3 != 2) {
            OooOOoo(c1797i7, c3134o7, c3134o8);
        } else {
            OooOo0O(i, i2, c1797i7, c3134o7, c3134o8);
        }
    }
}
