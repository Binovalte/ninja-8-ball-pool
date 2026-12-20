package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5235tc {
    public static final int OooO = 128;
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 4;
    public static final int OooO0o = 16;
    public static final int OooO0o0 = 8;
    public static final int OooO0oO = 32;
    public static final int OooO0oo = 64;
    public static final int OooOO0 = 256;
    public static final int OooOO0O = 512;
    public static final int OooOO0o = 1024;
    public static boolean[] OooOOO = new boolean[3];
    public static final int OooOOO0 = 257;
    public static final int OooOOOO = 0;
    public static final int OooOOOo = 1;
    public static final int OooOOo0 = 2;

    public static void OooO00o(C3242oO00oOO c3242oO00oOO, C2635o0O0OOo0 c2635o0O0OOo0, C3243oO00oOO0 c3243oO00oOO0) {
        c3243oO00oOO0.OooOo00 = -1;
        c3243oO00oOO0.OooOo0 = -1;
        C3243oO00oOO0.OooO0O0 oooO0O0 = c3242oO00oOO.Ooooo00[0];
        C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        if (oooO0O0 != oooO0O1 && c3243oO00oOO0.Ooooo00[0] == C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
            int i = c3243oO00oOO0.OoooO00.OooO0oO;
            int iO00O0O = c3242oO00oOO.o00O0O() - c3243oO00oOO0.OoooO0O.OooO0oO;
            C3801oOo00ooO c3801oOo00ooO = c3243oO00oOO0.OoooO00;
            c3801oOo00ooO.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO);
            C3801oOo00ooO c3801oOo00ooO2 = c3243oO00oOO0.OoooO0O;
            c3801oOo00ooO2.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO2);
            c2635o0O0OOo0.OooO0o(c3243oO00oOO0.OoooO00.OooO, i);
            c2635o0O0OOo0.OooO0o(c3243oO00oOO0.OoooO0O.OooO, iO00O0O);
            c3243oO00oOO0.OooOo00 = 2;
            c3243oO00oOO0.o000O(i, iO00O0O);
        }
        if (c3242oO00oOO.Ooooo00[1] == oooO0O1 || c3243oO00oOO0.Ooooo00[1] != C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
            return;
        }
        int i2 = c3243oO00oOO0.OoooO0.OooO0oO;
        int iOooOooO = c3242oO00oOO.OooOooO() - c3243oO00oOO0.OoooO.OooO0oO;
        C3801oOo00ooO c3801oOo00ooO3 = c3243oO00oOO0.OoooO0;
        c3801oOo00ooO3.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO3);
        C3801oOo00ooO c3801oOo00ooO4 = c3243oO00oOO0.OoooO;
        c3801oOo00ooO4.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO4);
        c2635o0O0OOo0.OooO0o(c3243oO00oOO0.OoooO0.OooO, i2);
        c2635o0O0OOo0.OooO0o(c3243oO00oOO0.OoooO.OooO, iOooOooO);
        if (c3243oO00oOO0.o00Oo0 > 0 || c3243oO00oOO0.ooOO() == 8) {
            C3801oOo00ooO c3801oOo00ooO5 = c3243oO00oOO0.OoooOO0;
            c3801oOo00ooO5.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO5);
            c2635o0O0OOo0.OooO0o(c3243oO00oOO0.OoooOO0.OooO, c3243oO00oOO0.o00Oo0 + i2);
        }
        c3243oO00oOO0.OooOo0 = 2;
        c3243oO00oOO0.o000o0O0(i2, iOooOooO);
    }

    public static final boolean OooO0O0(int i, int i2) {
        return (i & i2) == i2;
    }
}
