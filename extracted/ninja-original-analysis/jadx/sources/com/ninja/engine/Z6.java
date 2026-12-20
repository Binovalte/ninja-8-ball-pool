package com.ninja.engine;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Z6 {
    public static final int Oooo = 2;
    public static final int Oooo0oO = 0;
    public static final int Oooo0oo = 1;
    public static final int OoooO = 0;
    public static final int OoooO0 = 4;
    public static final int OoooO00 = 3;
    public static final int OoooO0O = 5;
    public static final int OoooOO0 = 1;
    public static final int OoooOOO = 3;
    public static final int OoooOOo = 4;
    public static final int OoooOo0 = 5;
    public static final int OoooOoO = 6;
    public static final int OoooOoo = 1;
    public static final int Ooooo00 = 2;
    public static final String Ooooo0o = "MotionController";
    public static final boolean OooooO0 = false;
    public static final boolean OooooOO = false;
    public static final int OooooOo = 0;
    public static final int Oooooo = 2;
    public static final int Oooooo0 = 1;
    public static final int OoooooO = 3;
    public static final int Ooooooo = 4;
    public static final int o000oOoO = 2;
    public static final int o00O0O = -2;
    public static final int o00Oo0 = -3;
    public static final int o0OoOo0 = 5;
    public static final int ooOO = -1;
    public View OooO0O0;
    public int OooO0OO;
    public String OooO0o0;
    public AbstractC3387oO0o0ooo[] OooOO0O;
    public AbstractC3387oO0o0ooo OooOO0o;
    public float OooOOOo;
    public int[] OooOOo;
    public float OooOOo0;
    public double[] OooOOoo;
    public String[] OooOo0;
    public double[] OooOo00;
    public int[] OooOo0O;
    public HashMap<String, YG> OooOoo;
    public HashMap<String, AbstractC1541eH> OooOoo0;
    public HashMap<String, JG> OooOooO;
    public O[] OooOooo;
    public int Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public View Oooo00o;
    public float Oooo0O0;
    public Interpolator Oooo0OO;
    public String[] Oooo0o;
    public boolean Oooo0o0;
    public Rect OooO00o = new Rect();
    public boolean OooO0Oo = false;
    public int OooO0o = -1;
    public C2164n7 OooO0oO = new C2164n7();
    public C2164n7 OooO0oo = new C2164n7();
    public W6 OooO = new W6();
    public W6 OooOO0 = new W6();
    public float OooOOO0 = Float.NaN;
    public float OooOOO = 0.0f;
    public float OooOOOO = 1.0f;
    public int OooOo0o = 4;
    public float[] OooOo = new float[4];
    public ArrayList<C2164n7> OooOoO0 = new ArrayList<>();
    public float[] OooOoO = new float[1];
    public ArrayList<AbstractC4893ooooOoo> OooOoOO = new ArrayList<>();

    public class OooO00o implements Interpolator {
        public final /* synthetic */ C3699oOOoO OooO00o;

        public OooO00o(C3699oOOoO c3699oOOoO) {
            this.OooO00o = c3699oOOoO;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.OooO00o.OooO00o(f);
        }
    }

    public Z6(View view) {
        int i = AbstractC4893ooooOoo.OooO0o;
        this.Oooo000 = i;
        this.Oooo00O = i;
        this.Oooo00o = null;
        this.Oooo0 = i;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = null;
        this.Oooo0o0 = false;
        OoooOoO(view);
    }

    public static Interpolator OooOo0O(Context context, int i, String str, int i2) {
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        if (i == -1) {
            return new OooO00o(C3699oOOoO.OooO0OO(str));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    public void OooO(boolean z) {
        if (!"button".equals(C3441oO0ooO0o.OooOO0O(this.OooO0O0)) || this.OooOooo == null) {
            return;
        }
        int i = 0;
        while (true) {
            O[] oArr = this.OooOooo;
            if (i >= oArr.length) {
                return;
            }
            oArr[i].OooOoOO(z ? -100.0f : 100.0f, this.OooO0O0);
            i++;
        }
    }

    public void OooO00o(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        this.OooOoOO.add(abstractC4893ooooOoo);
    }

    public void OooO0O0(ArrayList<AbstractC4893ooooOoo> arrayList) {
        this.OooOoOO.addAll(arrayList);
    }

    public void OooO0OO(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap<String, YG> map = this.OooOoo;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, YG> map2 = this.OooOoo;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, JG> map3 = this.OooOooO;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, JG> map4 = this.OooOooO;
        if (map4 != null) {
            map4.get("translationY");
        }
        for (int i2 = 0; i2 < i; i2++) {
            float fMin = i2 * f;
            float f2 = this.OooOOOO;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.OooOOO;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double dOooO00o = fMin;
            C3699oOOoO c3699oOOoO = this.OooO0oO.OooOOoo;
            float f5 = Float.NaN;
            for (C2164n7 c2164n7 : this.OooOoO0) {
                C3699oOOoO c3699oOOoO2 = c2164n7.OooOOoo;
                if (c3699oOOoO2 != null) {
                    float f6 = c2164n7.OooOo0;
                    if (f6 < fMin) {
                        c3699oOOoO = c3699oOOoO2;
                        f3 = f6;
                    } else if (Float.isNaN(f5)) {
                        f5 = c2164n7.OooOo0;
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
            this.OooOO0O[0].OooO0Oo(dOooO00o, this.OooOOoo);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOOoo;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(dOooO00o, dArr);
                }
            }
            this.OooO0oO.OooOO0O(this.OooOOo, this.OooOOoo, fArr, i2 * 2);
        }
    }

    public int OooO0Oo(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrOooO0oo = this.OooOO0O[0].OooO0oo();
        if (iArr != null) {
            Iterator<C2164n7> it = this.OooOoO0.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Oooo00o;
                i++;
            }
        }
        int i2 = 0;
        for (double d : dArrOooO0oo) {
            this.OooOO0O[0].OooO0Oo(d, this.OooOOoo);
            this.OooO0oO.OooOO0O(this.OooOOo, this.OooOOoo, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void OooO0o(float[] fArr, int i) {
        double dOooO00o;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap<String, YG> map = this.OooOoo;
        YG yg = map == null ? null : map.get("translationX");
        HashMap<String, YG> map2 = this.OooOoo;
        YG yg2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, JG> map3 = this.OooOooO;
        JG jg = map3 == null ? null : map3.get("translationX");
        HashMap<String, JG> map4 = this.OooOooO;
        JG jg2 = map4 != null ? map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.OooOOOO;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.OooOOO;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d = f6;
            C3699oOOoO c3699oOOoO = this.OooO0oO.OooOOoo;
            float f7 = Float.NaN;
            for (C2164n7 c2164n7 : this.OooOoO0) {
                C3699oOOoO c3699oOOoO2 = c2164n7.OooOOoo;
                double d2 = d;
                if (c3699oOOoO2 != null) {
                    float f8 = c2164n7.OooOo0;
                    if (f8 < f6) {
                        f4 = f8;
                        c3699oOOoO = c3699oOOoO2;
                    } else if (Float.isNaN(f7)) {
                        f7 = c2164n7.OooOo0;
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
            this.OooOO0O[0].OooO0Oo(dOooO00o, this.OooOOoo);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOOoo;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(dOooO00o, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.OooO0oO.OooOO0o(dOooO00o, this.OooOOo, this.OooOOoo, fArr, i3);
            if (jg != null) {
                fArr[i3] = fArr[i3] + jg.OooO00o(f6);
            } else if (yg != null) {
                fArr[i3] = fArr[i3] + yg.OooO00o(f6);
            }
            if (jg2 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + jg2.OooO00o(f6);
            } else if (yg2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + yg2.OooO00o(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public int OooO0o0(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrOooO0oo = this.OooOO0O[0].OooO0oo();
        if (iArr != null) {
            Iterator<C2164n7> it = this.OooOoO0.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Oooo00o;
                i++;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < dArrOooO0oo.length; i3++) {
            this.OooOO0O[0].OooO0Oo(dArrOooO0oo[i3], this.OooOOoo);
            this.OooO0oO.OooOO0o(dArrOooO0oo[i3], this.OooOOo, this.OooOOoo, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void OooO0oO(float f, float[] fArr, int i) {
        this.OooOO0O[0].OooO0Oo(OooOO0(f, null), this.OooOOoo);
        this.OooO0oO.OooOOo0(this.OooOOo, this.OooOOoo, fArr, i);
    }

    public void OooO0oo(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOO0O[0].OooO0Oo(OooOO0(i2 * f, null), this.OooOOoo);
            this.OooO0oO.OooOOo0(this.OooOOo, this.OooOOoo, fArr, i2 * 8);
        }
    }

    public final float OooOO0(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.OooOOOO;
            if (f3 != 1.0d) {
                float f4 = this.OooOOO;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        C3699oOOoO c3699oOOoO = this.OooO0oO.OooOOoo;
        float f5 = Float.NaN;
        for (C2164n7 c2164n7 : this.OooOoO0) {
            C3699oOOoO c3699oOOoO2 = c2164n7.OooOOoo;
            if (c3699oOOoO2 != null) {
                float f6 = c2164n7.OooOo0;
                if (f6 < f) {
                    c3699oOOoO = c3699oOOoO2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = c2164n7.OooOo0;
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

    public int OooOO0O() {
        return this.OooO0oO.OooOooO;
    }

    public int OooOO0o(String str, float[] fArr, int i) {
        YG yg = this.OooOoo.get(str);
        if (yg == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = yg.OooO00o(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public float OooOOO() {
        return this.OooOOOo;
    }

    public void OooOOO0(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.OooOO0O[0].OooO0Oo(d, dArr);
        this.OooOO0O[0].OooO0oO(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.OooO0oO.OooOOO0(d, this.OooOOo, dArr, fArr, dArr2, fArr2);
    }

    public float OooOOOO() {
        return this.OooOOo0;
    }

    public void OooOOOo(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float fOooOO0 = OooOO0(f, this.OooOoO);
        AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr = this.OooOO0O;
        int i = 0;
        if (abstractC3387oO0o0oooArr == null) {
            C2164n7 c2164n7 = this.OooO0oo;
            float f4 = c2164n7.OooOo0o;
            C2164n7 c2164n8 = this.OooO0oO;
            float f5 = f4 - c2164n8.OooOo0o;
            float f6 = c2164n7.OooOo - c2164n8.OooOo;
            float f7 = (c2164n7.OooOoO0 - c2164n8.OooOoO0) + f5;
            float f8 = (c2164n7.OooOoO - c2164n8.OooOoO) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = fOooOO0;
        abstractC3387oO0o0oooArr[0].OooO0oO(d, this.OooOo00);
        this.OooOO0O[0].OooO0Oo(d, this.OooOOoo);
        float f9 = this.OooOoO[0];
        while (true) {
            dArr = this.OooOo00;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
        if (abstractC3387oO0o0ooo == null) {
            this.OooO0oO.OooOoO0(f2, f3, fArr, this.OooOOo, dArr, this.OooOOoo);
            return;
        }
        double[] dArr2 = this.OooOOoo;
        if (dArr2.length > 0) {
            abstractC3387oO0o0ooo.OooO0Oo(d, dArr2);
            this.OooOO0o.OooO0oO(d, this.OooOo00);
            this.OooO0oO.OooOoO0(f2, f3, fArr, this.OooOOo, this.OooOo00, this.OooOOoo);
        }
    }

    public float OooOOo() {
        return this.OooO0oo.OooOoO;
    }

    public int OooOOo0() {
        int iMax = this.OooO0oO.OooOo00;
        Iterator<C2164n7> it = this.OooOoO0.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().OooOo00);
        }
        return Math.max(iMax, this.OooO0oo.OooOo00);
    }

    public float OooOOoo() {
        return this.OooO0oo.OooOoO0;
    }

    public int OooOo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (AbstractC4893ooooOoo abstractC4893ooooOoo : this.OooOoOO) {
            int i4 = abstractC4893ooooOoo.OooO0Oo;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                iArr[i3 + 1] = i4;
                int i5 = abstractC4893ooooOoo.OooO00o;
                iArr[i3 + 2] = i5;
                double d = i5 / 100.0f;
                this.OooOO0O[0].OooO0Oo(d, this.OooOOoo);
                this.OooO0oO.OooOO0o(d, this.OooOOo, this.OooOOoo, fArr, 0);
                iArr[i3 + 3] = Float.floatToIntBits(fArr[0]);
                int i6 = i3 + 4;
                iArr[i6] = Float.floatToIntBits(fArr[1]);
                if (abstractC4893ooooOoo instanceof C4919ooooooOO) {
                    C4919ooooooOO c4919ooooooOO = (C4919ooooooOO) abstractC4893ooooOoo;
                    iArr[i3 + 5] = c4919ooooooOO.Oooo0oo;
                    iArr[i3 + 6] = Float.floatToIntBits(c4919ooooooOO.Oooo0OO);
                    i6 = i3 + 7;
                    iArr[i6] = Float.floatToIntBits(c4919ooooooOO.Oooo0o0);
                }
                int i7 = i6 + 1;
                iArr[i3] = i7 - i3;
                i2++;
                i3 = i7;
            }
        }
        return i2;
    }

    public float OooOo0() {
        return this.OooO0oo.OooOo;
    }

    public float OooOo00() {
        return this.OooO0oo.OooOo0o;
    }

    public C2164n7 OooOo0o(int i) {
        return this.OooOoO0.get(i);
    }

    public int OooOoO(int[] iArr, float[] fArr) {
        int i = 0;
        int i2 = 0;
        for (AbstractC4893ooooOoo abstractC4893ooooOoo : this.OooOoOO) {
            int i3 = abstractC4893ooooOoo.OooO00o;
            iArr[i] = (abstractC4893ooooOoo.OooO0Oo * 1000) + i3;
            double d = i3 / 100.0f;
            this.OooOO0O[0].OooO0Oo(d, this.OooOOoo);
            this.OooO0oO.OooOO0o(d, this.OooOOo, this.OooOOoo, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public float OooOoO0(int i, float f, float f2) {
        C2164n7 c2164n7 = this.OooO0oo;
        float f3 = c2164n7.OooOo0o;
        C2164n7 c2164n8 = this.OooO0oO;
        float f4 = c2164n8.OooOo0o;
        float f5 = f3 - f4;
        float f6 = c2164n7.OooOo;
        float f7 = c2164n8.OooOo;
        float f8 = f6 - f7;
        float f9 = f4 + (c2164n8.OooOoO0 / 2.0f);
        float f10 = f7 + (c2164n8.OooOoO / 2.0f);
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

    public double[] OooOoOO(double d) {
        this.OooOO0O[0].OooO0Oo(d, this.OooOOoo);
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
        if (abstractC3387oO0o0ooo != null) {
            double[] dArr = this.OooOOoo;
            if (dArr.length > 0) {
                abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
            }
        }
        return this.OooOOoo;
    }

    public void OooOoo(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float fOooOO0 = OooOO0(f, this.OooOoO);
        HashMap<String, YG> map = this.OooOoo;
        YG yg = map == null ? null : map.get("translationX");
        HashMap<String, YG> map2 = this.OooOoo;
        YG yg2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, YG> map3 = this.OooOoo;
        YG yg3 = map3 == null ? null : map3.get(AbstractC4893ooooOoo.OooO);
        HashMap<String, YG> map4 = this.OooOoo;
        YG yg4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, YG> map5 = this.OooOoo;
        YG yg5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, JG> map6 = this.OooOooO;
        JG jg = map6 == null ? null : map6.get("translationX");
        HashMap<String, JG> map7 = this.OooOooO;
        JG jg2 = map7 == null ? null : map7.get("translationY");
        HashMap<String, JG> map8 = this.OooOooO;
        JG jg3 = map8 == null ? null : map8.get(AbstractC4893ooooOoo.OooO);
        HashMap<String, JG> map9 = this.OooOooO;
        JG jg4 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, JG> map10 = this.OooOooO;
        JG jg5 = map10 != null ? map10.get("scaleY") : null;
        OF of = new OF();
        of.OooO0O0();
        of.OooO0Oo(yg3, fOooOO0);
        of.OooO0oo(yg, yg2, fOooOO0);
        of.OooO0o(yg4, yg5, fOooOO0);
        of.OooO0OO(jg3, fOooOO0);
        of.OooO0oO(jg, jg2, fOooOO0);
        of.OooO0o0(jg4, jg5, fOooOO0);
        AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
        if (abstractC3387oO0o0ooo != null) {
            double[] dArr = this.OooOOoo;
            if (dArr.length > 0) {
                double d = fOooOO0;
                abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
                this.OooOO0o.OooO0oO(d, this.OooOo00);
                this.OooO0oO.OooOoO0(f2, f3, fArr, this.OooOOo, this.OooOo00, this.OooOOoo);
            }
            of.OooO00o(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.OooOO0O == null) {
            C2164n7 c2164n7 = this.OooO0oo;
            float f4 = c2164n7.OooOo0o;
            C2164n7 c2164n8 = this.OooO0oO;
            float f5 = f4 - c2164n8.OooOo0o;
            JG jg6 = jg5;
            float f6 = c2164n7.OooOo - c2164n8.OooOo;
            JG jg7 = jg4;
            float f7 = (c2164n7.OooOoO0 - c2164n8.OooOoO0) + f5;
            float f8 = (c2164n7.OooOoO - c2164n8.OooOoO) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            of.OooO0O0();
            of.OooO0Oo(yg3, fOooOO0);
            of.OooO0oo(yg, yg2, fOooOO0);
            of.OooO0o(yg4, yg5, fOooOO0);
            of.OooO0OO(jg3, fOooOO0);
            of.OooO0oO(jg, jg2, fOooOO0);
            of.OooO0o0(jg7, jg6, fOooOO0);
            of.OooO00o(f2, f3, i, i2, fArr);
            return;
        }
        double dOooOO0 = OooOO0(fOooOO0, this.OooOoO);
        this.OooOO0O[0].OooO0oO(dOooOO0, this.OooOo00);
        this.OooOO0O[0].OooO0Oo(dOooOO0, this.OooOOoo);
        float f9 = this.OooOoO[0];
        while (true) {
            double[] dArr2 = this.OooOo00;
            if (i3 >= dArr2.length) {
                this.OooO0oO.OooOoO0(f2, f3, fArr, this.OooOOo, dArr2, this.OooOOoo);
                of.OooO00o(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    public AbstractC4920ooooooOo OooOoo0(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        C2164n7 c2164n7 = this.OooO0oO;
        float f3 = c2164n7.OooOo0o;
        rectF.left = f3;
        float f4 = c2164n7.OooOo;
        rectF.top = f4;
        rectF.right = f3 + c2164n7.OooOoO0;
        rectF.bottom = f4 + c2164n7.OooOoO;
        RectF rectF2 = new RectF();
        C2164n7 c2164n8 = this.OooO0oo;
        float f5 = c2164n8.OooOo0o;
        rectF2.left = f5;
        float f6 = c2164n8.OooOo;
        rectF2.top = f6;
        rectF2.right = f5 + c2164n8.OooOoO0;
        rectF2.bottom = f6 + c2164n8.OooOoO;
        for (AbstractC4893ooooOoo abstractC4893ooooOoo : this.OooOoOO) {
            if (abstractC4893ooooOoo instanceof AbstractC4920ooooooOo) {
                AbstractC4920ooooooOo abstractC4920ooooooOo = (AbstractC4920ooooooOo) abstractC4893ooooOoo;
                if (abstractC4920ooooooOo.OooOOo(i, i2, rectF, rectF2, f, f2)) {
                    return abstractC4920ooooooOo;
                }
            }
        }
        return null;
    }

    public final float OooOooO() {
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
            C3699oOOoO c3699oOOoO = this.OooO0oO.OooOOoo;
            float f3 = Float.NaN;
            float f4 = 0.0f;
            for (C2164n7 c2164n7 : this.OooOoO0) {
                C3699oOOoO c3699oOOoO2 = c2164n7.OooOOoo;
                if (c3699oOOoO2 != null) {
                    float f5 = c2164n7.OooOo0;
                    if (f5 < f2) {
                        c3699oOOoO = c3699oOOoO2;
                        f4 = f5;
                    } else if (Float.isNaN(f3)) {
                        f3 = c2164n7.OooOo0;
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
            this.OooOO0O[0].OooO0Oo(dOooO00o, this.OooOOoo);
            int i2 = i;
            this.OooO0oO.OooOO0o(dOooO00o, this.OooOOo, this.OooOOoo, fArr, 0);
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

    public float OooOooo() {
        return this.OooO0oO.OooOoO;
    }

    public void Oooo() {
        this.OooO0Oo = true;
    }

    public int Oooo0() {
        return this.Oooo00O;
    }

    public float Oooo000() {
        return this.OooO0oO.OooOoO0;
    }

    public float Oooo00O() {
        return this.OooO0oO.OooOo0o;
    }

    public float Oooo00o() {
        return this.OooO0oO.OooOo;
    }

    public View Oooo0O0() {
        return this.OooO0O0;
    }

    public final void Oooo0OO(C2164n7 c2164n7) {
        int iBinarySearch = Collections.binarySearch(this.OooOoO0, c2164n7);
        if (iBinarySearch == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(" KeyPath position \"");
            sb.append(c2164n7.OooOo0O);
            sb.append("\" outside of range");
        }
        this.OooOoO0.add((-iBinarySearch) - 1, c2164n7);
    }

    public String Oooo0o() {
        return this.OooO0O0.getContext().getResources().getResourceEntryName(this.OooO0O0.getId());
    }

    public boolean Oooo0o0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
        AbstractC1541eH.C1542OooO0Oo c1542OooO0Oo;
        boolean zOooOO0O;
        char c;
        float fOooOO0 = OooOO0(f, null);
        int i = this.Oooo0;
        if (i != AbstractC4893ooooOoo.OooO0o) {
            float f2 = 1.0f / i;
            float fFloor = ((float) Math.floor(fOooOO0 / f2)) * f2;
            float f3 = (fOooOO0 % f2) / f2;
            if (!Float.isNaN(this.Oooo0O0)) {
                f3 = (f3 + this.Oooo0O0) % 1.0f;
            }
            Interpolator interpolator = this.Oooo0OO;
            fOooOO0 = ((interpolator != null ? interpolator.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = fOooOO0;
        HashMap<String, YG> map = this.OooOoo;
        if (map != null) {
            Iterator<YG> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().OooOOO0(view, f4);
            }
        }
        HashMap<String, AbstractC1541eH> map2 = this.OooOoo0;
        if (map2 != null) {
            AbstractC1541eH.C1542OooO0Oo c1542OooO0Oo2 = null;
            boolean zOooOO0 = false;
            for (AbstractC1541eH abstractC1541eH : map2.values()) {
                if (abstractC1541eH instanceof AbstractC1541eH.C1542OooO0Oo) {
                    c1542OooO0Oo2 = (AbstractC1541eH.C1542OooO0Oo) abstractC1541eH;
                } else {
                    zOooOO0 |= abstractC1541eH.OooOO0(view, f4, j, c4898ooooo00);
                }
            }
            zOooOO0O = zOooOO0;
            c1542OooO0Oo = c1542OooO0Oo2;
        } else {
            c1542OooO0Oo = null;
            zOooOO0O = false;
        }
        AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr = this.OooOO0O;
        if (abstractC3387oO0o0oooArr != null) {
            double d = f4;
            abstractC3387oO0o0oooArr[0].OooO0Oo(d, this.OooOOoo);
            this.OooOO0O[0].OooO0oO(d, this.OooOo00);
            AbstractC3387oO0o0ooo abstractC3387oO0o0ooo = this.OooOO0o;
            if (abstractC3387oO0o0ooo != null) {
                double[] dArr = this.OooOOoo;
                if (dArr.length > 0) {
                    abstractC3387oO0o0ooo.OooO0Oo(d, dArr);
                    this.OooOO0o.OooO0oO(d, this.OooOo00);
                }
            }
            if (!this.Oooo0o0) {
                this.OooO0oO.OooOoO(f4, view, this.OooOOo, this.OooOOoo, this.OooOo00, null, this.OooO0Oo);
                this.OooO0Oo = false;
            }
            if (this.Oooo00O != AbstractC4893ooooOoo.OooO0o) {
                if (this.Oooo00o == null) {
                    this.Oooo00o = ((View) view.getParent()).findViewById(this.Oooo00O);
                }
                View view2 = this.Oooo00o;
                if (view2 != null) {
                    float top = (view2.getTop() + this.Oooo00o.getBottom()) / 2.0f;
                    float left = (this.Oooo00o.getLeft() + this.Oooo00o.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left2 = left - view.getLeft();
                        float top2 = top - view.getTop();
                        view.setPivotX(left2);
                        view.setPivotY(top2);
                    }
                }
            }
            HashMap<String, YG> map3 = this.OooOoo;
            if (map3 != null) {
                for (YG yg : map3.values()) {
                    if (yg instanceof YG.C1188OooO0Oo) {
                        double[] dArr2 = this.OooOo00;
                        if (dArr2.length > 1) {
                            ((YG.C1188OooO0Oo) yg).OooOOO(view, f4, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (c1542OooO0Oo != null) {
                double[] dArr3 = this.OooOo00;
                c = 1;
                zOooOO0O |= c1542OooO0Oo.OooOO0O(view, c4898ooooo00, f4, j, dArr3[0], dArr3[1]);
            } else {
                c = 1;
            }
            int i2 = 1;
            while (true) {
                AbstractC3387oO0o0ooo[] abstractC3387oO0o0oooArr2 = this.OooOO0O;
                if (i2 >= abstractC3387oO0o0oooArr2.length) {
                    break;
                }
                abstractC3387oO0o0oooArr2[i2].OooO0o0(d, this.OooOo);
                C3782oOo00O0O.OooO0O0(this.OooO0oO.Oooo00O.get(this.OooOo0[i2 - 1]), view, this.OooOo);
                i2++;
            }
            W6 w6 = this.OooO;
            if (w6.OooOo00 == 0) {
                if (f4 <= 0.0f) {
                    view.setVisibility(w6.OooOo0);
                } else if (f4 >= 1.0f) {
                    w6 = this.OooOO0;
                    view.setVisibility(w6.OooOo0);
                } else if (this.OooOO0.OooOo0 != w6.OooOo0) {
                    view.setVisibility(0);
                }
            }
            if (this.OooOooo != null) {
                int i3 = 0;
                while (true) {
                    O[] oArr = this.OooOooo;
                    if (i3 >= oArr.length) {
                        break;
                    }
                    oArr[i3].OooOoOO(f4, view);
                    i3++;
                }
            }
        } else {
            c = 1;
            C2164n7 c2164n7 = this.OooO0oO;
            float f5 = c2164n7.OooOo0o;
            C2164n7 c2164n8 = this.OooO0oo;
            float f6 = f5 + ((c2164n8.OooOo0o - f5) * f4);
            float f7 = c2164n7.OooOo;
            float f8 = f7 + ((c2164n8.OooOo - f7) * f4);
            float f9 = c2164n7.OooOoO0;
            float f10 = c2164n8.OooOoO0;
            float f11 = c2164n7.OooOoO;
            float f12 = c2164n8.OooOoO;
            float f13 = f6 + 0.5f;
            int i4 = (int) f13;
            float f14 = f8 + 0.5f;
            int i5 = (int) f14;
            int i6 = (int) (f13 + ((f10 - f9) * f4) + f9);
            int i7 = (int) (f14 + ((f12 - f11) * f4) + f11);
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if (f10 != f9 || f12 != f11 || this.OooO0Oo) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                this.OooO0Oo = false;
            }
            view.layout(i4, i5, i6, i7);
        }
        HashMap<String, JG> map4 = this.OooOooO;
        if (map4 != null) {
            for (JG jg : map4.values()) {
                if (jg instanceof JG.C0680OooO0Oo) {
                    double[] dArr4 = this.OooOo00;
                    ((JG.C0680OooO0Oo) jg).OooOOO(view, f4, dArr4[0], dArr4[c]);
                } else {
                    jg.OooOOO0(view, f4);
                }
            }
        }
        return zOooOO0O;
    }

    public void Oooo0oO(View view, AbstractC4920ooooooOo abstractC4920ooooooOo, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        C2164n7 c2164n7 = this.OooO0oO;
        float f3 = c2164n7.OooOo0o;
        rectF.left = f3;
        float f4 = c2164n7.OooOo;
        rectF.top = f4;
        rectF.right = f3 + c2164n7.OooOoO0;
        rectF.bottom = f4 + c2164n7.OooOoO;
        RectF rectF2 = new RectF();
        C2164n7 c2164n8 = this.OooO0oo;
        float f5 = c2164n8.OooOo0o;
        rectF2.left = f5;
        float f6 = c2164n8.OooOo;
        rectF2.top = f6;
        rectF2.right = f5 + c2164n8.OooOoO0;
        rectF2.bottom = f6 + c2164n8.OooOoO;
        abstractC4920ooooooOo.OooOOoo(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    public final void Oooo0oo(C2164n7 c2164n7) {
        c2164n7.OooOo((int) this.OooO0O0.getX(), (int) this.OooO0O0.getY(), this.OooO0O0.getWidth(), this.OooO0O0.getHeight());
    }

    public void OoooO(Rect rect, androidx.constraintlayout.widget.OooO0o oooO0o, int i, int i2) {
        int i3 = oooO0o.OooO0o0;
        if (i3 != 0) {
            OoooO00(rect, this.OooO00o, i3, i, i2);
            rect = this.OooO00o;
        }
        C2164n7 c2164n7 = this.OooO0oo;
        c2164n7.OooOo0 = 1.0f;
        c2164n7.OooOo0O = 1.0f;
        Oooo0oo(c2164n7);
        this.OooO0oo.OooOo(rect.left, rect.top, rect.width(), rect.height());
        this.OooO0oo.OooO0OO(oooO0o.o00ooo(this.OooO0OO));
        this.OooOO0.OooOOo(rect, oooO0o, i3, this.OooO0OO);
    }

    public void OoooO0(View view) {
        C2164n7 c2164n7 = this.OooO0oO;
        c2164n7.OooOo0 = 0.0f;
        c2164n7.OooOo0O = 0.0f;
        this.Oooo0o0 = true;
        c2164n7.OooOo(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.OooO0oo.OooOo(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.OooO.OooOOoo(view);
        this.OooOO0.OooOOoo(view);
    }

    public void OoooO00(Rect rect, Rect rect2, int i, int i2, int i3) {
        int i4;
        int iWidth;
        int i5;
        int i6;
        int i7;
        if (i != 1) {
            if (i == 2) {
                i5 = rect.left + rect.right;
                i6 = rect.top;
                i7 = rect.bottom;
            } else if (i == 3) {
                i4 = rect.left + rect.right;
                iWidth = ((rect.height() / 2) + rect.top) - (i4 / 2);
            } else {
                if (i != 4) {
                    return;
                }
                i5 = rect.left + rect.right;
                i6 = rect.bottom;
                i7 = rect.top;
            }
            rect2.left = i2 - (((i6 + i7) + rect.width()) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
        }
        i4 = rect.left + rect.right;
        iWidth = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.left = iWidth;
        rect2.top = i3 - ((i4 + rect.height()) / 2);
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    public void OoooO0O(int i) {
        this.OooO0oO.OooOo00 = i;
    }

    public void OoooOO0(int i) {
        this.Oooo000 = i;
    }

    public void OoooOOO(Rect rect, androidx.constraintlayout.widget.OooO0o oooO0o, int i, int i2) {
        int i3 = oooO0o.OooO0o0;
        if (i3 != 0) {
            OoooO00(rect, this.OooO00o, i3, i, i2);
        }
        C2164n7 c2164n7 = this.OooO0oO;
        c2164n7.OooOo0 = 0.0f;
        c2164n7.OooOo0O = 0.0f;
        Oooo0oo(c2164n7);
        this.OooO0oO.OooOo(rect.left, rect.top, rect.width(), rect.height());
        androidx.constraintlayout.widget.OooO0o.OooO00o oooO00oO00ooo = oooO0o.o00ooo(this.OooO0OO);
        this.OooO0oO.OooO0OO(oooO00oO00ooo);
        this.OooOOO0 = oooO00oO00ooo.OooO0Oo.OooO0oO;
        this.OooO.OooOOo(rect, oooO0o, i3, this.OooO0OO);
        this.Oooo00O = oooO00oO00ooo.OooO0o.OooO;
        androidx.constraintlayout.widget.OooO0o.OooO0OO oooO0OO = oooO00oO00ooo.OooO0Oo;
        this.Oooo0 = oooO0OO.OooOO0O;
        this.Oooo0O0 = oooO0OO.OooOO0;
        Context context = this.OooO0O0.getContext();
        androidx.constraintlayout.widget.OooO0o.OooO0OO oooO0OO2 = oooO00oO00ooo.OooO0Oo;
        this.Oooo0OO = OooOo0O(context, oooO0OO2.OooOOO0, oooO0OO2.OooOO0o, oooO0OO2.OooOOO);
    }

    public void OoooOOo(ZG zg, View view, int i, int i2, int i3) {
        int iOooO0O0;
        C2164n7 c2164n7 = this.OooO0oO;
        c2164n7.OooOo0 = 0.0f;
        c2164n7.OooOo0O = 0.0f;
        Rect rect = new Rect();
        if (i != 1) {
            if (i == 2) {
                int i4 = zg.OooO0O0 + zg.OooO0Oo;
                rect.left = i3 - (((zg.OooO0OO + zg.OooO0o0) + zg.OooO0OO()) / 2);
                iOooO0O0 = (i4 - zg.OooO0O0()) / 2;
            }
            this.OooO0oO.OooOo(rect.left, rect.top, rect.width(), rect.height());
            this.OooO.OooOOo0(rect, view, i, zg.OooO00o);
        }
        int i5 = zg.OooO0O0 + zg.OooO0Oo;
        rect.left = ((zg.OooO0OO + zg.OooO0o0) - zg.OooO0OO()) / 2;
        iOooO0O0 = i2 - ((i5 + zg.OooO0O0()) / 2);
        rect.top = iOooO0O0;
        rect.right = rect.left + zg.OooO0OO();
        rect.bottom = rect.top + zg.OooO0O0();
        this.OooO0oO.OooOo(rect.left, rect.top, rect.width(), rect.height());
        this.OooO.OooOOo0(rect, view, i, zg.OooO00o);
    }

    public void OoooOo0(int i) {
        this.Oooo00O = i;
        this.Oooo00o = null;
    }

    public void OoooOoO(View view) {
        this.OooO0O0 = view;
        this.OooO0OO = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.OooO0O0) {
            this.OooO0o0 = ((ConstraintLayout.OooO0O0) layoutParams).OooO00o();
        }
    }

    public void OoooOoo(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        androidx.constraintlayout.widget.OooO0O0 oooO0O0;
        AbstractC1541eH abstractC1541eHOooO;
        androidx.constraintlayout.widget.OooO0O0 oooO0O1;
        Integer num;
        YG ygOooOO0o;
        androidx.constraintlayout.widget.OooO0O0 oooO0O2;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i3 = this.Oooo000;
        if (i3 != AbstractC4893ooooOoo.OooO0o) {
            this.OooO0oO.OooOoo = i3;
        }
        this.OooO.OooOO0(this.OooOO0, hashSet2);
        ArrayList<AbstractC4893ooooOoo> arrayList2 = this.OooOoOO;
        if (arrayList2 != null) {
            arrayList = null;
            for (AbstractC4893ooooOoo abstractC4893ooooOoo : arrayList2) {
                if (abstractC4893ooooOoo instanceof C4919ooooooOO) {
                    C4919ooooooOO c4919ooooooOO = (C4919ooooooOO) abstractC4893ooooOoo;
                    Oooo0OO(new C2164n7(i, i2, c4919ooooooOO, this.OooO0oO, this.OooO0oo));
                    int i4 = c4919ooooooOO.OooOooO;
                    if (i4 != AbstractC4893ooooOoo.OooO0o) {
                        this.OooO0o = i4;
                    }
                } else if (abstractC4893ooooOoo instanceof C4901oooooO0) {
                    abstractC4893ooooOoo.OooO0Oo(hashSet3);
                } else if (abstractC4893ooooOoo instanceof C4922oooooooo) {
                    abstractC4893ooooOoo.OooO0Oo(hashSet);
                } else if (abstractC4893ooooOoo instanceof O) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((O) abstractC4893ooooOoo);
                } else {
                    abstractC4893ooooOoo.OooO(map);
                    abstractC4893ooooOoo.OooO0Oo(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.OooOooo = (O[]) arrayList.toArray(new O[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.OooOoo = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (AbstractC4893ooooOoo abstractC4893ooooOoo2 : this.OooOoOO) {
                        HashMap<String, androidx.constraintlayout.widget.OooO0O0> map2 = abstractC4893ooooOoo2.OooO0o0;
                        if (map2 != null && (oooO0O2 = map2.get(str2)) != null) {
                            sparseArray.append(abstractC4893ooooOoo2.OooO00o, oooO0O2);
                        }
                    }
                    ygOooOO0o = YG.OooOO0O(str, sparseArray);
                } else {
                    ygOooOO0o = YG.OooOO0o(str);
                }
                if (ygOooOO0o != null) {
                    ygOooOO0o.OooO(str);
                    this.OooOoo.put(str, ygOooOO0o);
                }
            }
            ArrayList<AbstractC4893ooooOoo> arrayList3 = this.OooOoOO;
            if (arrayList3 != null) {
                for (AbstractC4893ooooOoo abstractC4893ooooOoo3 : arrayList3) {
                    if (abstractC4893ooooOoo3 instanceof C4899ooooo000) {
                        abstractC4893ooooOoo3.OooO00o(this.OooOoo);
                    }
                }
            }
            this.OooO.OooO0OO(this.OooOoo, 0);
            this.OooOO0.OooO0OO(this.OooOoo, 100);
            for (String str3 : this.OooOoo.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                YG yg = this.OooOoo.get(str3);
                if (yg != null) {
                    yg.OooOO0(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.OooOoo0 == null) {
                this.OooOoo0 = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.OooOoo0.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (AbstractC4893ooooOoo abstractC4893ooooOoo4 : this.OooOoOO) {
                            HashMap<String, androidx.constraintlayout.widget.OooO0O0> map3 = abstractC4893ooooOoo4.OooO0o0;
                            if (map3 != null && (oooO0O1 = map3.get(str5)) != null) {
                                sparseArray2.append(abstractC4893ooooOoo4.OooO00o, oooO0O1);
                            }
                        }
                        abstractC1541eHOooO = AbstractC1541eH.OooO0oo(str4, sparseArray2);
                    } else {
                        abstractC1541eHOooO = AbstractC1541eH.OooO(str4, j);
                    }
                    if (abstractC1541eHOooO != null) {
                        abstractC1541eHOooO.OooO0o0(str4);
                        this.OooOoo0.put(str4, abstractC1541eHOooO);
                    }
                }
            }
            ArrayList<AbstractC4893ooooOoo> arrayList4 = this.OooOoOO;
            if (arrayList4 != null) {
                for (AbstractC4893ooooOoo abstractC4893ooooOoo5 : arrayList4) {
                    if (abstractC4893ooooOoo5 instanceof C4922oooooooo) {
                        ((C4922oooooooo) abstractC4893ooooOoo5).OoooOOO(this.OooOoo0);
                    }
                }
            }
            for (String str6 : this.OooOoo0.keySet()) {
                this.OooOoo0.get(str6).OooO0o(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.OooOoO0.size();
        int i5 = size + 2;
        C2164n7[] c2164n7Arr = new C2164n7[i5];
        c2164n7Arr[0] = this.OooO0oO;
        c2164n7Arr[size + 1] = this.OooO0oo;
        if (this.OooOoO0.size() > 0 && this.OooO0o == -1) {
            this.OooO0o = 0;
        }
        Iterator<C2164n7> it = this.OooOoO0.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            c2164n7Arr[i6] = it.next();
            i6++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.OooO0oo.Oooo00O.keySet()) {
            if (this.OooO0oO.Oooo00O.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.OooOo0 = strArr2;
        this.OooOo0O = new int[strArr2.length];
        int i7 = 0;
        while (true) {
            strArr = this.OooOo0;
            if (i7 >= strArr.length) {
                break;
            }
            String str8 = strArr[i7];
            this.OooOo0O[i7] = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                if (c2164n7Arr[i8].Oooo00O.containsKey(str8) && (oooO0O0 = c2164n7Arr[i8].Oooo00O.get(str8)) != null) {
                    int[] iArr = this.OooOo0O;
                    iArr[i7] = iArr[i7] + oooO0O0.OooOOOo();
                    break;
                }
            }
            i7++;
        }
        boolean z = c2164n7Arr[0].OooOoo != AbstractC4893ooooOoo.OooO0o;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 1; i9 < i5; i9++) {
            c2164n7Arr[i9].OooO0oo(c2164n7Arr[i9 - 1], zArr, this.OooOo0, z);
        }
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11++) {
            if (zArr[i11]) {
                i10++;
            }
        }
        this.OooOOo = new int[i10];
        int i12 = 2;
        int iMax = Math.max(2, i10);
        this.OooOOoo = new double[iMax];
        this.OooOo00 = new double[iMax];
        int i13 = 0;
        for (int i14 = 1; i14 < length; i14++) {
            if (zArr[i14]) {
                this.OooOOo[i13] = i14;
                i13++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, this.OooOOo.length);
        double[] dArr2 = new double[i5];
        for (int i15 = 0; i15 < i5; i15++) {
            c2164n7Arr[i15].OooOO0(dArr[i15], this.OooOOo);
            dArr2[i15] = c2164n7Arr[i15].OooOo0;
        }
        int i16 = 0;
        while (true) {
            int[] iArr2 = this.OooOOo;
            if (i16 >= iArr2.length) {
                break;
            }
            if (iArr2[i16] < C2164n7.OoooOOo.length) {
                String str9 = C2164n7.OoooOOo[this.OooOOo[i16]] + " [";
                for (int i17 = 0; i17 < i5; i17++) {
                    str9 = str9 + dArr[i17][i16];
                }
            }
            i16++;
        }
        this.OooOO0O = new AbstractC3387oO0o0ooo[this.OooOo0.length + 1];
        int i18 = 0;
        while (true) {
            String[] strArr3 = this.OooOo0;
            if (i18 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i18];
            int i19 = 0;
            double[] dArr3 = null;
            int i20 = 0;
            double[][] dArr4 = null;
            while (i19 < i5) {
                if (c2164n7Arr[i19].OooOOo(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i5];
                        int[] iArr3 = new int[i12];
                        iArr3[c] = c2164n7Arr[i19].OooOOOo(str10);
                        iArr3[0] = i5;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    C2164n7 c2164n7 = c2164n7Arr[i19];
                    dArr3[i20] = c2164n7.OooOo0;
                    c2164n7.OooOOOO(str10, dArr4[i20], 0);
                    i20++;
                }
                i19++;
                dArr = dArr;
                i12 = 2;
                c = 1;
            }
            i18++;
            this.OooOO0O[i18] = AbstractC3387oO0o0ooo.OooO00o(this.OooO0o, Arrays.copyOf(dArr3, i20), (double[][]) Arrays.copyOf(dArr4, i20));
            dArr = dArr;
            i12 = 2;
            c = 1;
        }
        this.OooOO0O[0] = AbstractC3387oO0o0ooo.OooO00o(this.OooO0o, dArr2, dArr);
        if (c2164n7Arr[0].OooOoo != AbstractC4893ooooOoo.OooO0o) {
            int[] iArr4 = new int[i5];
            double[] dArr5 = new double[i5];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, 2);
            for (int i21 = 0; i21 < i5; i21++) {
                C2164n7 c2164n8 = c2164n7Arr[i21];
                iArr4[i21] = c2164n8.OooOoo;
                dArr5[i21] = c2164n8.OooOo0;
                double[] dArr7 = dArr6[i21];
                dArr7[0] = c2164n8.OooOo0o;
                dArr7[1] = c2164n8.OooOo;
            }
            this.OooOO0o = AbstractC3387oO0o0ooo.OooO0O0(iArr4, dArr5, dArr6);
        }
        this.OooOooO = new HashMap<>();
        if (this.OooOoOO != null) {
            float fOooOooO = Float.NaN;
            for (String str11 : hashSet3) {
                JG jgOooOO0o = JG.OooOO0o(str11);
                if (jgOooOO0o != null) {
                    if (jgOooOO0o.OooOO0O() && Float.isNaN(fOooOooO)) {
                        fOooOooO = OooOooO();
                    }
                    jgOooOO0o.OooO(str11);
                    this.OooOooO.put(str11, jgOooOO0o);
                }
            }
            for (AbstractC4893ooooOoo abstractC4893ooooOoo6 : this.OooOoOO) {
                if (abstractC4893ooooOoo6 instanceof C4901oooooO0) {
                    ((C4901oooooO0) abstractC4893ooooOoo6).OoooOoo(this.OooOooO);
                }
            }
            Iterator<JG> it2 = this.OooOooO.values().iterator();
            while (it2.hasNext()) {
                it2.next().OooOO0(fOooOooO);
            }
        }
    }

    public void Ooooo00(Z6 z6) {
        this.OooO0oO.OooOoOO(z6, z6.OooO0oO);
        this.OooO0oo.OooOoOO(z6, z6.OooO0oo);
    }

    public void o000oOoO(View view) {
        C2164n7 c2164n7 = this.OooO0oO;
        c2164n7.OooOo0 = 0.0f;
        c2164n7.OooOo0O = 0.0f;
        c2164n7.OooOo(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.OooO.OooOOoo(view);
    }

    public String toString() {
        return " start: x: " + this.OooO0oO.OooOo0o + " y: " + this.OooO0oO.OooOo + " end: x: " + this.OooO0oo.OooOo0o + " y: " + this.OooO0oo.OooOo;
    }
}
