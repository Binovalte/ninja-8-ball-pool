package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class X6 implements Comparable<X6> {
    public static final boolean OoooOOO = false;
    public static final int OoooOOo = 1;
    public static final int OoooOo0 = 2;
    public static String[] OoooOoO = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final String o000oOoO = "MotionPaths";
    public int OooOo0;
    public C3699oOOoO Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;
    public float Oooo0o;
    public float Oooo0o0;
    public float Oooo0oO;
    public float OooOOoo = 1.0f;
    public int OooOo00 = 0;
    public boolean OooOo0O = false;
    public float OooOo0o = 0.0f;
    public float OooOo = 0.0f;
    public float OooOoO0 = 0.0f;
    public float OooOoO = 0.0f;
    public float OooOoOO = 1.0f;
    public float OooOoo0 = 1.0f;
    public float OooOoo = Float.NaN;
    public float OooOooO = Float.NaN;
    public float OooOooo = 0.0f;
    public float Oooo000 = 0.0f;
    public float Oooo00O = 0.0f;
    public int Oooo0 = 0;
    public float Oooo0oo = Float.NaN;
    public float Oooo = Float.NaN;
    public int OoooO00 = -1;
    public LinkedHashMap<String, C3392oO0oO00o> OoooO0 = new LinkedHashMap<>();
    public int OoooO0O = 0;
    public double[] OoooO = new double[18];
    public double[] OoooOO0 = new double[18];

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void OooO0OO(HashMap<String, AbstractC0461Au> map, int i) {
        String str;
        for (String str2 : map.keySet()) {
            AbstractC0461Au abstractC0461Au = map.get(str2);
            str2.hashCode();
            byte b = -1;
            switch (str2.hashCode()) {
                case -1249320806:
                    if (str2.equals("rotationX")) {
                        b = 0;
                    }
                    break;
                case -1249320805:
                    if (str2.equals("rotationY")) {
                        b = 1;
                    }
                    break;
                case -1249320804:
                    if (str2.equals("rotationZ")) {
                        b = 2;
                    }
                    break;
                case -1225497657:
                    if (str2.equals("translationX")) {
                        b = 3;
                    }
                    break;
                case -1225497656:
                    if (str2.equals("translationY")) {
                        b = 4;
                    }
                    break;
                case -1225497655:
                    if (str2.equals("translationZ")) {
                        b = 5;
                    }
                    break;
                case -1001078227:
                    if (str2.equals("progress")) {
                        b = 6;
                    }
                    break;
                case -987906986:
                    if (str2.equals("pivotX")) {
                        b = 7;
                    }
                    break;
                case -987906985:
                    if (str2.equals("pivotY")) {
                        b = 8;
                    }
                    break;
                case -908189618:
                    if (str2.equals("scaleX")) {
                        b = 9;
                    }
                    break;
                case -908189617:
                    if (str2.equals("scaleY")) {
                        b = 10;
                    }
                    break;
                case 92909918:
                    if (str2.equals("alpha")) {
                        b = 11;
                    }
                    break;
                case 803192288:
                    if (str2.equals("pathRotate")) {
                        b = 12;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (b) {
                case 0:
                    if (!Float.isNaN(this.OooOoO0)) {
                        f2 = this.OooOoO0;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.OooOoO)) {
                        f2 = this.OooOoO;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.OooOo)) {
                        f2 = this.OooOo;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.OooOooo)) {
                        f2 = this.OooOooo;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.Oooo000)) {
                        f2 = this.Oooo000;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.Oooo00O)) {
                        f2 = this.Oooo00O;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.Oooo)) {
                        f2 = this.Oooo;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 7:
                    if (!Float.isNaN(this.OooOoo)) {
                        f2 = this.OooOoo;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 8:
                    if (!Float.isNaN(this.OooOooO)) {
                        f2 = this.OooOooO;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                case 9:
                    if (!Float.isNaN(this.OooOoOO)) {
                        f = this.OooOoOO;
                    }
                    abstractC0461Au.OooO0oO(i, f);
                    break;
                case 10:
                    if (!Float.isNaN(this.OooOoo0)) {
                        f = this.OooOoo0;
                    }
                    abstractC0461Au.OooO0oO(i, f);
                    break;
                case 11:
                    if (!Float.isNaN(this.OooOOoo)) {
                        f = this.OooOOoo;
                    }
                    abstractC0461Au.OooO0oO(i, f);
                    break;
                case 12:
                    if (!Float.isNaN(this.Oooo0oo)) {
                        f2 = this.Oooo0oo;
                    }
                    abstractC0461Au.OooO0oO(i, f2);
                    break;
                default:
                    if (str2.startsWith("CUSTOM")) {
                        String str3 = str2.split(",")[1];
                        if (this.OoooO0.containsKey(str3)) {
                            C3392oO0oO00o c3392oO0oO00o = this.OoooO0.get(str3);
                            if (abstractC0461Au instanceof AbstractC0461Au.OooO0OO) {
                                ((AbstractC0461Au.OooO0OO) abstractC0461Au).OooOO0O(i, c3392oO0oO00o);
                            } else {
                                str = str2 + " ViewSpline not a CustomSet frame = " + i + ", value" + c3392oO0oO00o.OooOOO() + abstractC0461Au;
                            }
                        }
                    } else {
                        str = "UNKNOWN spline " + str2;
                    }
                    C1805iF.OooO0o("MotionPaths", str);
                    break;
            }
        }
    }

    public void OooO0Oo(C5393w7 c5393w7) {
        this.OooOo0 = c5393w7.OooOoo0();
        this.OooOOoo = c5393w7.OooOoo0() != 4 ? 0.0f : c5393w7.OooO0oO();
        this.OooOo0O = false;
        this.OooOo = c5393w7.OooOo00();
        this.OooOoO0 = c5393w7.OooOOo();
        this.OooOoO = c5393w7.OooOOoo();
        this.OooOoOO = c5393w7.OooOo0();
        this.OooOoo0 = c5393w7.OooOo0O();
        this.OooOoo = c5393w7.OooOOOO();
        this.OooOooO = c5393w7.OooOOOo();
        this.OooOooo = c5393w7.OooOo();
        this.Oooo000 = c5393w7.OooOoO0();
        this.Oooo00O = c5393w7.OooOoO();
        for (String str : c5393w7.OooOO0()) {
            C3392oO0oO00o c3392oO0oO00oOooO = c5393w7.OooO(str);
            if (c3392oO0oO00oOooO != null && c3392oO0oO00oOooO.OooOOo0()) {
                this.OoooO0.put(str, c3392oO0oO00oOooO);
            }
        }
    }

    public final boolean OooO0o(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public int compareTo(X6 x6) {
        return Float.compare(this.Oooo0O0, x6.Oooo0O0);
    }

    public void OooO0oo(X6 x6, HashSet<String> hashSet) {
        if (OooO0o(this.OooOOoo, x6.OooOOoo)) {
            hashSet.add("alpha");
        }
        if (OooO0o(this.OooOo0o, x6.OooOo0o)) {
            hashSet.add("translationZ");
        }
        int i = this.OooOo0;
        int i2 = x6.OooOo0;
        if (i != i2 && this.OooOo00 == 0 && (i == 4 || i2 == 4)) {
            hashSet.add("alpha");
        }
        if (OooO0o(this.OooOo, x6.OooOo)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.Oooo0oo) || !Float.isNaN(x6.Oooo0oo)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.Oooo) || !Float.isNaN(x6.Oooo)) {
            hashSet.add("progress");
        }
        if (OooO0o(this.OooOoO0, x6.OooOoO0)) {
            hashSet.add("rotationX");
        }
        if (OooO0o(this.OooOoO, x6.OooOoO)) {
            hashSet.add("rotationY");
        }
        if (OooO0o(this.OooOoo, x6.OooOoo)) {
            hashSet.add("pivotX");
        }
        if (OooO0o(this.OooOooO, x6.OooOooO)) {
            hashSet.add("pivotY");
        }
        if (OooO0o(this.OooOoOO, x6.OooOoOO)) {
            hashSet.add("scaleX");
        }
        if (OooO0o(this.OooOoo0, x6.OooOoo0)) {
            hashSet.add("scaleY");
        }
        if (OooO0o(this.OooOooo, x6.OooOooo)) {
            hashSet.add("translationX");
        }
        if (OooO0o(this.Oooo000, x6.Oooo000)) {
            hashSet.add("translationY");
        }
        if (OooO0o(this.Oooo00O, x6.Oooo00O)) {
            hashSet.add("translationZ");
        }
        if (OooO0o(this.OooOo0o, x6.OooOo0o)) {
            hashSet.add("elevation");
        }
    }

    public void OooOO0(X6 x6, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | OooO0o(this.Oooo0O0, x6.Oooo0O0);
        zArr[1] = zArr[1] | OooO0o(this.Oooo0OO, x6.Oooo0OO);
        zArr[2] = zArr[2] | OooO0o(this.Oooo0o0, x6.Oooo0o0);
        zArr[3] = zArr[3] | OooO0o(this.Oooo0o, x6.Oooo0o);
        zArr[4] = OooO0o(this.Oooo0oO, x6.Oooo0oO) | zArr[4];
    }

    public void OooOO0O(double[] dArr, int[] iArr) {
        int i = 0;
        float[] fArr = {this.Oooo0O0, this.Oooo0OO, this.Oooo0o0, this.Oooo0o, this.Oooo0oO, this.OooOOoo, this.OooOo0o, this.OooOo, this.OooOoO0, this.OooOoO, this.OooOoOO, this.OooOoo0, this.OooOoo, this.OooOooO, this.OooOooo, this.Oooo000, this.Oooo00O, this.Oooo0oo};
        for (int i2 : iArr) {
            if (i2 < 18) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public int OooOO0o(String str, double[] dArr, int i) {
        C3392oO0oO00o c3392oO0oO00o = this.OoooO0.get(str);
        if (c3392oO0oO00o.OooOOo() == 1) {
            dArr[i] = c3392oO0oO00o.OooOOO();
            return 1;
        }
        int iOooOOo = c3392oO0oO00o.OooOOo();
        float[] fArr = new float[iOooOOo];
        c3392oO0oO00o.OooOOOO(fArr);
        int i2 = 0;
        while (i2 < iOooOOo) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iOooOOo;
    }

    public boolean OooOOO(String str) {
        return this.OoooO0.containsKey(str);
    }

    public int OooOOO0(String str) {
        return this.OoooO0.get(str).OooOOo();
    }

    public void OooOOOO(float f, float f2, float f3, float f4) {
        this.Oooo0OO = f;
        this.Oooo0o0 = f2;
        this.Oooo0o = f3;
        this.Oooo0oO = f4;
    }

    public void OooOOOo(C5393w7 c5393w7) {
        OooOOOO(c5393w7.OooOooo(), c5393w7.Oooo000(), c5393w7.OooOooO(), c5393w7.OooOO0O());
        OooO0Oo(c5393w7);
    }

    public void OooOOo0(C1174Xk c1174Xk, C5393w7 c5393w7, int i, float f) {
        float f2;
        OooOOOO(c1174Xk.OooO0O0, c1174Xk.OooO0Oo, c1174Xk.OooO0O0(), c1174Xk.OooO00o());
        OooO0Oo(c5393w7);
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        if (i == 1) {
            f2 = f - 90.0f;
        } else if (i != 2) {
            return;
        } else {
            f2 = f + 90.0f;
        }
        this.OooOo = f2;
    }
}
