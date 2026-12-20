package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3527oOO0oO0o {
    public static final boolean OooO00o = false;
    public static final boolean OooO0O0 = false;
    public static final boolean OooO0Oo = true;
    public static C2776o0OOoooO.OooO00o OooO0OO = new C2776o0OOoooO.OooO00o();
    public static int OooO0o0 = 0;
    public static int OooO0o = 0;

    public static void OooO(int i, C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO0O0 oooO0O0, C3243oO00oOO0 c3243oO00oOO1) {
        float fOooooo0 = c3243oO00oOO1.Oooooo0();
        int iOooO0o = c3243oO00oOO1.OoooO0.OooO0o.OooO0o() + c3243oO00oOO1.OoooO0.OooO0oO();
        int iOooO0o2 = c3243oO00oOO1.OoooO.OooO0o.OooO0o() - c3243oO00oOO1.OoooO.OooO0oO();
        if (iOooO0o2 >= iOooO0o) {
            int iOooOooO = c3243oO00oOO1.OooOooO();
            if (c3243oO00oOO1.ooOO() != 8) {
                int i2 = c3243oO00oOO1.OooOo;
                if (i2 == 2) {
                    if (!(c3243oO00oOO0 instanceof C3242oO00oOO)) {
                        c3243oO00oOO0 = c3243oO00oOO0.OoooOO0();
                    }
                    iOooOooO = (int) (fOooooo0 * 0.5f * c3243oO00oOO0.OooOooO());
                } else if (i2 == 0) {
                    iOooOooO = iOooO0o2 - iOooO0o;
                }
                iOooOooO = Math.max(c3243oO00oOO1.OooOoo, iOooOooO);
                int i3 = c3243oO00oOO1.OooOooO;
                if (i3 > 0) {
                    iOooOooO = Math.min(i3, iOooOooO);
                }
            }
            int i4 = iOooO0o + ((int) ((fOooooo0 * ((iOooO0o2 - iOooO0o) - iOooOooO)) + 0.5f));
            c3243oO00oOO1.o000O00(i4, iOooOooO + i4);
            OooOO0O(i + 1, c3243oO00oOO1, oooO0O0);
        }
    }

    public static boolean OooO00o(int i, C3243oO00oOO0 c3243oO00oOO0) {
        C3243oO00oOO0.OooO0O0 oooO0O0;
        C3243oO00oOO0.OooO0O0 oooO0O1;
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = c3243oO00oOO0.Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo = c3243oO00oOO0.Ooooooo();
        C3242oO00oOO c3242oO00oOO = c3243oO00oOO0.OoooOO0() != null ? (C3242oO00oOO) c3243oO00oOO0.OoooOO0() : null;
        if (c3242oO00oOO != null) {
            c3242oO00oOO.Oooo00o();
            C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.FIXED;
        }
        if (c3242oO00oOO != null) {
            c3242oO00oOO.Ooooooo();
            C3243oO00oOO0.OooO0O0 oooO0O3 = C3243oO00oOO0.OooO0O0.FIXED;
        }
        C3243oO00oOO0.OooO0O0 oooO0O4 = C3243oO00oOO0.OooO0O0.FIXED;
        boolean z = oooO0O0Oooo00o == oooO0O4 || c3243oO00oOO0.o00000() || oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.WRAP_CONTENT || (oooO0O0Oooo00o == (oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) && c3243oO00oOO0.OooOo0o == 0 && c3243oO00oOO0.OooooOo == 0.0f && c3243oO00oOO0.oo000o(0)) || (oooO0O0Oooo00o == oooO0O1 && c3243oO00oOO0.OooOo0o == 1 && c3243oO00oOO0.o0ooOO0(0, c3243oO00oOO0.o00O0O()));
        boolean z2 = oooO0O0Ooooooo == oooO0O4 || c3243oO00oOO0.o00000O0() || oooO0O0Ooooooo == C3243oO00oOO0.OooO0O0.WRAP_CONTENT || (oooO0O0Ooooooo == (oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) && c3243oO00oOO0.OooOo == 0 && c3243oO00oOO0.OooooOo == 0.0f && c3243oO00oOO0.oo000o(1)) || (oooO0O0Ooooooo == oooO0O0 && c3243oO00oOO0.OooOo == 1 && c3243oO00oOO0.o0ooOO0(1, c3243oO00oOO0.OooOooO()));
        if (c3243oO00oOO0.OooooOo <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void OooO0O0(int i, C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO0O0 oooO0O0, boolean z) {
        C3801oOo00ooO c3801oOo00ooO;
        C3801oOo00ooO c3801oOo00ooO2;
        C3801oOo00ooO c3801oOo00ooO3;
        C3801oOo00ooO c3801oOo00ooO4;
        if (c3243oO00oOO0.o0OO00O()) {
            return;
        }
        OooO0o0++;
        if (!(c3243oO00oOO0 instanceof C3242oO00oOO) && c3243oO00oOO0.o000000o()) {
            int i2 = i + 1;
            if (OooO00o(i2, c3243oO00oOO0)) {
                C3242oO00oOO.o00O0Oo0(i2, c3243oO00oOO0, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.LEFT);
        C3801oOo00ooO c3801oOo00ooOOooOOo2 = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.RIGHT);
        int iOooO0o = c3801oOo00ooOOooOOo.OooO0o();
        int iOooO0o2 = c3801oOo00ooOOooOOo2.OooO0o();
        if (c3801oOo00ooOOooOOo.OooO0o0() != null && c3801oOo00ooOOooOOo.OooOOOO()) {
            Iterator<C3801oOo00ooO> it = c3801oOo00ooOOooOOo.OooO0o0().iterator();
            while (it.hasNext()) {
                C3801oOo00ooO next = it.next();
                C3243oO00oOO0 c3243oO00oOO1 = next.OooO0Oo;
                int i3 = i + 1;
                boolean zOooO00o = OooO00o(i3, c3243oO00oOO1);
                if (c3243oO00oOO1.o000000o() && zOooO00o) {
                    C3242oO00oOO.o00O0Oo0(i3, c3243oO00oOO1, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                }
                boolean z2 = (next == c3243oO00oOO1.OoooO00 && (c3801oOo00ooO4 = c3243oO00oOO1.OoooO0O.OooO0o) != null && c3801oOo00ooO4.OooOOOO()) || (next == c3243oO00oOO1.OoooO0O && (c3801oOo00ooO3 = c3243oO00oOO1.OoooO00.OooO0o) != null && c3801oOo00ooO3.OooOOOO());
                C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = c3243oO00oOO1.Oooo00o();
                C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0Oooo00o != oooO0O1 || zOooO00o) {
                    if (!c3243oO00oOO1.o000000o()) {
                        C3801oOo00ooO c3801oOo00ooO5 = c3243oO00oOO1.OoooO00;
                        if (next == c3801oOo00ooO5 && c3243oO00oOO1.OoooO0O.OooO0o == null) {
                            int iOooO0oO = c3801oOo00ooO5.OooO0oO() + iOooO0o;
                            c3243oO00oOO1.o000Ooo(iOooO0oO, c3243oO00oOO1.o00O0O() + iOooO0oO);
                        } else {
                            C3801oOo00ooO c3801oOo00ooO6 = c3243oO00oOO1.OoooO0O;
                            if (next == c3801oOo00ooO6 && c3801oOo00ooO5.OooO0o == null) {
                                int iOooO0oO2 = iOooO0o - c3801oOo00ooO6.OooO0oO();
                                c3243oO00oOO1.o000Ooo(iOooO0oO2 - c3243oO00oOO1.o00O0O(), iOooO0oO2);
                            } else if (z2 && !c3243oO00oOO1.o0O0O00()) {
                                OooO0o(i3, oooO0O0, c3243oO00oOO1, z);
                            }
                        }
                        OooO0O0(i3, c3243oO00oOO1, oooO0O0, z);
                    }
                } else if (c3243oO00oOO1.Oooo00o() == oooO0O1 && c3243oO00oOO1.OooOoOO >= 0 && c3243oO00oOO1.OooOoO >= 0 && ((c3243oO00oOO1.ooOO() == 8 || (c3243oO00oOO1.OooOo0o == 0 && c3243oO00oOO1.OooOoOO() == 0.0f)) && !c3243oO00oOO1.o0O0O00() && !c3243oO00oOO1.o000000O() && z2 && !c3243oO00oOO1.o0O0O00())) {
                    OooO0oO(i3, c3243oO00oOO0, oooO0O0, c3243oO00oOO1, z);
                }
            }
        }
        if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
            return;
        }
        if (c3801oOo00ooOOooOOo2.OooO0o0() != null && c3801oOo00ooOOooOOo2.OooOOOO()) {
            Iterator<C3801oOo00ooO> it2 = c3801oOo00ooOOooOOo2.OooO0o0().iterator();
            while (it2.hasNext()) {
                C3801oOo00ooO next2 = it2.next();
                C3243oO00oOO0 c3243oO00oOO2 = next2.OooO0Oo;
                int i4 = i + 1;
                boolean zOooO00o2 = OooO00o(i4, c3243oO00oOO2);
                if (c3243oO00oOO2.o000000o() && zOooO00o2) {
                    C3242oO00oOO.o00O0Oo0(i4, c3243oO00oOO2, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                }
                boolean z3 = (next2 == c3243oO00oOO2.OoooO00 && (c3801oOo00ooO2 = c3243oO00oOO2.OoooO0O.OooO0o) != null && c3801oOo00ooO2.OooOOOO()) || (next2 == c3243oO00oOO2.OoooO0O && (c3801oOo00ooO = c3243oO00oOO2.OoooO00.OooO0o) != null && c3801oOo00ooO.OooOOOO());
                C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o2 = c3243oO00oOO2.Oooo00o();
                C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0Oooo00o2 != oooO0O2 || zOooO00o2) {
                    if (!c3243oO00oOO2.o000000o()) {
                        C3801oOo00ooO c3801oOo00ooO7 = c3243oO00oOO2.OoooO00;
                        if (next2 == c3801oOo00ooO7 && c3243oO00oOO2.OoooO0O.OooO0o == null) {
                            int iOooO0oO3 = c3801oOo00ooO7.OooO0oO() + iOooO0o2;
                            c3243oO00oOO2.o000Ooo(iOooO0oO3, c3243oO00oOO2.o00O0O() + iOooO0oO3);
                        } else {
                            C3801oOo00ooO c3801oOo00ooO8 = c3243oO00oOO2.OoooO0O;
                            if (next2 == c3801oOo00ooO8 && c3801oOo00ooO7.OooO0o == null) {
                                int iOooO0oO4 = iOooO0o2 - c3801oOo00ooO8.OooO0oO();
                                c3243oO00oOO2.o000Ooo(iOooO0oO4 - c3243oO00oOO2.o00O0O(), iOooO0oO4);
                            } else if (z3 && !c3243oO00oOO2.o0O0O00()) {
                                OooO0o(i4, oooO0O0, c3243oO00oOO2, z);
                            }
                        }
                        OooO0O0(i4, c3243oO00oOO2, oooO0O0, z);
                    }
                } else if (c3243oO00oOO2.Oooo00o() == oooO0O2 && c3243oO00oOO2.OooOoOO >= 0 && c3243oO00oOO2.OooOoO >= 0 && (c3243oO00oOO2.ooOO() == 8 || (c3243oO00oOO2.OooOo0o == 0 && c3243oO00oOO2.OooOoOO() == 0.0f))) {
                    if (!c3243oO00oOO2.o0O0O00() && !c3243oO00oOO2.o000000O() && z3 && !c3243oO00oOO2.o0O0O00()) {
                        OooO0oO(i4, c3243oO00oOO0, oooO0O0, c3243oO00oOO2, z);
                    }
                }
            }
        }
        c3243oO00oOO0.o00000oO();
    }

    public static String OooO0OO(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(C4316oo0o0OO0.OooO00o.OooOo0O);
        }
        sb.append("+-(" + i + ") ");
        return sb.toString();
    }

    public static void OooO0Oo(int i, C2673o0O0oOoo c2673o0O0oOoo, C2776o0OOoooO.OooO0O0 oooO0O0, int i2, boolean z) {
        if (c2673o0O0oOoo.o000ooO()) {
            int i3 = i + 1;
            if (i2 == 0) {
                OooO0O0(i3, c2673o0O0oOoo, oooO0O0, z);
            } else {
                OooOO0O(i3, c2673o0O0oOoo, oooO0O0);
            }
        }
    }

    public static void OooO0o(int i, C2776o0OOoooO.OooO0O0 oooO0O0, C3243oO00oOO0 c3243oO00oOO0, boolean z) {
        float fOooOooo = c3243oO00oOO0.OooOooo();
        int iOooO0o = c3243oO00oOO0.OoooO00.OooO0o.OooO0o();
        int iOooO0o2 = c3243oO00oOO0.OoooO0O.OooO0o.OooO0o();
        int iOooO0oO = c3243oO00oOO0.OoooO00.OooO0oO() + iOooO0o;
        int iOooO0oO2 = iOooO0o2 - c3243oO00oOO0.OoooO0O.OooO0oO();
        if (iOooO0o == iOooO0o2) {
            fOooOooo = 0.5f;
        } else {
            iOooO0o = iOooO0oO;
            iOooO0o2 = iOooO0oO2;
        }
        int iO00O0O = c3243oO00oOO0.o00O0O();
        int i2 = (iOooO0o2 - iOooO0o) - iO00O0O;
        if (iOooO0o > iOooO0o2) {
            i2 = (iOooO0o - iOooO0o2) - iO00O0O;
        }
        int i3 = ((int) (i2 > 0 ? (fOooOooo * i2) + 0.5f : fOooOooo * i2)) + iOooO0o;
        int i4 = i3 + iO00O0O;
        if (iOooO0o > iOooO0o2) {
            i4 = i3 - iO00O0O;
        }
        c3243oO00oOO0.o000Ooo(i3, i4);
        OooO0O0(i + 1, c3243oO00oOO0, oooO0O0, z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:115:0x0204  */
    /* JADX WARN: Code duplicated, block: B:117:0x0225 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0227 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x0125  */
    /* JADX WARN: Code duplicated, block: B:81:0x0134  */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:85:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0160  */
    /* JADX WARN: Code duplicated, block: B:92:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0179  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x019a  */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    public static boolean OooO0o0(C3242oO00oOO c3242oO00oOO, C2635o0O0OOo0 c2635o0O0OOo0, int i, int i2, C2927o0o0OOOO c2927o0o0OOOO, boolean z, boolean z2, boolean z3) {
        int iOooO0o;
        int iOooO0o2;
        int iOooO0o3;
        int i3;
        int iOooO0oO;
        C3243oO00oOO0 c3243oO00oOO0;
        boolean z4;
        ?? r2;
        int iOooO0oO2;
        int iOooOooO;
        C3801oOo00ooO c3801oOo00ooO;
        C3243oO00oOO0 c3243oO00oOO1;
        C3801oOo00ooO c3801oOo00ooO2;
        float fOooooo0;
        int i4;
        if (z3) {
            return false;
        }
        if (i == 0) {
            if (!c3242oO00oOO.o00000()) {
                return false;
            }
        } else if (!c3242oO00oOO.o00000O0()) {
            return false;
        }
        boolean zO00O0OO = c3242oO00oOO.o00O0OO();
        C3243oO00oOO0 c3243oO00oOO0OooO0OO = c2927o0o0OOOO.OooO0OO();
        C3243oO00oOO0 c3243oO00oOO0OooO0oO = c2927o0o0OOOO.OooO0oO();
        C3243oO00oOO0 c3243oO00oOO0OooO0o0 = c2927o0o0OOOO.OooO0o0();
        C3243oO00oOO0 c3243oO00oOO0OooO = c2927o0o0OOOO.OooO();
        C3243oO00oOO0 c3243oO00oOO0OooO0o = c2927o0o0OOOO.OooO0o();
        C3801oOo00ooO c3801oOo00ooO3 = c3243oO00oOO0OooO0OO.OoooOo0[i2];
        int i5 = i2 + 1;
        C3801oOo00ooO c3801oOo00ooO4 = c3243oO00oOO0OooO0oO.OoooOo0[i5];
        C3801oOo00ooO c3801oOo00ooO5 = c3801oOo00ooO3.OooO0o;
        if (c3801oOo00ooO5 == null || c3801oOo00ooO4.OooO0o == null || !c3801oOo00ooO5.OooOOOO() || !c3801oOo00ooO4.OooO0o.OooOOOO() || c3243oO00oOO0OooO0o0 == null || c3243oO00oOO0OooO == null || (iOooO0o3 = (iOooO0o2 = c3801oOo00ooO4.OooO0o.OooO0o() - c3243oO00oOO0OooO.OoooOo0[i5].OooO0oO()) - (iOooO0o = c3801oOo00ooO3.OooO0o.OooO0o() + c3243oO00oOO0OooO0o0.OoooOo0[i2].OooO0oO())) <= 0) {
            return false;
        }
        C2776o0OOoooO.OooO00o oooO00o = new C2776o0OOoooO.OooO00o();
        C3243oO00oOO0 c3243oO00oOO2 = c3243oO00oOO0OooO0OO;
        boolean z5 = false;
        int i6 = 0;
        int i7 = 0;
        int iOooO0oO3 = 0;
        while (true) {
            C3243oO00oOO0 c3243oO00oOO3 = null;
            if (z5) {
                C3243oO00oOO0 c3243oO00oOO4 = c3243oO00oOO0OooO0OO;
                if (i6 == 0 || i6 != i7 || iOooO0o3 < iOooO0oO3) {
                    return false;
                }
                int i8 = iOooO0o3 - iOooO0oO3;
                if (!z) {
                    if (z2 && i6 > 2) {
                        i3 = 1;
                        i8 = (i8 / i6) - 1;
                    }
                    if (i6 == i3) {
                        if (i == 0) {
                            fOooooo0 = c3243oO00oOO0OooO0o.OooOooo();
                        } else {
                            fOooooo0 = c3243oO00oOO0OooO0o.Oooooo0();
                        }
                        i4 = (int) (iOooO0o + 0.5f + (i8 * fOooooo0));
                        if (i == 0) {
                            c3243oO00oOO0OooO0o0.o000Ooo(i4, c3243oO00oOO0OooO0o0.o00O0O() + i4);
                        } else {
                            c3243oO00oOO0OooO0o0.o000O00(i4, c3243oO00oOO0OooO0o0.OooOooO() + i4);
                        }
                        OooO0O0(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o(), zO00O0OO);
                        return true;
                    }
                    if (z) {
                        if (z2) {
                            return true;
                        }
                        if (i6 == 2) {
                            return false;
                        }
                        if (i == 0) {
                            c3243oO00oOO0OooO0o0.o000Ooo(iOooO0o, c3243oO00oOO0OooO0o0.o00O0O() + iOooO0o);
                            c3243oO00oOO0OooO.o000Ooo(iOooO0o2 - c3243oO00oOO0OooO.o00O0O(), iOooO0o2);
                            OooO0O0(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o(), zO00O0OO);
                            OooO0O0(1, c3243oO00oOO0OooO, c3242oO00oOO.oo00o(), zO00O0OO);
                            return true;
                        }
                        c3243oO00oOO0OooO0o0.o000O00(iOooO0o, c3243oO00oOO0OooO0o0.OooOooO() + iOooO0o);
                        c3243oO00oOO0OooO.o000O00(iOooO0o2 - c3243oO00oOO0OooO.OooOooO(), iOooO0o2);
                        OooOO0O(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o());
                        OooOO0O(1, c3243oO00oOO0OooO, c3242oO00oOO.oo00o());
                        return true;
                    }
                    iOooO0oO = iOooO0o + i8;
                    c3243oO00oOO0 = c3243oO00oOO4;
                    z4 = false;
                    r2 = i3;
                    while (!z4) {
                        if (c3243oO00oOO0.ooOO() == 8) {
                            iOooO0oO2 = iOooO0oO + c3243oO00oOO0.OoooOo0[i2].OooO0oO();
                            if (i == 0) {
                                c3243oO00oOO0.o000Ooo(iOooO0oO2, c3243oO00oOO0.o00O0O() + iOooO0oO2);
                                OooO0O0(1, c3243oO00oOO0, c3242oO00oOO.oo00o(), zO00O0OO);
                                iOooOooO = c3243oO00oOO0.o00O0O();
                            } else {
                                c3243oO00oOO0.o000O00(iOooO0oO2, c3243oO00oOO0.OooOooO() + iOooO0oO2);
                                OooOO0O(1, c3243oO00oOO0, c3242oO00oOO.oo00o());
                                iOooOooO = c3243oO00oOO0.OooOooO();
                            }
                            iOooO0oO = iOooO0oO2 + iOooOooO + c3243oO00oOO0.OoooOo0[i5].OooO0oO() + i8;
                        } else if (i == 0) {
                            c3243oO00oOO0.o000Ooo(iOooO0oO, iOooO0oO);
                            OooO0O0(r2, c3243oO00oOO0, c3242oO00oOO.oo00o(), zO00O0OO);
                        } else {
                            c3243oO00oOO0.o000O00(iOooO0oO, iOooO0oO);
                            OooOO0O(r2, c3243oO00oOO0, c3242oO00oOO.oo00o());
                        }
                        c3243oO00oOO0.OooO0oO(c2635o0O0OOo0, false);
                        c3801oOo00ooO = c3243oO00oOO0.OoooOo0[i5].OooO0o;
                        if (c3801oOo00ooO != null) {
                            c3243oO00oOO1 = c3801oOo00ooO.OooO0Oo;
                            c3801oOo00ooO2 = c3243oO00oOO1.OoooOo0[i2].OooO0o;
                            if (c3801oOo00ooO2 != null || c3801oOo00ooO2.OooO0Oo != c3243oO00oOO0) {
                                c3243oO00oOO1 = null;
                            }
                        } else {
                            c3243oO00oOO1 = null;
                        }
                        if (c3243oO00oOO1 != null) {
                            c3243oO00oOO0 = c3243oO00oOO1;
                        } else {
                            z4 = true;
                        }
                        r2 = 1;
                    }
                    return r2;
                }
                i8 /= i6 + 1;
                i3 = 1;
                if (i6 == i3) {
                    if (i == 0) {
                        fOooooo0 = c3243oO00oOO0OooO0o.OooOooo();
                    } else {
                        fOooooo0 = c3243oO00oOO0OooO0o.Oooooo0();
                    }
                    i4 = (int) (iOooO0o + 0.5f + (i8 * fOooooo0));
                    if (i == 0) {
                        c3243oO00oOO0OooO0o0.o000Ooo(i4, c3243oO00oOO0OooO0o0.o00O0O() + i4);
                    } else {
                        c3243oO00oOO0OooO0o0.o000O00(i4, c3243oO00oOO0OooO0o0.OooOooO() + i4);
                    }
                    OooO0O0(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o(), zO00O0OO);
                    return true;
                }
                if (z) {
                    if (z2) {
                        return true;
                    }
                    if (i6 == 2) {
                        return false;
                    }
                    if (i == 0) {
                        c3243oO00oOO0OooO0o0.o000Ooo(iOooO0o, c3243oO00oOO0OooO0o0.o00O0O() + iOooO0o);
                        c3243oO00oOO0OooO.o000Ooo(iOooO0o2 - c3243oO00oOO0OooO.o00O0O(), iOooO0o2);
                        OooO0O0(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o(), zO00O0OO);
                        OooO0O0(1, c3243oO00oOO0OooO, c3242oO00oOO.oo00o(), zO00O0OO);
                        return true;
                    }
                    c3243oO00oOO0OooO0o0.o000O00(iOooO0o, c3243oO00oOO0OooO0o0.OooOooO() + iOooO0o);
                    c3243oO00oOO0OooO.o000O00(iOooO0o2 - c3243oO00oOO0OooO.OooOooO(), iOooO0o2);
                    OooOO0O(1, c3243oO00oOO0OooO0o0, c3242oO00oOO.oo00o());
                    OooOO0O(1, c3243oO00oOO0OooO, c3242oO00oOO.oo00o());
                    return true;
                }
                iOooO0oO = iOooO0o + i8;
                c3243oO00oOO0 = c3243oO00oOO4;
                z4 = false;
                r2 = i3;
                while (!z4) {
                    if (c3243oO00oOO0.ooOO() == 8) {
                        iOooO0oO2 = iOooO0oO + c3243oO00oOO0.OoooOo0[i2].OooO0oO();
                        if (i == 0) {
                            c3243oO00oOO0.o000Ooo(iOooO0oO2, c3243oO00oOO0.o00O0O() + iOooO0oO2);
                            OooO0O0(1, c3243oO00oOO0, c3242oO00oOO.oo00o(), zO00O0OO);
                            iOooOooO = c3243oO00oOO0.o00O0O();
                        } else {
                            c3243oO00oOO0.o000O00(iOooO0oO2, c3243oO00oOO0.OooOooO() + iOooO0oO2);
                            OooOO0O(1, c3243oO00oOO0, c3242oO00oOO.oo00o());
                            iOooOooO = c3243oO00oOO0.OooOooO();
                        }
                        iOooO0oO = iOooO0oO2 + iOooOooO + c3243oO00oOO0.OoooOo0[i5].OooO0oO() + i8;
                    } else if (i == 0) {
                        c3243oO00oOO0.o000Ooo(iOooO0oO, iOooO0oO);
                        OooO0O0(r2, c3243oO00oOO0, c3242oO00oOO.oo00o(), zO00O0OO);
                    } else {
                        c3243oO00oOO0.o000O00(iOooO0oO, iOooO0oO);
                        OooOO0O(r2, c3243oO00oOO0, c3242oO00oOO.oo00o());
                    }
                    c3243oO00oOO0.OooO0oO(c2635o0O0OOo0, false);
                    c3801oOo00ooO = c3243oO00oOO0.OoooOo0[i5].OooO0o;
                    if (c3801oOo00ooO != null) {
                        c3243oO00oOO1 = c3801oOo00ooO.OooO0Oo;
                        c3801oOo00ooO2 = c3243oO00oOO1.OoooOo0[i2].OooO0o;
                        if (c3801oOo00ooO2 != null) {
                            c3243oO00oOO1 = null;
                        } else {
                            c3243oO00oOO1 = null;
                        }
                    } else {
                        c3243oO00oOO1 = null;
                    }
                    if (c3243oO00oOO1 != null) {
                        c3243oO00oOO0 = c3243oO00oOO1;
                    } else {
                        z4 = true;
                    }
                    r2 = 1;
                }
                return r2;
            }
            if (!OooO00o(1, c3243oO00oOO2)) {
                return false;
            }
            C3243oO00oOO0 c3243oO00oOO5 = c3243oO00oOO0OooO0OO;
            if (c3243oO00oOO2.Ooooo00[i] == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                return false;
            }
            if (c3243oO00oOO2.o000000o()) {
                C3242oO00oOO.o00O0Oo0(1, c3243oO00oOO2, c3242oO00oOO.oo00o(), oooO00o, C2776o0OOoooO.OooO00o.OooOO0O);
            }
            iOooO0oO3 = iOooO0oO3 + c3243oO00oOO2.OoooOo0[i2].OooO0oO() + (i == 0 ? c3243oO00oOO2.o00O0O() : c3243oO00oOO2.OooOooO()) + c3243oO00oOO2.OoooOo0[i5].OooO0oO();
            i7++;
            if (c3243oO00oOO2.ooOO() != 8) {
                i6++;
            }
            C3801oOo00ooO c3801oOo00ooO6 = c3243oO00oOO2.OoooOo0[i5].OooO0o;
            if (c3801oOo00ooO6 != null) {
                C3243oO00oOO0 c3243oO00oOO6 = c3801oOo00ooO6.OooO0Oo;
                C3801oOo00ooO c3801oOo00ooO7 = c3243oO00oOO6.OoooOo0[i2].OooO0o;
                if (c3801oOo00ooO7 != null && c3801oOo00ooO7.OooO0Oo == c3243oO00oOO2) {
                    c3243oO00oOO3 = c3243oO00oOO6;
                }
            }
            if (c3243oO00oOO3 != null) {
                c3243oO00oOO2 = c3243oO00oOO3;
                z5 = z5;
            } else {
                z5 = true;
            }
            c3243oO00oOO0OooO0OO = c3243oO00oOO5;
        }
    }

    public static void OooO0oO(int i, C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO0O0 oooO0O0, C3243oO00oOO0 c3243oO00oOO1, boolean z) {
        float fOooOooo = c3243oO00oOO1.OooOooo();
        int iOooO0o = c3243oO00oOO1.OoooO00.OooO0o.OooO0o() + c3243oO00oOO1.OoooO00.OooO0oO();
        int iOooO0o2 = c3243oO00oOO1.OoooO0O.OooO0o.OooO0o() - c3243oO00oOO1.OoooO0O.OooO0oO();
        if (iOooO0o2 >= iOooO0o) {
            int iO00O0O = c3243oO00oOO1.o00O0O();
            if (c3243oO00oOO1.ooOO() != 8) {
                int i2 = c3243oO00oOO1.OooOo0o;
                if (i2 == 2) {
                    if (!(c3243oO00oOO0 instanceof C3242oO00oOO)) {
                        c3243oO00oOO0 = c3243oO00oOO0.OoooOO0();
                    }
                    iO00O0O = (int) (c3243oO00oOO1.OooOooo() * 0.5f * c3243oO00oOO0.o00O0O());
                } else if (i2 == 0) {
                    iO00O0O = iOooO0o2 - iOooO0o;
                }
                iO00O0O = Math.max(c3243oO00oOO1.OooOoO, iO00O0O);
                int i3 = c3243oO00oOO1.OooOoOO;
                if (i3 > 0) {
                    iO00O0O = Math.min(i3, iO00O0O);
                }
            }
            int i4 = iOooO0o + ((int) ((fOooOooo * ((iOooO0o2 - iOooO0o) - iO00O0O)) + 0.5f));
            c3243oO00oOO1.o000Ooo(i4, iO00O0O + i4);
            OooO0O0(i + 1, c3243oO00oOO1, oooO0O0, z);
        }
    }

    public static void OooO0oo(int i, C2776o0OOoooO.OooO0O0 oooO0O0, C3243oO00oOO0 c3243oO00oOO0) {
        float fOooooo0 = c3243oO00oOO0.Oooooo0();
        int iOooO0o = c3243oO00oOO0.OoooO0.OooO0o.OooO0o();
        int iOooO0o2 = c3243oO00oOO0.OoooO.OooO0o.OooO0o();
        int iOooO0oO = c3243oO00oOO0.OoooO0.OooO0oO() + iOooO0o;
        int iOooO0oO2 = iOooO0o2 - c3243oO00oOO0.OoooO.OooO0oO();
        if (iOooO0o == iOooO0o2) {
            fOooooo0 = 0.5f;
        } else {
            iOooO0o = iOooO0oO;
            iOooO0o2 = iOooO0oO2;
        }
        int iOooOooO = c3243oO00oOO0.OooOooO();
        int i2 = (iOooO0o2 - iOooO0o) - iOooOooO;
        if (iOooO0o > iOooO0o2) {
            i2 = (iOooO0o - iOooO0o2) - iOooOooO;
        }
        int i3 = (int) (i2 > 0 ? (fOooooo0 * i2) + 0.5f : fOooooo0 * i2);
        int i4 = iOooO0o + i3;
        int i5 = i4 + iOooOooO;
        if (iOooO0o > iOooO0o2) {
            i4 = iOooO0o - i3;
            i5 = i4 - iOooOooO;
        }
        c3243oO00oOO0.o000O00(i4, i5);
        OooOO0O(i + 1, c3243oO00oOO0, oooO0O0);
    }

    public static void OooOO0(C3242oO00oOO c3242oO00oOO, C2776o0OOoooO.OooO0O0 oooO0O0) {
        int iO000oooo;
        int iO000oooo2;
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = c3242oO00oOO.Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo = c3242oO00oOO.Ooooooo();
        OooO0o0 = 0;
        OooO0o = 0;
        c3242oO00oOO.o000OO();
        ArrayList<C3243oO00oOO0> arrayListO000ooO0 = c3242oO00oOO.o000ooO0();
        int size = arrayListO000ooO0.size();
        for (int i = 0; i < size; i++) {
            arrayListO000ooO0.get(i).o000OO();
        }
        boolean zO00O0OO = c3242oO00oOO.o00O0OO();
        if (oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.FIXED) {
            c3242oO00oOO.o000Ooo(0, c3242oO00oOO.o00O0O());
        } else {
            c3242oO00oOO.o000O0O(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C3243oO00oOO0 c3243oO00oOO0 = arrayListO000ooO0.get(i2);
            if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
                if (c4394oo0oooOO.o000ooOO() == 1) {
                    if (c4394oo0oooOO.o000ooo0() != -1) {
                        iO000oooo2 = c4394oo0oooOO.o000ooo0();
                    } else if (c4394oo0oooOO.o000oooO() == -1 || !c3242oO00oOO.o00000()) {
                        if (c3242oO00oOO.o00000()) {
                            iO000oooo2 = (int) ((c4394oo0oooOO.o000oooo() * c3242oO00oOO.o00O0O()) + 0.5f);
                        }
                        z = true;
                    } else {
                        iO000oooo2 = c3242oO00oOO.o00O0O() - c4394oo0oooOO.o000oooO();
                    }
                    c4394oo0oooOO.o00O000(iO000oooo2);
                    z = true;
                }
            } else if ((c3243oO00oOO0 instanceof C2673o0O0oOoo) && ((C2673o0O0oOoo) c3243oO00oOO0).o000oooo() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                C3243oO00oOO0 c3243oO00oOO1 = arrayListO000ooO0.get(i3);
                if (c3243oO00oOO1 instanceof C4394oo0oooOO) {
                    C4394oo0oooOO c4394oo0oooOO2 = (C4394oo0oooOO) c3243oO00oOO1;
                    if (c4394oo0oooOO2.o000ooOO() == 1) {
                        OooO0O0(0, c4394oo0oooOO2, oooO0O0, zO00O0OO);
                    }
                }
            }
        }
        OooO0O0(0, c3242oO00oOO, oooO0O0, zO00O0OO);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                C3243oO00oOO0 c3243oO00oOO2 = arrayListO000ooO0.get(i4);
                if (c3243oO00oOO2 instanceof C2673o0O0oOoo) {
                    C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) c3243oO00oOO2;
                    if (c2673o0O0oOoo.o000oooo() == 0) {
                        OooO0Oo(0, c2673o0O0oOoo, oooO0O0, 0, zO00O0OO);
                    }
                }
            }
        }
        if (oooO0O0Ooooooo == C3243oO00oOO0.OooO0O0.FIXED) {
            c3242oO00oOO.o000O00(0, c3242oO00oOO.OooOooO());
        } else {
            c3242oO00oOO.o000Oo0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            C3243oO00oOO0 c3243oO00oOO3 = arrayListO000ooO0.get(i5);
            if (c3243oO00oOO3 instanceof C4394oo0oooOO) {
                C4394oo0oooOO c4394oo0oooOO3 = (C4394oo0oooOO) c3243oO00oOO3;
                if (c4394oo0oooOO3.o000ooOO() == 0) {
                    if (c4394oo0oooOO3.o000ooo0() != -1) {
                        iO000oooo = c4394oo0oooOO3.o000ooo0();
                    } else if (c4394oo0oooOO3.o000oooO() == -1 || !c3242oO00oOO.o00000O0()) {
                        if (c3242oO00oOO.o00000O0()) {
                            iO000oooo = (int) ((c4394oo0oooOO3.o000oooo() * c3242oO00oOO.OooOooO()) + 0.5f);
                        }
                        z3 = true;
                    } else {
                        iO000oooo = c3242oO00oOO.OooOooO() - c4394oo0oooOO3.o000oooO();
                    }
                    c4394oo0oooOO3.o00O000(iO000oooo);
                    z3 = true;
                }
            } else if ((c3243oO00oOO3 instanceof C2673o0O0oOoo) && ((C2673o0O0oOoo) c3243oO00oOO3).o000oooo() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                C3243oO00oOO0 c3243oO00oOO4 = arrayListO000ooO0.get(i6);
                if (c3243oO00oOO4 instanceof C4394oo0oooOO) {
                    C4394oo0oooOO c4394oo0oooOO4 = (C4394oo0oooOO) c3243oO00oOO4;
                    if (c4394oo0oooOO4.o000ooOO() == 0) {
                        OooOO0O(1, c4394oo0oooOO4, oooO0O0);
                    }
                }
            }
        }
        OooOO0O(0, c3242oO00oOO, oooO0O0);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                C3243oO00oOO0 c3243oO00oOO5 = arrayListO000ooO0.get(i7);
                if (c3243oO00oOO5 instanceof C2673o0O0oOoo) {
                    C2673o0O0oOoo c2673o0O0oOoo2 = (C2673o0O0oOoo) c3243oO00oOO5;
                    if (c2673o0O0oOoo2.o000oooo() == 1) {
                        OooO0Oo(0, c2673o0O0oOoo2, oooO0O0, 1, zO00O0OO);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            C3243oO00oOO0 c3243oO00oOO6 = arrayListO000ooO0.get(i8);
            if (c3243oO00oOO6.o000000o() && OooO00o(0, c3243oO00oOO6)) {
                C3242oO00oOO.o00O0Oo0(0, c3243oO00oOO6, oooO0O0, OooO0OO, C2776o0OOoooO.OooO00o.OooOO0O);
                if (!(c3243oO00oOO6 instanceof C4394oo0oooOO)) {
                    OooO0O0(0, c3243oO00oOO6, oooO0O0, zO00O0OO);
                } else if (((C4394oo0oooOO) c3243oO00oOO6).o000ooOO() != 0) {
                    OooO0O0(0, c3243oO00oOO6, oooO0O0, zO00O0OO);
                }
                OooOO0O(0, c3243oO00oOO6, oooO0O0);
            }
        }
    }

    public static void OooOO0O(int i, C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO0O0 oooO0O0) {
        C3801oOo00ooO c3801oOo00ooO;
        C3801oOo00ooO c3801oOo00ooO2;
        C3801oOo00ooO c3801oOo00ooO3;
        C3801oOo00ooO c3801oOo00ooO4;
        if (c3243oO00oOO0.o00000o0()) {
            return;
        }
        OooO0o++;
        if (!(c3243oO00oOO0 instanceof C3242oO00oOO) && c3243oO00oOO0.o000000o()) {
            int i2 = i + 1;
            if (OooO00o(i2, c3243oO00oOO0)) {
                C3242oO00oOO.o00O0Oo0(i2, c3243oO00oOO0, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.TOP);
        C3801oOo00ooO c3801oOo00ooOOooOOo2 = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM);
        int iOooO0o = c3801oOo00ooOOooOOo.OooO0o();
        int iOooO0o2 = c3801oOo00ooOOooOOo2.OooO0o();
        if (c3801oOo00ooOOooOOo.OooO0o0() != null && c3801oOo00ooOOooOOo.OooOOOO()) {
            Iterator<C3801oOo00ooO> it = c3801oOo00ooOOooOOo.OooO0o0().iterator();
            while (it.hasNext()) {
                C3801oOo00ooO next = it.next();
                C3243oO00oOO0 c3243oO00oOO1 = next.OooO0Oo;
                int i3 = i + 1;
                boolean zOooO00o = OooO00o(i3, c3243oO00oOO1);
                if (c3243oO00oOO1.o000000o() && zOooO00o) {
                    C3242oO00oOO.o00O0Oo0(i3, c3243oO00oOO1, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                }
                boolean z = (next == c3243oO00oOO1.OoooO0 && (c3801oOo00ooO4 = c3243oO00oOO1.OoooO.OooO0o) != null && c3801oOo00ooO4.OooOOOO()) || (next == c3243oO00oOO1.OoooO && (c3801oOo00ooO3 = c3243oO00oOO1.OoooO0.OooO0o) != null && c3801oOo00ooO3.OooOOOO());
                C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo = c3243oO00oOO1.Ooooooo();
                C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0Ooooooo != oooO0O1 || zOooO00o) {
                    if (!c3243oO00oOO1.o000000o()) {
                        C3801oOo00ooO c3801oOo00ooO5 = c3243oO00oOO1.OoooO0;
                        if (next == c3801oOo00ooO5 && c3243oO00oOO1.OoooO.OooO0o == null) {
                            int iOooO0oO = c3801oOo00ooO5.OooO0oO() + iOooO0o;
                            c3243oO00oOO1.o000O00(iOooO0oO, c3243oO00oOO1.OooOooO() + iOooO0oO);
                        } else {
                            C3801oOo00ooO c3801oOo00ooO6 = c3243oO00oOO1.OoooO;
                            if (next == c3801oOo00ooO6 && c3801oOo00ooO5.OooO0o == null) {
                                int iOooO0oO2 = iOooO0o - c3801oOo00ooO6.OooO0oO();
                                c3243oO00oOO1.o000O00(iOooO0oO2 - c3243oO00oOO1.OooOooO(), iOooO0oO2);
                            } else if (z && !c3243oO00oOO1.o000000()) {
                                OooO0oo(i3, oooO0O0, c3243oO00oOO1);
                            }
                        }
                        OooOO0O(i3, c3243oO00oOO1, oooO0O0);
                    }
                } else if (c3243oO00oOO1.Ooooooo() == oooO0O1 && c3243oO00oOO1.OooOooO >= 0 && c3243oO00oOO1.OooOoo >= 0 && (c3243oO00oOO1.ooOO() == 8 || (c3243oO00oOO1.OooOo == 0 && c3243oO00oOO1.OooOoOO() == 0.0f))) {
                    if (!c3243oO00oOO1.o000000() && !c3243oO00oOO1.o000000O() && z && !c3243oO00oOO1.o000000()) {
                        OooO(i3, c3243oO00oOO0, oooO0O0, c3243oO00oOO1);
                    }
                }
            }
        }
        if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
            return;
        }
        if (c3801oOo00ooOOooOOo2.OooO0o0() != null && c3801oOo00ooOOooOOo2.OooOOOO()) {
            Iterator<C3801oOo00ooO> it2 = c3801oOo00ooOOooOOo2.OooO0o0().iterator();
            while (it2.hasNext()) {
                C3801oOo00ooO next2 = it2.next();
                C3243oO00oOO0 c3243oO00oOO2 = next2.OooO0Oo;
                int i4 = i + 1;
                boolean zOooO00o2 = OooO00o(i4, c3243oO00oOO2);
                if (c3243oO00oOO2.o000000o() && zOooO00o2) {
                    C3242oO00oOO.o00O0Oo0(i4, c3243oO00oOO2, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                }
                boolean z2 = (next2 == c3243oO00oOO2.OoooO0 && (c3801oOo00ooO2 = c3243oO00oOO2.OoooO.OooO0o) != null && c3801oOo00ooO2.OooOOOO()) || (next2 == c3243oO00oOO2.OoooO && (c3801oOo00ooO = c3243oO00oOO2.OoooO0.OooO0o) != null && c3801oOo00ooO.OooOOOO());
                C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo2 = c3243oO00oOO2.Ooooooo();
                C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0Ooooooo2 != oooO0O2 || zOooO00o2) {
                    if (!c3243oO00oOO2.o000000o()) {
                        C3801oOo00ooO c3801oOo00ooO7 = c3243oO00oOO2.OoooO0;
                        if (next2 == c3801oOo00ooO7 && c3243oO00oOO2.OoooO.OooO0o == null) {
                            int iOooO0oO3 = c3801oOo00ooO7.OooO0oO() + iOooO0o2;
                            c3243oO00oOO2.o000O00(iOooO0oO3, c3243oO00oOO2.OooOooO() + iOooO0oO3);
                        } else {
                            C3801oOo00ooO c3801oOo00ooO8 = c3243oO00oOO2.OoooO;
                            if (next2 == c3801oOo00ooO8 && c3801oOo00ooO7.OooO0o == null) {
                                int iOooO0oO4 = iOooO0o2 - c3801oOo00ooO8.OooO0oO();
                                c3243oO00oOO2.o000O00(iOooO0oO4 - c3243oO00oOO2.OooOooO(), iOooO0oO4);
                            } else if (z2 && !c3243oO00oOO2.o000000()) {
                                OooO0oo(i4, oooO0O0, c3243oO00oOO2);
                            }
                        }
                        OooOO0O(i4, c3243oO00oOO2, oooO0O0);
                    }
                } else if (c3243oO00oOO2.Ooooooo() == oooO0O2 && c3243oO00oOO2.OooOooO >= 0 && c3243oO00oOO2.OooOoo >= 0 && (c3243oO00oOO2.ooOO() == 8 || (c3243oO00oOO2.OooOo == 0 && c3243oO00oOO2.OooOoOO() == 0.0f))) {
                    if (!c3243oO00oOO2.o000000() && !c3243oO00oOO2.o000000O() && z2 && !c3243oO00oOO2.o000000()) {
                        OooO(i4, c3243oO00oOO0, oooO0O0, c3243oO00oOO2);
                    }
                }
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo3 = c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.BASELINE);
        if (c3801oOo00ooOOooOOo3.OooO0o0() != null && c3801oOo00ooOOooOOo3.OooOOOO()) {
            int iOooO0o3 = c3801oOo00ooOOooOOo3.OooO0o();
            for (C3801oOo00ooO c3801oOo00ooO9 : c3801oOo00ooOOooOOo3.OooO0o0()) {
                C3243oO00oOO0 c3243oO00oOO3 = c3801oOo00ooO9.OooO0Oo;
                int i5 = i + 1;
                boolean zOooO00o3 = OooO00o(i5, c3243oO00oOO3);
                if (c3243oO00oOO3.o000000o() && zOooO00o3) {
                    C3242oO00oOO.o00O0Oo0(i5, c3243oO00oOO3, oooO0O0, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                }
                if (c3243oO00oOO3.Ooooooo() != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT || zOooO00o3) {
                    if (!c3243oO00oOO3.o000000o() && c3801oOo00ooO9 == c3243oO00oOO3.OoooOO0) {
                        c3243oO00oOO3.o000OoO(c3801oOo00ooO9.OooO0oO() + iOooO0o3);
                        OooOO0O(i5, c3243oO00oOO3, oooO0O0);
                    }
                }
            }
        }
        c3243oO00oOO0.o00000oo();
    }
}
