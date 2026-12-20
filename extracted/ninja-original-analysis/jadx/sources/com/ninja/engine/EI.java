package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public abstract class EI implements oOO0O0OO {
    public int OooO00o;
    public C3243oO00oOO0 OooO0O0;
    public C0504Cn OooO0OO;
    public C3243oO00oOO0.OooO0O0 OooO0Oo;
    public C3526oOO0oO0O OooO0o0 = new C3526oOO0oO0O(this);
    public int OooO0o = 0;
    public boolean OooO0oO = false;
    public C3496oOO0O0o0 OooO0oo = new C3496oOO0O0o0(this);
    public C3496oOO0O0o0 OooO = new C3496oOO0O0o0(this);
    public OooO0O0 OooOO0 = OooO0O0.NONE;

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C3801oOo00ooO.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C3801oOo00ooO.OooO00o.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum OooO0O0 {
        NONE,
        START,
        END,
        CENTER
    }

    public EI(C3243oO00oOO0 c3243oO00oOO0) {
        this.OooO0O0 = c3243oO00oOO0;
    }

    public final C3496oOO0O0o0 OooO(C3801oOo00ooO c3801oOo00ooO, int i) {
        C3801oOo00ooO c3801oOo00ooO2 = c3801oOo00ooO.OooO0o;
        if (c3801oOo00ooO2 == null) {
            return null;
        }
        C3243oO00oOO0 c3243oO00oOO0 = c3801oOo00ooO2.OooO0Oo;
        EI ei = i == 0 ? c3243oO00oOO0.OooO0o0 : c3243oO00oOO0.OooO0o;
        int i2 = OooO00o.OooO00o[c3801oOo00ooO2.OooO0o0.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return ei.OooO;
        }
        return ei.OooO0oo;
    }

    public final void OooO0O0(C3496oOO0O0o0 c3496oOO0O0o0, C3496oOO0O0o0 c3496oOO0O0o1, int i) {
        c3496oOO0O0o0.OooOO0o.add(c3496oOO0O0o1);
        c3496oOO0O0o0.OooO0o = i;
        c3496oOO0O0o1.OooOO0O.add(c3496oOO0O0o0);
    }

    public final void OooO0OO(C3496oOO0O0o0 c3496oOO0O0o0, C3496oOO0O0o0 c3496oOO0O0o1, int i, C3526oOO0oO0O c3526oOO0oO0O) {
        c3496oOO0O0o0.OooOO0o.add(c3496oOO0O0o1);
        c3496oOO0O0o0.OooOO0o.add(this.OooO0o0);
        c3496oOO0O0o0.OooO0oo = i;
        c3496oOO0O0o0.OooO = c3526oOO0oO0O;
        c3496oOO0O0o1.OooOO0O.add(c3496oOO0O0o0);
        c3526oOO0oO0O.OooOO0O.add(c3496oOO0O0o0);
    }

    public abstract void OooO0Oo();

    public abstract void OooO0o();

    public abstract void OooO0o0();

    public final int OooO0oO(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
            int i3 = c3243oO00oOO0.OooOoOO;
            iMax = Math.max(c3243oO00oOO0.OooOoO, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            C3243oO00oOO0 c3243oO00oOO1 = this.OooO0O0;
            int i4 = c3243oO00oOO1.OooOooO;
            iMax = Math.max(c3243oO00oOO1.OooOoo, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public final C3496oOO0O0o0 OooO0oo(C3801oOo00ooO c3801oOo00ooO) {
        EI ei;
        EI ei2;
        C3801oOo00ooO c3801oOo00ooO2 = c3801oOo00ooO.OooO0o;
        if (c3801oOo00ooO2 == null) {
            return null;
        }
        C3243oO00oOO0 c3243oO00oOO0 = c3801oOo00ooO2.OooO0Oo;
        int i = OooO00o.OooO00o[c3801oOo00ooO2.OooO0o0.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ei2 = c3243oO00oOO0.OooO0o0;
            } else if (i == 3) {
                ei = c3243oO00oOO0.OooO0o;
            } else {
                if (i == 4) {
                    return c3243oO00oOO0.OooO0o.OooOO0O;
                }
                if (i != 5) {
                    return null;
                }
                ei2 = c3243oO00oOO0.OooO0o;
            }
            return ei2.OooO;
        }
        ei = c3243oO00oOO0.OooO0o0;
        return ei.OooO0oo;
    }

    public long OooOO0() {
        C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
        if (c3526oOO0oO0O.OooOO0) {
            return c3526oOO0oO0O.OooO0oO;
        }
        return 0L;
    }

    public boolean OooOO0O() {
        int size = this.OooO0oo.OooOO0o.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.OooO0oo.OooOO0o.get(i2).OooO0Oo != this) {
                i++;
            }
        }
        int size2 = this.OooO.OooOO0o.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (this.OooO.OooOO0o.get(i3).OooO0Oo != this) {
                i++;
            }
        }
        return i >= 2;
    }

    public boolean OooOO0o() {
        return this.OooO0o0.OooOO0;
    }

    public abstract void OooOOO();

    public boolean OooOOO0() {
        return this.OooO0oO;
    }

    public final void OooOOOO(int i, int i2) {
        C3526oOO0oO0O c3526oOO0oO0O;
        int iOooO0oO;
        int i3 = this.OooO00o;
        if (i3 == 0) {
            c3526oOO0oO0O = this.OooO0o0;
            iOooO0oO = OooO0oO(i2, i);
        } else if (i3 == 1) {
            int iOooO0oO2 = OooO0oO(this.OooO0o0.OooOOO0, i);
            c3526oOO0oO0O = this.OooO0o0;
            iOooO0oO = Math.min(iOooO0oO2, i2);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
                EI ei = c3243oO00oOO0.OooO0o0;
                C3243oO00oOO0.OooO0O0 oooO0O0 = ei.OooO0Oo;
                C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0 == oooO0O1 && ei.OooO00o == 3) {
                    C1268aG c1268aG = c3243oO00oOO0.OooO0o;
                    if (c1268aG.OooO0Oo == oooO0O1 && c1268aG.OooO00o == 3) {
                        return;
                    }
                }
                if (i == 0) {
                    ei = c3243oO00oOO0.OooO0o;
                }
                if (ei.OooO0o0.OooOO0) {
                    float fOooOoOO = c3243oO00oOO0.OooOoOO();
                    this.OooO0o0.OooO0o0(i == 1 ? (int) ((ei.OooO0o0.OooO0oO / fOooOoOO) + 0.5f) : (int) ((fOooOoOO * ei.OooO0o0.OooO0oO) + 0.5f));
                    return;
                }
                return;
            }
            C3243oO00oOO0 c3243oO00oOO0OoooOO0 = this.OooO0O0.OoooOO0();
            if (c3243oO00oOO0OoooOO0 == null) {
                return;
            }
            C3526oOO0oO0O c3526oOO0oO0O2 = (i == 0 ? c3243oO00oOO0OoooOO0.OooO0o0 : c3243oO00oOO0OoooOO0.OooO0o).OooO0o0;
            if (!c3526oOO0oO0O2.OooOO0) {
                return;
            }
            C3243oO00oOO0 c3243oO00oOO1 = this.OooO0O0;
            i2 = (int) ((c3526oOO0oO0O2.OooO0oO * (i == 0 ? c3243oO00oOO1.OooOoo0 : c3243oO00oOO1.OooOooo)) + 0.5f);
            c3526oOO0oO0O = this.OooO0o0;
            iOooO0oO = OooO0oO(i2, i);
        }
        c3526oOO0oO0O.OooO0o0(iOooO0oO);
    }

    public abstract boolean OooOOOo();

    public void OooOOo0(oOO0O0OO ooo0o0oo, C3801oOo00ooO c3801oOo00ooO, C3801oOo00ooO c3801oOo00ooO2, int i) {
        C3496oOO0O0o0 c3496oOO0O0o0;
        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo = OooO0oo(c3801oOo00ooO);
        C3496oOO0O0o0 c3496oOO0O0o0OooO0oo2 = OooO0oo(c3801oOo00ooO2);
        if (c3496oOO0O0o0OooO0oo.OooOO0 && c3496oOO0O0o0OooO0oo2.OooOO0) {
            int iOooO0oO = c3496oOO0O0o0OooO0oo.OooO0oO + c3801oOo00ooO.OooO0oO();
            int iOooO0oO2 = c3496oOO0O0o0OooO0oo2.OooO0oO - c3801oOo00ooO2.OooO0oO();
            int i2 = iOooO0oO2 - iOooO0oO;
            if (!this.OooO0o0.OooOO0 && this.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                OooOOOO(i, i2);
            }
            C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
            if (c3526oOO0oO0O.OooOO0) {
                if (c3526oOO0oO0O.OooO0oO == i2) {
                    this.OooO0oo.OooO0o0(iOooO0oO);
                    c3496oOO0O0o0 = this.OooO;
                } else {
                    C3243oO00oOO0 c3243oO00oOO0 = this.OooO0O0;
                    float fOooOooo = i == 0 ? c3243oO00oOO0.OooOooo() : c3243oO00oOO0.Oooooo0();
                    if (c3496oOO0O0o0OooO0oo == c3496oOO0O0o0OooO0oo2) {
                        iOooO0oO = c3496oOO0O0o0OooO0oo.OooO0oO;
                        iOooO0oO2 = c3496oOO0O0o0OooO0oo2.OooO0oO;
                        fOooOooo = 0.5f;
                    }
                    this.OooO0oo.OooO0o0((int) (iOooO0oO + 0.5f + (((iOooO0oO2 - iOooO0oO) - this.OooO0o0.OooO0oO) * fOooOooo)));
                    c3496oOO0O0o0 = this.OooO;
                    iOooO0oO2 = this.OooO0oo.OooO0oO + this.OooO0o0.OooO0oO;
                }
                c3496oOO0O0o0.OooO0o0(iOooO0oO2);
            }
        }
    }

    public long OooOo00(int i) {
        int i2;
        C3526oOO0oO0O c3526oOO0oO0O = this.OooO0o0;
        if (!c3526oOO0oO0O.OooOO0) {
            return 0L;
        }
        long j = c3526oOO0oO0O.OooO0oO;
        if (OooOO0O()) {
            i2 = this.OooO0oo.OooO0o - this.OooO.OooO0o;
        } else {
            if (i != 0) {
                return j - ((long) this.OooO.OooO0o);
            }
            i2 = this.OooO0oo.OooO0o;
        }
        return j + ((long) i2);
    }

    @Override // com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
    }

    public void OooOOo(oOO0O0OO ooo0o0oo) {
    }

    public void OooOOoo(oOO0O0OO ooo0o0oo) {
    }
}
