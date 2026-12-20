package com.ninja.engine;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CI {
    public static float OooOo0O = Float.NaN;
    public float OooO;
    public C3243oO00oOO0 OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public float OooO0o;
    public int OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public float OooOO0O;
    public float OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public float OooOOOO;
    public float OooOOOo;
    public int OooOOo;
    public float OooOOo0;
    public final HashMap<String, C3392oO0oO00o> OooOOoo;
    public C1734hC OooOo0;
    public String OooOo00;

    public CI() {
        this.OooO00o = null;
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO0Oo = 0;
        this.OooO0o0 = 0;
        this.OooO0o = Float.NaN;
        this.OooO0oO = Float.NaN;
        this.OooO0oo = Float.NaN;
        this.OooO = Float.NaN;
        this.OooOO0 = Float.NaN;
        this.OooOO0O = Float.NaN;
        this.OooOO0o = Float.NaN;
        this.OooOOO0 = Float.NaN;
        this.OooOOO = Float.NaN;
        this.OooOOOO = Float.NaN;
        this.OooOOOo = Float.NaN;
        this.OooOOo0 = Float.NaN;
        this.OooOOo = 0;
        this.OooOOoo = new HashMap<>();
        this.OooOo00 = null;
    }

    public static void OooO00o(StringBuilder sb, String str, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        sb.append(str);
        sb.append(": ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void OooO0O0(StringBuilder sb, String str, int i) {
        sb.append(str);
        sb.append(": ");
        sb.append(i);
        sb.append(",\n");
    }

    public static float OooOOOO(float f, float f2, float f3, float f4) {
        boolean zIsNaN = Float.isNaN(f);
        boolean zIsNaN2 = Float.isNaN(f2);
        if (zIsNaN && zIsNaN2) {
            return Float.NaN;
        }
        if (zIsNaN) {
            f = f3;
        }
        if (zIsNaN2) {
            f2 = f3;
        }
        return f + (f4 * (f2 - f));
    }

    public static void OooOOOo(int i, int i2, CI ci, CI ci2, CI ci3, C1665gB c1665gB, float f) {
        int i3;
        float f2;
        int i4;
        int i5;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f4 = 100.0f * f;
        int i12 = (int) f4;
        int i13 = ci2.OooO0O0;
        int i14 = ci2.OooO0OO;
        int i15 = ci3.OooO0O0;
        int i16 = ci3.OooO0OO;
        int i17 = ci2.OooO0Oo - i13;
        int i18 = ci2.OooO0o0 - i14;
        int i19 = ci3.OooO0Oo - i15;
        int i20 = ci3.OooO0o0 - i16;
        float f5 = ci2.OooOOOo;
        float f6 = ci3.OooOOOo;
        if (ci2.OooOOo == 8) {
            i14 -= (int) (i20 / 2.0f);
            i5 = i13 - ((int) (i19 / 2.0f));
            if (Float.isNaN(f5)) {
                i4 = i20;
                i3 = i19;
                f2 = 0.0f;
            } else {
                f2 = f5;
                i3 = i19;
                i4 = i20;
            }
        } else {
            i3 = i17;
            f2 = f5;
            i4 = i18;
            i5 = i13;
        }
        if (ci3.OooOOo == 8) {
            i15 -= (int) (i3 / 2.0f);
            i16 -= (int) (i4 / 2.0f);
            i19 = i3;
            i20 = i4;
            if (Float.isNaN(f6)) {
                f6 = 0.0f;
            }
        }
        if (Float.isNaN(f2) && !Float.isNaN(f6)) {
            f2 = 1.0f;
        }
        if (!Float.isNaN(f2) && Float.isNaN(f6)) {
            f6 = 1.0f;
        }
        float f7 = ci2.OooOOo == 4 ? 0.0f : f2;
        float f8 = ci3.OooOOo == 4 ? 0.0f : f6;
        if (ci.OooO00o == null || !c1665gB.OoooOOO()) {
            i6 = i14;
            f3 = f;
            i7 = i5;
            i8 = i15;
        } else {
            C1665gB.OooO00o oooO00oOooOoo = c1665gB.OooOoo(ci.OooO00o.OooOOOO, i12);
            i6 = i14;
            C1665gB.OooO00o oooO00oOooOoo0 = c1665gB.OooOoo0(ci.OooO00o.OooOOOO, i12);
            if (oooO00oOooOoo == oooO00oOooOoo0) {
                oooO00oOooOoo0 = null;
            }
            if (oooO00oOooOoo != null) {
                int i21 = (int) (oooO00oOooOoo.OooO0Oo * i);
                i9 = i2;
                i6 = (int) (oooO00oOooOoo.OooO0o0 * i9);
                i10 = oooO00oOooOoo.OooO00o;
                i7 = i21;
            } else {
                i9 = i2;
                i7 = i5;
                i10 = 0;
            }
            if (oooO00oOooOoo0 != null) {
                i8 = (int) (oooO00oOooOoo0.OooO0Oo * i);
                i16 = (int) (oooO00oOooOoo0.OooO0o0 * i9);
                i11 = oooO00oOooOoo0.OooO00o;
            } else {
                i11 = 100;
                i8 = i15;
            }
            f3 = (f4 - i10) / (i11 - i10);
        }
        int i22 = i6;
        ci.OooO00o = ci2.OooO00o;
        int i23 = (int) (i7 + ((i8 - i7) * f3));
        ci.OooO0O0 = i23;
        int i24 = (int) (i22 + (f3 * (i16 - i22)));
        ci.OooO0OO = i24;
        float f9 = 1.0f - f;
        ci.OooO0Oo = i23 + ((int) ((i3 * f9) + (i19 * f)));
        ci.OooO0o0 = i24 + ((int) ((f9 * i4) + (i20 * f)));
        ci.OooO0o = OooOOOO(ci2.OooO0o, ci3.OooO0o, 0.5f, f);
        ci.OooO0oO = OooOOOO(ci2.OooO0oO, ci3.OooO0oO, 0.5f, f);
        ci.OooO0oo = OooOOOO(ci2.OooO0oo, ci3.OooO0oo, 0.0f, f);
        ci.OooO = OooOOOO(ci2.OooO, ci3.OooO, 0.0f, f);
        ci.OooOO0 = OooOOOO(ci2.OooOO0, ci3.OooOO0, 0.0f, f);
        ci.OooOOO = OooOOOO(ci2.OooOOO, ci3.OooOOO, 1.0f, f);
        ci.OooOOOO = OooOOOO(ci2.OooOOOO, ci3.OooOOOO, 1.0f, f);
        ci.OooOO0O = OooOOOO(ci2.OooOO0O, ci3.OooOO0O, 0.0f, f);
        ci.OooOO0o = OooOOOO(ci2.OooOO0o, ci3.OooOO0o, 0.0f, f);
        ci.OooOOO0 = OooOOOO(ci2.OooOOO0, ci3.OooOOO0, 0.0f, f);
        ci.OooOOOo = OooOOOO(f7, f8, 1.0f, f);
        Set<String> setKeySet = ci3.OooOOoo.keySet();
        ci.OooOOoo.clear();
        for (String str : setKeySet) {
            if (ci2.OooOOoo.containsKey(str)) {
                C3392oO0oO00o c3392oO0oO00o = ci2.OooOOoo.get(str);
                C3392oO0oO00o c3392oO0oO00o2 = ci3.OooOOoo.get(str);
                C3392oO0oO00o c3392oO0oO00o3 = new C3392oO0oO00o(c3392oO0oO00o);
                ci.OooOOoo.put(str, c3392oO0oO00o3);
                if (c3392oO0oO00o.OooOOo() == 1) {
                    c3392oO0oO00o3.OooOoO0(Float.valueOf(OooOOOO(c3392oO0oO00o.OooOOO(), c3392oO0oO00o2.OooOOO(), 0.0f, f)));
                } else {
                    int iOooOOo = c3392oO0oO00o.OooOOo();
                    float[] fArr = new float[iOooOOo];
                    float[] fArr2 = new float[iOooOOo];
                    c3392oO0oO00o.OooOOOO(fArr);
                    c3392oO0oO00o2.OooOOOO(fArr2);
                    for (int i25 = 0; i25 < iOooOOo; i25++) {
                        fArr[i25] = OooOOOO(fArr[i25], fArr2[i25], 0.0f, f);
                        c3392oO0oO00o3.OooOoO(fArr);
                    }
                }
            }
        }
    }

    public Set<String> OooO() {
        return this.OooOOoo.keySet();
    }

    public void OooO0OO(String str, int i) {
        OooOoO0(str, InterfaceC1967kC.OooO0O0.OooOO0o, i);
    }

    public void OooO0Oo(String str, float f) {
        OooOo(str, InterfaceC1967kC.OooO0O0.OooOO0O, f);
    }

    public float OooO0o() {
        int i = this.OooO0OO;
        return i + ((this.OooO0o0 - i) / 2.0f);
    }

    public float OooO0o0() {
        int i = this.OooO0O0;
        return i + ((this.OooO0Oo - i) / 2.0f);
    }

    public boolean OooO0oO(@InterfaceC1485da String str) {
        return this.OooOOoo.containsKey(str);
    }

    public C3392oO0oO00o OooO0oo(String str) {
        return this.OooOOoo.get(str);
    }

    public int OooOO0(String str) {
        if (this.OooOOoo.containsKey(str)) {
            return this.OooOOoo.get(str).OooO0oO();
        }
        return -21880;
    }

    public float OooOO0O(String str) {
        if (this.OooOOoo.containsKey(str)) {
            return this.OooOOoo.get(str).OooO0oo();
        }
        return Float.NaN;
    }

    public String OooOO0o() {
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO00o;
        return c3243oO00oOO0 == null ? C3819oOoO0oo.OooO00o : c3243oO00oOO0.OooOOOO;
    }

    public int OooOOO() {
        return Math.max(0, this.OooO0o0 - this.OooO0OO);
    }

    public C1734hC OooOOO0() {
        return this.OooOo0;
    }

    public void OooOOo(String str) {
        StringBuilder sb;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + " " + (hashCode() % 1000);
        if (this.OooO00o != null) {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("/");
            sb.append(this.OooO00o.hashCode() % 1000);
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("/NULL");
        }
        String string = sb.toString();
        System.out.println(string + " " + str);
    }

    public boolean OooOOo0() {
        return Float.isNaN(this.OooO0oo) && Float.isNaN(this.OooO) && Float.isNaN(this.OooOO0) && Float.isNaN(this.OooOO0O) && Float.isNaN(this.OooOO0o) && Float.isNaN(this.OooOOO0) && Float.isNaN(this.OooOOO) && Float.isNaN(this.OooOOOO) && Float.isNaN(this.OooOOOo);
    }

    public void OooOOoo(C2861o0Oooo0 c2861o0Oooo0) throws C2866o0OoooOo {
        C2863o0OoooO c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0;
        int size = c2863o0OoooO.size();
        for (int i = 0; i < size; i++) {
            C2861o0Oooo0 c2861o0Oooo0O0OoOo0 = ((C2862o0Oooo0o) c2863o0OoooO.Oooo00O(i)).o0OoOo0();
            String strOooO0o0 = c2861o0Oooo0O0OoOo0.OooO0o0();
            if (strOooO0o0.matches("#[0-9a-fA-F]+")) {
                OooOoO0(this.OooOo00, InterfaceC1967kC.OooO0O0.OooOO0o, Integer.parseInt(strOooO0o0.substring(1), 16));
            } else if (c2861o0Oooo0O0OoOo0 instanceof C2860o0Oooo) {
                OooOo(this.OooOo00, InterfaceC1967kC.OooO0O0.OooOO0O, c2861o0Oooo0O0OoOo0.OooOO0());
            } else {
                OooOoO(this.OooOo00, InterfaceC1967kC.OooO0O0.OooOOO0, strOooO0o0);
            }
        }
    }

    public void OooOo(String str, int i, float f) {
        if (this.OooOOoo.containsKey(str)) {
            this.OooOOoo.get(str).OooOo0(f);
        } else {
            this.OooOOoo.put(str, new C3392oO0oO00o(str, i, f));
        }
    }

    public StringBuilder OooOo0(StringBuilder sb) {
        return OooOo0O(sb, false);
    }

    public void OooOo00() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + " " + (hashCode() % 1000);
        String str2 = this.OooO00o != null ? str + "/" + (this.OooO00o.hashCode() % 1000) + " " : str + "/NULL ";
        HashMap<String, C3392oO0oO00o> map = this.OooOOoo;
        if (map != null) {
            for (String str3 : map.keySet()) {
                System.out.println(str2 + this.OooOOoo.get(str3).toString());
            }
        }
    }

    public StringBuilder OooOo0O(StringBuilder sb, boolean z) {
        String strOooO0OO;
        sb.append("{\n");
        OooO0O0(sb, "left", this.OooO0O0);
        OooO0O0(sb, "top", this.OooO0OO);
        OooO0O0(sb, "right", this.OooO0Oo);
        OooO0O0(sb, "bottom", this.OooO0o0);
        OooO00o(sb, "pivotX", this.OooO0o);
        OooO00o(sb, "pivotY", this.OooO0oO);
        OooO00o(sb, "rotationX", this.OooO0oo);
        OooO00o(sb, "rotationY", this.OooO);
        OooO00o(sb, "rotationZ", this.OooOO0);
        OooO00o(sb, "translationX", this.OooOO0O);
        OooO00o(sb, "translationY", this.OooOO0o);
        OooO00o(sb, "translationZ", this.OooOOO0);
        OooO00o(sb, "scaleX", this.OooOOO);
        OooO00o(sb, "scaleY", this.OooOOOO);
        OooO00o(sb, "alpha", this.OooOOOo);
        OooO0O0(sb, "visibility", this.OooOOo);
        OooO00o(sb, "interpolatedPos", this.OooOOo0);
        if (this.OooO00o != null) {
            for (C3801oOo00ooO.OooO00o oooO00o : C3801oOo00ooO.OooO00o.values()) {
                OooOo0o(sb, oooO00o);
            }
        }
        if (z) {
            OooO00o(sb, "phone_orientation", OooOo0O);
        }
        if (z) {
            OooO00o(sb, "phone_orientation", OooOo0O);
        }
        if (this.OooOOoo.size() != 0) {
            sb.append("custom : {\n");
            for (String str : this.OooOOoo.keySet()) {
                C3392oO0oO00o c3392oO0oO00o = this.OooOOoo.get(str);
                sb.append(str);
                sb.append(": ");
                switch (c3392oO0oO00o.OooOOO0()) {
                    case InterfaceC1967kC.OooO0O0.OooOO0 /* 900 */:
                        sb.append(c3392oO0oO00o.OooO());
                        break;
                    case InterfaceC1967kC.OooO0O0.OooOO0O /* 901 */:
                    case InterfaceC1967kC.OooO0O0.OooOOOO /* 905 */:
                        sb.append(c3392oO0oO00o.OooO0oo());
                        break;
                    case InterfaceC1967kC.OooO0O0.OooOO0o /* 902 */:
                        sb.append("'");
                        strOooO0OO = C3392oO0oO00o.OooO0OO(c3392oO0oO00o.OooO());
                        sb.append(strOooO0OO);
                        sb.append("',\n");
                        break;
                    case InterfaceC1967kC.OooO0O0.OooOOO0 /* 903 */:
                        sb.append("'");
                        strOooO0OO = c3392oO0oO00o.OooOO0o();
                        sb.append(strOooO0OO);
                        sb.append("',\n");
                        break;
                    case InterfaceC1967kC.OooO0O0.OooOOO /* 904 */:
                        sb.append("'");
                        sb.append(c3392oO0oO00o.OooO0o());
                        sb.append("',\n");
                        break;
                    default:
                        break;
                }
                sb.append(",\n");
            }
            sb.append("}\n");
        }
        sb.append("}\n");
        return sb;
    }

    public final void OooOo0o(StringBuilder sb, C3801oOo00ooO.OooO00o oooO00o) {
        C3801oOo00ooO c3801oOo00ooOOooOOo = this.OooO00o.OooOOo(oooO00o);
        if (c3801oOo00ooOOooOOo == null || c3801oOo00ooOOooOOo.OooO0o == null) {
            return;
        }
        sb.append("Anchor");
        sb.append(oooO00o.name());
        sb.append(": ['");
        String str = c3801oOo00ooOOooOOo.OooO0o.OooO().OooOOOO;
        if (str == null) {
            str = "#PARENT";
        }
        sb.append(str);
        sb.append("', '");
        sb.append(c3801oOo00ooOOooOOo.OooO0o.OooOO0o().name());
        sb.append("', '");
        sb.append(c3801oOo00ooOOooOOo.OooO0oO);
        sb.append("'],\n");
    }

    public void OooOoO(String str, int i, String str2) {
        if (this.OooOOoo.containsKey(str)) {
            this.OooOOoo.get(str).OooOo(str2);
        } else {
            this.OooOOoo.put(str, new C3392oO0oO00o(str, i, str2));
        }
    }

    public void OooOoO0(String str, int i, int i2) {
        if (this.OooOOoo.containsKey(str)) {
            this.OooOOoo.get(str).OooOo0O(i2);
        } else {
            this.OooOOoo.put(str, new C3392oO0oO00o(str, i, i2));
        }
    }

    public void OooOoOO(String str, int i, boolean z) {
        if (this.OooOOoo.containsKey(str)) {
            this.OooOOoo.get(str).OooOo00(z);
        } else {
            this.OooOOoo.put(str, new C3392oO0oO00o(str, i, z));
        }
    }

    public void OooOoo(C1734hC c1734hC) {
        this.OooOo0 = c1734hC;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean OooOooO(String str, C2861o0Oooo0 c2861o0Oooo0) throws C2866o0OoooOo {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1881940865:
                if (str.equals("phone_orientation")) {
                    b = 0;
                }
                break;
            case -1383228885:
                if (str.equals("bottom")) {
                    b = 1;
                }
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    b = 2;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b = 3;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 4;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    b = 5;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 6;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 7;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 8;
                }
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    b = 9;
                }
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    b = 10;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 11;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 12;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    b = Xv.OooOo;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b = 14;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 15;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 16;
                }
                break;
            case 642850769:
                if (str.equals("interpolatedPos")) {
                    b = 17;
                }
                break;
        }
        switch (b) {
            case 0:
                OooOo0O = c2861o0Oooo0.OooOO0();
                return true;
            case 1:
                this.OooO0o0 = c2861o0Oooo0.OooOOO();
                return true;
            case 2:
                OooOOoo(c2861o0Oooo0);
                return true;
            case 3:
                this.OooO0oo = c2861o0Oooo0.OooOO0();
                return true;
            case 4:
                this.OooO = c2861o0Oooo0.OooOO0();
                return true;
            case 5:
                this.OooOO0 = c2861o0Oooo0.OooOO0();
                return true;
            case 6:
                this.OooOO0O = c2861o0Oooo0.OooOO0();
                return true;
            case 7:
                this.OooOO0o = c2861o0Oooo0.OooOO0();
                return true;
            case 8:
                this.OooOOO0 = c2861o0Oooo0.OooOO0();
                return true;
            case 9:
                this.OooO0o = c2861o0Oooo0.OooOO0();
                return true;
            case 10:
                this.OooO0oO = c2861o0Oooo0.OooOO0();
                return true;
            case 11:
                this.OooOOO = c2861o0Oooo0.OooOO0();
                return true;
            case 12:
                this.OooOOOO = c2861o0Oooo0.OooOO0();
                return true;
            case 13:
                this.OooO0OO = c2861o0Oooo0.OooOOO();
                return true;
            case 14:
                this.OooO0O0 = c2861o0Oooo0.OooOOO();
                return true;
            case 15:
                this.OooOOOo = c2861o0Oooo0.OooOO0();
                return true;
            case 16:
                this.OooO0Oo = c2861o0Oooo0.OooOOO();
                return true;
            case 17:
                this.OooOOo0 = c2861o0Oooo0.OooOO0();
                return true;
            default:
                return false;
        }
    }

    public CI OooOooo() {
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO00o;
        if (c3243oO00oOO0 != null) {
            this.OooO0O0 = c3243oO00oOO0.Oooo0o0();
            this.OooO0OO = this.OooO00o.OooooOO();
            this.OooO0Oo = this.OooO00o.OoooOOo();
            this.OooO0o0 = this.OooO00o.OooOo0O();
            Oooo00O(this.OooO00o.OooOOO);
        }
        return this;
    }

    public CI Oooo000(C3243oO00oOO0 c3243oO00oOO0) {
        if (c3243oO00oOO0 == null) {
            return this;
        }
        this.OooO00o = c3243oO00oOO0;
        OooOooo();
        return this;
    }

    public void Oooo00O(CI ci) {
        if (ci == null) {
            return;
        }
        this.OooO0o = ci.OooO0o;
        this.OooO0oO = ci.OooO0oO;
        this.OooO0oo = ci.OooO0oo;
        this.OooO = ci.OooO;
        this.OooOO0 = ci.OooOO0;
        this.OooOO0O = ci.OooOO0O;
        this.OooOO0o = ci.OooOO0o;
        this.OooOOO0 = ci.OooOOO0;
        this.OooOOO = ci.OooOOO;
        this.OooOOOO = ci.OooOOOO;
        this.OooOOOo = ci.OooOOOo;
        this.OooOOo = ci.OooOOo;
        OooOoo(ci.OooOo0);
        this.OooOOoo.clear();
        for (C3392oO0oO00o c3392oO0oO00o : ci.OooOOoo.values()) {
            this.OooOOoo.put(c3392oO0oO00o.OooOO0O(), c3392oO0oO00o.OooO0Oo());
        }
    }

    public int Oooo00o() {
        return Math.max(0, this.OooO0Oo - this.OooO0O0);
    }

    public CI(C3243oO00oOO0 c3243oO00oOO0) {
        this.OooO00o = null;
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO0Oo = 0;
        this.OooO0o0 = 0;
        this.OooO0o = Float.NaN;
        this.OooO0oO = Float.NaN;
        this.OooO0oo = Float.NaN;
        this.OooO = Float.NaN;
        this.OooOO0 = Float.NaN;
        this.OooOO0O = Float.NaN;
        this.OooOO0o = Float.NaN;
        this.OooOOO0 = Float.NaN;
        this.OooOOO = Float.NaN;
        this.OooOOOO = Float.NaN;
        this.OooOOOo = Float.NaN;
        this.OooOOo0 = Float.NaN;
        this.OooOOo = 0;
        this.OooOOoo = new HashMap<>();
        this.OooOo00 = null;
        this.OooO00o = c3243oO00oOO0;
    }

    public CI(CI ci) {
        this.OooO00o = null;
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO0Oo = 0;
        this.OooO0o0 = 0;
        this.OooO0o = Float.NaN;
        this.OooO0oO = Float.NaN;
        this.OooO0oo = Float.NaN;
        this.OooO = Float.NaN;
        this.OooOO0 = Float.NaN;
        this.OooOO0O = Float.NaN;
        this.OooOO0o = Float.NaN;
        this.OooOOO0 = Float.NaN;
        this.OooOOO = Float.NaN;
        this.OooOOOO = Float.NaN;
        this.OooOOOo = Float.NaN;
        this.OooOOo0 = Float.NaN;
        this.OooOOo = 0;
        this.OooOOoo = new HashMap<>();
        this.OooOo00 = null;
        this.OooO00o = ci.OooO00o;
        this.OooO0O0 = ci.OooO0O0;
        this.OooO0OO = ci.OooO0OO;
        this.OooO0Oo = ci.OooO0Oo;
        this.OooO0o0 = ci.OooO0o0;
        Oooo00O(ci);
    }

    public void OooOoo0(C3359oO0o c3359oO0o, float[] fArr) {
    }
}
