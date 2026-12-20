package com.ninja.engine;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.ninja.engine.tB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5213tB {
    public static void OooO(C2844o0Ooo c2844o0Ooo, C1665gB c1665gB) {
        String strOoooo00 = c2844o0Ooo.Ooooo00("anchor");
        int iOooO00o = OooO00o(c2844o0Ooo.Ooooo00("side"), C1665gB.OooO0O0.OooOoo0);
        int iOooO00o2 = OooO00o(c2844o0Ooo.Ooooo00("direction"), C1665gB.OooO0O0.Oooo0o0);
        float fOoooO00 = c2844o0Ooo.OoooO00("scale");
        float fOoooO01 = c2844o0Ooo.OoooO00("threshold");
        float fOoooO02 = c2844o0Ooo.OoooO00("maxVelocity");
        float fOoooO03 = c2844o0Ooo.OoooO00("maxAccel");
        String strOoooo01 = c2844o0Ooo.Ooooo00("limitBounds");
        int iOooO00o3 = OooO00o(c2844o0Ooo.Ooooo00("mode"), C1665gB.OooO0O0.Oooo0oo);
        int iOooO00o4 = OooO00o(c2844o0Ooo.Ooooo00("touchUp"), C1665gB.OooO0O0.OoooOOo);
        float fOoooO04 = c2844o0Ooo.OoooO00("springMass");
        float fOoooO05 = c2844o0Ooo.OoooO00("springStiffness");
        float fOoooO06 = c2844o0Ooo.OoooO00("springDamping");
        float fOoooO07 = c2844o0Ooo.OoooO00("stopThreshold");
        int iOooO00o5 = OooO00o(c2844o0Ooo.Ooooo00("springBoundary"), C1665gB.OooO0O0.Ooooo0o);
        String strOoooo02 = c2844o0Ooo.Ooooo00("around");
        C1665gB.OooO0O0 oooO0O0OooOoO0 = c1665gB.OooOoO0();
        oooO0O0OooOoO0.OooO(strOoooo00);
        oooO0O0OooOoO0.OooOO0(iOooO00o);
        oooO0O0OooOoO0.OooOO0o(iOooO00o2);
        oooO0O0OooOoO0.OooOOO0(fOoooO00);
        oooO0O0OooOoO0.OooOOO(fOoooO01);
        oooO0O0OooOoO0.OooOOo0(fOoooO02);
        oooO0O0OooOoO0.OooOOOo(fOoooO03);
        oooO0O0OooOoO0.OooOOOO(strOoooo01);
        oooO0O0OooOoO0.OooOO0O(iOooO00o3);
        oooO0O0OooOoO0.OooOOo(iOooO00o4);
        oooO0O0OooOoO0.OooOo0O(fOoooO04);
        oooO0O0OooOoO0.OooOo0o(fOoooO05);
        oooO0O0OooOoO0.OooOo0(fOoooO06);
        oooO0O0OooOoO0.OooOo(fOoooO07);
        oooO0O0OooOoO0.OooOo00(iOooO00o5);
        oooO0O0OooOoO0.OooOOoo(strOoooo02);
    }

    public static int OooO00o(String str, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals(str)) {
                return i;
            }
        }
        return 0;
    }

    public static void OooO0O0(C1734hC c1734hC, int i, String str, String... strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].equals(str)) {
                c1734hC.OooO0O0(i, i2);
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static void OooO0OO(@InterfaceC1485da C2863o0OoooO c2863o0OoooO, @InterfaceC1485da C1665gB c1665gB) throws C2866o0OoooOo {
        c1665gB.Ooooooo();
        String strOoooo00 = c2863o0OoooO.Ooooo00(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0o0);
        C1734hC c1734hC = new C1734hC();
        boolean z = true;
        boolean z2 = false;
        if (strOoooo00 != null) {
            switch (strOoooo00) {
                case "startVertical":
                    c1734hC.OooO0O0(509, 1);
                    break;
                case "startHorizontal":
                    c1734hC.OooO0O0(509, 2);
                    break;
                case "flip":
                    c1734hC.OooO0O0(509, 3);
                    break;
                case "none":
                    c1734hC.OooO0O0(509, 0);
                    break;
                case "above":
                    c1734hC.OooO0O0(509, 5);
                    break;
                case "below":
                    c1734hC.OooO0O0(509, 4);
                    break;
            }
            z2 = true;
        }
        String strOoooo01 = c2863o0OoooO.Ooooo00("interpolator");
        if (strOoooo01 != null) {
            c1734hC.OooO0OO(InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOO, strOoooo01);
            z2 = true;
        }
        float fOoooO00 = c2863o0OoooO.OoooO00(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0oo);
        if (Float.isNaN(fOoooO00)) {
            z = z2;
        } else {
            c1734hC.OooO00o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOo, fOoooO00);
        }
        if (z) {
            c1665gB.ooOO(c1734hC);
        }
        C2863o0OoooO c2863o0OoooOO000oOoO = c2863o0OoooO.o000oOoO("onSwipe");
        if (c2863o0OoooOO000oOoO != null) {
            OooO(c2863o0OoooOO000oOoO, c1665gB);
        }
        OooO0oO(c2863o0OoooO, c1665gB);
    }

    @Deprecated
    public static void OooO0Oo(C2863o0OoooO c2863o0OoooO, C1665gB c1665gB, InterfaceC3330oO0Oo0o0 interfaceC3330oO0Oo0o0) throws C2866o0OoooOo {
        OooO0OO(c2863o0OoooO, c1665gB);
    }

    public static void OooO0o(C2863o0OoooO c2863o0OoooO, C1665gB c1665gB) throws C2866o0OoooOo {
        int i;
        int[] iArr;
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0O0 = c2863o0OoooO.Oooo0O0("target");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0O1 = c2863o0OoooO.Oooo0O0("frames");
        String strOoooo00 = c2863o0OoooO.Ooooo00("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha", InterfaceC1967kC.OooO0OO.OoooO00, InterfaceC1967kC.OooO0OO.OoooO0, InterfaceC1967kC.OooO0OO.OoooO0O};
        int[] iArr2 = {311, 312, 304, 305, 306, 308, 309, 310, InterfaceC1967kC.OooO0OO.OooO0Oo, InterfaceC1967kC.OooO0OO.OooOo0, InterfaceC1967kC.OooO0OO.OooOo0O, InterfaceC1967kC.OooO0OO.OooOo0o};
        int[] iArr3 = {0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 2, 0};
        int size = c2856o0Ooo0ooOooo0O1.size();
        C1734hC[] c1734hCArr = new C1734hC[size];
        for (int i2 = 0; i2 < size; i2++) {
            c1734hCArr[i2] = new C1734hC();
        }
        boolean z = false;
        for (int i3 = 0; i3 < 12; i3++) {
            if (c2863o0OoooO.Ooooo0o(strArr[i3]) && iArr3[i3] == 1) {
                z = true;
            }
        }
        int i4 = 0;
        for (int i5 = 12; i4 < i5; i5 = 12) {
            String str = strArr[i4];
            int i6 = iArr2[i4];
            int i7 = iArr3[i4];
            C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0(str);
            String[] strArr2 = strArr;
            if (c2856o0Ooo0ooOooo0o0 != null && c2856o0Ooo0ooOooo0o0.size() != size) {
                throw new C2866o0OoooOo("incorrect size for $attrName array, not matching targets array!", c2863o0OoooO);
            }
            if (c2856o0Ooo0ooOooo0o0 != null) {
                int i8 = 0;
                while (i8 < size) {
                    float fOooo0oo = c2856o0Ooo0ooOooo0o0.Oooo0oo(i8);
                    int[] iArr4 = iArr2;
                    if (i7 == 1 || (i7 == 2 && z)) {
                        fOooo0oo = c1665gB.OooOOo.OooO00o(fOooo0oo);
                    }
                    c1734hCArr[i8].OooO00o(i6, fOooo0oo);
                    i8++;
                    iArr2 = iArr4;
                }
                iArr = iArr2;
            } else {
                iArr = iArr2;
                float fOoooO00 = c2863o0OoooO.OoooO00(str);
                if (!Float.isNaN(fOoooO00)) {
                    if (i7 == 1) {
                        fOoooO00 = c1665gB.OooOOo.OooO00o(fOoooO00);
                    } else if (i7 == 2 && z) {
                        fOoooO00 = c1665gB.OooOOo.OooO00o(fOoooO00);
                    }
                    for (int i9 = 0; i9 < size; i9++) {
                        c1734hCArr[i9].OooO00o(i6, fOoooO00);
                    }
                }
                i4++;
                strArr = strArr2;
                iArr2 = iArr;
            }
            i4++;
            strArr = strArr2;
            iArr2 = iArr;
        }
        String strOoooo01 = c2863o0OoooO.Ooooo00("curveFit");
        String strOoooo02 = c2863o0OoooO.Ooooo00("easing");
        String strOoooo03 = c2863o0OoooO.Ooooo00("waveShape");
        String strOoooo04 = c2863o0OoooO.Ooooo00(InterfaceC1967kC.OooO0OO.Oooo);
        for (int i10 = 0; i10 < c2856o0Ooo0ooOooo0O0.size(); i10++) {
            for (int i11 = 0; i11 < size; i11++) {
                String strOoooOo0 = c2856o0Ooo0ooOooo0O0.OoooOo0(i10);
                C1734hC c1734hC = c1734hCArr[i11];
                if (strOoooo01 != null) {
                    if (!strOoooo01.equals(C3699oOOoO.OooOO0o)) {
                        i = strOoooo01.equals("spline") ? 0 : 1;
                    }
                    c1734hC.OooO0O0(InterfaceC1967kC.OooO0OO.OooO0O0, i);
                }
                c1734hC.OooO0o0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooO, strOoooo00);
                if (strOoooo02 != null) {
                    c1734hC.OooO0OO(InterfaceC1967kC.OooO0OO.OooOOo, strOoooo02);
                }
                if (strOoooo03 != null) {
                    c1734hC.OooO0OO(InterfaceC1967kC.OooO0OO.OooOOoo, strOoooo03);
                }
                if (strOoooo04 != null) {
                    c1734hC.OooO0OO(InterfaceC1967kC.OooO0OO.OooOo00, strOoooo04);
                }
                c1734hC.OooO0O0(100, c2856o0Ooo0ooOooo0O1.OoooO0(i11));
                c1665gB.OooOOo(strOoooOo0, c1734hC);
            }
        }
    }

    public static void OooO0o0(C2863o0OoooO c2863o0OoooO, C1665gB c1665gB) throws C2866o0OoooOo {
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0;
        C3392oO0oO00o[][] c3392oO0oO00oArr;
        C2863o0OoooO c2863o0OoooO2;
        int i;
        int i2 = 1;
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o1 = c2863o0OoooO.Oooo0o0("target");
        if (c2856o0Ooo0ooOooo0o1 == null || (c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0("frames")) == null) {
            return;
        }
        String strOoooo00 = c2863o0OoooO.Ooooo00("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha"};
        int[] iArr = {311, 312, 304, 305, 306, 308, 309, 310, 303};
        boolean[] zArr = {false, false, true, true, true, false, false, false, false};
        int size = c2856o0Ooo0ooOooo0o0.size();
        C1734hC[] c1734hCArr = new C1734hC[size];
        for (int i3 = 0; i3 < c2856o0Ooo0ooOooo0o0.size(); i3++) {
            c1734hCArr[i3] = new C1734hC();
        }
        int i4 = 0;
        for (int i5 = 9; i4 < i5; i5 = 9) {
            String str = strArr[i4];
            int i6 = iArr[i4];
            boolean z = zArr[i4];
            C2856o0Ooo0oo c2856o0Ooo0ooOooo0o2 = c2863o0OoooO.Oooo0o0(str);
            if (c2856o0Ooo0ooOooo0o2 != null && c2856o0Ooo0ooOooo0o2.size() != size) {
                throw new C2866o0OoooOo("incorrect size for " + str + " array, not matching targets array!", c2863o0OoooO);
            }
            if (c2856o0Ooo0ooOooo0o2 != null) {
                for (int i7 = 0; i7 < size; i7++) {
                    float fOooo0oo = c2856o0Ooo0ooOooo0o2.Oooo0oo(i7);
                    if (z) {
                        fOooo0oo = c1665gB.OooOOo.OooO00o(fOooo0oo);
                    }
                    c1734hCArr[i7].OooO00o(i6, fOooo0oo);
                    i2 = 1;
                }
            } else {
                float fOoooO00 = c2863o0OoooO.OoooO00(str);
                if (!Float.isNaN(fOoooO00)) {
                    if (z) {
                        fOoooO00 = c1665gB.OooOOo.OooO00o(fOoooO00);
                    }
                    for (int i8 = 0; i8 < size; i8++) {
                        c1734hCArr[i8].OooO00o(i6, fOoooO00);
                    }
                }
                i2 = 1;
            }
            i4 += i2;
        }
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = c2863o0OoooO.OoooOOo("custom");
        if (c2861o0Oooo0OoooOOo == null || !(c2861o0Oooo0OoooOOo instanceof C2863o0OoooO)) {
            c3392oO0oO00oArr = null;
        } else {
            C2863o0OoooO c2863o0OoooO3 = (C2863o0OoooO) c2861o0Oooo0OoooOOo;
            int size2 = c2863o0OoooO3.size();
            c3392oO0oO00oArr = (C3392oO0oO00o[][]) Array.newInstance((Class<?>) C3392oO0oO00o.class, c2856o0Ooo0ooOooo0o0.size(), size2);
            int i9 = 0;
            while (i9 < size2) {
                C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) c2863o0OoooO3.Oooo00O(i9);
                String strOooO0o0 = c2862o0Oooo0o.OooO0o0();
                if (c2862o0Oooo0o.o0OoOo0() instanceof C2856o0Ooo0oo) {
                    C2856o0Ooo0oo c2856o0Ooo0oo = (C2856o0Ooo0oo) c2862o0Oooo0o.o0OoOo0();
                    int size3 = c2856o0Ooo0oo.size();
                    if (size3 != size || size3 <= 0) {
                        c2863o0OoooO2 = c2863o0OoooO3;
                    } else if (c2856o0Ooo0oo.Oooo00O(0) instanceof C2860o0Oooo) {
                        int i10 = 0;
                        while (i10 < size) {
                            c3392oO0oO00oArr[i10][i9] = new C3392oO0oO00o(strOooO0o0, InterfaceC1967kC.OooO0O0.OooOO0O, c2856o0Ooo0oo.Oooo00O(i10).OooOO0());
                            i10++;
                            c2863o0OoooO3 = c2863o0OoooO3;
                        }
                        c2863o0OoooO2 = c2863o0OoooO3;
                    } else {
                        c2863o0OoooO2 = c2863o0OoooO3;
                        int i11 = 0;
                        while (i11 < size) {
                            long jOooO0oo = C3238oO00oO0o.OooO0oo(c2856o0Ooo0oo.Oooo00O(i11).OooO0o0());
                            if (jOooO0oo != -1) {
                                c3392oO0oO00oArr[i11][i9] = new C3392oO0oO00o(strOooO0o0, InterfaceC1967kC.OooO0O0.OooOO0o, (int) jOooO0oo);
                            }
                            i11++;
                            size2 = size2;
                        }
                    }
                    i = size2;
                } else {
                    c2863o0OoooO2 = c2863o0OoooO3;
                    i = size2;
                    C2861o0Oooo0 c2861o0Oooo0O0OoOo0 = c2862o0Oooo0o.o0OoOo0();
                    if (c2861o0Oooo0O0OoOo0 instanceof C2860o0Oooo) {
                        float fOooOO0 = c2861o0Oooo0O0OoOo0.OooOO0();
                        for (int i12 = 0; i12 < size; i12++) {
                            c3392oO0oO00oArr[i12][i9] = new C3392oO0oO00o(strOooO0o0, InterfaceC1967kC.OooO0O0.OooOO0O, fOooOO0);
                        }
                    } else {
                        long jOooO0oo2 = C3238oO00oO0o.OooO0oo(c2861o0Oooo0O0OoOo0.OooO0o0());
                        if (jOooO0oo2 != -1) {
                            int i13 = 0;
                            while (i13 < size) {
                                c3392oO0oO00oArr[i13][i9] = new C3392oO0oO00o(strOooO0o0, InterfaceC1967kC.OooO0O0.OooOO0o, (int) jOooO0oo2);
                                i13++;
                                jOooO0oo2 = jOooO0oo2;
                            }
                        }
                    }
                }
                i9++;
                c2863o0OoooO3 = c2863o0OoooO2;
                size2 = i;
            }
        }
        String strOoooo01 = c2863o0OoooO.Ooooo00("curveFit");
        for (int i14 = 0; i14 < c2856o0Ooo0ooOooo0o1.size(); i14++) {
            for (int i15 = 0; i15 < size; i15++) {
                String strOoooOo0 = c2856o0Ooo0ooOooo0o1.OoooOo0(i14);
                C1734hC c1734hC = c1734hCArr[i15];
                if (strOoooo01 != null) {
                    c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOo, OooO00o(strOoooo01, "spline", C3699oOOoO.OooOO0o));
                }
                c1734hC.OooO0o0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooO, strOoooo00);
                c1734hC.OooO0O0(100, c2856o0Ooo0ooOooo0o0.OoooO0(i15));
                c1665gB.OooOOo0(strOoooOo0, c1734hC, c3392oO0oO00oArr != null ? c3392oO0oO00oArr[i15] : null);
            }
        }
    }

    public static void OooO0oO(C2863o0OoooO c2863o0OoooO, C1665gB c1665gB) throws C2866o0OoooOo {
        C2863o0OoooO c2863o0OoooOO000oOoO = c2863o0OoooO.o000oOoO(C4905oooooOO.OooO0o);
        if (c2863o0OoooOO000oOoO == null) {
            return;
        }
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooOO000oOoO.Oooo0o0("KeyPositions");
        if (c2856o0Ooo0ooOooo0o0 != null) {
            for (int i = 0; i < c2856o0Ooo0ooOooo0o0.size(); i++) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00O = c2856o0Ooo0ooOooo0o0.Oooo00O(i);
                if (c2861o0Oooo0Oooo00O instanceof C2863o0OoooO) {
                    OooO0oo((C2863o0OoooO) c2861o0Oooo0Oooo00O, c1665gB);
                }
            }
        }
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o1 = c2863o0OoooOO000oOoO.Oooo0o0("KeyAttributes");
        if (c2856o0Ooo0ooOooo0o1 != null) {
            for (int i2 = 0; i2 < c2856o0Ooo0ooOooo0o1.size(); i2++) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00O2 = c2856o0Ooo0ooOooo0o1.Oooo00O(i2);
                if (c2861o0Oooo0Oooo00O2 instanceof C2863o0OoooO) {
                    OooO0o0((C2863o0OoooO) c2861o0Oooo0Oooo00O2, c1665gB);
                }
            }
        }
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o2 = c2863o0OoooOO000oOoO.Oooo0o0("KeyCycles");
        if (c2856o0Ooo0ooOooo0o2 != null) {
            for (int i3 = 0; i3 < c2856o0Ooo0ooOooo0o2.size(); i3++) {
                C2861o0Oooo0 c2861o0Oooo0Oooo00O3 = c2856o0Ooo0ooOooo0o2.Oooo00O(i3);
                if (c2861o0Oooo0Oooo00O3 instanceof C2863o0OoooO) {
                    OooO0o((C2863o0OoooO) c2861o0Oooo0Oooo00O3, c1665gB);
                }
            }
        }
    }

    public static void OooO0oo(C2863o0OoooO c2863o0OoooO, C1665gB c1665gB) throws C2866o0OoooOo {
        C1734hC c1734hC = new C1734hC();
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0O0 = c2863o0OoooO.Oooo0O0("target");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0O1 = c2863o0OoooO.Oooo0O0("frames");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = c2863o0OoooO.Oooo0o0("percentX");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o1 = c2863o0OoooO.Oooo0o0("percentY");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o2 = c2863o0OoooO.Oooo0o0("percentWidth");
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o3 = c2863o0OoooO.Oooo0o0("percentHeight");
        String strOoooo00 = c2863o0OoooO.Ooooo00(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0o0);
        String strOoooo01 = c2863o0OoooO.Ooooo00("transitionEasing");
        String strOoooo02 = c2863o0OoooO.Ooooo00("curveFit");
        String strOoooo03 = c2863o0OoooO.Ooooo00("type");
        if (strOoooo03 == null) {
            strOoooo03 = "parentRelative";
        }
        if (c2856o0Ooo0ooOooo0o0 == null || c2856o0Ooo0ooOooo0O1.size() == c2856o0Ooo0ooOooo0o0.size()) {
            if (c2856o0Ooo0ooOooo0o1 == null || c2856o0Ooo0ooOooo0O1.size() == c2856o0Ooo0ooOooo0o1.size()) {
                int i = 0;
                while (i < c2856o0Ooo0ooOooo0O0.size()) {
                    String strOoooOo0 = c2856o0Ooo0ooOooo0O0.OoooOo0(i);
                    int iOooO00o = OooO00o(strOoooo03, "deltaRelative", "pathRelative", "parentRelative");
                    c1734hC.OooO0oo();
                    c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOo, iOooO00o);
                    if (strOoooo02 != null) {
                        OooO0O0(c1734hC, InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOo, strOoooo02, "spline", C3699oOOoO.OooOO0o);
                    }
                    c1734hC.OooO0o0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooO, strOoooo01);
                    if (strOoooo00 != null) {
                        OooO0O0(c1734hC, 509, strOoooo00, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                    }
                    int i2 = 0;
                    while (i2 < c2856o0Ooo0ooOooo0O1.size()) {
                        c1734hC.OooO0O0(100, c2856o0Ooo0ooOooo0O1.OoooO0(i2));
                        OooOO0(c1734hC, InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO, c2856o0Ooo0ooOooo0o0, i2);
                        OooOO0(c1734hC, InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOO, c2856o0Ooo0ooOooo0o1, i2);
                        OooOO0(c1734hC, InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0O, c2856o0Ooo0ooOooo0o2, i2);
                        OooOO0(c1734hC, InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0o, c2856o0Ooo0ooOooo0o3, i2);
                        c1665gB.OooOo00(strOoooOo0, c1734hC);
                        i2++;
                        strOoooo03 = strOoooo03;
                    }
                    i++;
                    strOoooo03 = strOoooo03;
                }
            }
        }
    }

    public static void OooOO0(C1734hC c1734hC, int i, C2856o0Ooo0oo c2856o0Ooo0oo, int i2) throws C2866o0OoooOo {
        if (c2856o0Ooo0oo != null) {
            c1734hC.OooO00o(i, c2856o0Ooo0oo.Oooo0oo(i2));
        }
    }
}
