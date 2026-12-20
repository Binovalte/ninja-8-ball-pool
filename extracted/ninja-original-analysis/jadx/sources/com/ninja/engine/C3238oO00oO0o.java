package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oO00oO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3238oO00oO0o {
    public static final boolean OooO00o = false;

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO00o */
    public static class OooO00o {
        public String OooO00o;
        public String OooO0O0;
        public HashMap<String, String> OooO0OO;

        public OooO00o(String str, String str2, HashMap<String, String> map) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = map;
        }

        public String OooO00o() {
            return this.OooO00o;
        }

        public HashMap<String, String> OooO0O0() {
            return this.OooO0OO;
        }

        public String OooO0OO() {
            return this.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0O0 */
    public static class OooO0O0 implements OooO0OO {
        public float OooO;
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public String OooO0o;
        public String OooO0o0;
        public float OooO0oo;
        public boolean OooO0Oo = false;
        public float OooO0oO = 0.0f;

        public OooO0O0(float f, float f2, float f3, String str, String str2) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
            this.OooO0o0 = str == null ? "" : str;
            this.OooO0o = str2 == null ? "" : str2;
            this.OooO = f2;
            this.OooO0oo = f;
        }

        public ArrayList<String> OooO00o() {
            ArrayList<String> arrayList = new ArrayList<>();
            int i = (int) this.OooO0oo;
            int i2 = (int) this.OooO;
            int i3 = i;
            while (i <= i2) {
                arrayList.add(this.OooO0o0 + i3 + this.OooO0o);
                i3 += (int) this.OooO0OO;
                i++;
            }
            return arrayList;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            float f = this.OooO0oO;
            if (f >= this.OooO) {
                this.OooO0Oo = true;
            }
            if (!this.OooO0Oo) {
                this.OooO0oO = f + this.OooO0OO;
            }
            return this.OooO0oO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0OO */
    public interface OooO0OO {
        float value();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C3239OooO0Oo implements OooO0OO {
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public boolean OooO0Oo = false;

        public C3239OooO0Oo(float f, float f2) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            if (!this.OooO0Oo) {
                this.OooO0OO += this.OooO0O0;
            }
            return this.OooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0o */
    public enum OooO0o {
        NONE,
        SHOW_ALL,
        UNKNOWN
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0o0, reason: case insensitive filesystem */
    public static class C3240OooO0o0 {
        public HashMap<String, Integer> OooO00o = new HashMap<>();
        public HashMap<String, OooO0OO> OooO0O0 = new HashMap<>();
        public HashMap<String, ArrayList<String>> OooO0OO = new HashMap<>();

        public float OooO00o(Object obj) {
            if (!(obj instanceof C2868o0Ooooo0)) {
                if (obj instanceof C2860o0Oooo) {
                    return ((C2860o0Oooo) obj).OooOO0();
                }
                return 0.0f;
            }
            String strOooO0o0 = ((C2868o0Ooooo0) obj).OooO0o0();
            if (this.OooO0O0.containsKey(strOooO0o0)) {
                return this.OooO0O0.get(strOooO0o0).value();
            }
            if (this.OooO00o.containsKey(strOooO0o0)) {
                return this.OooO00o.get(strOooO0o0).floatValue();
            }
            return 0.0f;
        }

        public ArrayList<String> OooO0O0(String str) {
            if (this.OooO0OO.containsKey(str)) {
                return this.OooO0OO.get(str);
            }
            return null;
        }

        public void OooO0OO(String str, float f, float f2) {
            if (this.OooO0O0.containsKey(str) && (this.OooO0O0.get(str) instanceof C3241OooO0oO)) {
                return;
            }
            this.OooO0O0.put(str, new C3239OooO0Oo(f, f2));
        }

        public void OooO0Oo(String str, float f, float f2, float f3, String str2, String str3) {
            if (this.OooO0O0.containsKey(str) && (this.OooO0O0.get(str) instanceof C3241OooO0oO)) {
                return;
            }
            OooO0O0 oooO0O0 = new OooO0O0(f, f2, f3, str2, str3);
            this.OooO0O0.put(str, oooO0O0);
            this.OooO0OO.put(str, oooO0O0.OooO00o());
        }

        public void OooO0o(String str, ArrayList<String> arrayList) {
            this.OooO0OO.put(str, arrayList);
        }

        public void OooO0o0(String str, int i) {
            this.OooO00o.put(str, Integer.valueOf(i));
        }

        public void OooO0oO(String str, float f) {
            this.OooO0O0.put(str, new C3241OooO0oO(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0oO, reason: case insensitive filesystem */
    public static class C3241OooO0oO implements OooO0OO {
        public float OooO00o;

        public C3241OooO0oO(float f) {
            this.OooO00o = f;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            return this.OooO00o;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x025b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x028d, code lost:
    
        if (r6 != false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x028f, code lost:
    
        r24.Ooooo0o(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0293, code lost:
    
        r24.o00O0O(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x029b, code lost:
    
        if (r6 != false) goto L190;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:52:0x00cb. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: switch over string: strings are not added: [[end], [start]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void OooO(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO, C3350oO0OooOo c3350oO0OooOo, String str) throws C2866o0OoooOo {
        boolean z;
        boolean z2;
        byte b;
        boolean z3;
        boolean zOooOoOO = c1510dv.OooOoOO();
        boolean z4 = !zOooOoOO;
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0(str);
        if (c2856o0Ooo0ooOooo0o0 == null || c2856o0Ooo0ooOooo0o0.size() <= 1) {
            String strOoooo00 = c2863o0OoooO.Ooooo00(str);
            if (strOoooo00 != null) {
                boolean zEquals = strOoooo00.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
                Object obj = strOoooo00;
                if (zEquals) {
                    obj = C1510dv.OooOOOO;
                }
                C3350oO0OooOo c3350oO0OooOoOooO0o = c1510dv.OooO0o(obj);
                str.hashCode();
                switch (str) {
                    case "baseline":
                        c1510dv.OooO0OO(c3350oO0OooOo.getKey());
                        c1510dv.OooO0OO(c3350oO0OooOoOooO0o.getKey());
                        c3350oO0OooOo.OooOO0O(c3350oO0OooOoOooO0o);
                        break;
                    case "bottom":
                        c3350oO0OooOo.OooOOo0(c3350oO0OooOoOooO0o);
                        break;
                    case "top":
                        c3350oO0OooOo.o00000O0(c3350oO0OooOoOooO0o);
                        break;
                }
                return;
            }
            return;
        }
        String strOoooOo0 = c2856o0Ooo0ooOooo0o0.OoooOo0(0);
        String strOoooOoo = c2856o0Ooo0ooOooo0o0.OoooOoo(1);
        float fOooOooo = c2856o0Ooo0ooOooo0o0.size() > 2 ? OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2856o0Ooo0ooOooo0o0.OoooOOO(2))) : 0.0f;
        float fOooOooo2 = c2856o0Ooo0ooOooo0o0.size() > 3 ? OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2856o0Ooo0ooOooo0o0.OoooOOO(3))) : 0.0f;
        boolean zEquals2 = strOoooOo0.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object obj2 = strOoooOo0;
        if (zEquals2) {
            obj2 = C1510dv.OooOOOO;
        }
        C3350oO0OooOo c3350oO0OooOoOooO0o2 = c1510dv.OooO0o(obj2);
        str.hashCode();
        float f = fOooOooo2;
        switch (str) {
            case "baseline":
                strOoooOoo.hashCode();
                switch (strOoooOoo) {
                    case "baseline":
                        c1510dv.OooO0OO(c3350oO0OooOo.getKey());
                        c1510dv.OooO0OO(c3350oO0OooOoOooO0o2.getKey());
                        c3350oO0OooOo.OooOO0O(c3350oO0OooOoOooO0o2);
                        break;
                    case "bottom":
                        c1510dv.OooO0OO(c3350oO0OooOo.getKey());
                        c3350oO0OooOo.OooOO0o(c3350oO0OooOoOooO0o2);
                        break;
                    case "top":
                        c1510dv.OooO0OO(c3350oO0OooOo.getKey());
                        c3350oO0OooOo.OooOOO0(c3350oO0OooOoOooO0o2);
                        break;
                }
                z = true;
                z2 = false;
                break;
            case "circular":
                c3350oO0OooOo.OooOo0(c3350oO0OooOoOooO0o2, c3240OooO0o0.OooO00o(c2856o0Ooo0ooOooo0o0.Oooo00O(1)), c2856o0Ooo0ooOooo0o0.size() > 2 ? OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2856o0Ooo0ooOooo0o0.OoooOOO(2))) : 0.0f);
                z = true;
                z2 = false;
                break;
            case "bottom":
                strOoooOoo.hashCode();
                switch (strOoooOoo) {
                    case "baseline":
                        c1510dv.OooO0OO(c3350oO0OooOoOooO0o2.getKey());
                        c3350oO0OooOo.OooOOOo(c3350oO0OooOoOooO0o2);
                        break;
                    case "bottom":
                        c3350oO0OooOo.OooOOo0(c3350oO0OooOoOooO0o2);
                        break;
                    case "top":
                        c3350oO0OooOo.OooOOo(c3350oO0OooOoOooO0o2);
                        break;
                }
                z = true;
                z2 = false;
                break;
            case "end":
                z = zOooOoOO;
                z2 = true;
                break;
            case "top":
                strOoooOoo.hashCode();
                switch (strOoooOoo) {
                    case "baseline":
                        c1510dv.OooO0OO(c3350oO0OooOoOooO0o2.getKey());
                        c3350oO0OooOo.o000000o(c3350oO0OooOoOooO0o2);
                        break;
                    case "bottom":
                        c3350oO0OooOo.o00000(c3350oO0OooOoOooO0o2);
                        break;
                    case "top":
                        c3350oO0OooOo.o00000O0(c3350oO0OooOoOooO0o2);
                        break;
                }
                z = true;
                z2 = false;
                break;
            case "left":
                z = true;
                z2 = true;
                break;
            case "right":
                z = false;
                z2 = true;
                break;
            case "start":
                z = z4;
                z2 = true;
                break;
            default:
                z = true;
                z2 = false;
                break;
        }
        if (z2) {
            strOoooOoo.hashCode();
            switch (strOoooOoo.hashCode()) {
                case 100571:
                    if (!strOoooOoo.equals("end")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 3317767:
                    if (!strOoooOoo.equals("left")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 108511772:
                    if (!strOoooOoo.equals("right")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 109757538:
                    if (!strOoooOoo.equals("start")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    z3 = zOooOoOO;
                    break;
                case 1:
                default:
                    z3 = true;
                    break;
                case 2:
                    z3 = false;
                    break;
                case 3:
                    z3 = z4;
                    break;
            }
            if (z) {
                if (z3) {
                    c3350oO0OooOo.Ooooo0o(c3350oO0OooOoOooO0o2);
                } else {
                    c3350oO0OooOo.OooooO0(c3350oO0OooOoOooO0o2);
                }
            } else if (z3) {
                c3350oO0OooOo.ooOO(c3350oO0OooOoOooO0o2);
            } else {
                c3350oO0OooOo.o00O0O(c3350oO0OooOoOooO0o2);
            }
        }
        c3350oO0OooOo.OooooOo(Float.valueOf(fOooOooo)).Oooooo(Float.valueOf(f));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0162  */
    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void OooO00o(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C3350oO0OooOo c3350oO0OooOo, C2863o0OoooO c2863o0OoooO, String str) throws C2866o0OoooOo {
        byte b;
        C3350oO0OooOo c3350oO0OooOoOooO0o;
        float fOooO00o;
        str.hashCode();
        switch (str.hashCode()) {
            case -1448775240:
                if (!str.equals("centerVertically")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1364013995:
                if (!str.equals("center")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1349088399:
                if (!str.equals("custom")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1249320806:
                if (!str.equals("rotationX")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -1249320805:
                if (!str.equals("rotationY")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -1225497657:
                if (!str.equals("translationX")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1225497656:
                if (!str.equals("translationY")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -1225497655:
                if (!str.equals("translationZ")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -1221029593:
                if (!str.equals("height")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1068318794:
                if (!str.equals("motion")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -987906986:
                if (!str.equals("pivotX")) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case -987906985:
                if (!str.equals("pivotY")) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case -908189618:
                if (!str.equals("scaleX")) {
                    b = -1;
                } else {
                    b = Xv.OooOo;
                }
                break;
            case -908189617:
                if (!str.equals("scaleY")) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case -247669061:
                if (!str.equals("hRtlBias")) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case -61505906:
                if (!str.equals("vWeight")) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 92909918:
                if (!str.equals("alpha")) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 98116417:
                if (!str.equals("hBias")) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            case 111045711:
                if (!str.equals("vBias")) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 113126854:
                if (!str.equals("width")) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 398344448:
                if (!str.equals("hWeight")) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case 1404070310:
                if (!str.equals("centerHorizontally")) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case 1941332754:
                if (!str.equals("visibility")) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                String strOoooOoO = c2863o0OoooO.OoooOoO(str);
                boolean zEquals = strOoooOoO.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
                Object obj = strOoooOoO;
                if (zEquals) {
                    obj = C1510dv.OooOOOO;
                }
                c3350oO0OooOoOooO0o = c1510dv.OooO0o(obj);
                c3350oO0OooOo.o00000O0(c3350oO0OooOoOooO0o);
                c3350oO0OooOo.OooOOo0(c3350oO0OooOoOooO0o);
                break;
            case 1:
                String strOoooOoO2 = c2863o0OoooO.OoooOoO(str);
                boolean zEquals2 = strOoooOoO2.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
                Object obj2 = strOoooOoO2;
                if (zEquals2) {
                    obj2 = C1510dv.OooOOOO;
                }
                c3350oO0OooOoOooO0o = c1510dv.OooO0o(obj2);
                c3350oO0OooOo.o000000(c3350oO0OooOoOooO0o);
                c3350oO0OooOo.OooOoo(c3350oO0OooOoOooO0o);
                c3350oO0OooOo.o00000O0(c3350oO0OooOoOooO0o);
                c3350oO0OooOo.OooOOo0(c3350oO0OooOoOooO0o);
                break;
            case 2:
                OooOO0O(c2863o0OoooO, c3350oO0OooOo, str);
                break;
            case 3:
                c3350oO0OooOo.o00Oo0(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 4:
                c3350oO0OooOo.o00Ooo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 5:
                c3350oO0OooOo.o00o0O(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 6:
                c3350oO0OooOo.o00000O(OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str))));
                break;
            case 7:
                c3350oO0OooOo.o00000OO(OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str))));
                break;
            case 8:
                c3350oO0OooOo.o00000Oo(OooOooo(c1510dv, c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str))));
                break;
            case 9:
                c3350oO0OooOo.o00oO0O(OooOOO0(c2863o0OoooO, str, c1510dv, c1510dv.OooOO0O()));
                break;
            case 10:
                OooOo(c2863o0OoooO.Oooo00o(str), c3350oO0OooOo);
                break;
            case 11:
                c3350oO0OooOo.OoooooO(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 12:
                c3350oO0OooOo.Ooooooo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 13:
                c3350oO0OooOo.o00ooo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 14:
                c3350oO0OooOo.oo000o(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 15:
                float fOooO00o2 = c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str));
                if (c1510dv.OooOoOO()) {
                    fOooO00o2 = 1.0f - fOooO00o2;
                }
                c3350oO0OooOo.OoooOoo(fOooO00o2);
                break;
            case 16:
                c3350oO0OooOo.o0Oo0oo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 17:
                fOooO00o = c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str));
                c3350oO0OooOo.OooO0oO(fOooO00o);
                break;
            case 18:
                c3350oO0OooOo.OoooOoo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 19:
                c3350oO0OooOo.o0000Ooo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 20:
                c3350oO0OooOo.oo0o0Oo(OooOOO0(c2863o0OoooO, str, c1510dv, c1510dv.OooOO0O()));
                break;
            case 21:
                c3350oO0OooOo.o0ooOOo(c3240OooO0o0.OooO00o(c2863o0OoooO.Oooo00o(str)));
                break;
            case 22:
                String strOoooOoO3 = c2863o0OoooO.OoooOoO(str);
                boolean zEquals3 = strOoooOoO3.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
                Object obj3 = strOoooOoO3;
                if (zEquals3) {
                    obj3 = C1510dv.OooOOOO;
                }
                C3350oO0OooOo c3350oO0OooOoOooO0o2 = c1510dv.OooO0o(obj3);
                c3350oO0OooOo.o000000(c3350oO0OooOoOooO0o2);
                c3350oO0OooOo.OooOoo(c3350oO0OooOoOooO0o2);
                break;
            case 23:
                String strOoooOoO4 = c2863o0OoooO.OoooOoO(str);
                strOoooOoO4.hashCode();
                switch (strOoooOoO4) {
                    case "invisible":
                        c3350oO0OooOo.o00000oO(4);
                        fOooO00o = 0.0f;
                        break;
                    case "gone":
                        c3350oO0OooOo.o00000oO(8);
                        break;
                    case "visible":
                        c3350oO0OooOo.o00000oO(0);
                        break;
                }
                c3350oO0OooOo.OooO0oO(fOooO00o);
                break;
            default:
                OooO(c1510dv, c3240OooO0o0, c2863o0OoooO, c3350oO0OooOo, str);
                break;
        }
    }

    public static int OooO0O0(String str, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public static String OooO0OO(C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        Iterator<String> it = c2863o0OoooO.OooooO0().iterator();
        while (it.hasNext()) {
            if (it.next().equals("type")) {
                return c2863o0OoooO.OoooOoO("type");
            }
        }
        return null;
    }

    public static void OooO0Oo(C2863o0OoooO c2863o0OoooO, String str, C2863o0OoooO c2863o0OoooO2) throws C2866o0OoooOo {
        if (!c2863o0OoooO.Ooooo0o(str)) {
            c2863o0OoooO.OooooOO(str, c2863o0OoooO2);
            return;
        }
        C2863o0OoooO c2863o0OoooOOoooOO0 = c2863o0OoooO.OoooOO0(str);
        for (String str2 : c2863o0OoooO2.OooooO0()) {
            if (str2.equals("clear")) {
                C2856o0Ooo0oo c2856o0Ooo0ooOooo0O0 = c2863o0OoooO2.Oooo0O0("clear");
                for (int i = 0; i < c2856o0Ooo0ooOooo0O0.size(); i++) {
                    String strOoooOoo = c2856o0Ooo0ooOooo0O0.OoooOoo(i);
                    if (strOoooOoo != null) {
                        switch (strOoooOoo) {
                            case "transforms":
                                c2863o0OoooOOoooOO0.Oooooo("visibility");
                                c2863o0OoooOOoooOO0.Oooooo("alpha");
                                c2863o0OoooOOoooOO0.Oooooo("pivotX");
                                c2863o0OoooOOoooOO0.Oooooo("pivotY");
                                c2863o0OoooOOoooOO0.Oooooo("rotationX");
                                c2863o0OoooOOoooOO0.Oooooo("rotationY");
                                c2863o0OoooOOoooOO0.Oooooo("rotationZ");
                                c2863o0OoooOOoooOO0.Oooooo("scaleX");
                                c2863o0OoooOOoooOO0.Oooooo("scaleY");
                                c2863o0OoooOOoooOO0.Oooooo("translationX");
                                strOoooOoo = "translationY";
                                break;
                            case "constraints":
                                c2863o0OoooOOoooOO0.Oooooo("start");
                                c2863o0OoooOOoooOO0.Oooooo("end");
                                c2863o0OoooOOoooOO0.Oooooo("top");
                                c2863o0OoooOOoooOO0.Oooooo("bottom");
                                c2863o0OoooOOoooOO0.Oooooo("baseline");
                                c2863o0OoooOOoooOO0.Oooooo("center");
                                c2863o0OoooOOoooOO0.Oooooo("centerHorizontally");
                                strOoooOoo = "centerVertically";
                                break;
                            case "dimensions":
                                c2863o0OoooOOoooOO0.Oooooo("width");
                                strOoooOoo = "height";
                                break;
                        }
                        c2863o0OoooOOoooOO0.Oooooo(strOoooOoo);
                    }
                }
            } else {
                c2863o0OoooOOoooOO0.OooooOO(str2, c2863o0OoooO2.Oooo00o(str2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    public static void OooO0o(int i, C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C2856o0Ooo0oo c2856o0Ooo0oo) throws C2866o0OoooOo {
        String strOooO0o0;
        C2928o0o0OOOo c2928o0o0OOOoOooOo0O = i == 0 ? c1510dv.OooOo0O() : c1510dv.Oooo0o();
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0oo.Oooo00O(1);
        if (c2861o0Oooo0Oooo00O instanceof C2856o0Ooo0oo) {
            C2856o0Ooo0oo c2856o0Ooo0oo2 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00O;
            if (c2856o0Ooo0oo2.size() < 1) {
                return;
            }
            for (int i2 = 0; i2 < c2856o0Ooo0oo2.size(); i2++) {
                c2928o0o0OOOoOooOo0O.o0000(c2856o0Ooo0oo2.OoooOo0(i2));
            }
            if (c2856o0Ooo0oo.size() > 2) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00O2 = c2856o0Ooo0oo.Oooo00O(2);
                if (c2861o0Oooo0Oooo00O2 instanceof C2863o0OoooO) {
                    C2863o0OoooO c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0Oooo00O2;
                    for (String str : c2863o0OoooO.OooooO0()) {
                        str.hashCode();
                        if (str.equals("style")) {
                            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
                            if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
                                C2856o0Ooo0oo c2856o0Ooo0oo3 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
                                if (c2856o0Ooo0oo3.size() > 1) {
                                    strOooO0o0 = c2856o0Ooo0oo3.OoooOo0(0);
                                    c2928o0o0OOOoOooOo0O.OooOOO(c2856o0Ooo0oo3.Oooo0oo(1));
                                } else {
                                    strOooO0o0 = c2861o0Oooo0Oooo00o.OooO0o0();
                                }
                            } else {
                                strOooO0o0 = c2861o0Oooo0Oooo00o.OooO0o0();
                            }
                            strOooO0o0.hashCode();
                            c2928o0o0OOOoOooOo0O.o0000o0(strOooO0o0.equals("packed") ? C1510dv.OooO00o.PACKED : !strOooO0o0.equals("spread_inside") ? C1510dv.OooO00o.SPREAD : C1510dv.OooO00o.SPREAD_INSIDE);
                        } else {
                            OooO(c1510dv, c3240OooO0o0, c2863o0OoooO, c2928o0o0OOOoOooOo0O, str);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    public static void OooO0o0(C1510dv c1510dv, String str, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        C1510dv.OooO0OO oooO0OO;
        boolean z = !c1510dv.OooOoOO();
        C2674o0O0oo c2674o0O0ooOooO0O0 = c1510dv.OooO0O0(str, C1510dv.OooO0OO.END);
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str2 : arrayListOooooO0) {
            str2.hashCode();
            switch (str2) {
                case "margin":
                    float fOoooO00 = c2863o0OoooO.OoooO00(str2);
                    if (Float.isNaN(fOoooO00)) {
                        break;
                    } else {
                        c2674o0O0ooOooO0O0.OooooOo(Float.valueOf(OooOooo(c1510dv, fOoooO00)));
                        break;
                    }
                    break;
                case "direction":
                    String strOoooOoO = c2863o0OoooO.OoooOoO(str2);
                    strOoooOoO.hashCode();
                    switch (strOoooOoO) {
                        case "bottom":
                            oooO0OO = C1510dv.OooO0OO.BOTTOM;
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                        case "end":
                            if (z) {
                                oooO0OO = C1510dv.OooO0OO.RIGHT;
                            } else {
                                oooO0OO = C1510dv.OooO0OO.LEFT;
                            }
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                        case "top":
                            oooO0OO = C1510dv.OooO0OO.TOP;
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                        case "left":
                            oooO0OO = C1510dv.OooO0OO.LEFT;
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                        case "right":
                            oooO0OO = C1510dv.OooO0OO.RIGHT;
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                        case "start":
                            if (z) {
                                oooO0OO = C1510dv.OooO0OO.LEFT;
                            } else {
                                oooO0OO = C1510dv.OooO0OO.RIGHT;
                            }
                            c2674o0O0ooOooO0O0.o0000O0O(oooO0OO);
                            break;
                    }
                    break;
                case "contains":
                    C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0(str2);
                    if (c2856o0Ooo0ooOooo0o0 != null) {
                        for (int i = 0; i < c2856o0Ooo0ooOooo0o0.size(); i++) {
                            c2674o0O0ooOooO0O0.o0000(c1510dv.OooO0o(c2856o0Ooo0ooOooo0o0.Oooo00O(i).OooO0o0()));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    public static void OooO0oO(String str, C1510dv c1510dv, String str2, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        float fOooo0oo;
        float fOooOooo;
        float fOooOooo2;
        float f;
        String strOooO0o0;
        int i = 0;
        C2928o0o0OOOo c2928o0o0OOOoOooOo0O = str.charAt(0) == 'h' ? c1510dv.OooOo0O() : c1510dv.Oooo0o();
        c2928o0o0OOOoOooOo0O.OooO0O0(str2);
        for (String str3 : c2863o0OoooO.OooooO0()) {
            str3.hashCode();
            int i2 = 6;
            int i3 = 4;
            int i4 = 3;
            int i5 = 2;
            switch (str3) {
                case "bottom":
                case "end":
                case "top":
                case "left":
                case "right":
                case "start":
                    OooO(c1510dv, c3240OooO0o0, c2863o0OoooO, c2928o0o0OOOoOooOo0O, str3);
                    continue;
                    i = 0;
                    break;
                case "contains":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
                        if (c2856o0Ooo0oo.size() >= 1) {
                            int i6 = 0;
                            while (i6 < c2856o0Ooo0oo.size()) {
                                C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0oo.Oooo00O(i6);
                                if (c2861o0Oooo0Oooo00O instanceof C2856o0Ooo0oo) {
                                    C2856o0Ooo0oo c2856o0Ooo0oo2 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00O;
                                    if (c2856o0Ooo0oo2.size() > 0) {
                                        String strOooO0o1 = c2856o0Ooo0oo2.Oooo00O(i).OooO0o0();
                                        int size = c2856o0Ooo0oo2.size();
                                        float fOooOooo3 = Float.NaN;
                                        if (size == i5) {
                                            fOooo0oo = c2856o0Ooo0oo2.Oooo0oo(1);
                                            fOooOooo = Float.NaN;
                                        } else if (size != i4) {
                                            if (size == i3) {
                                                fOooo0oo = c2856o0Ooo0oo2.Oooo0oo(1);
                                                fOooOooo3 = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(2));
                                                f = Float.NaN;
                                                fOooOooo2 = Float.NaN;
                                                fOooOooo = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(3));
                                            } else if (size != i2) {
                                                fOooo0oo = Float.NaN;
                                                fOooOooo = Float.NaN;
                                            } else {
                                                fOooo0oo = c2856o0Ooo0oo2.Oooo0oo(1);
                                                float fOooOooo4 = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(i5));
                                                float fOooOooo5 = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(i4));
                                                float fOooOooo6 = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(i3));
                                                fOooOooo2 = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(5));
                                                f = fOooOooo6;
                                                fOooOooo3 = fOooOooo4;
                                                fOooOooo = fOooOooo5;
                                            }
                                            c2928o0o0OOOoOooOo0O.o0000O0O(strOooO0o1, fOooo0oo, fOooOooo3, fOooOooo, f, fOooOooo2);
                                        } else {
                                            fOooo0oo = c2856o0Ooo0oo2.Oooo0oo(1);
                                            fOooOooo = OooOooo(c1510dv, c2856o0Ooo0oo2.Oooo0oo(i5));
                                            fOooOooo3 = fOooOooo;
                                        }
                                        f = Float.NaN;
                                        fOooOooo2 = Float.NaN;
                                        c2928o0o0OOOoOooOo0O.o0000O0O(strOooO0o1, fOooo0oo, fOooOooo3, fOooOooo, f, fOooOooo2);
                                    }
                                } else {
                                    i6 = i6;
                                    c2856o0Ooo0oo = c2856o0Ooo0oo;
                                    c2928o0o0OOOoOooOo0O.o0000(c2861o0Oooo0Oooo00O.OooO0o0());
                                }
                                c2856o0Ooo0oo = c2856o0Ooo0oo;
                                i6++;
                                i = 0;
                                i5 = 2;
                                i4 = 3;
                                i3 = 4;
                                i2 = 6;
                            }
                            continue;
                            i = 0;
                            break;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + c2861o0Oooo0Oooo00o.OooO0o0() + "\"");
                    return;
                case "style":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o2 = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o2 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo3 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o2;
                        if (c2856o0Ooo0oo3.size() > 1) {
                            strOooO0o0 = c2856o0Ooo0oo3.OoooOo0(i);
                            c2928o0o0OOOoOooOo0O.OooOOO(c2856o0Ooo0oo3.Oooo0oo(1));
                        } else {
                            strOooO0o0 = c2861o0Oooo0Oooo00o2.OooO0o0();
                        }
                    } else {
                        strOooO0o0 = c2861o0Oooo0Oooo00o2.OooO0o0();
                    }
                    strOooO0o0.hashCode();
                    c2928o0o0OOOoOooOo0O.o0000o0(strOooO0o0.equals("packed") ? C1510dv.OooO00o.PACKED : !strOooO0o0.equals("spread_inside") ? C1510dv.OooO00o.SPREAD : C1510dv.OooO00o.SPREAD_INSIDE);
                    break;
            }
            i = 0;
        }
    }

    public static long OooO0oo(String str) {
        if (!str.startsWith("#")) {
            return -1L;
        }
        String strSubstring = str.substring(1);
        if (strSubstring.length() == 6) {
            strSubstring = "FF" + strSubstring;
        }
        return Long.parseLong(strSubstring, 16);
    }

    public static void OooOO0(InterfaceC3323oO0Oo0 interfaceC3323oO0Oo0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        String strOooOoo;
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str : arrayListOooooO0) {
            C2863o0OoooO c2863o0OoooOOoooOO0 = c2863o0OoooO.OoooOO0(str);
            String strOoooo00 = c2863o0OoooOOoooOO0.Ooooo00("Extends");
            if (strOoooo00 == null || strOoooo00.isEmpty()) {
                strOooOoo = c2863o0OoooOOoooOO0.OooOoo();
                interfaceC3323oO0Oo0.OooO0Oo(str, strOooOoo);
            } else {
                String strOooO0O0 = interfaceC3323oO0Oo0.OooO0O0(strOoooo00);
                if (strOooO0O0 != null) {
                    C2863o0OoooO c2863o0OoooOOooO0Oo = C2865o0OoooOO.OooO0Oo(strOooO0O0);
                    ArrayList<String> arrayListOooooO1 = c2863o0OoooOOoooOO0.OooooO0();
                    if (arrayListOooooO1 != null) {
                        for (String str2 : arrayListOooooO1) {
                            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooOOoooOO0.Oooo00o(str2);
                            if (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO) {
                                OooO0Oo(c2863o0OoooOOooO0Oo, str2, (C2863o0OoooO) c2861o0Oooo0Oooo00o);
                            }
                        }
                        strOooOoo = c2863o0OoooOOooO0Oo.OooOoo();
                        interfaceC3323oO0Oo0.OooO0Oo(str, strOooOoo);
                    }
                }
            }
        }
    }

    public static void OooOO0O(C2863o0OoooO c2863o0OoooO, C3350oO0OooOo c3350oO0OooOo, String str) throws C2866o0OoooOo {
        ArrayList<String> arrayListOooooO0;
        C2863o0OoooO c2863o0OoooOO000oOoO = c2863o0OoooO.o000oOoO(str);
        if (c2863o0OoooOO000oOoO == null || (arrayListOooooO0 = c2863o0OoooOO000oOoO.OooooO0()) == null) {
            return;
        }
        for (String str2 : arrayListOooooO0) {
            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooOO000oOoO.Oooo00o(str2);
            if (c2861o0Oooo0Oooo00o instanceof C2860o0Oooo) {
                c3350oO0OooOo.OooO0o(str2, c2861o0Oooo0Oooo00o.OooOO0());
            } else if (c2861o0Oooo0Oooo00o instanceof C2868o0Ooooo0) {
                long jOooO0oo = OooO0oo(c2861o0Oooo0Oooo00o.OooO0o0());
                if (jOooO0oo != -1) {
                    c3350oO0OooOo.OooO0o0(str2, (int) jOooO0oo);
                }
            }
        }
    }

    public static void OooOO0o(String str, ArrayList<OooO00o> arrayList) throws C2866o0OoooOo {
        C2863o0OoooO c2863o0OoooOOooO0Oo = C2865o0OoooOO.OooO0Oo(str);
        ArrayList<String> arrayListOooooO0 = c2863o0OoooOOooO0Oo.OooooO0();
        if (arrayListOooooO0 != null && arrayListOooooO0.size() > 0) {
            String str2 = arrayListOooooO0.get(0);
            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooOOooO0Oo.Oooo00o(str2);
            str2.hashCode();
            if (str2.equals("Design") && (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
                C2863o0OoooO c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0Oooo00o;
                ArrayList<String> arrayListOooooO1 = c2863o0OoooO.OooooO0();
                for (int i = 0; i < arrayListOooooO1.size(); i++) {
                    String str3 = arrayListOooooO1.get(i);
                    C2863o0OoooO c2863o0OoooO2 = (C2863o0OoooO) c2863o0OoooO.Oooo00o(str3);
                    System.out.printf("element found " + str3 + "", new Object[0]);
                    String strOoooo00 = c2863o0OoooO2.Ooooo00("type");
                    if (strOoooo00 != null) {
                        HashMap map = new HashMap();
                        int size = c2863o0OoooO2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) c2863o0OoooO2.Oooo00O(i);
                            String strOooO0o0 = c2862o0Oooo0o.OooO0o0();
                            String strOooO0o1 = c2862o0Oooo0o.o0OoOo0().OooO0o0();
                            if (strOooO0o1 != null) {
                                map.put(strOooO0o0, strOooO0o1);
                            }
                        }
                        arrayList.add(new OooO00o(str2, strOoooo00, map));
                    }
                }
            }
        }
    }

    public static C3524oOO0oO0 OooOOO(String str) {
        Object obj;
        C3524oOO0oO0 c3524oOO0oO0OooO0O0 = C3524oOO0oO0.OooO0O0(0);
        str.hashCode();
        switch (str) {
            case "preferWrap":
                obj = C3524oOO0oO0.OooOO0;
                break;
            case "parent":
                return C3524oOO0oO0.OooO0Oo();
            case "spread":
                obj = C3524oOO0oO0.OooOO0O;
                break;
            case "wrap":
                return C3524oOO0oO0.OooOO0();
            default:
                if (str.endsWith("%")) {
                    return C3524oOO0oO0.OooO0o0(0, Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f).OooOo0O(0);
                }
                return str.contains(":") ? C3524oOO0oO0.OooO0o(str).OooOo0o(C3524oOO0oO0.OooOO0O) : c3524oOO0oO0OooO0O0;
        }
        return C3524oOO0oO0.OooO(obj);
    }

    public static C3524oOO0oO0 OooOOO0(C2863o0OoooO c2863o0OoooO, String str, C1510dv c1510dv, InterfaceC3330oO0Oo0o0 interfaceC3330oO0Oo0o0) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
        C3524oOO0oO0 c3524oOO0oO0OooO0O0 = C3524oOO0oO0.OooO0O0(0);
        if (c2861o0Oooo0Oooo00o instanceof C2868o0Ooooo0) {
            return OooOOO(c2861o0Oooo0Oooo00o.OooO0o0());
        }
        if (c2861o0Oooo0Oooo00o instanceof C2860o0Oooo) {
            return C3524oOO0oO0.OooO0O0(c1510dv.OooO0oO(Float.valueOf(interfaceC3330oO0Oo0o0.OooO00o(c2863o0OoooO.Oooo(str)))));
        }
        if (!(c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
            return c3524oOO0oO0OooO0O0;
        }
        C2863o0OoooO c2863o0OoooO2 = (C2863o0OoooO) c2861o0Oooo0Oooo00o;
        String strOoooo00 = c2863o0OoooO2.Ooooo00("value");
        if (strOoooo00 != null) {
            c3524oOO0oO0OooO0O0 = OooOOO(strOoooo00);
        }
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = c2863o0OoooO2.OoooOOo("min");
        if (c2861o0Oooo0OoooOOo != null) {
            if (c2861o0Oooo0OoooOOo instanceof C2860o0Oooo) {
                c3524oOO0oO0OooO0O0.OooOOo0(c1510dv.OooO0oO(Float.valueOf(interfaceC3330oO0Oo0o0.OooO00o(((C2860o0Oooo) c2861o0Oooo0OoooOOo).OooOO0()))));
            } else if (c2861o0Oooo0OoooOOo instanceof C2868o0Ooooo0) {
                c3524oOO0oO0OooO0O0.OooOOo(C3524oOO0oO0.OooOO0);
            }
        }
        C2861o0Oooo0 c2861o0Oooo0OoooOOo2 = c2863o0OoooO2.OoooOOo("max");
        if (c2861o0Oooo0OoooOOo2 == null) {
            return c3524oOO0oO0OooO0O0;
        }
        if (c2861o0Oooo0OoooOOo2 instanceof C2860o0Oooo) {
            c3524oOO0oO0OooO0O0.OooOOOO(c1510dv.OooO0oO(Float.valueOf(interfaceC3330oO0Oo0o0.OooO00o(((C2860o0Oooo) c2861o0Oooo0OoooOOo2).OooOO0()))));
            return c3524oOO0oO0OooO0O0;
        }
        if (!(c2861o0Oooo0OoooOOo2 instanceof C2868o0Ooooo0)) {
            return c3524oOO0oO0OooO0O0;
        }
        c3524oOO0oO0OooO0O0.OooOOOo(C3524oOO0oO0.OooOO0);
        return c3524oOO0oO0OooO0O0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x022b  */
    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0293  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:176:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x03fd  */
    public static void OooOOOO(String str, C1510dv c1510dv, String str2, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        String strOooO0o0;
        String strOoooOo0;
        String strOoooOo1;
        Float fValueOf;
        String strOooO0o1;
        String strOoooOo2;
        String strOoooOo3;
        float fOooOOO;
        float fOoooO0;
        float fOoooO1;
        float fOoooO2;
        Float fValueOf2;
        float fOooo0oo;
        float fOooOooo;
        float fOooOooo2;
        float fOooo0oo2;
        C4141oo00OOo c4141oo00OOoOooOO0o = c1510dv.OooOO0o(str2, str.charAt(0) == 'v');
        for (String str3 : c2863o0OoooO.OooooO0()) {
            str3.hashCode();
            int i = 4;
            switch (str3) {
                case "hAlign":
                    String strOooO0o2 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    strOooO0o2.hashCode();
                    if (!strOooO0o2.equals("end")) {
                        if (strOooO0o2.equals("start")) {
                            c4141oo00OOoOooOO0o.o000O0O0(0);
                        } else {
                            c4141oo00OOoOooOO0o.o000O0O0(2);
                        }
                        break;
                    } else {
                        c4141oo00OOoOooOO0o.o000O0O0(1);
                        break;
                    }
                    break;
                case "hStyle":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
                        if (c2856o0Ooo0oo.size() > 1) {
                            strOoooOo0 = c2856o0Ooo0oo.OoooOo0(0);
                            strOooO0o0 = c2856o0Ooo0oo.OoooOo0(1);
                            strOoooOo1 = c2856o0Ooo0oo.size() > 2 ? c2856o0Ooo0oo.OoooOo0(2) : "";
                        } else {
                            strOooO0o0 = c2861o0Oooo0Oooo00o.OooO0o0();
                            strOoooOo0 = "";
                            strOoooOo1 = strOoooOo0;
                        }
                    } else {
                        strOooO0o0 = c2861o0Oooo0Oooo00o.OooO0o0();
                        strOoooOo0 = "";
                        strOoooOo1 = strOoooOo0;
                    }
                    if (!strOooO0o0.equals("")) {
                        c4141oo00OOoOooOO0o.o000O0oO(C1510dv.OooO00o.OooO0o0(strOooO0o0));
                    }
                    if (!strOoooOo0.equals("")) {
                        c4141oo00OOoOooOO0o.o000O0(C1510dv.OooO00o.OooO0o0(strOoooOo0));
                    }
                    if (!strOoooOo1.equals("")) {
                        c4141oo00OOoOooOO0o.o000O(C1510dv.OooO00o.OooO0o0(strOoooOo1));
                        break;
                    } else {
                        break;
                    }
                    break;
                case "hFlowBias":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o2 = c2863o0OoooO.Oooo00o(str3);
                    Float fValueOf3 = Float.valueOf(0.5f);
                    Float fValueOf4 = Float.valueOf(0.5f);
                    if (c2861o0Oooo0Oooo00o2 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo2 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o2;
                        if (c2856o0Ooo0oo2.size() > 1) {
                            fValueOf3 = Float.valueOf(c2856o0Ooo0oo2.Oooo0oo(0));
                            fValueOf = Float.valueOf(c2856o0Ooo0oo2.Oooo0oo(1));
                            if (c2856o0Ooo0oo2.size() > 2) {
                                fValueOf4 = Float.valueOf(c2856o0Ooo0oo2.Oooo0oo(2));
                            }
                        } else {
                            fValueOf = Float.valueOf(c2861o0Oooo0Oooo00o2.OooOO0());
                        }
                    } else {
                        fValueOf = Float.valueOf(c2861o0Oooo0Oooo00o2.OooOO0());
                    }
                    c4141oo00OOoOooOO0o.OoooOoo(fValueOf.floatValue());
                    if (fValueOf3.floatValue() != 0.5f) {
                        c4141oo00OOoOooOO0o.o000O00O(fValueOf3.floatValue());
                    }
                    if (fValueOf4.floatValue() == 0.5f) {
                        break;
                    } else {
                        c4141oo00OOoOooOO0o.o000O0oo(fValueOf4.floatValue());
                        break;
                    }
                    break;
                case "vAlign":
                    String strOooO0o3 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    strOooO0o3.hashCode();
                    switch (strOooO0o3) {
                        case "baseline":
                            c4141oo00OOoOooOO0o.o000Oo0o(3);
                            break;
                        case "bottom":
                            c4141oo00OOoOooOO0o.o000Oo0o(1);
                            break;
                        case "top":
                            c4141oo00OOoOooOO0o.o000Oo0o(0);
                            break;
                        default:
                            c4141oo00OOoOooOO0o.o000Oo0o(2);
                            break;
                    }
                    break;
                case "vStyle":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o3 = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o3 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo3 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o3;
                        if (c2856o0Ooo0oo3.size() > 1) {
                            strOoooOo2 = c2856o0Ooo0oo3.OoooOo0(0);
                            strOooO0o1 = c2856o0Ooo0oo3.OoooOo0(1);
                            strOoooOo3 = c2856o0Ooo0oo3.size() > 2 ? c2856o0Ooo0oo3.OoooOo0(2) : "";
                        } else {
                            strOooO0o1 = c2861o0Oooo0Oooo00o3.OooO0o0();
                            strOoooOo2 = "";
                            strOoooOo3 = strOoooOo2;
                        }
                    } else {
                        strOooO0o1 = c2861o0Oooo0Oooo00o3.OooO0o0();
                        strOoooOo2 = "";
                        strOoooOo3 = strOoooOo2;
                    }
                    if (!strOooO0o1.equals("")) {
                        c4141oo00OOoOooOO0o.o000OoOO(C1510dv.OooO00o.OooO0o0(strOooO0o1));
                    }
                    if (!strOoooOo2.equals("")) {
                        c4141oo00OOoOooOO0o.o000OO0O(C1510dv.OooO00o.OooO0o0(strOoooOo2));
                    }
                    if (!strOoooOo3.equals("")) {
                        c4141oo00OOoOooOO0o.o0OoO0o(C1510dv.OooO00o.OooO0o0(strOoooOo3));
                        break;
                    } else {
                        break;
                    }
                    break;
                case "padding":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o4 = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o4 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo4 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o4;
                        if (c2856o0Ooo0oo4.size() > 1) {
                            fOooOOO = c2856o0Ooo0oo4.OoooO0(0);
                            fOoooO2 = c2856o0Ooo0oo4.OoooO0(1);
                            if (c2856o0Ooo0oo4.size() > 2) {
                                fOoooO1 = c2856o0Ooo0oo4.OoooO0(2);
                                try {
                                    fOoooO0 = ((C2856o0Ooo0oo) c2861o0Oooo0Oooo00o4).OoooO0(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    fOoooO0 = 0.0f;
                                }
                            } else {
                                fOoooO1 = fOooOOO;
                                fOoooO0 = fOoooO2;
                            }
                        } else {
                            fOooOOO = c2861o0Oooo0Oooo00o4.OooOOO();
                            fOoooO0 = fOooOOO;
                            fOoooO1 = fOoooO0;
                            fOoooO2 = fOoooO1;
                        }
                    } else {
                        fOooOOO = c2861o0Oooo0Oooo00o4.OooOOO();
                        fOoooO0 = fOooOOO;
                        fOoooO1 = fOoooO0;
                        fOoooO2 = fOoooO1;
                    }
                    c4141oo00OOoOooOO0o.o000OOoO(Math.round(OooOooo(c1510dv, fOooOOO)));
                    c4141oo00OOoOooOO0o.o000Oo0O(Math.round(OooOooo(c1510dv, fOoooO2)));
                    c4141oo00OOoOooOO0o.o000Oo00(Math.round(OooOooo(c1510dv, fOoooO1)));
                    c4141oo00OOoOooOO0o.o000OOo0(Math.round(OooOooo(c1510dv, fOoooO0)));
                    break;
                case "vFlowBias":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o5 = c2863o0OoooO.Oooo00o(str3);
                    Float fValueOf5 = Float.valueOf(0.5f);
                    Float fValueOf6 = Float.valueOf(0.5f);
                    if (c2861o0Oooo0Oooo00o5 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo5 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o5;
                        if (c2856o0Ooo0oo5.size() > 1) {
                            fValueOf5 = Float.valueOf(c2856o0Ooo0oo5.Oooo0oo(0));
                            fValueOf2 = Float.valueOf(c2856o0Ooo0oo5.Oooo0oo(1));
                            if (c2856o0Ooo0oo5.size() > 2) {
                                fValueOf6 = Float.valueOf(c2856o0Ooo0oo5.Oooo0oo(2));
                            }
                        } else {
                            fValueOf2 = Float.valueOf(c2861o0Oooo0Oooo00o5.OooOO0());
                        }
                    } else {
                        fValueOf2 = Float.valueOf(c2861o0Oooo0Oooo00o5.OooOO0());
                    }
                    try {
                        c4141oo00OOoOooOO0o.o0000Ooo(fValueOf2.floatValue());
                        if (fValueOf5.floatValue() != 0.5f) {
                            c4141oo00OOoOooOO0o.o000O0Oo(fValueOf5.floatValue());
                        }
                        if (fValueOf6.floatValue() != 0.5f) {
                            c4141oo00OOoOooOO0o.o000OO00(fValueOf6.floatValue());
                        }
                        break;
                    } catch (NumberFormatException unused2) {
                        break;
                    }
                    break;
                case "contains":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o6 = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o6 instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo6 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o6;
                        if (c2856o0Ooo0oo6.size() >= 1) {
                            int i2 = 0;
                            while (i2 < c2856o0Ooo0oo6.size()) {
                                C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0oo6.Oooo00O(i2);
                                if (c2861o0Oooo0Oooo00O instanceof C2856o0Ooo0oo) {
                                    C2856o0Ooo0oo c2856o0Ooo0oo7 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00O;
                                    if (c2856o0Ooo0oo7.size() > 0) {
                                        String strOooO0o4 = c2856o0Ooo0oo7.Oooo00O(0).OooO0o0();
                                        int size = c2856o0Ooo0oo7.size();
                                        if (size != 2) {
                                            if (size == 3) {
                                                fOooo0oo2 = c2856o0Ooo0oo7.Oooo0oo(1);
                                                fOooOooo = OooOooo(c1510dv, c2856o0Ooo0oo7.Oooo0oo(2));
                                                fOooOooo2 = fOooOooo;
                                            } else if (size != i) {
                                                fOooOooo = Float.NaN;
                                                fOooo0oo = Float.NaN;
                                            } else {
                                                fOooo0oo2 = c2856o0Ooo0oo7.Oooo0oo(1);
                                                fOooOooo2 = OooOooo(c1510dv, c2856o0Ooo0oo7.Oooo0oo(2));
                                                fOooOooo = OooOooo(c1510dv, c2856o0Ooo0oo7.Oooo0oo(3));
                                            }
                                            fOooo0oo = fOooo0oo2;
                                            c4141oo00OOoOooOO0o.o0000O0O(strOooO0o4, fOooo0oo, fOooOooo2, fOooOooo);
                                        } else {
                                            fOooo0oo = c2856o0Ooo0oo7.Oooo0oo(1);
                                            fOooOooo = Float.NaN;
                                        }
                                        fOooOooo2 = Float.NaN;
                                        c4141oo00OOoOooOO0o.o0000O0O(strOooO0o4, fOooo0oo, fOooOooo2, fOooOooo);
                                    }
                                } else {
                                    c4141oo00OOoOooOO0o.o0000(c2861o0Oooo0Oooo00O.OooO0o0());
                                }
                                i2++;
                                i = 4;
                            }
                            break;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + c2861o0Oooo0Oooo00o6.OooO0o0() + "\"");
                    return;
                case "maxElement":
                    c4141oo00OOoOooOO0o.o000OO0o(c2863o0OoooO.Oooo00o(str3).OooOOO());
                    break;
                case "hGap":
                    c4141oo00OOoOooOO0o.o000O0o0(c2863o0OoooO.Oooo00o(str3).OooOOO());
                    break;
                case "type":
                    if (!c2863o0OoooO.Oooo00o(str3).OooO0o0().equals("hFlow")) {
                        c4141oo00OOoOooOO0o.o000OOO(1);
                        break;
                    } else {
                        c4141oo00OOoOooOO0o.o000OOO(0);
                        break;
                    }
                    break;
                case "vGap":
                    c4141oo00OOoOooOO0o.o000Oo(c2863o0OoooO.Oooo00o(str3).OooOOO());
                    break;
                case "wrap":
                    c4141oo00OOoOooOO0o.o000OoOo(C1510dv.EnumC1512OooO0o0.OooO0o0(c2863o0OoooO.Oooo00o(str3).OooO0o0()));
                    break;
                default:
                    OooO00o(c1510dv, c3240OooO0o0, c1510dv.OooO0o(str2), c2863o0OoooO, str3);
                    break;
            }
        }
    }

    public static void OooOOOo(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str : arrayListOooooO0) {
            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
            ArrayList<String> arrayListOooO0O0 = c3240OooO0o0.OooO0O0(str);
            if (arrayListOooO0O0 != null && (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
                Iterator<String> it = arrayListOooO0O0.iterator();
                while (it.hasNext()) {
                    OooOoo(c1510dv, c3240OooO0o0, it.next(), (C2863o0OoooO) c2861o0Oooo0Oooo00o);
                }
            }
        }
    }

    public static void OooOOo(int i, C1510dv c1510dv, C2856o0Ooo0oo c2856o0Ooo0oo) throws C2866o0OoooOo {
        C2863o0OoooO c2863o0OoooO;
        String strOoooo00;
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0oo.Oooo00O(1);
        if ((c2861o0Oooo0Oooo00O instanceof C2863o0OoooO) && (strOoooo00 = (c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0Oooo00O).Ooooo00("id")) != null) {
            OooOOoo(i, c1510dv, strOoooo00, c2863o0OoooO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f0  */
    public static void OooOOo0(String str, C1510dv c1510dv, String str2, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        float fOooOOO;
        float fOoooO0;
        float fOoooO1;
        float fOoooO2;
        int iOooOOO;
        C4700ooo0O0oo c4700ooo0O0ooOooOOO0 = c1510dv.OooOOO0(str2, str);
        for (String str3 : c2863o0OoooO.OooooO0()) {
            str3.hashCode();
            switch (str3) {
                case "orientation":
                    c4700ooo0O0ooOooOOO0.o000(c2863o0OoooO.Oooo00o(str3).OooOOO());
                    break;
                case "padding":
                    C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str3);
                    if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
                        C2856o0Ooo0oo c2856o0Ooo0oo = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
                        if (c2856o0Ooo0oo.size() > 1) {
                            fOooOOO = c2856o0Ooo0oo.OoooO0(0);
                            fOoooO2 = c2856o0Ooo0oo.OoooO0(1);
                            if (c2856o0Ooo0oo.size() > 2) {
                                fOoooO1 = c2856o0Ooo0oo.OoooO0(2);
                                try {
                                    fOoooO0 = ((C2856o0Ooo0oo) c2861o0Oooo0Oooo00o).OoooO0(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    fOoooO0 = 0.0f;
                                }
                            } else {
                                fOoooO1 = fOooOOO;
                                fOoooO0 = fOoooO2;
                            }
                        } else {
                            fOooOOO = c2861o0Oooo0Oooo00o.OooOOO();
                            fOoooO0 = fOooOOO;
                            fOoooO1 = fOoooO0;
                            fOoooO2 = fOoooO1;
                        }
                    } else {
                        fOooOOO = c2861o0Oooo0Oooo00o.OooOOO();
                        fOoooO0 = fOooOOO;
                        fOoooO1 = fOoooO0;
                        fOoooO2 = fOoooO1;
                    }
                    c4700ooo0O0ooOooOOO0.o000O0o(Math.round(OooOooo(c1510dv, fOooOOO)));
                    c4700ooo0O0ooOooOOO0.o000Ooo(Math.round(OooOooo(c1510dv, fOoooO2)));
                    c4700ooo0O0ooOooOOO0.o000OoO(Math.round(OooOooo(c1510dv, fOoooO1)));
                    c4700ooo0O0ooOooOOO0.o000O000(Math.round(OooOooo(c1510dv, fOoooO0)));
                    break;
                case "contains":
                    C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0(str3);
                    if (c2856o0Ooo0ooOooo0o0 != null) {
                        for (int i = 0; i < c2856o0Ooo0ooOooo0o0.size(); i++) {
                            c4700ooo0O0ooOooOOO0.o0000(c1510dv.OooO0o(c2856o0Ooo0ooOooo0o0.Oooo00O(i).OooO0o0()));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case "hGap":
                    c4700ooo0O0ooOooOOO0.o0000ooO(OooOooo(c1510dv, c2863o0OoooO.Oooo00o(str3).OooOO0()));
                    break;
                case "rows":
                    int iOooOOO2 = c2863o0OoooO.Oooo00o(str3).OooOOO();
                    if (iOooOOO2 > 0) {
                        c4700ooo0O0ooOooOOO0.o000Oo0(iOooOOO2);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "vGap":
                    c4700ooo0O0ooOooOOO0.o000O0(OooOooo(c1510dv, c2863o0OoooO.Oooo00o(str3).OooOO0()));
                    break;
                case "flags":
                    String strOooO0o0 = "";
                    try {
                        C2861o0Oooo0 c2861o0Oooo0Oooo00o2 = c2863o0OoooO.Oooo00o(str3);
                        if (c2861o0Oooo0Oooo00o2 instanceof C2860o0Oooo) {
                            iOooOOO = c2861o0Oooo0Oooo00o2.OooOOO();
                        } else {
                            strOooO0o0 = c2861o0Oooo0Oooo00o2.OooO0o0();
                            iOooOOO = 0;
                        }
                    } catch (Exception e) {
                        System.err.println("Error parsing grid flags " + e);
                    }
                    if (strOooO0o0 != null && !strOooO0o0.isEmpty()) {
                        c4700ooo0O0ooOooOOO0.o0000oo0(strOooO0o0);
                        break;
                    } else {
                        c4700ooo0O0ooOooOOO0.o0000oOo(iOooOOO);
                        break;
                    }
                    break;
                case "skips":
                    String strOooO0o1 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    if (strOooO0o1 == null || !strOooO0o1.contains(":")) {
                        break;
                    } else {
                        c4700ooo0O0ooOooOOO0.o000O00(strOooO0o1);
                        break;
                    }
                    break;
                case "spans":
                    String strOooO0o2 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    if (strOooO0o2 == null || !strOooO0o2.contains(":")) {
                        break;
                    } else {
                        c4700ooo0O0ooOooOOO0.o000O00O(strOooO0o2);
                        break;
                    }
                    break;
                case "rowWeights":
                    String strOooO0o3 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    if (strOooO0o3 == null || !strOooO0o3.contains(",")) {
                        break;
                    } else {
                        c4700ooo0O0ooOooOOO0.o000O0O(strOooO0o3);
                        break;
                    }
                    break;
                case "columns":
                    int iOooOOO3 = c2863o0OoooO.Oooo00o(str3).OooOOO();
                    if (iOooOOO3 > 0) {
                        c4700ooo0O0ooOooOOO0.o0000oOO(iOooOOO3);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "columnWeights":
                    String strOooO0o4 = c2863o0OoooO.Oooo00o(str3).OooO0o0();
                    if (strOooO0o4 == null || !strOooO0o4.contains(",")) {
                        break;
                    } else {
                        c4700ooo0O0ooOooOOO0.o0000oO0(strOooO0o4);
                        break;
                    }
                    break;
                default:
                    OooO00o(c1510dv, c3240OooO0o0, c1510dv.OooO0o(str2), c2863o0OoooO, str3);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x0083. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x00f9. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:17:0x0033 for B:42:0x0083 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:17:0x0033 for B:74:0x00f9 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0039
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void OooOOoo(int r17, com.ninja.engine.C1510dv r18, java.lang.String r19, com.ninja.engine.C2863o0OoooO r20) throws com.ninja.engine.C2866o0OoooOo {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3238oO00oO0o.OooOOoo(int, com.ninja.engine.dv, java.lang.String, com.ninja.engine.o0OoooO):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public static void OooOo(C2861o0Oooo0 c2861o0Oooo0, C3350oO0OooOo c3350oO0OooOo) throws C2866o0OoooOo {
        int i;
        if (c2861o0Oooo0 instanceof C2863o0OoooO) {
            C2863o0OoooO c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0;
            C1734hC c1734hC = new C1734hC();
            ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
            if (arrayListOooooO0 == null) {
                return;
            }
            for (String str : arrayListOooooO0) {
                str.hashCode();
                switch (str) {
                    case "stagger":
                        c1734hC.OooO00o(600, c2863o0OoooO.Oooo(str));
                        continue;
                        break;
                    case "easing":
                        i = InterfaceC1967kC.InterfaceC1969OooO0o0.OooOOoo;
                        break;
                    case "quantize":
                        C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
                        if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
                            C2856o0Ooo0oo c2856o0Ooo0oo = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
                            int size = c2856o0Ooo0oo.size();
                            if (size > 0) {
                                c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoO, c2856o0Ooo0oo.OoooO0(0));
                                if (size > 1) {
                                    c1734hC.OooO0OO(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoOO, c2856o0Ooo0oo.OoooOo0(1));
                                    if (size > 2) {
                                        c1734hC.OooO00o(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOOo, c2856o0Ooo0oo.Oooo0oo(2));
                                    }
                                }
                            }
                        } else {
                            c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoO, c2863o0OoooO.OoooO0O(str));
                            continue;
                        }
                        break;
                    case "pathArc":
                        String strOoooOoO = c2863o0OoooO.OoooOoO(str);
                        int iOooO0O0 = OooO0O0(strOoooOoO, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                        if (iOooO0O0 == -1) {
                            System.err.println(c2863o0OoooO.OooOOOO() + " pathArc = '" + strOoooOoO + "'");
                        } else {
                            c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOo0o, iOooO0O0);
                            continue;
                        }
                        break;
                    case "relativeTo":
                        i = InterfaceC1967kC.InterfaceC1969OooO0o0.OooOo0;
                        break;
                    default:
                        continue;
                        break;
                }
                c1734hC.OooO0OO(i, c2863o0OoooO.OoooOoO(str));
            }
            c3350oO0OooOo.ooOO = c1734hC;
        }
    }

    public static void OooOo0(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C2856o0Ooo0oo c2856o0Ooo0oo) throws C2866o0OoooOo {
        for (int i = 0; i < c2856o0Ooo0oo.size(); i++) {
            C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0oo.Oooo00O(i);
            if (c2861o0Oooo0Oooo00O instanceof C2856o0Ooo0oo) {
                C2856o0Ooo0oo c2856o0Ooo0oo2 = (C2856o0Ooo0oo) c2861o0Oooo0Oooo00O;
                if (c2856o0Ooo0oo2.size() > 1) {
                    String strOoooOo0 = c2856o0Ooo0oo2.OoooOo0(0);
                    strOoooOo0.hashCode();
                    switch (strOoooOo0) {
                        case "vGuideline":
                            OooOOo(1, c1510dv, c2856o0Ooo0oo2);
                            break;
                        case "hChain":
                            OooO0o(0, c1510dv, c3240OooO0o0, c2856o0Ooo0oo2);
                            break;
                        case "vChain":
                            OooO0o(1, c1510dv, c3240OooO0o0, c2856o0Ooo0oo2);
                            break;
                        case "hGuideline":
                            OooOOo(0, c1510dv, c2856o0Ooo0oo2);
                            break;
                    }
                }
            }
        }
    }

    public static void OooOo00(InterfaceC3323oO0Oo0 interfaceC3323oO0Oo0, C2863o0OoooO c2863o0OoooO) {
        String strOoooo00 = c2863o0OoooO.Ooooo00("export");
        if (strOoooo00 != null) {
            interfaceC3323oO0Oo0.OooO0o(strOoooo00);
        }
    }

    public static void OooOo0O(String str, C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0) throws C2866o0OoooOo {
        try {
            OooOooO(C2865o0OoooOO.OooO0Oo(str), c1510dv, c3240OooO0o0);
        } catch (C2866o0OoooOo e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    public static void OooOo0o(String str, C1665gB c1665gB, int i) {
        C2863o0OoooO c2863o0OoooOO000oOoO;
        try {
            C2863o0OoooO c2863o0OoooOOooO0Oo = C2865o0OoooOO.OooO0Oo(str);
            ArrayList<String> arrayListOooooO0 = c2863o0OoooOOooO0Oo.OooooO0();
            if (arrayListOooooO0 == null) {
                return;
            }
            for (String str2 : arrayListOooooO0) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooOOooO0Oo.Oooo00o(str2);
                if ((c2861o0Oooo0Oooo00o instanceof C2863o0OoooO) && (c2863o0OoooOO000oOoO = ((C2863o0OoooO) c2861o0Oooo0Oooo00o).o000oOoO("custom")) != null) {
                    for (String str3 : c2863o0OoooOO000oOoO.OooooO0()) {
                        C2861o0Oooo0 c2861o0Oooo0Oooo00o2 = c2863o0OoooOO000oOoO.Oooo00o(str3);
                        if (c2861o0Oooo0Oooo00o2 instanceof C2860o0Oooo) {
                            c1665gB.OooOOOO(i, str2, str3, c2861o0Oooo0Oooo00o2.OooOO0());
                        } else if (c2861o0Oooo0Oooo00o2 instanceof C2868o0Ooooo0) {
                            long jOooO0oo = OooO0oo(c2861o0Oooo0Oooo00o2.OooO0o0());
                            if (jOooO0oo != -1) {
                                c1665gB.OooOOO(i, str2, str3, (int) jOooO0oo);
                            }
                        }
                    }
                }
            }
        } catch (C2866o0OoooOo e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    public static void OooOoO(InterfaceC3323oO0Oo0 interfaceC3323oO0Oo0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str : arrayListOooooO0) {
            interfaceC3323oO0Oo0.OooO0OO(str, c2863o0OoooO.OoooOO0(str).OooOoo());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    public static void OooOoO0(InterfaceC3323oO0Oo0 interfaceC3323oO0Oo0, String str) {
        byte b;
        try {
            C2863o0OoooO c2863o0OoooOOooO0Oo = C2865o0OoooOO.OooO0Oo(str);
            ArrayList<String> arrayListOooooO0 = c2863o0OoooOOooO0Oo.OooooO0();
            if (arrayListOooooO0 == null) {
                return;
            }
            for (String str2 : arrayListOooooO0) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooOOooO0Oo.Oooo00o(str2);
                if (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO) {
                    C2863o0OoooO c2863o0OoooO = (C2863o0OoooO) c2861o0Oooo0Oooo00o;
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -2137403731) {
                        if (iHashCode != -241441378) {
                            if (iHashCode == 1101852654 && str2.equals("ConstraintSets")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                        } else if (str2.equals("Transitions")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (str2.equals("Header")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        OooOO0(interfaceC3323oO0Oo0, c2863o0OoooO);
                    } else if (b == 1) {
                        OooOoO(interfaceC3323oO0Oo0, c2863o0OoooO);
                    } else if (b == 2) {
                        OooOo00(interfaceC3323oO0Oo0, c2863o0OoooO);
                    }
                }
            }
        } catch (C2866o0OoooOo e) {
            System.err.println("Error parsing JSON " + e);
        }
    }

    public static void OooOoOO(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str : arrayListOooooO0) {
            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
            if (c2861o0Oooo0Oooo00o instanceof C2860o0Oooo) {
                c3240OooO0o0.OooO0o0(str, c2861o0Oooo0Oooo00o.OooOOO());
            } else if (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO) {
                C2863o0OoooO c2863o0OoooO2 = (C2863o0OoooO) c2861o0Oooo0Oooo00o;
                if (c2863o0OoooO2.Ooooo0o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO) && c2863o0OoooO2.Ooooo0o("to")) {
                    c3240OooO0o0.OooO0Oo(str, c3240OooO0o0.OooO00o(c2863o0OoooO2.Oooo00o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)), c3240OooO0o0.OooO00o(c2863o0OoooO2.Oooo00o("to")), 1.0f, c2863o0OoooO2.Ooooo00("prefix"), c2863o0OoooO2.Ooooo00("postfix"));
                } else if (c2863o0OoooO2.Ooooo0o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO) && c2863o0OoooO2.Ooooo0o("step")) {
                    c3240OooO0o0.OooO0OO(str, c3240OooO0o0.OooO00o(c2863o0OoooO2.Oooo00o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)), c3240OooO0o0.OooO00o(c2863o0OoooO2.Oooo00o("step")));
                } else if (c2863o0OoooO2.Ooooo0o("ids")) {
                    C2856o0Ooo0oo c2856o0Ooo0ooOooo0O0 = c2863o0OoooO2.Oooo0O0("ids");
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (int i = 0; i < c2856o0Ooo0ooOooo0O0.size(); i++) {
                        arrayList.add(c2856o0Ooo0ooOooo0O0.OoooOo0(i));
                    }
                    c3240OooO0o0.OooO0o(str, arrayList);
                } else if (c2863o0OoooO2.Ooooo0o("tag")) {
                    c3240OooO0o0.OooO0o(str, c1510dv.OooOOOo(c2863o0OoooO2.OoooOoO("tag")));
                }
            }
        }
    }

    public static void OooOoo(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, String str, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        OooOoo0(c1510dv, c3240OooO0o0, c1510dv.OooO0o(str), c2863o0OoooO);
    }

    public static void OooOoo0(C1510dv c1510dv, C3240OooO0o0 c3240OooO0o0, C3350oO0OooOo c3350oO0OooOo, C2863o0OoooO c2863o0OoooO) throws C2866o0OoooOo {
        if (c3350oO0OooOo.OoooOo0() == null) {
            c3350oO0OooOo.oo0o0Oo(C3524oOO0oO0.OooOO0());
        }
        if (c3350oO0OooOo.Oooo00O() == null) {
            c3350oO0OooOo.o00oO0O(C3524oOO0oO0.OooOO0());
        }
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        Iterator<String> it = arrayListOooooO0.iterator();
        while (it.hasNext()) {
            OooO00o(c1510dv, c3240OooO0o0, c3350oO0OooOo, c2863o0OoooO, it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static void OooOooO(@InterfaceC1485da C2863o0OoooO c2863o0OoooO, @InterfaceC1485da C1510dv c1510dv, @InterfaceC1485da C3240OooO0o0 c3240OooO0o0) throws C2866o0OoooOo {
        ArrayList<String> arrayListOooooO0 = c2863o0OoooO.OooooO0();
        if (arrayListOooooO0 == null) {
            return;
        }
        for (String str : arrayListOooooO0) {
            C2861o0Oooo0 c2861o0Oooo0Oooo00o = c2863o0OoooO.Oooo00o(str);
            str.hashCode();
            switch (str) {
                case "Helpers":
                    if (!(c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo)) {
                        break;
                    } else {
                        OooOo0(c1510dv, c3240OooO0o0, (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o);
                        break;
                    }
                    break;
                case "Generate":
                    if (!(c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
                        break;
                    } else {
                        OooOOOo(c1510dv, c3240OooO0o0, (C2863o0OoooO) c2861o0Oooo0Oooo00o);
                        break;
                    }
                    break;
                case "Variables":
                    if (!(c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
                        break;
                    } else {
                        OooOoOO(c1510dv, c3240OooO0o0, (C2863o0OoooO) c2861o0Oooo0Oooo00o);
                        break;
                    }
                    break;
                default:
                    if (!(c2861o0Oooo0Oooo00o instanceof C2863o0OoooO)) {
                        if (c2861o0Oooo0Oooo00o instanceof C2860o0Oooo) {
                            c3240OooO0o0.OooO0o0(str, c2861o0Oooo0Oooo00o.OooOOO());
                        }
                        break;
                    } else {
                        C2863o0OoooO c2863o0OoooO2 = (C2863o0OoooO) c2861o0Oooo0Oooo00o;
                        String strOooO0OO = OooO0OO(c2863o0OoooO2);
                        if (strOooO0OO == null) {
                            OooOoo(c1510dv, c3240OooO0o0, str, c2863o0OoooO2);
                            break;
                        } else {
                            switch (strOooO0OO) {
                                case "vGuideline":
                                    OooOOoo(1, c1510dv, str, c2863o0OoooO2);
                                    break;
                                case "column":
                                case "row":
                                case "grid":
                                    OooOOo0(strOooO0OO, c1510dv, str, c3240OooO0o0, c2863o0OoooO2);
                                    break;
                                case "hChain":
                                case "vChain":
                                    OooO0oO(strOooO0OO, c1510dv, str, c3240OooO0o0, c2863o0OoooO2);
                                    break;
                                case "barrier":
                                    OooO0o0(c1510dv, str, c2863o0OoooO2);
                                    break;
                                case "hFlow":
                                case "vFlow":
                                    OooOOOO(strOooO0OO, c1510dv, str, c3240OooO0o0, c2863o0OoooO2);
                                    break;
                                case "hGuideline":
                                    OooOOoo(0, c1510dv, str, c2863o0OoooO2);
                                    break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public static float OooOooo(C1510dv c1510dv, float f) {
        return c1510dv.OooOO0O().OooO00o(f);
    }
}
