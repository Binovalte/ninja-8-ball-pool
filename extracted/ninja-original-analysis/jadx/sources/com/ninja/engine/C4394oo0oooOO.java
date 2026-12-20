package com.ninja.engine;

import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oo0oooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4394oo0oooOO extends C3243oO00oOO0 {
    public static final int o000OOoO = 0;
    public static final int o000Oo = 2;
    public static final int o000Oo00 = 1;
    public static final int o000Oo0O = 0;
    public static final int o000Oo0o = 1;
    public static final int o000OoOO = -1;
    public boolean o000OOo0;
    public float o000O0oO = -1.0f;
    public int o000O0oo = -1;
    public int o000O = -1;
    public boolean o000OO00 = true;
    public C3801oOo00ooO o0OoO0o = this.OoooO0;
    public int o000OO0o = 0;
    public int o000OOO = 0;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oooOO$OooO00o */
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
                OooO00o[C3801oOo00ooO.OooO00o.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[C3801oOo00ooO.OooO00o.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C4394oo0oooOO() {
        this.OoooOoO.clear();
        this.OoooOoO.add(this.o0OoO0o);
        int length = this.OoooOo0.length;
        for (int i = 0; i < length; i++) {
            this.OoooOo0[i] = this.o0OoO0o;
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        C3242oO00oOO c3242oO00oOO = (C3242oO00oOO) OoooOO0();
        if (c3242oO00oOO == null) {
            return;
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.LEFT);
        C3801oOo00ooO c3801oOo00ooOOooOOo2 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.RIGHT);
        C3243oO00oOO0 c3243oO00oOO0 = this.Ooooo0o;
        boolean z2 = c3243oO00oOO0 != null && c3243oO00oOO0.Ooooo00[0] == C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        if (this.o000OO0o == 0) {
            c3801oOo00ooOOooOOo = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.TOP);
            c3801oOo00ooOOooOOo2 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM);
            C3243oO00oOO0 c3243oO00oOO1 = this.Ooooo0o;
            z2 = c3243oO00oOO1 != null && c3243oO00oOO1.Ooooo00[1] == C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        }
        if (this.o000OOo0 && this.o0OoO0o.OooOOOO()) {
            C1371bu c1371buOooOOoo = c2635o0O0OOo0.OooOOoo(this.o0OoO0o);
            c2635o0O0OOo0.OooO0o(c1371buOooOOoo, this.o0OoO0o.OooO0o());
            if (this.o000O0oo != -1) {
                if (z2) {
                    c2635o0O0OOo0.OooO0oo(c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo2), c1371buOooOOoo, 0, 5);
                }
            } else if (this.o000O != -1 && z2) {
                C1371bu c1371buOooOOoo2 = c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo2);
                c2635o0O0OOo0.OooO0oo(c1371buOooOOoo, c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo), 0, 5);
                c2635o0O0OOo0.OooO0oo(c1371buOooOOoo2, c1371buOooOOoo, 0, 5);
            }
            this.o000OOo0 = false;
            return;
        }
        if (this.o000O0oo != -1) {
            C1371bu c1371buOooOOoo3 = c2635o0O0OOo0.OooOOoo(this.o0OoO0o);
            c2635o0O0OOo0.OooO0o0(c1371buOooOOoo3, c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo), this.o000O0oo, 8);
            if (z2) {
                c2635o0O0OOo0.OooO0oo(c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo2), c1371buOooOOoo3, 0, 5);
                return;
            }
            return;
        }
        if (this.o000O == -1) {
            if (this.o000O0oO != -1.0f) {
                c2635o0O0OOo0.OooO0Oo(C2635o0O0OOo0.OooOo0(c2635o0O0OOo0, c2635o0O0OOo0.OooOOoo(this.o0OoO0o), c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo2), this.o000O0oO));
                return;
            }
            return;
        }
        C1371bu c1371buOooOOoo4 = c2635o0O0OOo0.OooOOoo(this.o0OoO0o);
        C1371bu c1371buOooOOoo5 = c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo2);
        c2635o0O0OOo0.OooO0o0(c1371buOooOOoo4, c1371buOooOOoo5, -this.o000O, 8);
        if (z2) {
            c2635o0O0OOo0.OooO0oo(c1371buOooOOoo4, c2635o0O0OOo0.OooOOoo(c3801oOo00ooOOooOOo), 0, 5);
            c2635o0O0OOo0.OooO0oo(c1371buOooOOoo5, c1371buOooOOoo4, 0, 5);
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean OooO0oo() {
        return true;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooOOO(C3243oO00oOO0 c3243oO00oOO0, HashMap<C3243oO00oOO0, C3243oO00oOO0> map) {
        super.OooOOO(c3243oO00oOO0, map);
        C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
        this.o000O0oO = c4394oo0oooOO.o000O0oO;
        this.o000O0oo = c4394oo0oooOO.o000O0oo;
        this.o000O = c4394oo0oooOO.o000O;
        this.o000OO00 = c4394oo0oooOO.o000OO00;
        o00O00Oo(c4394oo0oooOO.o000OO0o);
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public C3801oOo00ooO OooOOo(C3801oOo00ooO.OooO00o oooO00o) {
        int i = OooO00o.OooO00o[oooO00o.ordinal()];
        if (i == 1 || i == 2) {
            if (this.o000OO0o == 1) {
                return this.o0OoO0o;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.o000OO0o == 0) {
            return this.o0OoO0o;
        }
        return null;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public String OooooOo() {
        return "Guideline";
    }

    public void o00() {
        int iO00Ooo = o00Ooo();
        if (this.o000OO0o == 0) {
            iO00Ooo = o00o0O();
        }
        o00O000o(iO00Ooo);
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean o00000() {
        return this.o000OOo0;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean o00000O0() {
        return this.o000OOo0;
    }

    public void o000oo() {
        if (this.o000O0oo != -1) {
            o0O0ooO();
        } else if (this.o000O0oO != -1.0f) {
            o00O0000();
        } else if (this.o000O != -1) {
            o00();
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void o000oo0o(C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        if (OoooOO0() == null) {
            return;
        }
        int iOooo0o = c2635o0O0OOo0.Oooo0o(this.o0OoO0o);
        if (this.o000OO0o == 1) {
            o000oOoo(iOooo0o);
            o000oo00(0);
            o000O0O0(OoooOO0().OooOooO());
            o000o0o(0);
            return;
        }
        o000oOoo(0);
        o000oo00(iOooo0o);
        o000o0o(OoooOO0().o00O0O());
        o000O0O0(0);
    }

    public int o000ooO() {
        return this.o000OOO;
    }

    public C3801oOo00ooO o000ooO0() {
        return this.o0OoO0o;
    }

    public int o000ooOO() {
        return this.o000OO0o;
    }

    public int o000ooo() {
        if (this.o000O0oO != -1.0f) {
            return 0;
        }
        if (this.o000O0oo != -1) {
            return 1;
        }
        return this.o000O != -1 ? 2 : -1;
    }

    public int o000ooo0() {
        return this.o000O0oo;
    }

    public int o000oooO() {
        return this.o000O;
    }

    public float o000oooo() {
        return this.o000O0oO;
    }

    public void o00O00(int i) {
        if (i > -1) {
            this.o000O0oO = -1.0f;
            this.o000O0oo = -1;
            this.o000O = i;
        }
    }

    public void o00O000(int i) {
        this.o0OoO0o.OooOoOO(i);
        this.o000OOo0 = true;
    }

    public void o00O0000() {
        int iO00O0O = OoooOO0().o00O0O() - o00Ooo();
        if (this.o000OO0o == 0) {
            iO00O0O = OoooOO0().OooOooO() - o00o0O();
        }
        o00O00(iO00O0O);
    }

    public void o00O000o(int i) {
        if (i > -1) {
            this.o000O0oO = -1.0f;
            this.o000O0oo = i;
            this.o000O = -1;
        }
    }

    public void o00O00O(float f) {
        if (f > -1.0f) {
            this.o000O0oO = f;
            this.o000O0oo = -1;
            this.o000O = -1;
        }
    }

    public void o00O00OO(int i) {
        this.o000OOO = i;
    }

    public void o00O00Oo(int i) {
        if (this.o000OO0o == i) {
            return;
        }
        this.o000OO0o = i;
        this.OoooOoO.clear();
        this.o0OoO0o = this.o000OO0o == 1 ? this.OoooO00 : this.OoooO0;
        this.OoooOoO.add(this.o0OoO0o);
        int length = this.OoooOo0.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.OoooOo0[i2] = this.o0OoO0o;
        }
    }

    public boolean o00oOoo() {
        return this.o000O0oO != -1.0f && this.o000O0oo == -1 && this.o000O == -1;
    }

    public void o0O0ooO() {
        float fO00Ooo = o00Ooo() / OoooOO0().o00O0O();
        if (this.o000OO0o == 0) {
            fO00Ooo = o00o0O() / OoooOO0().OooOooO();
        }
        o00O00O(fO00Ooo);
    }

    public void oOO00O(int i) {
        o00O00O(i / 100.0f);
    }
}
