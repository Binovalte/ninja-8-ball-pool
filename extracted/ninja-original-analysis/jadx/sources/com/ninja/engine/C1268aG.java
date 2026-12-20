package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1268aG extends EI {
    public static final boolean OooOOO0 = true;
    public C3496oOO0O0o0 OooOO0O;
    public C3526oOO0oO0O OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.aG$OooO00o */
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

    public C1268aG(C3243oO00oOO0 c3243oO00oOO0) {
        super(c3243oO00oOO0);
        C3496oOO0O0o0 c3496oOO0O0o0 = new C3496oOO0O0o0(this);
        this.OooOO0O = c3496oOO0O0o0;
        this.OooOO0o = null;
        this.OooO0oo.OooO0o0 = C3496oOO0O0o0.OooO00o.TOP;
        this.OooO.OooO0o0 = C3496oOO0O0o0.OooO00o.BOTTOM;
        c3496oOO0O0o0.OooO0o0 = C3496oOO0O0o0.OooO00o.BASELINE;
        this.OooO0o = 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    @Override // com.ninja.engine.EI, com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        int i;
        float fOooOoOO;
        int i2 = OooO00o.OooO00o[this.OooOO0.ordinal()];
        if (i2 == 1) {
            OooOOoo(ooo0o0oo);
        } else if (i2 == 2) {
            OooOOo(ooo0o0oo);
        } else if (i2 == 3) {
            C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
            OooOOo0(ooo0o0oo, c3243oO00oOO0.OoooO0, c3243oO00oOO0.OoooO, 1);
            return;
        }
        C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
        if (c3526oOO0oO0O.OooO0OO && !c3526oOO0oO0O.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            C3243oO00oOO0 c3243oO00oOO1 = this.OooO0O0;
            int i3 = c3243oO00oOO1.OooOo;
            if (i3 == 2) {
                C3243oO00oOO0 c3243oO00oOO0OoooOO0 = c3243oO00oOO1.OoooOO0();
                if (c3243oO00oOO0OoooOO0 != null) {
                    C3526oOO0oO0O c3526oOO0oO0O2 = c3243oO00oOO0OoooOO0.OooO0o.OooO0o0;
                    if (c3526oOO0oO0O2.OooOO0) {
                        i = (int) ((c3526oOO0oO0O2.OooO0oO * this.OooO0O0.OooOooo) + 0.5f);
                        this.OooO0o0.OooO0o0(i);
                    }
                }
            } else if (i3 == 3 && c3243oO00oOO1.OooO0o0.OooO0o0.OooOO0) {
                int iOooOoo0 = c3243oO00oOO1.OooOoo0();
                if (iOooOoo0 == -1) {
                    C3243oO00oOO0 c3243oO00oOO2 = this.OooO0O0;
                    fOooOoOO = c3243oO00oOO2.OooO0o0.OooO0o0.OooO0oO / c3243oO00oOO2.OooOoOO();
                    i = (int) (fOooOoOO + 0.5f);
                } else if (iOooOoo0 == 0) {
                    C3243oO00oOO0 c3243oO00oOO3 = this.OooO0O0;
                    fOooOoOO = c3243oO00oOO3.OooO0o0.OooO0o0.OooO0oO * c3243oO00oOO3.OooOoOO();
                    i = (int) (fOooOoOO + 0.5f);
                } else if (iOooOoo0 != 1) {
                    i = 0;
                } else {
                    C3243oO00oOO0 c3243oO00oOO4 = this.OooO0O0;
                    fOooOoOO = c3243oO00oOO4.OooO0o0.OooO0o0.OooO0oO / c3243oO00oOO4.OooOoOO();
                    i = (int) (fOooOoOO + 0.5f);
                }
                this.OooO0o0.OooO0o0(i);
            }
        }
        C3496oOO0O0o0 c3496oOO0O0o0 = this.OooO0oo;
        if (c3496oOO0O0o0.OooO0OO) {
            C3496oOO0O0o0 c3496oOO0O0o1 = this.OooO;
            if (c3496oOO0O0o1.OooO0OO) {
                if (c3496oOO0O0o0.OooOO0 && c3496oOO0O0o1.OooOO0 && this.OooO0o0.OooOO0) {
                    return;
                }
                if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    C3243oO00oOO0 c3243oO00oOO5 = this.OooO0O0;
                    if (c3243oO00oOO5.OooOo0o == 0 && !c3243oO00oOO5.o000000()) {
                        C3496oOO0O0o0 c3496oOO0O0o2 = this.OooO0oo.OooOO0o.get(0);
                        C3496oOO0O0o0 c3496oOO0O0o3 = this.OooO.OooOO0o.get(0);
                        int i4 = c3496oOO0O0o2.OooO0oO;
                        C3496oOO0O0o0 c3496oOO0O0o4 = this.OooO0oo;
                        int i5 = i4 + c3496oOO0O0o4.OooO0o;
                        int i6 = c3496oOO0O0o3.OooO0oO + this.OooO.OooO0o;
                        c3496oOO0O0o4.OooO0o0(i5);
                        this.OooO.OooO0o0(i6);
                        this.OooO0o0.OooO0o0(i6 - i5);
                        return;
                    }
                }
                if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && this.OooO00o == 1 && this.OooO0oo.OooOO0o.size() > 0 && this.OooO.OooOO0o.size() > 0) {
                    C3496oOO0O0o0 c3496oOO0O0o5 = this.OooO0oo.OooOO0o.get(0);
                    int i7 = (this.OooO.OooOO0o.get(0).OooO0oO + this.OooO.OooO0o) - (c3496oOO0O0o5.OooO0oO + this.OooO0oo.OooO0o);
                    C3526oOO0oO0O c3526oOO0oO0O3 = this.OooO0o0;
                    int i8 = c3526oOO0oO0O3.OooOOO0;
                    if (i7 < i8) {
                        c3526oOO0oO0O3.OooO0o0(i7);
                    } else {
                        c3526oOO0oO0O3.OooO0o0(i8);
                    }
                }
                if (this.OooO0o0.OooOO0 && this.OooO0oo.OooOO0o.size() > 0 && this.OooO.OooOO0o.size() > 0) {
                    C3496oOO0O0o0 c3496oOO0O0o6 = this.OooO0oo.OooOO0o.get(0);
                    C3496oOO0O0o0 c3496oOO0O0o7 = this.OooO.OooOO0o.get(0);
                    int i9 = c3496oOO0O0o6.OooO0oO + this.OooO0oo.OooO0o;
                    int i10 = c3496oOO0O0o7.OooO0oO + this.OooO.OooO0o;
                    float fOooooo0 = this.OooO0O0.Oooooo0();
                    if (c3496oOO0O0o6 == c3496oOO0O0o7) {
                        i9 = c3496oOO0O0o6.OooO0oO;
                        i10 = c3496oOO0O0o7.OooO0oO;
                        fOooooo0 = 0.5f;
                    }
                    this.OooO0oo.OooO0o0((int) (i9 + 0.5f + (((i10 - i9) - this.OooO0o0.OooO0oO) * fOooooo0)));
                    this.OooO.OooO0o0(this.OooO0oo.OooO0oO + this.OooO0o0.OooO0oO);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03d9 A[PHI: r0
      0x03d9: PHI (r0v32 com.ninja.engine.ooOO00O0) = (r0v23 com.ninja.engine.ooOO00O0), (r0v47 com.ninja.engine.ooOO00O0) binds: [B:155:0x03d7, B:129:0x0332] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02dd, code lost:
    
        if (r10.OooO0O0.o00ooo() != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02df, code lost:
    
        r0 = r10.OooOO0O;
        r1 = r10.OooO0oo;
        r2 = r10.OooOO0o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0362, code lost:
    
        if (r10.OooO0O0.o00ooo() != false) goto L115;
     */
    @Override // com.ninja.engine.EI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void OooO0Oo() {
        C3243oO00oOO0 c3243oO00oOO0OoooOO0;
        C4502ooOO00O0 c4502ooOO00O0;
        EI ei;
        C3496oOO0O0o0 c3496oOO0O0o0;
        C3496oOO0O0o0 c3496oOO0O0o1;
        int iOooOo00;
        C3243oO00oOO0 c3243oO00oOO0OoooOO1;
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
        if (c3243oO00oOO0.OooO00o) {
            this.OooO0o0.OooO0o0(c3243oO00oOO0.OooOooO());
        }
        if (!this.OooO0o0.OooOO0) {
            this.OooO0Oo = this.OooO0O0.Ooooooo();
            if (this.OooO0O0.o00ooo()) {
                this.OooOO0o = new C2712o0OO0oO(this);
            }
            C3243oO00oOO0.OooO0O0 oooO0O0 = this.OooO0Oo;
            if (oooO0O0 != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                if (oooO0O0 == C3243oO00oOO0.OooO0O0.MATCH_PARENT && (c3243oO00oOO0OoooOO1 = this.OooO0O0.OoooOO0()) != null && c3243oO00oOO0OoooOO1.Ooooooo() == C3243oO00oOO0.OooO0O0.FIXED) {
                    int iOooOooO = (c3243oO00oOO0OoooOO1.OooOooO() - this.OooO0O0.OoooO0.OooO0oO()) - this.OooO0O0.OoooO.OooO0oO();
                    OooO0O0(this.OooO0oo, c3243oO00oOO0OoooOO1.OooO0o.OooO0oo, this.OooO0O0.OoooO0.OooO0oO());
                    OooO0O0(this.OooO, c3243oO00oOO0OoooOO1.OooO0o.OooO, -this.OooO0O0.OoooO.OooO0oO());
                    this.OooO0o0.OooO0o0(iOooOooO);
                    return;
                }
                if (this.OooO0Oo == C3243oO00oOO0.OooO0O0.FIXED) {
                    this.OooO0o0.OooO0o0(this.OooO0O0.OooOooO());
                }
            }
        } else if (this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_PARENT && (c3243oO00oOO0OoooOO0 = this.OooO0O0.OoooOO0()) != null && c3243oO00oOO0OoooOO0.Ooooooo() == C3243oO00oOO0.OooO0O0.FIXED) {
            OooO0O0(this.OooO0oo, c3243oO00oOO0OoooOO0.OooO0o.OooO0oo, this.OooO0O0.OoooO0.OooO0oO());
            OooO0O0(this.OooO, c3243oO00oOO0OoooOO0.OooO0o.OooO, -this.OooO0O0.OoooO.OooO0oO());
            return;
        }
        C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
        boolean z = c3526oOO0oO0O.OooOO0;
        if (z) {
            C3243oO00oOO0 c3243oO00oOO1 = this.OooO0O0;
            if (c3243oO00oOO1.OooO00o) {
                C3801oOo00ooO[] c3801oOo00ooOArr = c3243oO00oOO1.OoooOo0;
                C3801oOo00ooO c3801oOo00ooO = c3801oOo00ooOArr[2];
                C3801oOo00ooO c3801oOo00ooO2 = c3801oOo00ooO.OooO0o;
                if (c3801oOo00ooO2 != null && c3801oOo00ooOArr[3].OooO0o != null) {
                    if (c3243oO00oOO1.o000000()) {
                        this.OooO0oo.OooO0o = this.OooO0O0.OoooOo0[2].OooO0oO();
                        this.OooO.OooO0o = -this.OooO0O0.OoooOo0[3].OooO0oO();
                    } else {
                        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo = OooO0oo(this.OooO0O0.OoooOo0[2]);
                        if (c3496oOO0O0o0OooO0oo != null) {
                            OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO0oo, this.OooO0O0.OoooOo0[2].OooO0oO());
                        }
                        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo2 = OooO0oo(this.OooO0O0.OoooOo0[3]);
                        if (c3496oOO0O0o0OooO0oo2 != null) {
                            OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo2, -this.OooO0O0.OoooOo0[3].OooO0oO());
                        }
                        this.OooO0oo.OooO0O0 = true;
                        this.OooO.OooO0O0 = true;
                    }
                    if (!this.OooO0O0.o00ooo()) {
                        return;
                    }
                } else if (c3801oOo00ooO2 != null) {
                    C3496oOO0O0o0 c3496oOO0O0o0OooO0oo3 = OooO0oo(c3801oOo00ooO);
                    if (c3496oOO0O0o0OooO0oo3 == null) {
                        return;
                    }
                    OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO0oo3, this.OooO0O0.OoooOo0[2].OooO0oO());
                    OooO0O0(this.OooO, this.OooO0oo, this.OooO0o0.OooO0oO);
                    if (!this.OooO0O0.o00ooo()) {
                        return;
                    }
                } else {
                    C3801oOo00ooO c3801oOo00ooO3 = c3801oOo00ooOArr[3];
                    if (c3801oOo00ooO3.OooO0o == null) {
                        C3801oOo00ooO c3801oOo00ooO4 = c3801oOo00ooOArr[4];
                        if (c3801oOo00ooO4.OooO0o != null) {
                            C3496oOO0O0o0 c3496oOO0O0o0OooO0oo4 = OooO0oo(c3801oOo00ooO4);
                            if (c3496oOO0O0o0OooO0oo4 == null) {
                                return;
                            }
                            OooO0O0(this.OooOO0O, c3496oOO0O0o0OooO0oo4, 0);
                            OooO0O0(this.OooO0oo, this.OooOO0O, -this.OooO0O0.OooOo00());
                            c3496oOO0O0o0 = this.OooO;
                            c3496oOO0O0o1 = this.OooO0oo;
                            iOooOo00 = this.OooO0o0.OooO0oO;
                        } else {
                            if ((c3243oO00oOO1 instanceof InterfaceC4444ooO0OO0O) || c3243oO00oOO1.OoooOO0() == null || this.OooO0O0.OooOOo(C3801oOo00ooO.OooO00o.CENTER).OooO0o != null) {
                                return;
                            }
                            OooO0O0(this.OooO0oo, this.OooO0O0.OoooOO0().OooO0o.OooO0oo, this.OooO0O0.o00o0O());
                            OooO0O0(this.OooO, this.OooO0oo, this.OooO0o0.OooO0oO);
                            if (!this.OooO0O0.o00ooo()) {
                                return;
                            }
                        }
                        OooO0O0(c3496oOO0O0o0, c3496oOO0O0o1, iOooOo00);
                        return;
                    }
                    C3496oOO0O0o0 c3496oOO0O0o0OooO0oo5 = OooO0oo(c3801oOo00ooO3);
                    if (c3496oOO0O0o0OooO0oo5 != null) {
                        OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo5, -this.OooO0O0.OoooOo0[3].OooO0oO());
                        OooO0O0(this.OooO0oo, this.OooO, -this.OooO0o0.OooO0oO);
                    }
                    if (!this.OooO0O0.o00ooo()) {
                        return;
                    }
                }
                c3496oOO0O0o0 = this.OooOO0O;
                c3496oOO0O0o1 = this.OooO0oo;
                iOooOo00 = this.OooO0O0.OooOo00();
                OooO0O0(c3496oOO0O0o0, c3496oOO0O0o1, iOooOo00);
                return;
            }
        }
        if (z || this.OooO0Oo != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            c3526oOO0oO0O.OooO0O0(this);
        } else {
            C3243oO00oOO0 c3243oO00oOO2 = this.OooO0O0;
            int i = c3243oO00oOO2.OooOo;
            if (i == 2) {
                C3243oO00oOO0 c3243oO00oOO0OoooOO2 = c3243oO00oOO2.OoooOO0();
                if (c3243oO00oOO0OoooOO2 != null) {
                    ei = c3243oO00oOO0OoooOO2.OooO0o;
                    C3526oOO0oO0O c3526oOO0oO0O2 = ei.OooO0o0;
                    this.OooO0o0.OooOO0o.add(c3526oOO0oO0O2);
                    c3526oOO0oO0O2.OooOO0O.add(this.OooO0o0);
                    C3526oOO0oO0O c3526oOO0oO0O3 = this.OooO0o0;
                    c3526oOO0oO0O3.OooO0O0 = true;
                    c3526oOO0oO0O3.OooOO0O.add(this.OooO0oo);
                    this.OooO0o0.OooOO0O.add(this.OooO);
                }
            } else if (i == 3 && !c3243oO00oOO2.o000000()) {
                C3243oO00oOO0 c3243oO00oOO3 = this.OooO0O0;
                if (c3243oO00oOO3.OooOo0o != 3) {
                    ei = c3243oO00oOO3.OooO0o0;
                    C3526oOO0oO0O c3526oOO0oO0O4 = ei.OooO0o0;
                    this.OooO0o0.OooOO0o.add(c3526oOO0oO0O4);
                    c3526oOO0oO0O4.OooOO0O.add(this.OooO0o0);
                    C3526oOO0oO0O c3526oOO0oO0O5 = this.OooO0o0;
                    c3526oOO0oO0O5.OooO0O0 = true;
                    c3526oOO0oO0O5.OooOO0O.add(this.OooO0oo);
                    this.OooO0o0.OooOO0O.add(this.OooO);
                }
            }
        }
        C3243oO00oOO0 c3243oO00oOO4 = this.OooO0O0;
        C3801oOo00ooO[] c3801oOo00ooOArr2 = c3243oO00oOO4.OoooOo0;
        C3801oOo00ooO c3801oOo00ooO5 = c3801oOo00ooOArr2[2];
        C3801oOo00ooO c3801oOo00ooO6 = c3801oOo00ooO5.OooO0o;
        if (c3801oOo00ooO6 == null || c3801oOo00ooOArr2[3].OooO0o == null) {
            if (c3801oOo00ooO6 != null) {
                C3496oOO0O0o0 c3496oOO0O0o0OooO0oo6 = OooO0oo(c3801oOo00ooO5);
                if (c3496oOO0O0o0OooO0oo6 != null) {
                    OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO0oo6, this.OooO0O0.OoooOo0[2].OooO0oO());
                    OooO0OO(this.OooO, this.OooO0oo, 1, this.OooO0o0);
                    if (this.OooO0O0.o00ooo()) {
                        OooO0OO(this.OooOO0O, this.OooO0oo, 1, this.OooOO0o);
                    }
                    C3243oO00oOO0.OooO0O0 oooO0O1 = this.OooO0Oo;
                    C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                    if (oooO0O1 == oooO0O2 && this.OooO0O0.OooOoOO() > 0.0f) {
                        c4502ooOO00O0 = this.OooO0O0.OooO0o0;
                        if (c4502ooOO00O0.OooO0Oo == oooO0O2) {
                            c4502ooOO00O0.OooO0o0.OooOO0O.add(this.OooO0o0);
                            this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o0.OooO0o0);
                            this.OooO0o0.OooO00o = this;
                        }
                    }
                }
            } else {
                C3801oOo00ooO c3801oOo00ooO7 = c3801oOo00ooOArr2[3];
                if (c3801oOo00ooO7.OooO0o != null) {
                    C3496oOO0O0o0 c3496oOO0O0o0OooO0oo7 = OooO0oo(c3801oOo00ooO7);
                    if (c3496oOO0O0o0OooO0oo7 != null) {
                        OooO0O0(this.OooO, c3496oOO0O0o0OooO0oo7, -this.OooO0O0.OoooOo0[3].OooO0oO());
                        OooO0OO(this.OooO0oo, this.OooO, -1, this.OooO0o0);
                    }
                } else {
                    C3801oOo00ooO c3801oOo00ooO8 = c3801oOo00ooOArr2[4];
                    if (c3801oOo00ooO8.OooO0o != null) {
                        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo8 = OooO0oo(c3801oOo00ooO8);
                        if (c3496oOO0O0o0OooO0oo8 != null) {
                            OooO0O0(this.OooOO0O, c3496oOO0O0o0OooO0oo8, 0);
                            OooO0OO(this.OooO0oo, this.OooOO0O, -1, this.OooOO0o);
                            C3496oOO0O0o0 c3496oOO0O0o2 = this.OooO;
                            C3496oOO0O0o0 c3496oOO0O0o3 = this.OooO0oo;
                            C3526oOO0oO0O c3526oOO0oO0O6 = this.OooO0o0;
                            OooO0OO(c3496oOO0O0o2, c3496oOO0O0o3, 1, c3526oOO0oO0O6);
                        }
                    } else if (!(c3243oO00oOO4 instanceof InterfaceC4444ooO0OO0O) && c3243oO00oOO4.OoooOO0() != null) {
                        OooO0O0(this.OooO0oo, this.OooO0O0.OoooOO0().OooO0o.OooO0oo, this.OooO0O0.o00o0O());
                        OooO0OO(this.OooO, this.OooO0oo, 1, this.OooO0o0);
                        if (this.OooO0O0.o00ooo()) {
                            OooO0OO(this.OooOO0O, this.OooO0oo, 1, this.OooOO0o);
                        }
                        C3243oO00oOO0.OooO0O0 oooO0O3 = this.OooO0Oo;
                        C3243oO00oOO0.OooO0O0 oooO0O4 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                        if (oooO0O3 == oooO0O4 && this.OooO0O0.OooOoOO() > 0.0f) {
                            c4502ooOO00O0 = this.OooO0O0.OooO0o0;
                            if (c4502ooOO00O0.OooO0Oo == oooO0O4) {
                                c4502ooOO00O0.OooO0o0.OooOO0O.add(this.OooO0o0);
                                this.OooO0o0.OooOO0o.add(this.OooO0O0.OooO0o0.OooO0o0);
                                this.OooO0o0.OooO00o = this;
                            }
                        }
                    }
                }
            }
        } else if (c3243oO00oOO4.o000000()) {
            this.OooO0oo.OooO0o = this.OooO0O0.OoooOo0[2].OooO0oO();
            this.OooO.OooO0o = -this.OooO0O0.OoooOo0[3].OooO0oO();
        } else {
            C3496oOO0O0o0 c3496oOO0O0o0OooO0oo9 = OooO0oo(this.OooO0O0.OoooOo0[2]);
            C3496oOO0O0o0 c3496oOO0O0o0OooO0oo10 = OooO0oo(this.OooO0O0.OoooOo0[3]);
            if (c3496oOO0O0o0OooO0oo9 != null) {
                c3496oOO0O0o0OooO0oo9.OooO0O0(this);
            }
            if (c3496oOO0O0o0OooO0oo10 != null) {
                c3496oOO0O0o0OooO0oo10.OooO0O0(this);
            }
            this.OooOO0 = EI.OooO0O0.CENTER;
        }
        if (this.OooO0o0.OooOO0o.size() == 0) {
            this.OooO0o0.OooO0OO = true;
        }
    }

    @Override // com.ninja.engine.EI
    public void OooO0o() {
        this.OooO0OO = null;
        this.OooO0oo.OooO0OO();
        this.OooO.OooO0OO();
        this.OooOO0O.OooO0OO();
        this.OooO0o0.OooO0OO();
        this.OooO0oO = false;
    }

    @Override // com.ninja.engine.EI
    public void OooO0o0() {
        C3496oOO0O0o0 c3496oOO0O0o0 = this.OooO0oo;
        if (c3496oOO0O0o0.OooOO0) {
            this.OooO0O0.o000oo00(c3496oOO0O0o0.OooO0oO);
        }
    }

    @Override // com.ninja.engine.EI
    public void OooOOO() {
        this.OooO0oO = false;
        this.OooO0oo.OooO0OO();
        this.OooO0oo.OooOO0 = false;
        this.OooO.OooO0OO();
        this.OooO.OooOO0 = false;
        this.OooOO0O.OooO0OO();
        this.OooOO0O.OooOO0 = false;
        this.OooO0o0.OooOO0 = false;
    }

    @Override // com.ninja.engine.EI
    public boolean OooOOOo() {
        return this.OooO0Oo != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT || this.OooO0O0.OooOo == 0;
    }

    public String toString() {
        return "VerticalRun " + this.OooO0O0.OooOoO0();
    }
}
