package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4502ooOO00O0 extends EI {
    public static int[] OooOO0O = new int[2];

    /* JADX INFO: renamed from: com.ninja.engine.ooOO00O0$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EI.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[EI.OooO0O0.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EI.OooO0O0.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EI.OooO0O0.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C4502ooOO00O0(C3243oO00oOO0 c3243oO00oOO0) {
        super(c3243oO00oOO0);
        this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.LEFT;
        this.OooO.OooO0o0 = C3496oOO0O0o0.OooO00o.RIGHT;
        this.OooO0o = 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029d, code lost:
    
        if (r14 != 1) goto L134;
     */
    @Override // com.ninja.engine.EI, com.ninja.engine.oOO0O0OO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        int i;
        int iOooO0oO;
        int iOooO0oO2;
        float f;
        C3526oOO0oO0O c3526oOO0oO0O;
        int iOooO0oO3;
        int iOooO0oO4;
        float f2;
        float fOooOoOO;
        int i2 = OooO00o.OooO00o[this.OooOO0.ordinal()];
        if (i2 == 1) {
            OooOOoo(ooo0o0oo);
        } else if (i2 == 2) {
            OooOOo(ooo0o0oo);
        } else if (i2 == 3) {
            C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
            OooOOo0(ooo0o0oo, c3243oO00oOO0.OoooO00, c3243oO00oOO0.OoooO0O, 0);
            return;
        }
        if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            C3243oO00oOO0 c3243oO00oOO1 = this.OooO0O0;
            int i3 = c3243oO00oOO1.OooOo0o;
            if (i3 == 2) {
                C3243oO00oOO0 c3243oO00oOO0OoooOO0 = c3243oO00oOO1.OoooOO0();
                if (c3243oO00oOO0OoooOO0 != null) {
                    C3526oOO0oO0O c3526oOO0oO0O2 = c3243oO00oOO0OoooOO0.OooO0o0.OooO0o0;
                    if (c3526oOO0oO0O2.OooOO0) {
                        i = (int) ((c3526oOO0oO0O2.OooO0oO * this.OooO0O0.OooOoo0) + 0.5f);
                        this.OooO0o0.OooO0o0(i);
                    }
                }
            } else if (i3 == 3) {
                int i4 = c3243oO00oOO1.OooOo;
                if (i4 == 0 || i4 == 3) {
                    C1268aG c1268aG = c3243oO00oOO1.OooO0o;
                    C3496oOO0O0o0 c3496oOO0O0o0 = c1268aG.OooO0oo;
                    C3496oOO0O0o0 c3496oOO0O0o1 = c1268aG.OooO;
                    boolean z = c3243oO00oOO1.OoooO00.OooO0o != null;
                    boolean z2 = c3243oO00oOO1.OoooO0.OooO0o != null;
                    boolean z3 = c3243oO00oOO1.OoooO0O.OooO0o != null;
                    boolean z4 = c3243oO00oOO1.OoooO.OooO0o != null;
                    int iOooOoo0 = c3243oO00oOO1.OooOoo0();
                    if (z && z2 && z3 && z4) {
                        float fOooOoOO2 = this.OooO0O0.OooOoOO();
                        if (c3496oOO0O0o0.OooOO0 && c3496oOO0O0o1.OooOO0) {
                            C3496oOO0O0o0 c3496oOO0O0o2 = this.OooO0oo;
                            if (c3496oOO0O0o2.OooO0OO && this.OooO.OooO0OO) {
                                OooOo0(OooOO0O, c3496oOO0O0o2.OooOO0o.get(0).OooO0oO + this.OooO0oo.OooO0o, this.OooO.OooOO0o.get(0).OooO0oO - this.OooO.OooO0o, c3496oOO0O0o0.OooO0oO + c3496oOO0O0o0.OooO0o, c3496oOO0O0o1.OooO0oO - c3496oOO0O0o1.OooO0o, fOooOoOO2, iOooOoo0);
                                this.OooO0o0.OooO0o0(OooOO0O[0]);
                                this.OooO0O0.OooO0o.OooO0o0.OooO0o0(OooOO0O[1]);
                                return;
                            }
                            return;
                        }
                        C3496oOO0O0o0 c3496oOO0O0o3 = this.OooO0oo;
                        if (c3496oOO0O0o3.OooOO0) {
                            C3496oOO0O0o0 c3496oOO0O0o4 = this.OooO;
                            if (c3496oOO0O0o4.OooOO0) {
                                if (!c3496oOO0O0o0.OooO0OO || !c3496oOO0O0o1.OooO0OO) {
                                    return;
                                }
                                OooOo0(OooOO0O, c3496oOO0O0o3.OooO0oO + c3496oOO0O0o3.OooO0o, c3496oOO0O0o4.OooO0oO - c3496oOO0O0o4.OooO0o, c3496oOO0O0o0.OooOO0o.get(0).OooO0oO + c3496oOO0O0o0.OooO0o, c3496oOO0O0o1.OooOO0o.get(0).OooO0oO - c3496oOO0O0o1.OooO0o, fOooOoOO2, iOooOoo0);
                                this.OooO0o0.OooO0o0(OooOO0O[0]);
                                this.OooO0O0.OooO0o.OooO0o0.OooO0o0(OooOO0O[1]);
                            }
                        }
                        C3496oOO0O0o0 c3496oOO0O0o5 = this.OooO0oo;
                        if (!c3496oOO0O0o5.OooO0OO || !this.OooO.OooO0OO || !c3496oOO0O0o0.OooO0OO || !c3496oOO0O0o1.OooO0OO) {
                            return;
                        }
                        OooOo0(OooOO0O, c3496oOO0O0o5.OooOO0o.get(0).OooO0oO + this.OooO0oo.OooO0o, this.OooO.OooOO0o.get(0).OooO0oO - this.OooO.OooO0o, c3496oOO0O0o0.OooOO0o.get(0).OooO0oO + c3496oOO0O0o0.OooO0o, c3496oOO0O0o1.OooOO0o.get(0).OooO0oO - c3496oOO0O0o1.OooO0o, fOooOoOO2, iOooOoo0);
                        this.OooO0o0.OooO0o0(OooOO0O[0]);
                        c3526oOO0oO0O = this.OooO0O0.OooO0o.OooO0o0;
                        iOooO0oO = OooOO0O[1];
                    } else if (z && z3) {
                        if (!this.OooO0oo.OooO0OO || !this.OooO.OooO0OO) {
                            return;
                        }
                        float fOooOoOO3 = this.OooO0O0.OooOoOO();
                        int i5 = this.OooO0oo.OooOO0o.get(0).OooO0oO + this.OooO0oo.OooO0o;
                        int i6 = this.OooO.OooOO0o.get(0).OooO0oO - this.OooO.OooO0o;
                        if (iOooOoo0 == -1 || iOooOoo0 == 0) {
                            iOooO0oO3 = OooO0oO(i6 - i5, 0);
                            int i7 = (int) ((iOooO0oO3 * fOooOoOO3) + 0.5f);
                            iOooO0oO4 = OooO0oO(i7, 1);
                            if (i7 != iOooO0oO4) {
                                f2 = iOooO0oO4 / fOooOoOO3;
                                iOooO0oO3 = (int) (f2 + 0.5f);
                            }
                            this.OooO0o0.OooO0o0(iOooO0oO3);
                            this.OooO0O0.OooO0o.OooO0o0.OooO0o0(iOooO0oO4);
                        } else if (iOooOoo0 == 1) {
                            iOooO0oO3 = OooO0oO(i6 - i5, 0);
                            int i8 = (int) ((iOooO0oO3 / fOooOoOO3) + 0.5f);
                            iOooO0oO4 = OooO0oO(i8, 1);
                            if (i8 != iOooO0oO4) {
                                f2 = iOooO0oO4 * fOooOoOO3;
                                iOooO0oO3 = (int) (f2 + 0.5f);
                            }
                            this.OooO0o0.OooO0o0(iOooO0oO3);
                            this.OooO0O0.OooO0o.OooO0o0.OooO0o0(iOooO0oO4);
                        }
                    } else if (z2 && z4) {
                        if (!c3496oOO0O0o0.OooO0OO || !c3496oOO0O0o1.OooO0OO) {
                            return;
                        }
                        float fOooOoOO4 = this.OooO0O0.OooOoOO();
                        int i9 = c3496oOO0O0o0.OooOO0o.get(0).OooO0oO + c3496oOO0O0o0.OooO0o;
                        int i10 = c3496oOO0O0o1.OooOO0o.get(0).OooO0oO - c3496oOO0O0o1.OooO0o;
                        if (iOooOoo0 == -1) {
                            iOooO0oO = OooO0oO(i10 - i9, 1);
                            int i11 = (int) ((iOooO0oO / fOooOoOO4) + 0.5f);
                            iOooO0oO2 = OooO0oO(i11, 0);
                            if (i11 != iOooO0oO2) {
                                f = iOooO0oO2 * fOooOoOO4;
                                iOooO0oO = (int) (f + 0.5f);
                            }
                            this.OooO0o0.OooO0o0(iOooO0oO2);
                            c3526oOO0oO0O = this.OooO0O0.OooO0o.OooO0o0;
                        } else if (iOooOoo0 == 0) {
                            iOooO0oO = OooO0oO(i10 - i9, 1);
                            int i12 = (int) ((iOooO0oO * fOooOoOO4) + 0.5f);
                            iOooO0oO2 = OooO0oO(i12, 0);
                            if (i12 != iOooO0oO2) {
                                f = iOooO0oO2 / fOooOoOO4;
                                iOooO0oO = (int) (f + 0.5f);
                            }
                            this.OooO0o0.OooO0o0(iOooO0oO2);
                            c3526oOO0oO0O = this.OooO0O0.OooO0o.OooO0o0;
                        }
                    }
                    c3526oOO0oO0O.OooO0o0(iOooO0oO);
                } else {
                    int iOooOoo1 = c3243oO00oOO1.OooOoo0();
                    if (iOooOoo1 == -1) {
                        C3243oO00oOO0 c3243oO00oOO2 = this.OooO0O0;
                        fOooOoOO = c3243oO00oOO2.OooO0o.OooO0o0.OooO0oO * c3243oO00oOO2.OooOoOO();
                        i = (int) (fOooOoOO + 0.5f);
                    } else if (iOooOoo1 == 0) {
                        C3243oO00oOO0 c3243oO00oOO3 = this.OooO0O0;
                        fOooOoOO = c3243oO00oOO3.OooO0o.OooO0o0.OooO0oO / c3243oO00oOO3.OooOoOO();
                        i = (int) (fOooOoOO + 0.5f);
                    } else if (iOooOoo1 != 1) {
                        i = 0;
                    } else {
                        C3243oO00oOO0 c3243oO00oOO4 = this.OooO0O0;
                        fOooOoOO = c3243oO00oOO4.OooO0o.OooO0o0.OooO0oO * c3243oO00oOO4.OooOoOO();
                        i = (int) (fOooOoOO + 0.5f);
                    }
                    this.OooO0o0.OooO0o0(i);
                }
            }
        }
        C3496oOO0O0o0 c3496oOO0O0o6 = this.OooO0oo;
        if (c3496oOO0O0o6.OooO0OO) {
            C3496oOO0O0o0 c3496oOO0O0o7 = this.OooO;
            if (c3496oOO0O0o7.OooO0OO) {
                if (c3496oOO0O0o6.OooOO0 && c3496oOO0O0o7.OooOO0 && this.OooO0o0.OooOO0) {
                    return;
                }
                if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    C3243oO00oOO0 c3243oO00oOO5 = this.OooO0O0;
                    if (c3243oO00oOO5.OooOo0o == 0 && !c3243oO00oOO5.o0O0O00()) {
                        C3496oOO0O0o0 c3496oOO0O0o8 = this.OooO0oo.OooOO0o.get(0);
                        C3496oOO0O0o0 c3496oOO0O0o9 = this.OooO.OooOO0o.get(0);
                        int i13 = c3496oOO0O0o8.OooO0oO;
                        C3496oOO0O0o0 c3496oOO0O0o10 = this.OooO0oo;
                        int i14 = i13 + c3496oOO0O0o10.OooO0o;
                        int i15 = c3496oOO0O0o9.OooO0oO + this.OooO.OooO0o;
                        c3496oOO0O0o10.OooO0o0(i14);
                        this.OooO.OooO0o0(i15);
                        this.OooO0o0.OooO0o0(i15 - i14);
                        return;
                    }
                }
                if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && this.OooO00o == 1 && this.OooO0oo.OooOO0o.size() > 0 && this.OooO.OooOO0o.size() > 0) {
                    int iMin = Math.min((this.OooO.OooOO0o.get(0).OooO0oO + this.OooO.OooO0o) - (this.OooO0oo.OooOO0o.get(0).OooO0oO + this.OooO0oo.OooO0o), this.OooO0o0.OooOOO0);
                    C3243oO00oOO0 c3243oO00oOO6 = this.OooO0O0;
                    int i16 = c3243oO00oOO6.OooOoOO;
                    int iMax = Math.max(c3243oO00oOO6.OooOoO, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.OooO0o0.OooO0o0(iMax);
                }
                if (this.OooO0o0.OooOO0) {
                    C3496oOO0O0o0 c3496oOO0O0o11 = this.OooO0oo.OooOO0o.get(0);
                    C3496oOO0O0o0 c3496oOO0O0o12 = this.OooO.OooOO0o.get(0);
                    int i17 = c3496oOO0O0o11.OooO0oO + this.OooO0oo.OooO0o;
                    int i18 = c3496oOO0O0o12.OooO0oO + this.OooO.OooO0o;
                    float fOooOooo = this.OooO0O0.OooOooo();
                    if (c3496oOO0O0o11 == c3496oOO0O0o12) {
                        i17 = c3496oOO0O0o11.OooO0oO;
                        i18 = c3496oOO0O0o12.OooO0oO;
                        fOooOooo = 0.5f;
                    }
                    this.OooO0oo.OooO0o0((int) (i17 + 0.5f + (((i18 - i17) - this.OooO0o0.OooO0oO) * fOooOooo)));
                    this.OooO.OooO0o0(this.OooO0oo.OooO0oO + this.OooO0o0.OooO0oO);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0337  */
    /* JADX WARN: Code duplicated, block: B:109:0x033d  */
    /* JADX WARN: Code duplicated, block: B:110:0x034a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0350  */
    /* JADX WARN: Code duplicated, block: B:114:0x0356  */
    /* JADX WARN: Code duplicated, block: B:115:0x0371  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x0245  */
    /* JADX WARN: Code duplicated, block: B:85:0x024d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0265  */
    /* JADX WARN: Code duplicated, block: B:88:0x026e  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:92:0x02bf  */
    @Override // com.ninja.engine.EI
    public void OooO0Oo() {
        C3243oO00oOO0 c3243oO00oOO0OoooOO0;
        C3243oO00oOO0 c3243oO00oOO0;
        C3801oOo00ooO[] c3801oOo00ooOArr;
        C3801oOo00ooO c3801oOo00ooO;
        C3801oOo00ooO c3801oOo00ooO2;
        C3801oOo00ooO c3801oOo00ooO3;
        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo;
        C3496oOO0O0o0 c3496oOO0O0o0;
        int iO00Ooo;
        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo2;
        C3496oOO0O0o0 c3496oOO0O0o1;
        C3801oOo00ooO c3801oOo00ooO4;
        C3243oO00oOO0 c3243oO00oOO1;
        int i;
        C3243oO00oOO0 c3243oO00oOO0OoooOO1;
        List<oOO0O0OO> list;
        oOO0O0OO ooo0o0oo;
        C3496oOO0O0o0 c3496oOO0O0o2;
        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo3;
        C3496oOO0O0o0 c3496oOO0O0o3;
        int iO00Ooo2;
        C3496oOO0O0o0 c3496oOO0O0o4;
        C3496oOO0O0o0 c3496oOO0O0o5;
        int i2;
        C3243oO00oOO0 c3243oO00oOO0OoooOO2;
        C3243oO00oOO0 c3243oO00oOO2 = this.OooO0O0;
        if (c3243oO00oOO2.OooO00o) {
            this.OooO0o0.OooO0o0(c3243oO00oOO2.o00O0O());
        }
        if (this.OooO0o0.OooOO0) {
            C3243oO00oOO0.OooO0O0 oooO0O0 = this.OooO0Oo;
            C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
            if (oooO0O0 == oooO0O1 && (c3243oO00oOO0OoooOO0 = this.OooO0O0.OoooOO0()) != null && (c3243oO00oOO0OoooOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.FIXED || c3243oO00oOO0OoooOO0.Oooo00o() == oooO0O1)) {
                OooO0O0(this.OooO0oo, c3243oO00oOO0OoooOO0.OooO0o0.OooO0oo, this.OooO0O0.OoooO00.OooO0oO());
                OooO0O0(this.OooO, c3243oO00oOO0OoooOO0.OooO0o0.OooO, -this.OooO0O0.OoooO0O.OooO0oO());
                return;
            }
        } else {
            C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = this.OooO0O0.Oooo00o();
            this.OooO0Oo = oooO0O0Oooo00o;
            if (oooO0O0Oooo00o != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
                if (oooO0O0Oooo00o == oooO0O2 && (c3243oO00oOO0OoooOO2 = this.OooO0O0.OoooOO0()) != null && (c3243oO00oOO0OoooOO2.Oooo00o() == C3243oO00oOO0.OooO0O0.FIXED || c3243oO00oOO0OoooOO2.Oooo00o() == oooO0O2)) {
                    int iO00O0O = (c3243oO00oOO0OoooOO2.o00O0O() - this.OooO0O0.OoooO00.OooO0oO()) - this.OooO0O0.OoooO0O.OooO0oO();
                    OooO0O0(this.OooO0oo, c3243oO00oOO0OoooOO2.OooO0o0.OooO0oo, this.OooO0O0.OoooO00.OooO0oO());
                    OooO0O0(this.OooO, c3243oO00oOO0OoooOO2.OooO0o0.OooO, -this.OooO0O0.OoooO0O.OooO0oO());
                    this.OooO0o0.OooO0o0(iO00O0O);
                    return;
                }
                if (this.OooO0Oo == C3243oO00oOO0.OooO0O0.FIXED) {
                    this.OooO0o0.OooO0o0(this.OooO0O0.o00O0O());
                }
            }
        }
        C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
        if (!c3526oOO0oO0O.OooOO0) {
            if (this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                c3243oO00oOO1 = this.OooO0O0;
                i = c3243oO00oOO1.OooOo0o;
                if (i != 2) {
                    c3243oO00oOO0OoooOO1 = c3243oO00oOO1.OoooOO0();
                    if (c3243oO00oOO0OoooOO1 != null) {
                        C3526oOO0oO0O c3526oOO0oO0O2 = c3243oO00oOO0OoooOO1.OooO0o.OooO0o0;
                        this.OooO0o0.OooOO0o.add(c3526oOO0oO0O2);
                        c3526oOO0oO0O2.OooOO0O.add(this.OooO0o0);
                        C3526oOO0oO0O c3526oOO0oO0O3 = this.OooO0o0;
                        c3526oOO0oO0O3.OooO0O0 = true;
                        c3526oOO0oO0O3.OooOO0O.add(this.OooO0oo);
                        list = this.OooO0o0.OooOO0O;
                        ooo0o0oo = this.OooO;
                        list.add(ooo0o0oo);
                    }
                } else if (i == 3) {
                    if (c3243oO00oOO1.OooOo == 3) {
                        this.OooO0oo.OooO00o = this;
                        this.OooO.OooO00o = this;
                        C1268aG c1268aG = c3243oO00oOO1.OooO0o;
                        c1268aG.OooO0oo.OooO00o = this;
                        c1268aG.OooO.OooO00o = this;
                        c3526oOO0oO0O.OooO00o = this;
                        if (c3243oO00oOO1.o000000()) {
                            this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o.OooO0o0);
                            this.OooO0O0.OooO0o.OooO0o0.OooOO0O.add(this.OooO0o0);
                            C1268aG c1268aG2 = this.OooO0O0.OooO0o;
                            c1268aG2.OooO0o0.OooO00o = this;
                            this.OooO0o0.OooOO0o.add(c1268aG2.OooO0oo);
                            this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o.OooO);
                            this.OooO0O0.OooO0o.OooO0oo.OooOO0O.add(this.OooO0o0);
                            list = this.OooO0O0.OooO0o.OooO.OooOO0O;
                            ooo0o0oo = this.OooO0o0;
                        } else if (this.OooO0O0.o0O0O00()) {
                            this.OooO0O0.OooO0o.OooO0o0.OooOO0o.add(this.OooO0o0);
                            list = this.OooO0o0.OooOO0O;
                            ooo0o0oo = this.OooO0O0.OooO0o.OooO0o0;
                        } else {
                            c3496oOO0O0o2 = this.OooO0O0.OooO0o.OooO0o0;
                        }
                        list.add(ooo0o0oo);
                    } else {
                        C3526oOO0oO0O c3526oOO0oO0O4 = c3243oO00oOO1.OooO0o.OooO0o0;
                        c3526oOO0oO0O.OooOO0o.add(c3526oOO0oO0O4);
                        c3526oOO0oO0O4.OooOO0O.add(this.OooO0o0);
                        this.OooO0O0.OooO0o.OooO0oo.OooOO0O.add(this.OooO0o0);
                        this.OooO0O0.OooO0o.OooO.OooOO0O.add(this.OooO0o0);
                        C3526oOO0oO0O c3526oOO0oO0O5 = this.OooO0o0;
                        c3526oOO0oO0O5.OooO0O0 = true;
                        c3526oOO0oO0O5.OooOO0O.add(this.OooO0oo);
                        this.OooO0o0.OooOO0O.add(this.OooO);
                        this.OooO0oo.OooOO0o.add(this.OooO0o0);
                        c3496oOO0O0o2 = this.OooO;
                    }
                    list = c3496oOO0O0o2.OooOO0o;
                    ooo0o0oo = this.OooO0o0;
                    list.add(ooo0o0oo);
                }
            }
            c3243oO00oOO0 = this.OooO0O0;
            c3801oOo00ooOArr = c3243oO00oOO0.OoooOo0;
            c3801oOo00ooO = c3801oOo00ooOArr[0];
            c3801oOo00ooO2 = c3801oOo00ooO.OooO0o;
            if (c3801oOo00ooO2 != null) {
            }
            if (c3801oOo00ooO2 == null) {
                c3801oOo00ooO3 = c3801oOo00ooOArr[1];
                if (c3801oOo00ooO3.OooO0o == null) {
                    if (c3243oO00oOO0 instanceof InterfaceC4444ooO0OO0O) {
                        return;
                    } else {
                        return;
                    }
                }
                c3496oOO0O0o0OooO0oo2 = OooO0oo(c3801oOo00ooO3);
                if (c3496oOO0O0o0OooO0oo2 != null) {
                    OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo2, -this.OooO0O0.OoooOo0[1].OooO0oO());
                    OooO0OO(this.OooO0oo, this.OooO, -1, this.OooO0o0);
                    return;
                }
                return;
            }
            c3496oOO0O0o0OooO0oo = OooO0oo(c3801oOo00ooO);
            if (c3496oOO0O0o0OooO0oo != null) {
                return;
            }
            c3496oOO0O0o0 = this.OooO0oo;
            iO00Ooo = this.OooO0O0.OoooOo0[0].OooO0oO();
            OooO0O0(c3496oOO0O0o0, c3496oOO0O0o0OooO0oo, iO00Ooo);
            OooO0OO(this.OooO, this.OooO0oo, 1, this.OooO0o0);
            return;
        }
        C3243oO00oOO0 c3243oO00oOO3 = this.OooO0O0;
        if (c3243oO00oOO3.OooO00o) {
            C3801oOo00ooO[] c3801oOo00ooOArr2 = c3243oO00oOO3.OoooOo0;
            C3801oOo00ooO c3801oOo00ooO5 = c3801oOo00ooOArr2[0];
            C3801oOo00ooO c3801oOo00ooO6 = c3801oOo00ooO5.OooO0o;
            if (c3801oOo00ooO6 == null || c3801oOo00ooOArr2[1].OooO0o == null) {
                if (c3801oOo00ooO6 == null) {
                    C3801oOo00ooO c3801oOo00ooO7 = c3801oOo00ooOArr2[1];
                    if (c3801oOo00ooO7.OooO0o != null) {
                        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo4 = OooO0oo(c3801oOo00ooO7);
                        if (c3496oOO0O0o0OooO0oo4 == null) {
                            return;
                        }
                        OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo4, -this.OooO0O0.OoooOo0[1].OooO0oO());
                        c3496oOO0O0o4 = this.OooO0oo;
                        c3496oOO0O0o5 = this.OooO;
                        i2 = -this.OooO0o0.OooO0oO;
                    } else {
                        if ((c3243oO00oOO3 instanceof InterfaceC4444ooO0OO0O) || c3243oO00oOO3.OoooOO0() == null || this.OooO0O0.OooOOo(C3801oOo00ooO.OooO00o.CENTER).OooO0o != null) {
                            return;
                        }
                        c3496oOO0O0o0OooO0oo3 = this.OooO0O0.OoooOO0().OooO0o0.OooO0oo;
                        c3496oOO0O0o3 = this.OooO0oo;
                        iO00Ooo2 = this.OooO0O0.o00Ooo();
                    }
                    OooO0O0(c3496oOO0O0o4, c3496oOO0O0o5, i2);
                    return;
                }
                c3496oOO0O0o0OooO0oo3 = OooO0oo(c3801oOo00ooO5);
                if (c3496oOO0O0o0OooO0oo3 == null) {
                    return;
                }
                c3496oOO0O0o3 = this.OooO0oo;
                iO00Ooo2 = this.OooO0O0.OoooOo0[0].OooO0oO();
                OooO0O0(c3496oOO0O0o3, c3496oOO0O0o0OooO0oo3, iO00Ooo2);
                c3496oOO0O0o4 = this.OooO;
                c3496oOO0O0o5 = this.OooO0oo;
                i2 = this.OooO0o0.OooO0oO;
                OooO0O0(c3496oOO0O0o4, c3496oOO0O0o5, i2);
                return;
            }
            if (!c3243oO00oOO3.o0O0O00()) {
                C3496oOO0O0o0 c3496oOO0O0o0OooO0oo5 = OooO0oo(this.OooO0O0.OoooOo0[0]);
                if (c3496oOO0O0o0OooO0oo5 != null) {
                    OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO0oo5, this.OooO0O0.OoooOo0[0].OooO0oO());
                }
                C3496oOO0O0o0 c3496oOO0O0o0OooO0oo6 = OooO0oo(this.OooO0O0.OoooOo0[1]);
                if (c3496oOO0O0o0OooO0oo6 != null) {
                    OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo6, -this.OooO0O0.OoooOo0[1].OooO0oO());
                }
                this.OooO0oo.OooO0O0 = true;
                this.OooO.OooO0O0 = true;
                return;
            }
            this.OooO0oo.OooO0o = this.OooO0O0.OoooOo0[0].OooO0oO();
            c3496oOO0O0o1 = this.OooO;
            c3801oOo00ooO4 = this.OooO0O0.OoooOo0[1];
        } else {
            if (this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                c3243oO00oOO1 = this.OooO0O0;
                i = c3243oO00oOO1.OooOo0o;
                if (i != 2) {
                    c3243oO00oOO0OoooOO1 = c3243oO00oOO1.OoooOO0();
                    if (c3243oO00oOO0OoooOO1 != null) {
                        C3526oOO0oO0O c3526oOO0oO0O6 = c3243oO00oOO0OoooOO1.OooO0o.OooO0o0;
                        this.OooO0o0.OooOO0o.add(c3526oOO0oO0O6);
                        c3526oOO0oO0O6.OooOO0O.add(this.OooO0o0);
                        C3526oOO0oO0O c3526oOO0oO0O7 = this.OooO0o0;
                        c3526oOO0oO0O7.OooO0O0 = true;
                        c3526oOO0oO0O7.OooOO0O.add(this.OooO0oo);
                        list = this.OooO0o0.OooOO0O;
                        ooo0o0oo = this.OooO;
                        list.add(ooo0o0oo);
                    }
                } else if (i == 3) {
                    if (c3243oO00oOO1.OooOo == 3) {
                        this.OooO0oo.OooO00o = this;
                        this.OooO.OooO00o = this;
                        C1268aG c1268aG3 = c3243oO00oOO1.OooO0o;
                        c1268aG3.OooO0oo.OooO00o = this;
                        c1268aG3.OooO.OooO00o = this;
                        c3526oOO0oO0O.OooO00o = this;
                        if (c3243oO00oOO1.o000000()) {
                            this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o.OooO0o0);
                            this.OooO0O0.OooO0o.OooO0o0.OooOO0O.add(this.OooO0o0);
                            C1268aG c1268aG4 = this.OooO0O0.OooO0o;
                            c1268aG4.OooO0o0.OooO00o = this;
                            this.OooO0o0.OooOO0o.add(c1268aG4.OooO0oo);
                            this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o.OooO);
                            this.OooO0O0.OooO0o.OooO0oo.OooOO0O.add(this.OooO0o0);
                            list = this.OooO0O0.OooO0o.OooO.OooOO0O;
                            ooo0o0oo = this.OooO0o0;
                        } else if (this.OooO0O0.o0O0O00()) {
                            this.OooO0O0.OooO0o.OooO0o0.OooOO0o.add(this.OooO0o0);
                            list = this.OooO0o0.OooOO0O;
                            ooo0o0oo = this.OooO0O0.OooO0o.OooO0o0;
                        } else {
                            c3496oOO0O0o2 = this.OooO0O0.OooO0o.OooO0o0;
                        }
                        list.add(ooo0o0oo);
                    } else {
                        C3526oOO0oO0O c3526oOO0oO0O8 = c3243oO00oOO1.OooO0o.OooO0o0;
                        c3526oOO0oO0O.OooOO0o.add(c3526oOO0oO0O8);
                        c3526oOO0oO0O8.OooOO0O.add(this.OooO0o0);
                        this.OooO0O0.OooO0o.OooO0oo.OooOO0O.add(this.OooO0o0);
                        this.OooO0O0.OooO0o.OooO.OooOO0O.add(this.OooO0o0);
                        C3526oOO0oO0O c3526oOO0oO0O9 = this.OooO0o0;
                        c3526oOO0oO0O9.OooO0O0 = true;
                        c3526oOO0oO0O9.OooOO0O.add(this.OooO0oo);
                        this.OooO0o0.OooOO0O.add(this.OooO);
                        this.OooO0oo.OooOO0o.add(this.OooO0o0);
                        c3496oOO0O0o2 = this.OooO;
                    }
                    list = c3496oOO0O0o2.OooOO0o;
                    ooo0o0oo = this.OooO0o0;
                    list.add(ooo0o0oo);
                }
            }
            c3243oO00oOO0 = this.OooO0O0;
            c3801oOo00ooOArr = c3243oO00oOO0.OoooOo0;
            c3801oOo00ooO = c3801oOo00ooOArr[0];
            c3801oOo00ooO2 = c3801oOo00ooO.OooO0o;
            if (c3801oOo00ooO2 != null || c3801oOo00ooOArr[1].OooO0o == null) {
                if (c3801oOo00ooO2 == null) {
                    c3496oOO0O0o0OooO0oo = OooO0oo(c3801oOo00ooO);
                    if (c3496oOO0O0o0OooO0oo != null) {
                        return;
                    }
                    c3496oOO0O0o0 = this.OooO0oo;
                    iO00Ooo = this.OooO0O0.OoooOo0[0].OooO0oO();
                } else {
                    c3801oOo00ooO3 = c3801oOo00ooOArr[1];
                    if (c3801oOo00ooO3.OooO0o == null) {
                        c3496oOO0O0o0OooO0oo2 = OooO0oo(c3801oOo00ooO3);
                        if (c3496oOO0O0o0OooO0oo2 != null) {
                            OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo2, -this.OooO0O0.OoooOo0[1].OooO0oO());
                            OooO0OO(this.OooO0oo, this.OooO, -1, this.OooO0o0);
                            return;
                        }
                        return;
                    }
                    if ((c3243oO00oOO0 instanceof InterfaceC4444ooO0OO0O) || c3243oO00oOO0.OoooOO0() == null) {
                        return;
                    }
                    c3496oOO0O0o0OooO0oo = this.OooO0O0.OoooOO0().OooO0o0.OooO0oo;
                    c3496oOO0O0o0 = this.OooO0oo;
                    iO00Ooo = this.OooO0O0.o00Ooo();
                }
                OooO0O0(c3496oOO0O0o0, c3496oOO0O0o0OooO0oo, iO00Ooo);
                OooO0OO(this.OooO, this.OooO0oo, 1, this.OooO0o0);
                return;
            }
            if (!c3243oO00oOO0.o0O0O00()) {
                C3496oOO0O0o0 c3496oOO0O0o0OooO0oo7 = OooO0oo(this.OooO0O0.OoooOo0[0]);
                C3496oOO0O0o0 c3496oOO0O0o0OooO0oo8 = OooO0oo(this.OooO0O0.OoooOo0[1]);
                if (c3496oOO0O0o0OooO0oo7 != null) {
                    c3496oOO0O0o0OooO0oo7.OooO0O0(this);
                }
                if (c3496oOO0O0o0OooO0oo8 != null) {
                    c3496oOO0O0o0OooO0oo8.OooO0O0(this);
                }
                this.OooOO0 = EI.OooO0O0.CENTER;
                return;
            }
            this.OooO0oo.OooO0o = this.OooO0O0.OoooOo0[0].OooO0oO();
            c3496oOO0O0o1 = this.OooO;
            c3801oOo00ooO4 = this.OooO0O0.OoooOo0[1];
        }
        c3496oOO0O0o1.OooO0o = -c3801oOo00ooO4.OooO0oO();
    }

    @Override // com.ninja.engine.EI
    public void OooO0o() {
        this.OooO0OO = null;
        this.OooO0oo.OooO0OO();
        this.OooO.OooO0OO();
        this.OooO0o0.OooO0OO();
        this.OooO0oO = false;
    }

    @Override // com.ninja.engine.EI
    public void OooO0o0() {
        C3496oOO0O0o0 c3496oOO0O0o0 = this.OooO0oo;
        if (c3496oOO0O0o0.OooOO0) {
            this.OooO0O0.o000oOoo(c3496oOO0O0o0.OooO0oO);
        }
    }

    @Override // com.ninja.engine.EI
    public void OooOOO() {
        this.OooO0oO = false;
        this.OooO0oo.OooO0OO();
        this.OooO0oo.OooOO0 = false;
        this.OooO.OooO0OO();
        this.OooO.OooOO0 = false;
        this.OooO0o0.OooOO0 = false;
    }

    @Override // com.ninja.engine.EI
    public boolean OooOOOo() {
        return this.OooO0Oo != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT || this.OooO0O0.OooOo0o == 0;
    }

    public final void OooOo0(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public String toString() {
        return "HorizontalRun " + this.OooO0O0.OooOoO0();
    }
}
