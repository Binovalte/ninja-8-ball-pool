package com.ninja.engine;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class W6 implements Comparable<W6> {
    public static final boolean OoooOOO = false;
    public static final int OoooOOo = 1;
    public static final int OoooOo0 = 2;
    public static String[] OoooOoO = {"position", "x", "y", "width", "height", "pathRotate"};
    public static final String o000oOoO = "MotionPaths";
    public int OooOo0;
    public float Oooo;
    public C3699oOOoO Oooo0o0;
    public float Oooo0oO;
    public float Oooo0oo;
    public float OoooO0;
    public float OoooO00;
    public float OooOOoo = 0.0f;
    public int OooOo00 = 0;
    public LinkedHashMap<String, androidx.constraintlayout.widget.OooO0O0> OooOo0O = new LinkedHashMap<>();
    public int OooOo0o = 0;
    public double[] OooOo = new double[18];
    public double[] OooOoO0 = new double[18];
    public float OooOoO = 1.0f;
    public boolean OooOoOO = false;
    public float OooOoo0 = 0.0f;
    public float OooOoo = 0.0f;
    public float OooOooO = 0.0f;
    public float OooOooo = 1.0f;
    public float Oooo000 = 1.0f;
    public float Oooo00O = Float.NaN;
    public float Oooo00o = Float.NaN;
    public float Oooo0 = 0.0f;
    public float Oooo0O0 = 0.0f;
    public float Oooo0OO = 0.0f;
    public int Oooo0o = 0;
    public float OoooO0O = Float.NaN;
    public float OoooO = Float.NaN;
    public int OoooOO0 = -1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void OooO0OO(HashMap<String, YG> map, int i) {
        for (String str : map.keySet()) {
            YG yg = map.get(str);
            if (yg != null) {
                str.hashCode();
                byte b = -1;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            b = 0;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            b = 1;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b = 7;
                        }
                        break;
                    case -760884510:
                        if (str.equals(AbstractC4893ooooOoo.OooOO0o)) {
                            b = 8;
                        }
                        break;
                    case -760884509:
                        if (str.equals(AbstractC4893ooooOoo.OooOOO0)) {
                            b = 9;
                        }
                        break;
                    case -40300674:
                        if (str.equals(AbstractC4893ooooOoo.OooO)) {
                            b = 10;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b = 11;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b = 12;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b = Xv.OooOo;
                        }
                        break;
                }
                float f = 1.0f;
                float f2 = 0.0f;
                switch (b) {
                    case 0:
                        if (!Float.isNaN(this.OooOooO)) {
                            f2 = this.OooOooO;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 1:
                        if (!Float.isNaN(this.OooOOoo)) {
                            f2 = this.OooOOoo;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 2:
                        if (!Float.isNaN(this.Oooo0)) {
                            f2 = this.Oooo0;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 3:
                        if (!Float.isNaN(this.Oooo0O0)) {
                            f2 = this.Oooo0O0;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 4:
                        if (!Float.isNaN(this.Oooo0OO)) {
                            f2 = this.Oooo0OO;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 5:
                        if (!Float.isNaN(this.OoooO)) {
                            f2 = this.OoooO;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 6:
                        if (!Float.isNaN(this.OooOooo)) {
                            f = this.OooOooo;
                        }
                        yg.OooO0oO(i, f);
                        break;
                    case 7:
                        if (!Float.isNaN(this.Oooo000)) {
                            f = this.Oooo000;
                        }
                        yg.OooO0oO(i, f);
                        break;
                    case 8:
                        if (!Float.isNaN(this.Oooo00O)) {
                            f2 = this.Oooo00O;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 9:
                        if (!Float.isNaN(this.Oooo00o)) {
                            f2 = this.Oooo00o;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 10:
                        if (!Float.isNaN(this.OooOoo)) {
                            f2 = this.OooOoo;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 11:
                        if (!Float.isNaN(this.OooOoo0)) {
                            f2 = this.OooOoo0;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 12:
                        if (!Float.isNaN(this.OoooO0O)) {
                            f2 = this.OoooO0O;
                        }
                        yg.OooO0oO(i, f2);
                        break;
                    case 13:
                        if (!Float.isNaN(this.OooOoO)) {
                            f = this.OooOoO;
                        }
                        yg.OooO0oO(i, f);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            if (this.OooOo0O.containsKey(str2)) {
                                androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooOo0O.get(str2);
                                if (yg instanceof YG.OooO0O0) {
                                    ((YG.OooO0O0) yg).OooOOO(i, oooO0O0);
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str);
                                    sb.append(" ViewSpline not a CustomSet frame = ");
                                    sb.append(i);
                                    sb.append(", value");
                                    sb.append(oooO0O0.OooOO0O());
                                    sb.append(yg);
                                }
                            }
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("UNKNOWN spline ");
                            sb2.append(str);
                        }
                        break;
                }
            }
        }
    }

    public void OooO0Oo(View view) {
        this.OooOo0 = view.getVisibility();
        this.OooOoO = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.OooOoOO = false;
        this.OooOoo0 = view.getElevation();
        this.OooOoo = view.getRotation();
        this.OooOooO = view.getRotationX();
        this.OooOOoo = view.getRotationY();
        this.OooOooo = view.getScaleX();
        this.Oooo000 = view.getScaleY();
        this.Oooo00O = view.getPivotX();
        this.Oooo00o = view.getPivotY();
        this.Oooo0 = view.getTranslationX();
        this.Oooo0O0 = view.getTranslationY();
        this.Oooo0OO = view.getTranslationZ();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public int compareTo(W6 w6) {
        return Float.compare(this.Oooo0oO, w6.Oooo0oO);
    }

    public void OooO0o0(androidx.constraintlayout.widget.OooO0o.OooO00o oooO00o) {
        androidx.constraintlayout.widget.OooO0o.C0214OooO0Oo c0214OooO0Oo = oooO00o.OooO0OO;
        int i = c0214OooO0Oo.OooO0OO;
        this.OooOo00 = i;
        int i2 = c0214OooO0Oo.OooO0O0;
        this.OooOo0 = i2;
        this.OooOoO = (i2 == 0 || i != 0) ? c0214OooO0Oo.OooO0Oo : 0.0f;
        androidx.constraintlayout.widget.OooO0o.C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
        this.OooOoOO = c0215OooO0o0.OooOOO0;
        this.OooOoo0 = c0215OooO0o0.OooOOO;
        this.OooOoo = c0215OooO0o0.OooO0O0;
        this.OooOooO = c0215OooO0o0.OooO0OO;
        this.OooOOoo = c0215OooO0o0.OooO0Oo;
        this.OooOooo = c0215OooO0o0.OooO0o0;
        this.Oooo000 = c0215OooO0o0.OooO0o;
        this.Oooo00O = c0215OooO0o0.OooO0oO;
        this.Oooo00o = c0215OooO0o0.OooO0oo;
        this.Oooo0 = c0215OooO0o0.OooOO0;
        this.Oooo0O0 = c0215OooO0o0.OooOO0O;
        this.Oooo0OO = c0215OooO0o0.OooOO0o;
        this.Oooo0o0 = C3699oOOoO.OooO0OO(oooO00o.OooO0Oo.OooO0Oo);
        androidx.constraintlayout.widget.OooO0o.OooO0OO oooO0OO = oooO00o.OooO0Oo;
        this.OoooO0O = oooO0OO.OooO;
        this.Oooo0o = oooO0OO.OooO0o;
        this.OoooOO0 = oooO0OO.OooO0O0;
        this.OoooO = oooO00o.OooO0OO.OooO0o0;
        for (String str : oooO00o.OooO0oO.keySet()) {
            androidx.constraintlayout.widget.OooO0O0 oooO0O0 = oooO00o.OooO0oO.get(str);
            if (oooO0O0.OooOOO()) {
                this.OooOo0O.put(str, oooO0O0);
            }
        }
    }

    public final boolean OooO0oo(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public void OooOO0(W6 w6, HashSet<String> hashSet) {
        if (OooO0oo(this.OooOoO, w6.OooOoO)) {
            hashSet.add("alpha");
        }
        if (OooO0oo(this.OooOoo0, w6.OooOoo0)) {
            hashSet.add("elevation");
        }
        int i = this.OooOo0;
        int i2 = w6.OooOo0;
        if (i != i2 && this.OooOo00 == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (OooO0oo(this.OooOoo, w6.OooOoo)) {
            hashSet.add(AbstractC4893ooooOoo.OooO);
        }
        if (!Float.isNaN(this.OoooO0O) || !Float.isNaN(w6.OoooO0O)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.OoooO) || !Float.isNaN(w6.OoooO)) {
            hashSet.add("progress");
        }
        if (OooO0oo(this.OooOooO, w6.OooOooO)) {
            hashSet.add("rotationX");
        }
        if (OooO0oo(this.OooOOoo, w6.OooOOoo)) {
            hashSet.add("rotationY");
        }
        if (OooO0oo(this.Oooo00O, w6.Oooo00O)) {
            hashSet.add(AbstractC4893ooooOoo.OooOO0o);
        }
        if (OooO0oo(this.Oooo00o, w6.Oooo00o)) {
            hashSet.add(AbstractC4893ooooOoo.OooOOO0);
        }
        if (OooO0oo(this.OooOooo, w6.OooOooo)) {
            hashSet.add("scaleX");
        }
        if (OooO0oo(this.Oooo000, w6.Oooo000)) {
            hashSet.add("scaleY");
        }
        if (OooO0oo(this.Oooo0, w6.Oooo0)) {
            hashSet.add("translationX");
        }
        if (OooO0oo(this.Oooo0O0, w6.Oooo0O0)) {
            hashSet.add("translationY");
        }
        if (OooO0oo(this.Oooo0OO, w6.Oooo0OO)) {
            hashSet.add("translationZ");
        }
    }

    public void OooOO0O(W6 w6, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | OooO0oo(this.Oooo0oO, w6.Oooo0oO);
        zArr[1] = zArr[1] | OooO0oo(this.Oooo0oo, w6.Oooo0oo);
        zArr[2] = zArr[2] | OooO0oo(this.Oooo, w6.Oooo);
        zArr[3] = zArr[3] | OooO0oo(this.OoooO00, w6.OoooO00);
        zArr[4] = OooO0oo(this.OoooO0, w6.OoooO0) | zArr[4];
    }

    public void OooOO0o(double[] dArr, int[] iArr) {
        int i = 0;
        float[] fArr = {this.Oooo0oO, this.Oooo0oo, this.Oooo, this.OoooO00, this.OoooO0, this.OooOoO, this.OooOoo0, this.OooOoo, this.OooOooO, this.OooOOoo, this.OooOooo, this.Oooo000, this.Oooo00O, this.Oooo00o, this.Oooo0, this.Oooo0O0, this.Oooo0OO, this.OoooO0O};
        for (int i2 : iArr) {
            if (i2 < 18) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public int OooOOO(String str) {
        return this.OooOo0O.get(str).OooOOOo();
    }

    public int OooOOO0(String str, double[] dArr, int i) {
        androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooOo0O.get(str);
        if (oooO0O0.OooOOOo() == 1) {
            dArr[i] = oooO0O0.OooOO0O();
            return 1;
        }
        int iOooOOOo = oooO0O0.OooOOOo();
        float[] fArr = new float[iOooOOOo];
        oooO0O0.OooOO0o(fArr);
        int i2 = 0;
        while (i2 < iOooOOOo) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iOooOOOo;
    }

    public boolean OooOOOO(String str) {
        return this.OooOo0O.containsKey(str);
    }

    public void OooOOOo(float f, float f2, float f3, float f4) {
        this.Oooo0oo = f;
        this.Oooo = f2;
        this.OoooO00 = f3;
        this.OoooO0 = f4;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public void OooOOo(Rect rect, androidx.constraintlayout.widget.OooO0o oooO0o, int i, int i2) {
        float f;
        OooOOOo(rect.left, rect.top, rect.width(), rect.height());
        OooO0o0(oooO0o.o00ooo(i2));
        float f2 = 90.0f;
        if (i == 1) {
            f = this.OooOoo;
        } else {
            if (i != 2) {
                if (i == 3) {
                    f = this.OooOoo;
                } else if (i != 4) {
                    return;
                }
            }
            f = this.OooOoo + 90.0f;
            this.OooOoo = f;
            if (f <= 180.0f) {
                return;
            } else {
                f2 = 360.0f;
            }
        }
        this.OooOoo = f - f2;
    }

    public void OooOOo0(Rect rect, View view, int i, float f) {
        float f2;
        OooOOOo(rect.left, rect.top, rect.width(), rect.height());
        OooO0Oo(view);
        this.Oooo00O = Float.NaN;
        this.Oooo00o = Float.NaN;
        if (i == 1) {
            f2 = f - 90.0f;
        } else if (i != 2) {
            return;
        } else {
            f2 = f + 90.0f;
        }
        this.OooOoo = f2;
    }

    public void OooOOoo(View view) {
        OooOOOo(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        OooO0Oo(view);
    }
}
