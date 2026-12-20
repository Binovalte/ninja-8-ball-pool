package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class U6 implements InterfaceC1967kC {
    public static final int OoooOO0 = 0;
    public static final int OoooOOO = 2;
    public static final int OoooOOo = 3;
    public static final int OoooOo0 = 4;
    public static final int OoooOoO = 5;
    public static final int OoooOoo = 0;
    public static final int Ooooo00 = 1;
    public static final int Ooooo0o = 2;
    public static final int OooooO0 = 3;
    public static final int OooooOO = 4;
    public static final int OooooOo = 5;
    public static final int Oooooo = 1;
    public static final int Oooooo0 = 6;
    public static final int OoooooO = 2;
    public static final String Ooooooo = "MotionController";
    public static final int o000oOoO = 1;
    public static final int o00O0O = 0;
    public static final int o00Oo0 = 1;
    public static final int o00Ooo = 2;
    public static final int o00o0O = 3;
    public static final int o00oO0O = -2;
    public static final int o00oO0o = -1;
    public static final int o00ooo = 4;
    public static final boolean o0OoOo0 = false;
    public static final int o0ooOO0 = -3;
    public static final int oo000o = 5;
    public static final boolean ooOO = false;
    public C5393w7 OooO;
    public String OooOO0;
    public String OooOO0O;
    public AbstractC3387oO0o0ooo OooOOo;
    public AbstractC3387oO0o0ooo[] OooOOo0;
    public int[] OooOo;
    public float OooOo0O;
    public float OooOo0o;
    public double[] OooOoO;
    public double[] OooOoO0;
    public String[] OooOoOO;
    public int[] OooOoo0;
    public HashMap<String, AbstractC0461Au> Oooo0;
    public HashMap<String, AbstractC5442wz> Oooo00o;
    public HashMap<String, AbstractC4910oooooOo0> Oooo0O0;
    public C1954k7[] Oooo0OO;
    public String[] OoooO;
    public U6 OoooO0O;
    public C1174Xk OooO0oo = new C1174Xk();
    public int OooOO0o = 0;
    public C3134o7 OooOOO0 = new C3134o7();
    public C3134o7 OooOOO = new C3134o7();
    public X6 OooOOOO = new X6();
    public X6 OooOOOo = new X6();
    public float OooOOoo = Float.NaN;
    public float OooOo00 = 0.0f;
    public float OooOo0 = 1.0f;
    public int OooOoo = 4;
    public float[] OooOooO = new float[4];
    public ArrayList<C3134o7> OooOooo = new ArrayList<>();
    public float[] Oooo000 = new float[1];
    public ArrayList<AbstractC1599f7> Oooo00O = new ArrayList<>();
    public int Oooo0o0 = -1;
    public int Oooo0o = -1;
    public C5393w7 Oooo0oO = null;
    public int Oooo0oo = -1;
    public float Oooo = Float.NaN;
    public InterfaceC3518oOO0o0Oo OoooO00 = null;
    public boolean OoooO0 = false;

    public class OooO00o implements InterfaceC3518oOO0o0Oo {
        public float OooO00o;
        public final /* synthetic */ C3699oOOoO OooO0O0;

        public OooO00o(C3699oOOoO c3699oOOoO) {
            this.OooO0O0 = c3699oOOoO;
        }

        @Override // com.ninja.engine.InterfaceC3518oOO0o0Oo
        public float OooO00o() {
            return (float) this.OooO0O0.OooO0O0(this.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC3518oOO0o0Oo
        public float getInterpolation(float f) {
            this.OooO00o = f;
            return (float) this.OooO0O0.OooO00o(f);
        }
    }

    public U6(C5393w7 c5393w7) {
        Oooooo0(c5393w7);
    }

    public static InterfaceC3518oOO0o0Oo OooOoOO(int i, String str, int i2) {
        if (i != -1) {
            return null;
        }
        return new OooO00o(C3699oOOoO.OooO0OO(str));
    }

    public int OooO(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrOooO0oo = this.OooOOo0[0].OooO0oo();
        if (iArr != null) {
            Iterator<C3134o7> it = this.OooOooo.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Oooo0;
                i++;
            }
        }
        int i2 = 0;
        for (double d : dArrOooO0oo) {
            this.OooOOo0[0].OooO0Oo(d, this.OooOoO0);
            this.OooOOO0.OooOO0O(this.OooOo, this.OooOoO0, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i == 509) {
            OoooOoo(i2);
            return true;
        }
        if (i != 610) {
            return i == 704;
        }
        this.Oooo0oo = i2;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (602 == i) {
            this.Oooo = f;
            return true;
        }
        if (600 != i) {
            return false;
        }
        this.OooOOoo = f;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (705 == i || 611 == i) {
            this.OoooO00 = OooOoOO(-1, str, 0);
            return true;
        }
        if (605 != i) {
            return false;
        }
        this.OooOOO0.OooOooo = str;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0Oo(int i, boolean z) {
        return false;
    }

    public void OooO0o(AbstractC1599f7 abstractC1599f7) {
        this.Oooo00O.add(abstractC1599f7);
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        return 0;
    }

    public void OooO0oO(ArrayList<AbstractC1599f7> arrayList) {
        this.Oooo00O.addAll(arrayList);
    }

    public void OooO0oo(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap<String, AbstractC0461Au> map = this.Oooo0;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, AbstractC0461Au> map2 = this.Oooo0;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, AbstractC4910oooooOo0> map3 = this.Oooo0O0;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, AbstractC4910oooooOo0> map4 = this.Oooo0O0;
        if (map4 != null) {
            map4.get("translationY");
        }
        for (int i2 = 0; i2 < i; i2++) {
            float fMin = i2 * f;
            float f2 = this.OooOo0;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.OooOo00;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double dOooO00o = fMin;
            C3699oOOoO c3699oOOoO = this.OooOOO0.OooOo00;
            float f5 = Float.NaN;
            for (C3134o7 c3134o7 : this.OooOooo) {
                C3699oOOoO c3699oOOoO2 = c3134o7.OooOo00;
                if (c3699oOOoO2 != null) {
                    float f6 = c3134o7.OooOo0O;
                    if (f6 < fMin) {
                        c3699oOOoO = c3699oOOoO2;
                        f3 = f6;
                    } else if (Float.isNaN(f5)) {
                        f5 = c3134o7.OooOo0O;
                    }
                }
            }
            if (c3699oOOoO != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                float f7 = f5 - f3;
                dOooO00o = (((float) c3699oOOoO.OooO00o((fMin - f3) / f7)) * f7) + f3;
            }
            this.OooOOo0[0].OooO0Oo(dOooO00o, this.OooOoO0);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOoO0;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(dOooO00o, dArr);
                }
            }
            this.OooOOO0.OooOO0O(this.OooOo, this.OooOoO0, fArr, i2 * 2);
        }
    }

    public int OooOO0(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrOooO0oo = this.OooOOo0[0].OooO0oo();
        if (iArr != null) {
            Iterator<C3134o7> it = this.OooOooo.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Oooo0;
                i++;
            }
        }
        if (iArr2 != null) {
            Iterator<C3134o7> it2 = this.OooOooo.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                iArr2[i2] = (int) (it2.next().OooOo0o * 100.0f);
                i2++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < dArrOooO0oo.length; i4++) {
            this.OooOOo0[0].OooO0Oo(dArrOooO0oo[i4], this.OooOoO0);
            this.OooOOO0.OooOO0o(dArrOooO0oo[i4], this.OooOo, this.OooOoO0, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    public void OooOO0O(float[] fArr, int i) {
        double dOooO00o;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap<String, AbstractC0461Au> map = this.Oooo0;
        AbstractC0461Au abstractC0461Au = map == null ? null : map.get("translationX");
        HashMap<String, AbstractC0461Au> map2 = this.Oooo0;
        AbstractC0461Au abstractC0461Au2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, AbstractC4910oooooOo0> map3 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo0 = map3 == null ? null : map3.get("translationX");
        HashMap<String, AbstractC4910oooooOo0> map4 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo1 = map4 != null ? map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.OooOo0;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.OooOo00;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d = f6;
            C3699oOOoO c3699oOOoO = this.OooOOO0.OooOo00;
            float f7 = Float.NaN;
            for (C3134o7 c3134o7 : this.OooOooo) {
                C3699oOOoO c3699oOOoO2 = c3134o7.OooOo00;
                double d2 = d;
                if (c3699oOOoO2 != null) {
                    float f8 = c3134o7.OooOo0O;
                    if (f8 < f6) {
                        f4 = f8;
                        c3699oOOoO = c3699oOOoO2;
                    } else if (Float.isNaN(f7)) {
                        f7 = c3134o7.OooOo0O;
                    }
                }
                d = d2;
            }
            double d3 = d;
            if (c3699oOOoO != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                float f9 = f7 - f4;
                dOooO00o = (((float) c3699oOOoO.OooO00o((f6 - f4) / f9)) * f9) + f4;
            } else {
                dOooO00o = d3;
            }
            this.OooOOo0[0].OooO0Oo(dOooO00o, this.OooOoO0);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOoO0;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(dOooO00o, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.OooOOO0.OooOO0o(dOooO00o, this.OooOo, this.OooOoO0, fArr, i3);
            if (abstractC4910oooooOo0 != null) {
                fArr[i3] = fArr[i3] + abstractC4910oooooOo0.OooO00o(f6);
            } else if (abstractC0461Au != null) {
                fArr[i3] = fArr[i3] + abstractC0461Au.OooO00o(f6);
            }
            if (abstractC4910oooooOo1 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + abstractC4910oooooOo1.OooO00o(f6);
            } else if (abstractC0461Au2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + abstractC0461Au2.OooO00o(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public void OooOO0o(float f, float[] fArr, int i) {
        this.OooOOo0[0].OooO0Oo(OooOOOO(f, null), this.OooOoO0);
        this.OooOOO0.OooOOo0(this.OooOo, this.OooOoO0, fArr, i);
    }

    public void OooOOO0(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOOo0[0].OooO0Oo(OooOOOO(i2 * f, null), this.OooOoO0);
            this.OooOOO0.OooOOo0(this.OooOo, this.OooOoO0, fArr, i2 * 8);
        }
    }

    public final float OooOOOO(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.OooOo0;
            if (f3 != 1.0d) {
                float f4 = this.OooOo00;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        C3699oOOoO c3699oOOoO = this.OooOOO0.OooOo00;
        float f5 = Float.NaN;
        for (C3134o7 c3134o7 : this.OooOooo) {
            C3699oOOoO c3699oOOoO2 = c3134o7.OooOo00;
            if (c3699oOOoO2 != null) {
                float f6 = c3134o7.OooOo0O;
                if (f6 < f) {
                    c3699oOOoO = c3699oOOoO2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = c3134o7.OooOo0O;
                }
            }
        }
        if (c3699oOOoO != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) c3699oOOoO.OooO00o(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) c3699oOOoO.OooO0O0(d);
            }
        }
        return f;
    }

    public String OooOOOo() {
        return this.OooOOO0.OooOooo;
    }

    public void OooOOo(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.OooOOo0[0].OooO0Oo(d, dArr);
        this.OooOOo0[0].OooO0oO(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.OooOOO0.OooOOO0(d, this.OooOo, dArr, fArr, dArr2, fArr2);
    }

    public int OooOOo0(String str, float[] fArr, int i) {
        AbstractC0461Au abstractC0461Au = this.Oooo0.get(str);
        if (abstractC0461Au == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = abstractC0461Au.OooO00o(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public float OooOOoo() {
        return this.OooOo0O;
    }

    public float OooOo() {
        return this.OooOOO.OooOoO;
    }

    public void OooOo0(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float fOooOOOO = OooOOOO(f, this.Oooo000);
        AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr = this.OooOOo0;
        int i = 0;
        if (abstractC3387oO0o0oooArr == null) {
            C3134o7 c3134o7 = this.OooOOO;
            float f4 = c3134o7.OooOo;
            C3134o7 c3134o8 = this.OooOOO0;
            float f5 = f4 - c3134o8.OooOo;
            float f6 = c3134o7.OooOoO0 - c3134o8.OooOoO0;
            float f7 = (c3134o7.OooOoO - c3134o8.OooOoO) + f5;
            float f8 = (c3134o7.OooOoOO - c3134o8.OooOoOO) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = fOooOOOO;
        abstractC3387oO0o0oooArr[0].OooO0oO(d, this.OooOoO);
        this.OooOOo0[0].OooO0Oo(d, this.OooOoO0);
        float f9 = this.Oooo000[0];
        while (true) {
            dArr = this.OooOoO;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
        if (abstractC3387oO0o0ooo == null) {
            this.OooOOO0.OooOo(f2, f3, fArr, this.OooOo, dArr, this.OooOoO0);
            return;
        }
        double[] dArr2 = this.OooOoO0;
        if (dArr2.length > 0) {
            abstractC3387oO0o0ooo.OooO0Oo(d, dArr2);
            this.OooOOo.OooO0oO(d, this.OooOoO);
            this.OooOOO0.OooOo(f2, f3, fArr, this.OooOo, this.OooOoO, this.OooOoO0);
        }
    }

    public float OooOo00() {
        return this.OooOo0o;
    }

    public int OooOo0O() {
        int iMax = this.OooOOO0.OooOo0;
        Iterator<C3134o7> it = this.OooOooo.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().OooOo0);
        }
        return Math.max(iMax, this.OooOOO.OooOo0);
    }

    public float OooOo0o() {
        return this.OooOOO.OooOoOO;
    }

    public float OooOoO() {
        return this.OooOOO.OooOoO0;
    }

    public float OooOoO0() {
        return this.OooOOO.OooOo;
    }

    public int OooOoo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (AbstractC1599f7 abstractC1599f7 : this.Oooo00O) {
            int i4 = abstractC1599f7.OooOO0O;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                iArr[i3 + 1] = i4;
                int i5 = abstractC1599f7.OooO0oo;
                iArr[i3 + 2] = i5;
                double d = i5 / 100.0f;
                this.OooOOo0[0].OooO0Oo(d, this.OooOoO0);
                this.OooOOO0.OooOO0o(d, this.OooOo, this.OooOoO0, fArr, 0);
                iArr[i3 + 3] = Float.floatToIntBits(fArr[0]);
                int i6 = i3 + 4;
                iArr[i6] = Float.floatToIntBits(fArr[1]);
                if (abstractC1599f7 instanceof C1797i7) {
                    C1797i7 c1797i7 = (C1797i7) abstractC1599f7;
                    iArr[i3 + 5] = c1797i7.Oooo0;
                    iArr[i3 + 6] = Float.floatToIntBits(c1797i7.OooOooo);
                    i6 = i3 + 7;
                    iArr[i6] = Float.floatToIntBits(c1797i7.Oooo000);
                }
                int i7 = i6 + 1;
                iArr[i3] = i7 - i3;
                i2++;
                i3 = i7;
            }
        }
        return i2;
    }

    public C3134o7 OooOoo0(int i) {
        return this.OooOooo.get(i);
    }

    public float OooOooO(int i, float f, float f2) {
        C3134o7 c3134o7 = this.OooOOO;
        float f3 = c3134o7.OooOo;
        C3134o7 c3134o8 = this.OooOOO0;
        float f4 = c3134o8.OooOo;
        float f5 = f3 - f4;
        float f6 = c3134o7.OooOoO0;
        float f7 = c3134o8.OooOoO0;
        float f8 = f6 - f7;
        float f9 = f4 + (c3134o8.OooOoO / 2.0f);
        float f10 = f7 + (c3134o8.OooOoOO / 2.0f);
        float fHypot = (float) Math.hypot(f5, f8);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f11 = f - f9;
        float f12 = f2 - f10;
        if (((float) Math.hypot(f11, f12)) == 0.0f) {
            return 0.0f;
        }
        float f13 = (f11 * f5) + (f12 * f8);
        if (i == 0) {
            return f13 / fHypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f13 * f13));
        }
        if (i == 2) {
            return f11 / f5;
        }
        if (i == 3) {
            return f12 / f5;
        }
        if (i == 4) {
            return f11 / f8;
        }
        if (i != 5) {
            return 0.0f;
        }
        return f12 / f8;
    }

    public int OooOooo(int[] iArr, float[] fArr) {
        int i = 0;
        int i2 = 0;
        for (AbstractC1599f7 abstractC1599f7 : this.Oooo00O) {
            int i3 = abstractC1599f7.OooO0oo;
            iArr[i] = (abstractC1599f7.OooOO0O * 1000) + i3;
            double d = i3 / 100.0f;
            this.OooOOo0[0].OooO0Oo(d, this.OooOoO0);
            this.OooOOO0.OooOO0o(d, this.OooOo, this.OooOoO0, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public C5393w7 Oooo() {
        return this.OooO;
    }

    public void Oooo0(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float fOooOOOO = OooOOOO(f, this.Oooo000);
        HashMap<String, AbstractC0461Au> map = this.Oooo0;
        AbstractC0461Au abstractC0461Au = map == null ? null : map.get("translationX");
        HashMap<String, AbstractC0461Au> map2 = this.Oooo0;
        AbstractC0461Au abstractC0461Au2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, AbstractC0461Au> map3 = this.Oooo0;
        AbstractC0461Au abstractC0461Au3 = map3 == null ? null : map3.get("rotationZ");
        HashMap<String, AbstractC0461Au> map4 = this.Oooo0;
        AbstractC0461Au abstractC0461Au4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, AbstractC0461Au> map5 = this.Oooo0;
        AbstractC0461Au abstractC0461Au5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, AbstractC4910oooooOo0> map6 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo0 = map6 == null ? null : map6.get("translationX");
        HashMap<String, AbstractC4910oooooOo0> map7 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo1 = map7 == null ? null : map7.get("translationY");
        HashMap<String, AbstractC4910oooooOo0> map8 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo2 = map8 == null ? null : map8.get("rotationZ");
        HashMap<String, AbstractC4910oooooOo0> map9 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo3 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, AbstractC4910oooooOo0> map10 = this.Oooo0O0;
        AbstractC4910oooooOo0 abstractC4910oooooOo4 = map10 != null ? map10.get("scaleY") : null;
        OF of = new OF();
        of.OooO0O0();
        of.OooO0Oo(abstractC0461Au3, fOooOOOO);
        of.OooO0oo(abstractC0461Au, abstractC0461Au2, fOooOOOO);
        of.OooO0o(abstractC0461Au4, abstractC0461Au5, fOooOOOO);
        of.OooO0OO(abstractC4910oooooOo2, fOooOOOO);
        of.OooO0oO(abstractC4910oooooOo0, abstractC4910oooooOo1, fOooOOOO);
        of.OooO0o0(abstractC4910oooooOo3, abstractC4910oooooOo4, fOooOOOO);
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
        if (abstractC3387oO0o0ooo != null) {
            double[] dArr = this.OooOoO0;
            if (dArr.length > 0) {
                double d = fOooOOOO;
                abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
                this.OooOOo.OooO0oO(d, this.OooOoO);
                this.OooOOO0.OooOo(f2, f3, fArr, this.OooOo, this.OooOoO, this.OooOoO0);
            }
            of.OooO00o(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.OooOOo0 == null) {
            C3134o7 c3134o7 = this.OooOOO;
            float f4 = c3134o7.OooOo;
            C3134o7 c3134o8 = this.OooOOO0;
            float f5 = f4 - c3134o8.OooOo;
            AbstractC4910oooooOo0 abstractC4910oooooOo5 = abstractC4910oooooOo4;
            float f6 = c3134o7.OooOoO0 - c3134o8.OooOoO0;
            AbstractC4910oooooOo0 abstractC4910oooooOo6 = abstractC4910oooooOo3;
            float f7 = (c3134o7.OooOoO - c3134o8.OooOoO) + f5;
            float f8 = (c3134o7.OooOoOO - c3134o8.OooOoOO) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            of.OooO0O0();
            of.OooO0Oo(abstractC0461Au3, fOooOOOO);
            of.OooO0oo(abstractC0461Au, abstractC0461Au2, fOooOOOO);
            of.OooO0o(abstractC0461Au4, abstractC0461Au5, fOooOOOO);
            of.OooO0OO(abstractC4910oooooOo2, fOooOOOO);
            of.OooO0oO(abstractC4910oooooOo0, abstractC4910oooooOo1, fOooOOOO);
            of.OooO0o0(abstractC4910oooooOo6, abstractC4910oooooOo5, fOooOOOO);
            of.OooO00o(f2, f3, i, i2, fArr);
            return;
        }
        double dOooOOOO = OooOOOO(fOooOOOO, this.Oooo000);
        this.OooOOo0[0].OooO0oO(dOooOOOO, this.OooOoO);
        this.OooOOo0[0].OooO0Oo(dOooOOOO, this.OooOoO0);
        float f9 = this.Oooo000[0];
        while (true) {
            double[] dArr2 = this.OooOoO;
            if (i3 >= dArr2.length) {
                this.OooOOO0.OooOo(f2, f3, fArr, this.OooOo, dArr2, this.OooOoO0);
                of.OooO00o(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    public float Oooo000() {
        return this.OooOOoo;
    }

    public double[] Oooo00O(double d) {
        this.OooOOo0[0].OooO0Oo(d, this.OooOoO0);
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
        if (abstractC3387oO0o0ooo != null) {
            double[] dArr = this.OooOoO0;
            if (dArr.length > 0) {
                abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
            }
        }
        return this.OooOoO0;
    }

    public C1797i7 Oooo00o(int i, int i2, float f, float f2) {
        C4056oo000OOO c4056oo000OOO = new C4056oo000OOO();
        C3134o7 c3134o7 = this.OooOOO0;
        float f3 = c3134o7.OooOo;
        c4056oo000OOO.OooO0O0 = f3;
        float f4 = c3134o7.OooOoO0;
        c4056oo000OOO.OooO0Oo = f4;
        c4056oo000OOO.OooO0OO = f3 + c3134o7.OooOoO;
        c4056oo000OOO.OooO00o = f4 + c3134o7.OooOoOO;
        C4056oo000OOO c4056oo000OOO2 = new C4056oo000OOO();
        C3134o7 c3134o8 = this.OooOOO;
        float f5 = c3134o8.OooOo;
        c4056oo000OOO2.OooO0O0 = f5;
        float f6 = c3134o8.OooOoO0;
        c4056oo000OOO2.OooO0Oo = f6;
        c4056oo000OOO2.OooO0OO = f5 + c3134o8.OooOoO;
        c4056oo000OOO2.OooO00o = f6 + c3134o8.OooOoOO;
        for (AbstractC1599f7 abstractC1599f7 : this.Oooo00O) {
            if (abstractC1599f7 instanceof C1797i7) {
                C1797i7 c1797i7 = (C1797i7) abstractC1599f7;
                if (c1797i7.OooOoo0(i, i2, c4056oo000OOO, c4056oo000OOO2, f, f2)) {
                    return c1797i7;
                }
            }
        }
        return null;
    }

    public final float Oooo0O0() {
        char c;
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        float fHypot = 0.0f;
        while (i < 100) {
            float f2 = i * f;
            double dOooO00o = f2;
            C3699oOOoO c3699oOOoO = this.OooOOO0.OooOo00;
            float f3 = Float.NaN;
            float f4 = 0.0f;
            for (C3134o7 c3134o7 : this.OooOooo) {
                C3699oOOoO c3699oOOoO2 = c3134o7.OooOo00;
                if (c3699oOOoO2 != null) {
                    float f5 = c3134o7.OooOo0O;
                    if (f5 < f2) {
                        c3699oOOoO = c3699oOOoO2;
                        f4 = f5;
                    } else if (Float.isNaN(f3)) {
                        f3 = c3134o7.OooOo0O;
                    }
                }
            }
            if (c3699oOOoO != null) {
                if (Float.isNaN(f3)) {
                    f3 = 1.0f;
                }
                float f6 = f3 - f4;
                dOooO00o = (((float) c3699oOOoO.OooO00o((f2 - f4) / f6)) * f6) + f4;
            }
            this.OooOOo0[0].OooO0Oo(dOooO00o, this.OooOoO0);
            int i2 = i;
            this.OooOOO0.OooOO0o(dOooO00o, this.OooOo, this.OooOoO0, fArr, 0);
            if (i2 > 0) {
                c = 0;
                fHypot += (float) Math.hypot(d2 - ((double) fArr[1]), d - ((double) fArr[0]));
            } else {
                c = 0;
            }
            d = fArr[c];
            i = i2 + 1;
            d2 = fArr[1];
        }
        return fHypot;
    }

    public float Oooo0OO() {
        return this.OooOOO0.OooOoOO;
    }

    public float Oooo0o() {
        return this.OooOOO0.OooOo;
    }

    public float Oooo0o0() {
        return this.OooOOO0.OooOoO;
    }

    public float Oooo0oO() {
        return this.OooOOO0.OooOoO0;
    }

    public int Oooo0oo() {
        return this.Oooo0o;
    }

    public void OoooO(C5393w7 c5393w7, C1797i7 c1797i7, float f, float f2, String[] strArr, float[] fArr) {
        C4056oo000OOO c4056oo000OOO = new C4056oo000OOO();
        C3134o7 c3134o7 = this.OooOOO0;
        float f3 = c3134o7.OooOo;
        c4056oo000OOO.OooO0O0 = f3;
        float f4 = c3134o7.OooOoO0;
        c4056oo000OOO.OooO0Oo = f4;
        c4056oo000OOO.OooO0OO = f3 + c3134o7.OooOoO;
        c4056oo000OOO.OooO00o = f4 + c3134o7.OooOoOO;
        C4056oo000OOO c4056oo000OOO2 = new C4056oo000OOO();
        C3134o7 c3134o8 = this.OooOOO;
        float f5 = c3134o8.OooOo;
        c4056oo000OOO2.OooO0O0 = f5;
        float f6 = c3134o8.OooOoO0;
        c4056oo000OOO2.OooO0Oo = f6;
        c4056oo000OOO2.OooO0OO = f5 + c3134o8.OooOoO;
        c4056oo000OOO2.OooO00o = f6 + c3134o8.OooOoOO;
        c1797i7.OooOoo(c5393w7, c4056oo000OOO, c4056oo000OOO2, f, f2, strArr, fArr);
    }

    public boolean OoooO0(C5393w7 c5393w7, float f, long j, C4898ooooo00 c4898ooooo00) {
        int i;
        float fOooOOOO = OooOOOO(f, null);
        int i2 = this.Oooo0oo;
        if (i2 != -1) {
            float f2 = 1.0f / i2;
            float fFloor = ((float) Math.floor(fOooOOOO / f2)) * f2;
            float f3 = (fOooOOOO % f2) / f2;
            if (!Float.isNaN(this.Oooo)) {
                f3 = (f3 + this.Oooo) % 1.0f;
            }
            InterfaceC3518oOO0o0Oo interfaceC3518oOO0o0Oo = this.OoooO00;
            fOooOOOO = ((interfaceC3518oOO0o0Oo != null ? interfaceC3518oOO0o0Oo.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = fOooOOOO;
        HashMap<String, AbstractC0461Au> map = this.Oooo0;
        if (map != null) {
            Iterator<AbstractC0461Au> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().OooO0oo(c5393w7, f4);
            }
        }
        AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr = this.OooOOo0;
        if (abstractC3387oO0o0oooArr != null) {
            double d = f4;
            abstractC3387oO0o0oooArr[0].OooO0Oo(d, this.OooOoO0);
            this.OooOOo0[0].OooO0oO(d, this.OooOoO);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOOo;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOoO0;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
                    this.OooOOo.OooO0oO(d, this.OooOoO);
                }
            }
            if (!this.OoooO0) {
                this.OooOOO0.OooOoO0(f4, c5393w7, this.OooOo, this.OooOoO0, this.OooOoO, null);
            }
            if (this.Oooo0o != -1) {
                if (this.Oooo0oO == null) {
                    this.Oooo0oO = c5393w7.OooOOO().OooO0o(this.Oooo0o);
                }
                C5393w7 c5393w8 = this.Oooo0oO;
                if (c5393w8 != null) {
                    float fOooOo0o = (c5393w8.OooOo0o() + this.Oooo0oO.OooO0oo()) / 2.0f;
                    float fOooOO0o = (this.Oooo0oO.OooOO0o() + this.Oooo0oO.OooOOo0()) / 2.0f;
                    if (c5393w7.OooOOo0() - c5393w7.OooOO0o() > 0 && c5393w7.OooO0oo() - c5393w7.OooOo0o() > 0) {
                        float fOooOO0o2 = fOooOO0o - c5393w7.OooOO0o();
                        float fOooOo0o2 = fOooOo0o - c5393w7.OooOo0o();
                        c5393w7.Oooo0oO(fOooOO0o2);
                        c5393w7.Oooo0oo(fOooOo0o2);
                    }
                }
            }
            int i3 = 1;
            while (true) {
                AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr2 = this.OooOOo0;
                if (i3 >= abstractC3387oO0o0oooArr2.length) {
                    break;
                }
                abstractC3387oO0o0oooArr2[i3].OooO0o0(d, this.OooOooO);
                this.OooOOO0.Oooo00o.get(this.OooOoOO[i3 - 1]).OooOo0o(c5393w7, this.OooOooO);
                i3++;
            }
            X6 x6 = this.OooOOOO;
            if (x6.OooOo00 == 0) {
                if (f4 <= 0.0f) {
                    i = x6.OooOo0;
                    c5393w7.Ooooo00(i);
                } else if (f4 >= 1.0f) {
                    x6 = this.OooOOOo;
                    i = x6.OooOo0;
                    c5393w7.Ooooo00(i);
                } else if (this.OooOOOo.OooOo0 != x6.OooOo0) {
                    i = 4;
                    c5393w7.Ooooo00(i);
                }
            }
            if (this.Oooo0OO != null) {
                int i4 = 0;
                while (true) {
                    C1954k7[] c1954k7Arr = this.Oooo0OO;
                    if (i4 >= c1954k7Arr.length) {
                        break;
                    }
                    c1954k7Arr[i4].OooOo0O(f4, c5393w7);
                    i4++;
                }
            }
        } else {
            C3134o7 c3134o7 = this.OooOOO0;
            float f5 = c3134o7.OooOo;
            C3134o7 c3134o8 = this.OooOOO;
            float f6 = f5 + ((c3134o8.OooOo - f5) * f4);
            float f7 = c3134o7.OooOoO0;
            float f8 = f7 + ((c3134o8.OooOoO0 - f7) * f4);
            float f9 = c3134o7.OooOoO;
            float f10 = f9 + ((c3134o8.OooOoO - f9) * f4);
            float f11 = c3134o7.OooOoOO;
            float f12 = f6 + 0.5f;
            float f13 = f8 + 0.5f;
            c5393w7.Oooo00O((int) f12, (int) f13, (int) (f12 + f10), (int) (f13 + f11 + ((c3134o8.OooOoOO - f11) * f4)));
        }
        HashMap<String, AbstractC4910oooooOo0> map2 = this.Oooo0O0;
        if (map2 == null) {
            return false;
        }
        for (AbstractC4910oooooOo0 abstractC4910oooooOo0 : map2.values()) {
            if (abstractC4910oooooOo0 instanceof AbstractC4910oooooOo0.C4911OooO0Oo) {
                double[] dArr2 = this.OooOoO;
                ((AbstractC4910oooooOo0.C4911OooO0Oo) abstractC4910oooooOo0).OooOO0o(c5393w7, f4, dArr2[0], dArr2[1]);
            } else {
                abstractC4910oooooOo0.OooO0oo(c5393w7, f4);
            }
        }
        return false;
    }

    public final void OoooO00(C3134o7 c3134o7) {
        C3134o7 c3134o8 = null;
        for (C3134o7 c3134o9 : this.OooOooo) {
            if (c3134o7.OooOo0o == c3134o9.OooOo0o) {
                c3134o8 = c3134o9;
            }
        }
        if (c3134o8 != null) {
            this.OooOooo.remove(c3134o8);
        }
        int iBinarySearch = Collections.binarySearch(this.OooOooo, c3134o7);
        if (iBinarySearch == 0) {
            C1805iF.OooO0o("MotionController", " KeyPath position \"" + c3134o7.OooOo0o + "\" outside of range");
        }
        this.OooOooo.add((-iBinarySearch) - 1, c3134o7);
    }

    public String OoooO0O() {
        return this.OooO.OooOOO0();
    }

    public final void OoooOO0(C3134o7 c3134o7) {
        c3134o7.OooOo0o(this.OooO.OooOooo(), this.OooO.Oooo000(), this.OooO.OooOooO(), this.OooO.OooOO0O());
    }

    public void OoooOOO(C5393w7 c5393w7) {
        C3134o7 c3134o7 = this.OooOOO0;
        c3134o7.OooOo0O = 0.0f;
        c3134o7.OooOo0o = 0.0f;
        this.OoooO0 = true;
        c3134o7.OooOo0o(c5393w7.OooOooo(), c5393w7.Oooo000(), c5393w7.OooOooO(), c5393w7.OooOO0O());
        this.OooOOO.OooOo0o(c5393w7.OooOooo(), c5393w7.Oooo000(), c5393w7.OooOooO(), c5393w7.OooOO0O());
        this.OooOOOO.OooOOOo(c5393w7);
        this.OooOOOo.OooOOOo(c5393w7);
    }

    public void OoooOOo(int i) {
        this.OooOOO0.OooOo0 = i;
    }

    public void OoooOo0(C5393w7 c5393w7) {
        C3134o7 c3134o7 = this.OooOOO;
        c3134o7.OooOo0O = 1.0f;
        c3134o7.OooOo0o = 1.0f;
        OoooOO0(c3134o7);
        this.OooOOO.OooOo0o(c5393w7.OooOO0o(), c5393w7.OooOo0o(), c5393w7.OooOooO(), c5393w7.OooOO0O());
        this.OooOOO.OooO0OO(c5393w7);
        this.OooOOOo.OooOOOo(c5393w7);
    }

    public void OoooOoO(String str) {
        this.OooOO0 = str;
        this.OooOOO0.OooOOoo = str;
    }

    public void OoooOoo(int i) {
        this.Oooo0o0 = i;
    }

    public void Ooooo00(float f) {
        this.OooOo00 = f;
    }

    public void Ooooo0o(float f) {
        this.OooOo0 = f;
    }

    public void OooooO0(C5393w7 c5393w7) {
        C3134o7 c3134o7 = this.OooOOO0;
        c3134o7.OooOo0O = 0.0f;
        c3134o7.OooOo0o = 0.0f;
        c3134o7.OooOo0o(c5393w7.OooOooo(), c5393w7.Oooo000(), c5393w7.OooOooO(), c5393w7.OooOO0O());
        this.OooOOO0.OooO0OO(c5393w7);
        this.OooOOOO.OooOOOo(c5393w7);
        C1734hC c1734hCOooOOO0 = c5393w7.OooOoo().OooOOO0();
        if (c1734hCOooOOO0 != null) {
            c1734hCOooOOO0.OooO0oO(this);
        }
    }

    public void OooooOO(C1269aH c1269aH, C5393w7 c5393w7, int i, int i2, int i3) {
        int iOooO0O0;
        C3134o7 c3134o7 = this.OooOOO0;
        c3134o7.OooOo0O = 0.0f;
        c3134o7.OooOo0o = 0.0f;
        C1174Xk c1174Xk = new C1174Xk();
        if (i != 1) {
            if (i == 2) {
                int i4 = c1269aH.OooO0O0 + c1269aH.OooO0Oo;
                c1174Xk.OooO0O0 = i3 - (((c1269aH.OooO0OO + c1269aH.OooO0o0) + c1269aH.OooO0OO()) / 2);
                iOooO0O0 = (i4 - c1269aH.OooO0O0()) / 2;
            }
            this.OooOOO0.OooOo0o(c1174Xk.OooO0O0, c1174Xk.OooO0Oo, c1174Xk.OooO0O0(), c1174Xk.OooO00o());
            this.OooOOOO.OooOOo0(c1174Xk, c5393w7, i, c1269aH.OooO00o);
        }
        int i5 = c1269aH.OooO0O0 + c1269aH.OooO0Oo;
        c1174Xk.OooO0O0 = ((c1269aH.OooO0OO + c1269aH.OooO0o0) - c1269aH.OooO0OO()) / 2;
        iOooO0O0 = i2 - ((i5 + c1269aH.OooO0O0()) / 2);
        c1174Xk.OooO0Oo = iOooO0O0;
        c1174Xk.OooO0OO = c1174Xk.OooO0O0 + c1269aH.OooO0OO();
        c1174Xk.OooO00o = c1174Xk.OooO0Oo + c1269aH.OooO0O0();
        this.OooOOO0.OooOo0o(c1174Xk.OooO0O0, c1174Xk.OooO0Oo, c1174Xk.OooO0O0(), c1174Xk.OooO00o());
        this.OooOOOO.OooOOo0(c1174Xk, c5393w7, i, c1269aH.OooO00o);
    }

    public void OooooOo(int i) {
        this.Oooo0o = i;
        this.Oooo0oO = null;
    }

    public void Oooooo(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        int i3;
        C3392oO0oO00o c3392oO0oO00o;
        AbstractC0461Au abstractC0461AuOooO0o;
        C3392oO0oO00o c3392oO0oO00o2;
        Integer num;
        AbstractC0461Au abstractC0461AuOooO0o2;
        C3392oO0oO00o c3392oO0oO00o3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        OoooooO();
        int i4 = this.Oooo0o0;
        if (i4 != -1) {
            C3134o7 c3134o7 = this.OooOOO0;
            if (c3134o7.OooOooO == -1) {
                c3134o7.OooOooO = i4;
            }
        }
        this.OooOOOO.OooO0oo(this.OooOOOo, hashSet2);
        ArrayList<AbstractC1599f7> arrayList2 = this.Oooo00O;
        if (arrayList2 != null) {
            arrayList = null;
            for (AbstractC1599f7 abstractC1599f7 : arrayList2) {
                if (abstractC1599f7 instanceof C1797i7) {
                    C1797i7 c1797i7 = (C1797i7) abstractC1599f7;
                    OoooO00(new C3134o7(i, i2, c1797i7, this.OooOOO0, this.OooOOO));
                    int i5 = c1797i7.OooOoO0;
                    if (i5 != -1) {
                        this.OooOO0o = i5;
                    }
                } else if (abstractC1599f7 instanceof C1729h7) {
                    abstractC1599f7.OooO(hashSet3);
                } else if (abstractC1599f7 instanceof C1854j7) {
                    abstractC1599f7.OooO(hashSet);
                } else if (abstractC1599f7 instanceof C1954k7) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C1954k7) abstractC1599f7);
                } else {
                    abstractC1599f7.OooOOo0(map);
                    abstractC1599f7.OooO(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.Oooo0OO = (C1954k7[]) arrayList.toArray(new C1954k7[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.Oooo0 = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    C4906oooooOO0.OooO0O0 oooO0O0 = new C4906oooooOO0.OooO0O0();
                    String str2 = str.split(",")[c];
                    for (AbstractC1599f7 abstractC1599f8 : this.Oooo00O) {
                        HashMap<String, C3392oO0oO00o> map2 = abstractC1599f8.OooOO0o;
                        if (map2 != null && (c3392oO0oO00o3 = map2.get(str2)) != null) {
                            oooO0O0.OooO00o(abstractC1599f8.OooO0oo, c3392oO0oO00o3);
                        }
                    }
                    abstractC0461AuOooO0o2 = AbstractC0461Au.OooO0o0(str, oooO0O0);
                } else {
                    abstractC0461AuOooO0o2 = AbstractC0461Au.OooO0o(str, j);
                }
                if (abstractC0461AuOooO0o2 != null) {
                    abstractC0461AuOooO0o2.OooO(str);
                    this.Oooo0.put(str, abstractC0461AuOooO0o2);
                }
                c = 1;
            }
            ArrayList<AbstractC1599f7> arrayList3 = this.Oooo00O;
            if (arrayList3 != null) {
                for (AbstractC1599f7 abstractC1599f9 : arrayList3) {
                    if (abstractC1599f9 instanceof C1661g7) {
                        abstractC1599f9.OooO0o(this.Oooo0);
                    }
                }
            }
            this.OooOOOO.OooO0OO(this.Oooo0, 0);
            this.OooOOOo.OooO0OO(this.Oooo0, 100);
            for (String str3 : this.Oooo0.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                AbstractC0461Au abstractC0461Au = this.Oooo0.get(str3);
                if (abstractC0461Au != null) {
                    abstractC0461Au.OooOO0(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.Oooo00o == null) {
                this.Oooo00o = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.Oooo00o.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        C4906oooooOO0.OooO0O0 oooO0O1 = new C4906oooooOO0.OooO0O0();
                        String str5 = str4.split(",")[1];
                        for (AbstractC1599f7 abstractC1599f10 : this.Oooo00O) {
                            HashMap<String, C3392oO0oO00o> map3 = abstractC1599f10.OooOO0o;
                            if (map3 != null && (c3392oO0oO00o2 = map3.get(str5)) != null) {
                                oooO0O1.OooO00o(abstractC1599f10.OooO0oo, c3392oO0oO00o2);
                            }
                        }
                        abstractC0461AuOooO0o = AbstractC0461Au.OooO0o0(str4, oooO0O1);
                    } else {
                        abstractC0461AuOooO0o = AbstractC0461Au.OooO0o(str4, j);
                    }
                    if (abstractC0461AuOooO0o != null) {
                        abstractC0461AuOooO0o.OooO(str4);
                    }
                }
            }
            ArrayList<AbstractC1599f7> arrayList4 = this.Oooo00O;
            if (arrayList4 != null) {
                for (AbstractC1599f7 abstractC1599f11 : arrayList4) {
                    if (abstractC1599f11 instanceof C1854j7) {
                        ((C1854j7) abstractC1599f11).OooOo0O(this.Oooo00o);
                    }
                }
            }
            for (String str6 : this.Oooo00o.keySet()) {
                this.Oooo00o.get(str6).OooO0o(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.OooOooo.size();
        int i6 = size + 2;
        C3134o7[] c3134o7Arr = new C3134o7[i6];
        c3134o7Arr[0] = this.OooOOO0;
        c3134o7Arr[size + 1] = this.OooOOO;
        if (this.OooOooo.size() > 0 && this.OooOO0o == AbstractC1599f7.OooOOO0) {
            this.OooOO0o = 0;
        }
        Iterator<C3134o7> it = this.OooOooo.iterator();
        int i7 = 1;
        while (it.hasNext()) {
            c3134o7Arr[i7] = it.next();
            i7++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.OooOOO.Oooo00o.keySet()) {
            if (this.OooOOO0.Oooo00o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.OooOoOO = strArr2;
        this.OooOoo0 = new int[strArr2.length];
        int i8 = 0;
        while (true) {
            strArr = this.OooOoOO;
            if (i8 >= strArr.length) {
                break;
            }
            String str8 = strArr[i8];
            this.OooOoo0[i8] = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                if (c3134o7Arr[i9].Oooo00o.containsKey(str8) && (c3392oO0oO00o = c3134o7Arr[i9].Oooo00o.get(str8)) != null) {
                    int[] iArr = this.OooOoo0;
                    iArr[i8] = iArr[i8] + c3392oO0oO00o.OooOOo();
                    break;
                }
            }
            i8++;
        }
        boolean z = c3134o7Arr[0].OooOooO != -1;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 1; i10 < i6; i10++) {
            c3134o7Arr[i10].OooO0oo(c3134o7Arr[i10 - 1], zArr, this.OooOoOO, z);
        }
        int i11 = 0;
        for (int i12 = 1; i12 < length; i12++) {
            if (zArr[i12]) {
                i11++;
            }
        }
        this.OooOo = new int[i11];
        int i13 = 2;
        int iMax = Math.max(2, i11);
        this.OooOoO0 = new double[iMax];
        this.OooOoO = new double[iMax];
        int i14 = 0;
        for (int i15 = 1; i15 < length; i15++) {
            if (zArr[i15]) {
                this.OooOo[i14] = i15;
                i14++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i6, this.OooOo.length);
        double[] dArr2 = new double[i6];
        for (int i16 = 0; i16 < i6; i16++) {
            c3134o7Arr[i16].OooOO0(dArr[i16], this.OooOo);
            dArr2[i16] = c3134o7Arr[i16].OooOo0O;
        }
        int i17 = 0;
        while (true) {
            int[] iArr2 = this.OooOo;
            if (i17 >= iArr2.length) {
                break;
            }
            if (iArr2[i17] < C3134o7.OoooOo0.length) {
                String str9 = C3134o7.OoooOo0[this.OooOo[i17]] + " [";
                for (int i18 = 0; i18 < i6; i18++) {
                    str9 = str9 + dArr[i18][i17];
                }
            }
            i17++;
        }
        this.OooOOo0 = new AbstractC3387oO0o0ooo[this.OooOoOO.length + 1];
        int i19 = 0;
        while (true) {
            String[] strArr3 = this.OooOoOO;
            if (i19 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i19];
            int i20 = 0;
            int i21 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i20 < i6) {
                if (c3134o7Arr[i20].OooOOo(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i6];
                        int[] iArr3 = new int[i13];
                        iArr3[1] = c3134o7Arr[i20].OooOOOo(str10);
                        i3 = 0;
                        iArr3[0] = i6;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    } else {
                        i3 = 0;
                    }
                    C3134o7 c3134o8 = c3134o7Arr[i20];
                    dArr3[i21] = c3134o8.OooOo0O;
                    c3134o8.OooOOOO(str10, dArr4[i21], i3);
                    i21++;
                }
                i20++;
                i6 = i6;
                i13 = 2;
            }
            i19++;
            this.OooOOo0[i19] = AbstractC3387oO0o0ooo.OooO00o(this.OooOO0o, Arrays.copyOf(dArr3, i21), (double[][]) Arrays.copyOf(dArr4, i21));
            i6 = i6;
            i13 = 2;
        }
        int i22 = i6;
        this.OooOOo0[0] = AbstractC3387oO0o0ooo.OooO00o(this.OooOO0o, dArr2, dArr);
        if (c3134o7Arr[0].OooOooO != -1) {
            int[] iArr4 = new int[i22];
            double[] dArr5 = new double[i22];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i22, 2);
            for (int i23 = 0; i23 < i22; i23++) {
                C3134o7 c3134o9 = c3134o7Arr[i23];
                iArr4[i23] = c3134o9.OooOooO;
                dArr5[i23] = c3134o9.OooOo0O;
                double[] dArr7 = dArr6[i23];
                dArr7[0] = c3134o9.OooOo;
                dArr7[1] = c3134o9.OooOoO0;
            }
            this.OooOOo = AbstractC3387oO0o0ooo.OooO0O0(iArr4, dArr5, dArr6);
        }
        this.Oooo0O0 = new HashMap<>();
        if (this.Oooo00O != null) {
            float fOooo0O0 = Float.NaN;
            for (String str11 : hashSet3) {
                AbstractC4910oooooOo0 abstractC4910oooooOo0OooO0Oo = AbstractC4910oooooOo0.OooO0Oo(str11);
                if (abstractC4910oooooOo0OooO0Oo != null) {
                    if (abstractC4910oooooOo0OooO0Oo.OooOO0O() && Float.isNaN(fOooo0O0)) {
                        fOooo0O0 = Oooo0O0();
                    }
                    abstractC4910oooooOo0OooO0Oo.OooO(str11);
                    this.Oooo0O0.put(str11, abstractC4910oooooOo0OooO0Oo);
                }
            }
            for (AbstractC1599f7 abstractC1599f12 : this.Oooo00O) {
                if (abstractC1599f12 instanceof C1729h7) {
                    ((C1729h7) abstractC1599f12).OooOo0O(this.Oooo0O0);
                }
            }
            Iterator<AbstractC4910oooooOo0> it2 = this.Oooo0O0.values().iterator();
            while (it2.hasNext()) {
                it2.next().OooOO0(fOooo0O0);
            }
        }
    }

    public void Oooooo0(C5393w7 c5393w7) {
        this.OooO = c5393w7;
    }

    public final void OoooooO() {
        U6 u6 = this.OoooO0O;
        if (u6 == null) {
            return;
        }
        this.OooOOO0.OooOoO(u6, u6.OooOOO0);
        C3134o7 c3134o7 = this.OooOOO;
        U6 u7 = this.OoooO0O;
        c3134o7.OooOoO(u7, u7.OooOOO);
    }

    public void Ooooooo(U6 u6) {
        this.OoooO0O = u6;
    }

    public void o000oOoO(C1174Xk c1174Xk, C1174Xk c1174Xk2, int i, int i2, int i3) {
        int i4;
        int iOooO0O0;
        int i5;
        int i6;
        int i7;
        if (i != 1) {
            if (i == 2) {
                i5 = c1174Xk.OooO0O0 + c1174Xk.OooO0OO;
                i6 = c1174Xk.OooO0Oo;
                i7 = c1174Xk.OooO00o;
            } else if (i == 3) {
                i4 = c1174Xk.OooO0O0 + c1174Xk.OooO0OO;
                iOooO0O0 = ((c1174Xk.OooO00o() / 2) + c1174Xk.OooO0Oo) - (i4 / 2);
            } else {
                if (i != 4) {
                    return;
                }
                i5 = c1174Xk.OooO0O0 + c1174Xk.OooO0OO;
                i6 = c1174Xk.OooO00o;
                i7 = c1174Xk.OooO0Oo;
            }
            c1174Xk2.OooO0O0 = i2 - (((i6 + i7) + c1174Xk.OooO0O0()) / 2);
            c1174Xk2.OooO0Oo = (i5 - c1174Xk.OooO00o()) / 2;
            c1174Xk2.OooO0OO = c1174Xk2.OooO0O0 + c1174Xk.OooO0O0();
            c1174Xk2.OooO00o = c1174Xk2.OooO0Oo + c1174Xk.OooO00o();
        }
        i4 = c1174Xk.OooO0O0 + c1174Xk.OooO0OO;
        iOooO0O0 = ((c1174Xk.OooO0Oo + c1174Xk.OooO00o) - c1174Xk.OooO0O0()) / 2;
        c1174Xk2.OooO0O0 = iOooO0O0;
        c1174Xk2.OooO0Oo = i3 - ((i4 + c1174Xk.OooO00o()) / 2);
        c1174Xk2.OooO0OO = c1174Xk2.OooO0O0 + c1174Xk.OooO0O0();
        c1174Xk2.OooO00o = c1174Xk2.OooO0Oo + c1174Xk.OooO00o();
    }

    public String toString() {
        return " start: x: " + this.OooOOO0.OooOo + " y: " + this.OooOOO0.OooOoO0 + " end: x: " + this.OooOOO.OooOo + " y: " + this.OooOOO.OooOoO0;
    }

    public void OooOOO(boolean z) {
    }
}
