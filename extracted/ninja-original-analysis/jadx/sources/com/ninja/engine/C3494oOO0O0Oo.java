package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3494oOO0O0Oo {
    public static final boolean OooOO0 = true;
    public static final boolean OooOO0O = false;
    public C3242oO00oOO OooO00o;
    public C3242oO00oOO OooO0Oo;
    public boolean OooO0O0 = true;
    public boolean OooO0OO = true;
    public ArrayList<EI> OooO0o0 = new ArrayList<>();
    public ArrayList<C0504Cn> OooO0o = new ArrayList<>();
    public C2776o0OOoooO.OooO0O0 OooO0oO = null;
    public C2776o0OOoooO.OooO00o OooO0oo = new C2776o0OOoooO.OooO00o();
    public ArrayList<C0504Cn> OooO = new ArrayList<>();

    public C3494oOO0O0Oo(C3242oO00oOO c3242oO00oOO) {
        this.OooO00o = c3242oO00oOO;
        this.OooO0Oo = c3242oO00oOO;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    public boolean OooO(boolean z, int i) {
        boolean z2;
        C3243oO00oOO0.OooO0O0 oooO0O0;
        C3526oOO0oO0O c3526oOO0oO0O;
        int iOooOooO;
        boolean z3 = true;
        boolean z4 = z & true;
        C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = this.OooO00o.OooOoO(0);
        C3243oO00oOO0.OooO0O0 oooO0O0OooOoO2 = this.OooO00o.OooOoO(1);
        int iO00Ooo = this.OooO00o.o00Ooo();
        int iO00o0O = this.OooO00o.o00o0O();
        if (z4 && (oooO0O0OooOoO == (oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || oooO0O0OooOoO2 == oooO0O0)) {
            for (EI ei : this.OooO0o0) {
                if (ei.OooO0o == i && !ei.OooOOOo()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && oooO0O0OooOoO == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                    this.OooO00o.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
                    C3242oO00oOO c3242oO00oOO = this.OooO00o;
                    c3242oO00oOO.o000o0o(OooO0o0(c3242oO00oOO, 0));
                    C3242oO00oOO c3242oO00oOO2 = this.OooO00o;
                    c3526oOO0oO0O = c3242oO00oOO2.OooO0o0.OooO0o0;
                    iOooOooO = c3242oO00oOO2.o00O0O();
                    c3526oOO0oO0O.OooO0o0(iOooOooO);
                }
            } else if (z4 && oooO0O0OooOoO2 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                this.OooO00o.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
                C3242oO00oOO c3242oO00oOO3 = this.OooO00o;
                c3242oO00oOO3.o000O0O0(OooO0o0(c3242oO00oOO3, 1));
                C3242oO00oOO c3242oO00oOO4 = this.OooO00o;
                c3526oOO0oO0O = c3242oO00oOO4.OooO0o.OooO0o0;
                iOooOooO = c3242oO00oOO4.OooOooO();
                c3526oOO0oO0O.OooO0o0(iOooOooO);
            }
        }
        C3242oO00oOO c3242oO00oOO5 = this.OooO00o;
        if (i == 0) {
            C3243oO00oOO0.OooO0O0 oooO0O1 = c3242oO00oOO5.Ooooo00[0];
            if (oooO0O1 == C3243oO00oOO0.OooO0O0.FIXED || oooO0O1 == C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
                int iO00O0O = c3242oO00oOO5.o00O0O() + iO00Ooo;
                this.OooO00o.OooO0o0.OooO.OooO0o0(iO00O0O);
                this.OooO00o.OooO0o0.OooO0o0.OooO0o0(iO00O0O - iO00Ooo);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            C3243oO00oOO0.OooO0O0 oooO0O2 = c3242oO00oOO5.Ooooo00[1];
            if (oooO0O2 == C3243oO00oOO0.OooO0O0.FIXED || oooO0O2 == C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
                int iOooOooO2 = c3242oO00oOO5.OooOooO() + iO00o0O;
                this.OooO00o.OooO0o.OooO.OooO0o0(iOooOooO2);
                this.OooO00o.OooO0o.OooO0o0.OooO0o0(iOooOooO2 - iO00o0O);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        OooOOoo();
        for (EI ei2 : this.OooO0o0) {
            if (ei2.OooO0o == i && (ei2.OooO0O0 != this.OooO00o || ei2.OooO0oO)) {
                ei2.OooO0o0();
            }
        }
        for (EI ei3 : this.OooO0o0) {
            if (ei3.OooO0o == i && (z2 || ei3.OooO0O0 != this.OooO00o)) {
                if (!ei3.OooO0oo.OooOO0 || !ei3.OooO.OooOO0 || (!(ei3 instanceof C2929o0o0OOo0) && !ei3.OooO0o0.OooOO0)) {
                    z3 = false;
                    break;
                }
            }
        }
        this.OooO00o.o000OO00(oooO0O0OooOoO);
        this.OooO00o.o000o0O(oooO0O0OooOoO2);
        return z3;
    }

    public final void OooO00o(C3496oOO0O0o0 c3496oOO0O0o0, int i, int i2, C3496oOO0O0o0 c3496oOO0O0o1, ArrayList<C0504Cn> arrayList, C0504Cn c0504Cn) {
        EI ei = c3496oOO0O0o0.OooO0Oo;
        if (ei.OooO0OO == null) {
            C3242oO00oOO c3242oO00oOO = this.OooO00o;
            if (ei == c3242oO00oOO.OooO0o0 || ei == c3242oO00oOO.OooO0o) {
                return;
            }
            if (c0504Cn == null) {
                c0504Cn = new C0504Cn(ei, i2);
                arrayList.add(c0504Cn);
            }
            ei.OooO0OO = c0504Cn;
            c0504Cn.OooO00o(ei);
            for (oOO0O0OO ooo0o0oo : ei.OooO0oo.OooOO0O) {
                if (ooo0o0oo instanceof C3496oOO0O0o0) {
                    OooO00o((C3496oOO0O0o0) ooo0o0oo, i, 0, c3496oOO0O0o1, arrayList, c0504Cn);
                }
            }
            for (oOO0O0OO ooo0o0oo2 : ei.OooO.OooOO0O) {
                if (ooo0o0oo2 instanceof C3496oOO0O0o0) {
                    OooO00o((C3496oOO0O0o0) ooo0o0oo2, i, 1, c3496oOO0O0o1, arrayList, c0504Cn);
                }
            }
            if (i == 1 && (ei instanceof C1268aG)) {
                for (oOO0O0OO ooo0o0oo3 : ((C1268aG) ei).OooOO0O.OooOO0O) {
                    if (ooo0o0oo3 instanceof C3496oOO0O0o0) {
                        OooO00o((C3496oOO0O0o0) ooo0o0oo3, i, 2, c3496oOO0O0o1, arrayList, c0504Cn);
                    }
                }
            }
            for (C3496oOO0O0o0 c3496oOO0O0o2 : ei.OooO0oo.OooOO0o) {
                if (c3496oOO0O0o2 == c3496oOO0O0o1) {
                    c0504Cn.OooO0O0 = true;
                }
                OooO00o(c3496oOO0O0o2, i, 0, c3496oOO0O0o1, arrayList, c0504Cn);
            }
            for (C3496oOO0O0o0 c3496oOO0O0o3 : ei.OooO.OooOO0o) {
                if (c3496oOO0O0o3 == c3496oOO0O0o1) {
                    c0504Cn.OooO0O0 = true;
                }
                OooO00o(c3496oOO0O0o3, i, 1, c3496oOO0O0o1, arrayList, c0504Cn);
            }
            if (i == 1 && (ei instanceof C1268aG)) {
                Iterator<C3496oOO0O0o0> it = ((C1268aG) ei).OooOO0O.OooOO0o.iterator();
                while (it.hasNext()) {
                    OooO00o(it.next(), i, 2, c3496oOO0O0o1, arrayList, c0504Cn);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015d  */
    /* JADX WARN: Code duplicated, block: B:125:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    public final boolean OooO0O0(C3242oO00oOO c3242oO00oOO) {
        int iO00O0O;
        C3243oO00oOO0.OooO0O0 oooO0O0;
        int iOooOooO;
        C3243oO00oOO0.OooO0O0 oooO0O1;
        C3526oOO0oO0O c3526oOO0oO0O;
        int iOooOooO2;
        C3243oO00oOO0.OooO0O0 oooO0O2;
        C3243oO00oOO0.OooO0O0 oooO0O3;
        for (C3243oO00oOO0 c3243oO00oOO0 : c3242oO00oOO.o000O0oO) {
            C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3243oO00oOO0.Ooooo00;
            C3243oO00oOO0.OooO0O0 oooO0O4 = oooO0O0Arr[0];
            C3243oO00oOO0.OooO0O0 oooO0O5 = oooO0O0Arr[1];
            if (c3243oO00oOO0.ooOO() != 8) {
                if (c3243oO00oOO0.OooOoo0 < 1.0f && oooO0O4 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    c3243oO00oOO0.OooOo0o = 2;
                }
                if (c3243oO00oOO0.OooOooo < 1.0f && oooO0O5 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    c3243oO00oOO0.OooOo = 2;
                }
                if (c3243oO00oOO0.OooOoOO() > 0.0f) {
                    C3243oO00oOO0.OooO0O0 oooO0O6 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                    if (oooO0O4 == oooO0O6 && (oooO0O5 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT || oooO0O5 == C3243oO00oOO0.OooO0O0.FIXED)) {
                        c3243oO00oOO0.OooOo0o = 3;
                    } else if (oooO0O5 == oooO0O6 && (oooO0O4 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT || oooO0O4 == C3243oO00oOO0.OooO0O0.FIXED)) {
                        c3243oO00oOO0.OooOo = 3;
                    } else if (oooO0O4 == oooO0O6 && oooO0O5 == oooO0O6) {
                        if (c3243oO00oOO0.OooOo0o == 0) {
                            c3243oO00oOO0.OooOo0o = 3;
                        }
                        if (c3243oO00oOO0.OooOo == 0) {
                            c3243oO00oOO0.OooOo = 3;
                        }
                    }
                }
                C3243oO00oOO0.OooO0O0 oooO0O7 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O4 == oooO0O7 && c3243oO00oOO0.OooOo0o == 1 && (c3243oO00oOO0.OoooO00.OooO0o == null || c3243oO00oOO0.OoooO0O.OooO0o == null)) {
                    oooO0O4 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                }
                C3243oO00oOO0.OooO0O0 oooO0O8 = oooO0O4;
                if (oooO0O5 == oooO0O7 && c3243oO00oOO0.OooOo == 1 && (c3243oO00oOO0.OoooO0.OooO0o == null || c3243oO00oOO0.OoooO.OooO0o == null)) {
                    oooO0O5 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                }
                C3243oO00oOO0.OooO0O0 oooO0O9 = oooO0O5;
                C4502ooOO00O0 c4502ooOO00O0 = c3243oO00oOO0.OooO0o0;
                c4502ooOO00O0.OooO0Oo = oooO0O8;
                int i = c3243oO00oOO0.OooOo0o;
                c4502ooOO00O0.OooO00o = i;
                C1268aG c1268aG = c3243oO00oOO0.OooO0o;
                c1268aG.OooO0Oo = oooO0O9;
                int i2 = c3243oO00oOO0.OooOo;
                c1268aG.OooO00o = i2;
                C3243oO00oOO0.OooO0O0 oooO0O10 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
                if ((oooO0O8 == oooO0O10 || oooO0O8 == C3243oO00oOO0.OooO0O0.FIXED || oooO0O8 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) && (oooO0O9 == oooO0O10 || oooO0O9 == C3243oO00oOO0.OooO0O0.FIXED || oooO0O9 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT)) {
                    int iO00O0O2 = c3243oO00oOO0.o00O0O();
                    if (oooO0O8 == oooO0O10) {
                        iO00O0O = (c3242oO00oOO.o00O0O() - c3243oO00oOO0.OoooO00.OooO0oO) - c3243oO00oOO0.OoooO0O.OooO0oO;
                        oooO0O0 = C3243oO00oOO0.OooO0O0.FIXED;
                    } else {
                        iO00O0O = iO00O0O2;
                        oooO0O0 = oooO0O8;
                    }
                    int iOooOooO3 = c3243oO00oOO0.OooOooO();
                    if (oooO0O9 == oooO0O10) {
                        iOooOooO = (c3242oO00oOO.OooOooO() - c3243oO00oOO0.OoooO0.OooO0oO) - c3243oO00oOO0.OoooO.OooO0oO;
                        oooO0O1 = C3243oO00oOO0.OooO0O0.FIXED;
                    } else {
                        iOooOooO = iOooOooO3;
                        oooO0O1 = oooO0O9;
                    }
                    this = this;
                    c3243oO00oOO0 = c3243oO00oOO0;
                    this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                    c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                    c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                } else if (oooO0O8 == oooO0O7 && (oooO0O9 == (oooO0O3 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || oooO0O9 == C3243oO00oOO0.OooO0O0.FIXED)) {
                    if (i == 3) {
                        if (oooO0O9 == oooO0O3) {
                            OooOOo(c3243oO00oOO0, oooO0O3, 0, oooO0O3, 0);
                        }
                        iOooOooO = c3243oO00oOO0.OooOooO();
                        iO00O0O = (int) ((iOooOooO * c3243oO00oOO0.OooooOo) + 0.5f);
                    } else {
                        if (i == 1) {
                            OooOOo(c3243oO00oOO0, oooO0O3, 0, oooO0O9, 0);
                            c3526oOO0oO0O = c3243oO00oOO0.OooO0o0.OooO0o0;
                            iOooOooO2 = c3243oO00oOO0.o00O0O();
                        } else if (i == 2) {
                            C3243oO00oOO0.OooO0O0 oooO0O11 = c3242oO00oOO.Ooooo00[0];
                            oooO0O3 = C3243oO00oOO0.OooO0O0.FIXED;
                            if (oooO0O11 == oooO0O3 || oooO0O11 == oooO0O10) {
                                iO00O0O = (int) ((c3243oO00oOO0.OooOoo0 * c3242oO00oOO.o00O0O()) + 0.5f);
                                iOooOooO = c3243oO00oOO0.OooOooO();
                                oooO0O0 = oooO0O3;
                                oooO0O1 = oooO0O9;
                                this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                                c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                                c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                            } else if (oooO0O9 != oooO0O7) {
                                if (oooO0O8 != oooO0O7) {
                                }
                            } else if (oooO0O8 != oooO0O7) {
                            }
                        } else {
                            C3801oOo00ooO[] c3801oOo00ooOArr = c3243oO00oOO0.OoooOo0;
                            if (c3801oOo00ooOArr[0].OooO0o == null || c3801oOo00ooOArr[1].OooO0o == null) {
                                iO00O0O = 0;
                                iOooOooO = 0;
                                oooO0O0 = oooO0O3;
                                oooO0O1 = oooO0O9;
                                this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                                c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                                c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                            } else if (oooO0O9 != oooO0O7) {
                                if (oooO0O8 != oooO0O7) {
                                }
                            } else if (oooO0O8 != oooO0O7) {
                            }
                        }
                        c3526oOO0oO0O.OooOOO0 = iOooOooO2;
                    }
                    oooO0O1 = C3243oO00oOO0.OooO0O0.FIXED;
                    this = this;
                    c3243oO00oOO0 = c3243oO00oOO0;
                    oooO0O0 = oooO0O1;
                    this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                    c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                    c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                } else if (oooO0O9 != oooO0O7 && (oooO0O8 == (oooO0O2 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || oooO0O8 == C3243oO00oOO0.OooO0O0.FIXED)) {
                    if (i2 == 3) {
                        if (oooO0O8 == oooO0O2) {
                            OooOOo(c3243oO00oOO0, oooO0O2, 0, oooO0O2, 0);
                        }
                        iO00O0O = c3243oO00oOO0.o00O0O();
                        float f = c3243oO00oOO0.OooooOo;
                        if (c3243oO00oOO0.OooOoo0() == -1) {
                            f = 1.0f / f;
                        }
                        iOooOooO = (int) ((iO00O0O * f) + 0.5f);
                        oooO0O1 = C3243oO00oOO0.OooO0O0.FIXED;
                        this = this;
                        c3243oO00oOO0 = c3243oO00oOO0;
                        oooO0O0 = oooO0O1;
                    } else {
                        if (i2 == 1) {
                            OooOOo(c3243oO00oOO0, oooO0O8, 0, oooO0O2, 0);
                        } else {
                            if (i2 == 2) {
                                C3243oO00oOO0.OooO0O0 oooO0O12 = c3242oO00oOO.Ooooo00[1];
                                C3243oO00oOO0.OooO0O0 oooO0O13 = C3243oO00oOO0.OooO0O0.FIXED;
                                if (oooO0O12 == oooO0O13 || oooO0O12 == oooO0O10) {
                                    float f2 = c3243oO00oOO0.OooOooo;
                                    iO00O0O = c3243oO00oOO0.o00O0O();
                                    this = this;
                                    c3243oO00oOO0 = c3243oO00oOO0;
                                    oooO0O0 = oooO0O8;
                                    oooO0O1 = oooO0O13;
                                    iOooOooO = (int) ((f2 * c3242oO00oOO.OooOooO()) + 0.5f);
                                }
                            } else {
                                C3801oOo00ooO[] c3801oOo00ooOArr2 = c3243oO00oOO0.OoooOo0;
                                if (c3801oOo00ooOArr2[2].OooO0o == null || c3801oOo00ooOArr2[3].OooO0o == null) {
                                    iO00O0O = 0;
                                    iOooOooO = 0;
                                    oooO0O0 = oooO0O2;
                                    oooO0O1 = oooO0O9;
                                }
                            }
                            if (oooO0O8 != oooO0O7) {
                            }
                        }
                        c3526oOO0oO0O = c3243oO00oOO0.OooO0o.OooO0o0;
                        iOooOooO2 = c3243oO00oOO0.OooOooO();
                        c3526oOO0oO0O.OooOOO0 = iOooOooO2;
                    }
                    this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                    c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                    c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                } else if (oooO0O8 != oooO0O7 && oooO0O9 == oooO0O7) {
                    if (i == 1 || i2 == 1) {
                        C3243oO00oOO0.OooO0O0 oooO0O14 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                        OooOOo(c3243oO00oOO0, oooO0O14, 0, oooO0O14, 0);
                        c3243oO00oOO0.OooO0o0.OooO0o0.OooOOO0 = c3243oO00oOO0.o00O0O();
                        c3526oOO0oO0O = c3243oO00oOO0.OooO0o.OooO0o0;
                        iOooOooO2 = c3243oO00oOO0.OooOooO();
                        c3526oOO0oO0O.OooOOO0 = iOooOooO2;
                    } else if (i2 == 2 && i == 2) {
                        C3243oO00oOO0.OooO0O0[] oooO0O0Arr2 = c3242oO00oOO.Ooooo00;
                        C3243oO00oOO0.OooO0O0 oooO0O15 = oooO0O0Arr2[0];
                        oooO0O1 = C3243oO00oOO0.OooO0O0.FIXED;
                        if (oooO0O15 == oooO0O1 && oooO0O0Arr2[1] == oooO0O1) {
                            float f3 = c3243oO00oOO0.OooOoo0;
                            float f4 = c3243oO00oOO0.OooOooo;
                            iO00O0O = (int) ((f3 * c3242oO00oOO.o00O0O()) + 0.5f);
                            iOooOooO = (int) ((f4 * c3242oO00oOO.OooOooO()) + 0.5f);
                            this = this;
                            c3243oO00oOO0 = c3243oO00oOO0;
                            oooO0O0 = oooO0O1;
                            this.OooOOo(c3243oO00oOO0, oooO0O0, iO00O0O, oooO0O1, iOooOooO);
                            c3243oO00oOO0.OooO0o0.OooO0o0.OooO0o0(c3243oO00oOO0.o00O0O());
                            c3243oO00oOO0.OooO0o.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
                        }
                    }
                }
            }
            c3243oO00oOO0.OooO00o = true;
        }
        return false;
    }

    public void OooO0OO() {
        OooO0Oo(this.OooO0o0);
        this.OooO.clear();
        C0504Cn.OooOO0O = 0;
        OooOO0O(this.OooO00o.OooO0o0, 0, this.OooO);
        OooOO0O(this.OooO00o.OooO0o, 1, this.OooO);
        this.OooO0O0 = false;
    }

    public void OooO0Oo(ArrayList<EI> arrayList) {
        EI c4392oo0oooO;
        arrayList.clear();
        this.OooO0Oo.OooO0o0.OooO0o();
        this.OooO0Oo.OooO0o.OooO0o();
        arrayList.add(this.OooO0Oo.OooO0o0);
        arrayList.add(this.OooO0Oo.OooO0o);
        HashSet hashSet = null;
        for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO0Oo.o000O0oO) {
            if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                c4392oo0oooO = new C4392oo0oooO(c3243oO00oOO0);
            } else {
                if (c3243oO00oOO0.o0O0O00()) {
                    if (c3243oO00oOO0.OooO0OO == null) {
                        c3243oO00oOO0.OooO0OO = new C2929o0o0OOo0(c3243oO00oOO0, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c3243oO00oOO0.OooO0OO);
                } else {
                    arrayList.add(c3243oO00oOO0.OooO0o0);
                }
                if (c3243oO00oOO0.o000000()) {
                    if (c3243oO00oOO0.OooO0Oo == null) {
                        c3243oO00oOO0.OooO0Oo = new C2929o0o0OOo0(c3243oO00oOO0, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c3243oO00oOO0.OooO0Oo);
                } else {
                    arrayList.add(c3243oO00oOO0.OooO0o);
                }
                if (c3243oO00oOO0 instanceof C4447ooO0OOO0) {
                    c4392oo0oooO = new C4441ooO0OO(c3243oO00oOO0);
                }
            }
            arrayList.add(c4392oo0oooO);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<EI> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().OooO0o();
        }
        for (EI ei : arrayList) {
            if (ei.OooO0O0 != this.OooO0Oo) {
                ei.OooO0Oo();
            }
        }
    }

    public void OooO0o(C3243oO00oOO0.OooO0O0 oooO0O0, C3243oO00oOO0.OooO0O0 oooO0O1) {
        if (this.OooO0O0) {
            OooO0OO();
            boolean z = false;
            for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO00o.o000O0oO) {
                boolean[] zArr = c3243oO00oOO0.OooO0oO;
                zArr[0] = true;
                zArr[1] = true;
                if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            for (C0504Cn c0504Cn : this.OooO) {
                C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                c0504Cn.OooO0Oo(oooO0O0 == oooO0O2, oooO0O1 == oooO0O2);
            }
        }
    }

    public final int OooO0o0(C3242oO00oOO c3242oO00oOO, int i) {
        int size = this.OooO.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, this.OooO.get(i2).OooO0O0(c3242oO00oOO, i));
        }
        return (int) jMax;
    }

    public boolean OooO0oO(boolean z) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = z & true;
        if (this.OooO0O0 || this.OooO0OO) {
            for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO00o.o000O0oO) {
                c3243oO00oOO0.OooOOo0();
                c3243oO00oOO0.OooO00o = false;
                c3243oO00oOO0.OooO0o0.OooOOO();
                c3243oO00oOO0.OooO0o.OooOOO();
            }
            this.OooO00o.OooOOo0();
            C3242oO00oOO c3242oO00oOO = this.OooO00o;
            c3242oO00oOO.OooO00o = false;
            c3242oO00oOO.OooO0o0.OooOOO();
            this.OooO00o.OooO0o.OooOOO();
            this.OooO0OO = false;
        }
        if (OooO0O0(this.OooO0Oo)) {
            return false;
        }
        this.OooO00o.o000oOoo(0);
        this.OooO00o.o000oo00(0);
        C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = this.OooO00o.OooOoO(0);
        C3243oO00oOO0.OooO0O0 oooO0O0OooOoO2 = this.OooO00o.OooOoO(1);
        if (this.OooO0O0) {
            OooO0OO();
        }
        int iO00Ooo = this.OooO00o.o00Ooo();
        int iO00o0O = this.OooO00o.o00o0O();
        this.OooO00o.OooO0o0.OooO0oo.OooO0o0(iO00Ooo);
        this.OooO00o.OooO0o.OooO0oo.OooO0o0(iO00o0O);
        OooOOoo();
        C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        if (oooO0O0OooOoO == oooO0O0 || oooO0O0OooOoO2 == oooO0O0) {
            if (z4) {
                Iterator<EI> it = this.OooO0o0.iterator();
                while (it.hasNext()) {
                    if (!it.next().OooOOOo()) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (z4 && oooO0O0OooOoO == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                this.OooO00o.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
                C3242oO00oOO c3242oO00oOO2 = this.OooO00o;
                c3242oO00oOO2.o000o0o(OooO0o0(c3242oO00oOO2, 0));
                C3242oO00oOO c3242oO00oOO3 = this.OooO00o;
                c3242oO00oOO3.OooO0o0.OooO0o0.OooO0o0(c3242oO00oOO3.o00O0O());
            }
            if (z4 && oooO0O0OooOoO2 == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                this.OooO00o.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
                C3242oO00oOO c3242oO00oOO4 = this.OooO00o;
                c3242oO00oOO4.o000O0O0(OooO0o0(c3242oO00oOO4, 1));
                C3242oO00oOO c3242oO00oOO5 = this.OooO00o;
                c3242oO00oOO5.OooO0o.OooO0o0.OooO0o0(c3242oO00oOO5.OooOooO());
            }
        }
        C3242oO00oOO c3242oO00oOO6 = this.OooO00o;
        C3243oO00oOO0.OooO0O0 oooO0O1 = c3242oO00oOO6.Ooooo00[0];
        C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.FIXED;
        if (oooO0O1 == oooO0O2 || oooO0O1 == C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
            int iO00O0O = c3242oO00oOO6.o00O0O() + iO00Ooo;
            this.OooO00o.OooO0o0.OooO.OooO0o0(iO00O0O);
            this.OooO00o.OooO0o0.OooO0o0.OooO0o0(iO00O0O - iO00Ooo);
            OooOOoo();
            C3242oO00oOO c3242oO00oOO7 = this.OooO00o;
            C3243oO00oOO0.OooO0O0 oooO0O3 = c3242oO00oOO7.Ooooo00[1];
            if (oooO0O3 == oooO0O2 || oooO0O3 == C3243oO00oOO0.OooO0O0.MATCH_PARENT) {
                int iOooOooO = c3242oO00oOO7.OooOooO() + iO00o0O;
                this.OooO00o.OooO0o.OooO.OooO0o0(iOooOooO);
                this.OooO00o.OooO0o.OooO0o0.OooO0o0(iOooOooO - iO00o0O);
            }
            OooOOoo();
            z2 = true;
        } else {
            z2 = false;
        }
        for (EI ei : this.OooO0o0) {
            if (ei.OooO0O0 != this.OooO00o || ei.OooO0oO) {
                ei.OooO0o0();
            }
        }
        for (EI ei2 : this.OooO0o0) {
            if (z2 || ei2.OooO0O0 != this.OooO00o) {
                if (!ei2.OooO0oo.OooOO0 || ((!ei2.OooO.OooOO0 && !(ei2 instanceof C4392oo0oooO)) || (!ei2.OooO0o0.OooOO0 && !(ei2 instanceof C2929o0o0OOo0) && !(ei2 instanceof C4392oo0oooO)))) {
                    z3 = false;
                    break;
                }
            }
        }
        this.OooO00o.o000OO00(oooO0O0OooOoO);
        this.OooO00o.o000o0O(oooO0O0OooOoO2);
        return z3;
    }

    public boolean OooO0oo(boolean z) {
        if (this.OooO0O0) {
            for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO00o.o000O0oO) {
                c3243oO00oOO0.OooOOo0();
                c3243oO00oOO0.OooO00o = false;
                C4502ooOO00O0 c4502ooOO00O0 = c3243oO00oOO0.OooO0o0;
                c4502ooOO00O0.OooO0o0.OooOO0 = false;
                c4502ooOO00O0.OooO0oO = false;
                c4502ooOO00O0.OooOOO();
                C1268aG c1268aG = c3243oO00oOO0.OooO0o;
                c1268aG.OooO0o0.OooOO0 = false;
                c1268aG.OooO0oO = false;
                c1268aG.OooOOO();
            }
            this.OooO00o.OooOOo0();
            C3242oO00oOO c3242oO00oOO = this.OooO00o;
            c3242oO00oOO.OooO00o = false;
            C4502ooOO00O0 c4502ooOO00O1 = c3242oO00oOO.OooO0o0;
            c4502ooOO00O1.OooO0o0.OooOO0 = false;
            c4502ooOO00O1.OooO0oO = false;
            c4502ooOO00O1.OooOOO();
            C1268aG c1268aG2 = this.OooO00o.OooO0o;
            c1268aG2.OooO0o0.OooOO0 = false;
            c1268aG2.OooO0oO = false;
            c1268aG2.OooOOO();
            OooO0OO();
        }
        if (OooO0O0(this.OooO0Oo)) {
            return false;
        }
        this.OooO00o.o000oOoo(0);
        this.OooO00o.o000oo00(0);
        this.OooO00o.OooO0o0.OooO0oo.OooO0o0(0);
        this.OooO00o.OooO0o.OooO0oo.OooO0o0(0);
        return true;
    }

    public final void OooOO0() {
        Iterator<EI> it = this.OooO0o0.iterator();
        String strOooOOO0 = "digraph {\n";
        while (it.hasNext()) {
            strOooOOO0 = OooOOO0(it.next(), strOooOOO0);
        }
        String str = strOooOOO0 + "\n}\n";
        System.out.println("content:<<\n" + str + "\n>>");
    }

    public final void OooOO0O(EI ei, int i, ArrayList<C0504Cn> arrayList) {
        for (oOO0O0OO ooo0o0oo : ei.OooO0oo.OooOO0O) {
            if (ooo0o0oo instanceof C3496oOO0O0o0) {
                OooO00o((C3496oOO0O0o0) ooo0o0oo, i, 0, ei.OooO, arrayList, null);
            } else if (ooo0o0oo instanceof EI) {
                OooO00o(((EI) ooo0o0oo).OooO0oo, i, 0, ei.OooO, arrayList, null);
            }
        }
        for (oOO0O0OO ooo0o0oo2 : ei.OooO.OooOO0O) {
            if (ooo0o0oo2 instanceof C3496oOO0O0o0) {
                OooO00o((C3496oOO0O0o0) ooo0o0oo2, i, 1, ei.OooO0oo, arrayList, null);
            } else if (ooo0o0oo2 instanceof EI) {
                OooO00o(((EI) ooo0o0oo2).OooO, i, 1, ei.OooO0oo, arrayList, null);
            }
        }
        if (i == 1) {
            for (oOO0O0OO ooo0o0oo3 : ((C1268aG) ei).OooOO0O.OooOO0O) {
                if (ooo0o0oo3 instanceof C3496oOO0O0o0) {
                    OooO00o((C3496oOO0O0o0) ooo0o0oo3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    public final String OooOO0o(C2929o0o0OOo0 c2929o0o0OOo0, String str) {
        int i = c2929o0o0OOo0.OooO0o;
        StringBuilder sb = new StringBuilder("subgraph ");
        sb.append("cluster_");
        sb.append(c2929o0o0OOo0.OooO0O0.OooOoO0());
        sb.append(i == 0 ? "_h" : "_v");
        sb.append(" {\n");
        String strOooOOO0 = "";
        for (EI ei : c2929o0o0OOo0.OooOO0O) {
            sb.append(ei.OooO0O0.OooOoO0());
            sb.append(i == 0 ? "_HORIZONTAL" : "_VERTICAL");
            sb.append(";\n");
            strOooOOO0 = OooOOO0(ei, strOooOOO0);
        }
        sb.append("}\n");
        return str + strOooOOO0 + ((Object) sb);
    }

    public final String OooOOO(C3496oOO0O0o0 c3496oOO0O0o0, boolean z, String str) {
        StringBuilder sb = new StringBuilder(str);
        for (C3496oOO0O0o0 c3496oOO0O0o1 : c3496oOO0O0o0.OooOO0o) {
            String str2 = (ShellUtils.COMMAND_LINE_END + c3496oOO0O0o0.OooO0Oo()) + " -> " + c3496oOO0O0o1.OooO0Oo();
            if (c3496oOO0O0o0.OooO0o > 0 || z || (c3496oOO0O0o0.OooO0Oo instanceof C4441ooO0OO)) {
                String str3 = str2 + "[";
                if (c3496oOO0O0o0.OooO0o > 0) {
                    str3 = str3 + "label=\"" + c3496oOO0O0o0.OooO0o + "\"";
                    if (z) {
                        str3 = str3 + ",";
                    }
                }
                if (z) {
                    str3 = str3 + " style=dashed ";
                }
                if (c3496oOO0O0o0.OooO0Oo instanceof C4441ooO0OO) {
                    str3 = str3 + " style=bold,color=gray ";
                }
                str2 = str3 + "]";
            }
            sb.append(str2 + ShellUtils.COMMAND_LINE_END);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e5, code lost:
    
        if (r1.OooOO0o.isEmpty() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e7, code lost:
    
        r2.append(com.app.framework.utils.ShellUtils.COMMAND_LINE_END);
        r2.append(r0.OooO0Oo());
        r2.append(" -> ");
        r0 = r1.OooO0Oo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0154, code lost:
    
        if (r1.OooOO0o.isEmpty() == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String OooOOO0(EI ei, String str) {
        String str2;
        boolean z;
        C3496oOO0O0o0 c3496oOO0O0o0 = ei.OooO0oo;
        C3496oOO0O0o0 c3496oOO0O0o1 = ei.OooO;
        StringBuilder sb = new StringBuilder(str);
        if (!(ei instanceof C4441ooO0OO) && c3496oOO0O0o0.OooOO0O.isEmpty() && c3496oOO0O0o1.OooOO0O.isEmpty() && c3496oOO0O0o0.OooOO0o.isEmpty() && c3496oOO0O0o1.OooOO0o.isEmpty()) {
            return str;
        }
        sb.append(OooOo00(ei));
        boolean zOooOOo0 = OooOOo0(c3496oOO0O0o0, c3496oOO0O0o1);
        String strOooOOO = OooOOO(c3496oOO0O0o1, zOooOOo0, OooOOO(c3496oOO0O0o0, zOooOOo0, str));
        boolean z2 = ei instanceof C1268aG;
        if (z2) {
            strOooOOO = OooOOO(((C1268aG) ei).OooOO0O, zOooOOo0, strOooOOO);
        }
        if ((ei instanceof C4502ooOO00O0) || (((z = ei instanceof C2929o0o0OOo0)) && ((C2929o0o0OOo0) ei).OooO0o == 0)) {
            C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = ei.OooO0O0.Oooo00o();
            if (oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.FIXED || oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                if (!c3496oOO0O0o0.OooOO0o.isEmpty() && c3496oOO0O0o1.OooOO0o.isEmpty()) {
                    sb.append(ShellUtils.COMMAND_LINE_END);
                    sb.append(c3496oOO0O0o1.OooO0Oo());
                    sb.append(" -> ");
                    String strOooO0Oo = c3496oOO0O0o0.OooO0Oo();
                    sb.append(strOooO0Oo);
                    sb.append(ShellUtils.COMMAND_LINE_END);
                } else if (c3496oOO0O0o0.OooOO0o.isEmpty()) {
                }
            } else if (oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ei.OooO0O0.OooOoOO() > 0.0f) {
                sb.append(ShellUtils.COMMAND_LINE_END);
                sb.append(ei.OooO0O0.OooOoO0());
                sb.append("_HORIZONTAL -> ");
                sb.append(ei.OooO0O0.OooOoO0());
                str2 = "_VERTICAL;\n";
                sb.append(str2);
            }
        } else if (z2 || (z && ((C2929o0o0OOo0) ei).OooO0o == 1)) {
            C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo = ei.OooO0O0.Ooooooo();
            if (oooO0O0Ooooooo == C3243oO00oOO0.OooO0O0.FIXED || oooO0O0Ooooooo == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
                if (!c3496oOO0O0o0.OooOO0o.isEmpty() && c3496oOO0O0o1.OooOO0o.isEmpty()) {
                    sb.append(ShellUtils.COMMAND_LINE_END);
                    sb.append(c3496oOO0O0o1.OooO0Oo());
                    sb.append(" -> ");
                    String strOooO0Oo2 = c3496oOO0O0o0.OooO0Oo();
                    sb.append(strOooO0Oo2);
                    sb.append(ShellUtils.COMMAND_LINE_END);
                } else if (c3496oOO0O0o0.OooOO0o.isEmpty()) {
                }
            } else if (oooO0O0Ooooooo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ei.OooO0O0.OooOoOO() > 0.0f) {
                sb.append(ShellUtils.COMMAND_LINE_END);
                sb.append(ei.OooO0O0.OooOoO0());
                sb.append("_VERTICAL -> ");
                sb.append(ei.OooO0O0.OooOoO0());
                str2 = "_HORIZONTAL;\n";
                sb.append(str2);
            }
        }
        return ei instanceof C2929o0o0OOo0 ? OooOO0o((C2929o0o0OOo0) ei, strOooOOO) : sb.toString();
    }

    public void OooOOOO() {
        this.OooO0O0 = true;
    }

    public void OooOOOo() {
        this.OooO0OO = true;
    }

    public final void OooOOo(C3243oO00oOO0 c3243oO00oOO0, C3243oO00oOO0.OooO0O0 oooO0O0, int i, C3243oO00oOO0.OooO0O0 oooO0O1, int i2) {
        C2776o0OOoooO.OooO00o oooO00o = this.OooO0oo;
        oooO00o.OooO00o = oooO0O0;
        oooO00o.OooO0O0 = oooO0O1;
        oooO00o.OooO0OO = i;
        oooO00o.OooO0Oo = i2;
        this.OooO0oO.OooO0O0(c3243oO00oOO0, oooO00o);
        c3243oO00oOO0.o000o0o(this.OooO0oo.OooO0o0);
        c3243oO00oOO0.o000O0O0(this.OooO0oo.OooO0o);
        c3243oO00oOO0.o000OO0O(this.OooO0oo.OooO0oo);
        c3243oO00oOO0.o0000o(this.OooO0oo.OooO0oO);
    }

    public final boolean OooOOo0(C3496oOO0O0o0 c3496oOO0O0o0, C3496oOO0O0o0 c3496oOO0O0o1) {
        Iterator<C3496oOO0O0o0> it = c3496oOO0O0o0.OooOO0o.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() != c3496oOO0O0o1) {
                i++;
            }
        }
        Iterator<C3496oOO0O0o0> it2 = c3496oOO0O0o1.OooOO0o.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            if (it2.next() != c3496oOO0O0o0) {
                i2++;
            }
        }
        return i > 0 && i2 > 0;
    }

    public void OooOOoo() {
        C3526oOO0oO0O c3526oOO0oO0O;
        int iO00O0O;
        C3526oOO0oO0O c3526oOO0oO0O2;
        int iO00O0O2;
        C3526oOO0oO0O c3526oOO0oO0O3;
        for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO00o.o000O0oO) {
            if (!c3243oO00oOO0.OooO00o) {
                C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3243oO00oOO0.Ooooo00;
                boolean z = false;
                C3243oO00oOO0.OooO0O0 oooO0O0 = oooO0O0Arr[0];
                C3243oO00oOO0.OooO0O0 oooO0O1 = oooO0O0Arr[1];
                int i = c3243oO00oOO0.OooOo0o;
                int i2 = c3243oO00oOO0.OooOo;
                C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                boolean z2 = oooO0O0 == oooO0O2 || (oooO0O0 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && i == 1);
                if (oooO0O1 == oooO0O2 || (oooO0O1 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                C3526oOO0oO0O c3526oOO0oO0O4 = c3243oO00oOO0.OooO0o0.OooO0o0;
                boolean z3 = c3526oOO0oO0O4.OooOO0;
                C3526oOO0oO0O c3526oOO0oO0O5 = c3243oO00oOO0.OooO0o.OooO0o0;
                boolean z4 = c3526oOO0oO0O5.OooOO0;
                if (z3 && z4) {
                    C3243oO00oOO0.OooO0O0 oooO0O3 = C3243oO00oOO0.OooO0O0.FIXED;
                    OooOOo(c3243oO00oOO0, oooO0O3, c3526oOO0oO0O4.OooO0oO, oooO0O3, c3526oOO0oO0O5.OooO0oO);
                } else {
                    if (z3 && z) {
                        OooOOo(c3243oO00oOO0, C3243oO00oOO0.OooO0O0.FIXED, c3526oOO0oO0O4.OooO0oO, oooO0O2, c3526oOO0oO0O5.OooO0oO);
                        if (oooO0O1 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                            c3526oOO0oO0O2 = c3243oO00oOO0.OooO0o.OooO0o0;
                            iO00O0O2 = c3243oO00oOO0.OooOooO();
                            c3526oOO0oO0O2.OooOOO0 = iO00O0O2;
                        } else {
                            c3526oOO0oO0O = c3243oO00oOO0.OooO0o.OooO0o0;
                            iO00O0O = c3243oO00oOO0.OooOooO();
                            c3526oOO0oO0O.OooO0o0(iO00O0O);
                        }
                    } else if (z4 && z2) {
                        OooOOo(c3243oO00oOO0, oooO0O2, c3526oOO0oO0O4.OooO0oO, C3243oO00oOO0.OooO0O0.FIXED, c3526oOO0oO0O5.OooO0oO);
                        if (oooO0O0 == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                            c3526oOO0oO0O2 = c3243oO00oOO0.OooO0o0.OooO0o0;
                            iO00O0O2 = c3243oO00oOO0.o00O0O();
                            c3526oOO0oO0O2.OooOOO0 = iO00O0O2;
                        } else {
                            c3526oOO0oO0O = c3243oO00oOO0.OooO0o0.OooO0o0;
                            iO00O0O = c3243oO00oOO0.o00O0O();
                            c3526oOO0oO0O.OooO0o0(iO00O0O);
                        }
                    }
                    if (!c3243oO00oOO0.OooO00o && (c3526oOO0oO0O3 = c3243oO00oOO0.OooO0o.OooOO0o) != null) {
                        c3526oOO0oO0O3.OooO0o0(c3243oO00oOO0.OooOo00());
                    }
                }
                c3243oO00oOO0.OooO00o = true;
                if (!c3243oO00oOO0.OooO00o) {
                }
            }
        }
    }

    public void OooOo0(C2776o0OOoooO.OooO0O0 oooO0O0) {
        this.OooO0oO = oooO0O0;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    public final String OooOo00(EI ei) {
        String str;
        String str2;
        String str3;
        boolean z = ei instanceof C1268aG;
        String strOooOoO0 = ei.OooO0O0.OooOoO0();
        StringBuilder sb = new StringBuilder(strOooOoO0);
        C3243oO00oOO0 c3243oO00oOO0 = ei.OooO0O0;
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = !z ? c3243oO00oOO0.Oooo00o() : c3243oO00oOO0.Ooooooo();
        C0504Cn c0504Cn = ei.OooO0OO;
        sb.append(!z ? "_HORIZONTAL" : "_VERTICAL");
        sb.append(" [shape=none, label=<");
        sb.append("<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">");
        sb.append("  <TR>");
        sb.append("    <TD ");
        boolean z2 = ei.OooO0oo.OooOO0;
        if (z) {
            if (z2) {
                sb.append(" BGCOLOR=\"green\"");
            }
            str = " PORT=\"TOP\" BORDER=\"1\">T</TD>";
        } else {
            if (z2) {
                sb.append(" BGCOLOR=\"green\"");
            }
            str = " PORT=\"LEFT\" BORDER=\"1\">L</TD>";
        }
        sb.append(str);
        sb.append("    <TD BORDER=\"1\" ");
        boolean z3 = ei.OooO0o0.OooOO0;
        if (z3 && !ei.OooO0O0.OooO00o) {
            str2 = " BGCOLOR=\"green\" ";
        } else {
            if (!z3) {
                if (ei.OooO0O0.OooO00o) {
                    str2 = " BGCOLOR=\"yellow\" ";
                }
                if (oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    sb.append("style=\"dashed\"");
                }
                sb.append(">");
                sb.append(strOooOoO0);
                if (c0504Cn != null) {
                    sb.append(" [");
                    sb.append(c0504Cn.OooO0o + 1);
                    sb.append("/");
                    sb.append(C0504Cn.OooOO0O);
                    sb.append("]");
                }
                sb.append(" </TD>");
                sb.append("    <TD ");
                if (z) {
                    if (((C1268aG) ei).OooOO0O.OooOO0) {
                        sb.append(" BGCOLOR=\"green\"");
                    }
                    sb.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
                    sb.append("    <TD ");
                    if (ei.OooO.OooOO0) {
                        sb.append(" BGCOLOR=\"green\"");
                    }
                    str3 = " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>";
                } else {
                    if (ei.OooO.OooOO0) {
                        sb.append(" BGCOLOR=\"green\"");
                    }
                    str3 = " PORT=\"RIGHT\" BORDER=\"1\">R</TD>";
                }
                sb.append(str3);
                sb.append("  </TR></TABLE>");
                sb.append(">];\n");
                return sb.toString();
            }
            str2 = " BGCOLOR=\"lightgray\" ";
        }
        sb.append(str2);
        if (oooO0O0Oooo00o == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            sb.append("style=\"dashed\"");
        }
        sb.append(">");
        sb.append(strOooOoO0);
        if (c0504Cn != null) {
            sb.append(" [");
            sb.append(c0504Cn.OooO0o + 1);
            sb.append("/");
            sb.append(C0504Cn.OooOO0O);
            sb.append("]");
        }
        sb.append(" </TD>");
        sb.append("    <TD ");
        if (z) {
            if (ei.OooO.OooOO0) {
                sb.append(" BGCOLOR=\"green\"");
            }
            str3 = " PORT=\"RIGHT\" BORDER=\"1\">R</TD>";
        } else {
            if (((C1268aG) ei).OooOO0O.OooOO0) {
                sb.append(" BGCOLOR=\"green\"");
            }
            sb.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
            sb.append("    <TD ");
            if (ei.OooO.OooOO0) {
                sb.append(" BGCOLOR=\"green\"");
            }
            str3 = " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>";
        }
        sb.append(str3);
        sb.append("  </TR></TABLE>");
        sb.append(">];\n");
        return sb.toString();
    }
}
