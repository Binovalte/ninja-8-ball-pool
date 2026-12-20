package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2927o0o0OOOO {
    public int OooO;
    public C3243oO00oOO0 OooO00o;
    public C3243oO00oOO0 OooO0O0;
    public C3243oO00oOO0 OooO0OO;
    public C3243oO00oOO0 OooO0Oo;
    public C3243oO00oOO0 OooO0o;
    public C3243oO00oOO0 OooO0o0;
    public C3243oO00oOO0 OooO0oO;
    public ArrayList<C3243oO00oOO0> OooO0oo;
    public int OooOO0;
    public float OooOO0O = 0.0f;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;
    public boolean OooOOOO;
    public int OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;
    public boolean OooOOoo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;

    public C2927o0o0OOOO(C3243oO00oOO0 c3243oO00oOO0, int i, boolean z) {
        this.OooO00o = c3243oO00oOO0;
        this.OooOOOo = i;
        this.OooOOo0 = z;
    }

    public static boolean OooOO0O(C3243oO00oOO0 c3243oO00oOO0, int i) {
        int i2;
        return c3243oO00oOO0.ooOO() != 8 && c3243oO00oOO0.Ooooo00[i] == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ((i2 = c3243oO00oOO0.OooOoO0[i]) == 0 || i2 == 3);
    }

    public C3243oO00oOO0 OooO() {
        return this.OooO0Oo;
    }

    public void OooO00o() {
        if (!this.OooOo0O) {
            OooO0O0();
        }
        this.OooOo0O = true;
    }

    public final void OooO0O0() {
        int i = this.OooOOOo * 2;
        C3243oO00oOO0 c3243oO00oOO0 = this.OooO00o;
        this.OooOOOO = true;
        C3243oO00oOO0 c3243oO00oOO1 = c3243oO00oOO0;
        boolean z = false;
        while (!z) {
            this.OooO++;
            C3243oO00oOO0[] c3243oO00oOO0Arr = c3243oO00oOO0.o0000;
            int i2 = this.OooOOOo;
            C3243oO00oOO0 c3243oO00oOO2 = null;
            c3243oO00oOO0Arr[i2] = null;
            c3243oO00oOO0.o00000oo[i2] = null;
            if (c3243oO00oOO0.ooOO() != 8) {
                this.OooOO0o++;
                C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = c3243oO00oOO0.OooOoO(this.OooOOOo);
                C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                if (oooO0O0OooOoO != oooO0O0) {
                    this.OooOOO0 += c3243oO00oOO0.Oooo0o(this.OooOOOo);
                }
                int iOooO0oO = this.OooOOO0 + c3243oO00oOO0.OoooOo0[i].OooO0oO();
                this.OooOOO0 = iOooO0oO;
                int i3 = i + 1;
                this.OooOOO0 = iOooO0oO + c3243oO00oOO0.OoooOo0[i3].OooO0oO();
                int iOooO0oO2 = this.OooOOO + c3243oO00oOO0.OoooOo0[i].OooO0oO();
                this.OooOOO = iOooO0oO2;
                this.OooOOO = iOooO0oO2 + c3243oO00oOO0.OoooOo0[i3].OooO0oO();
                if (this.OooO0O0 == null) {
                    this.OooO0O0 = c3243oO00oOO0;
                }
                this.OooO0Oo = c3243oO00oOO0;
                C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3243oO00oOO0.Ooooo00;
                int i4 = this.OooOOOo;
                if (oooO0O0Arr[i4] == oooO0O0) {
                    int i5 = c3243oO00oOO0.OooOoO0[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.OooOO0++;
                        float f = c3243oO00oOO0.o00000oO[i4];
                        if (f > 0.0f) {
                            this.OooOO0O += f;
                        }
                        if (OooOO0O(c3243oO00oOO0, i4)) {
                            if (f < 0.0f) {
                                this.OooOOo = true;
                            } else {
                                this.OooOOoo = true;
                            }
                            if (this.OooO0oo == null) {
                                this.OooO0oo = new ArrayList<>();
                            }
                            this.OooO0oo.add(c3243oO00oOO0);
                        }
                        if (this.OooO0o == null) {
                            this.OooO0o = c3243oO00oOO0;
                        }
                        C3243oO00oOO0 c3243oO00oOO3 = this.OooO0oO;
                        if (c3243oO00oOO3 != null) {
                            c3243oO00oOO3.o00000oo[this.OooOOOo] = c3243oO00oOO0;
                        }
                        this.OooO0oO = c3243oO00oOO0;
                    }
                    if (this.OooOOOo != 0 ? !(c3243oO00oOO0.OooOo == 0 && c3243oO00oOO0.OooOoo == 0 && c3243oO00oOO0.OooOooO == 0) : !(c3243oO00oOO0.OooOo0o == 0 && c3243oO00oOO0.OooOoO == 0 && c3243oO00oOO0.OooOoOO == 0)) {
                        this.OooOOOO = false;
                    }
                    if (c3243oO00oOO0.OooooOo != 0.0f) {
                        this.OooOOOO = false;
                        this.OooOo0 = true;
                    }
                }
            }
            if (c3243oO00oOO1 != c3243oO00oOO0) {
                c3243oO00oOO1.o0000[this.OooOOOo] = c3243oO00oOO0;
            }
            C3801oOo00ooO c3801oOo00ooO = c3243oO00oOO0.OoooOo0[i + 1].OooO0o;
            if (c3801oOo00ooO != null) {
                C3243oO00oOO0 c3243oO00oOO4 = c3801oOo00ooO.OooO0Oo;
                C3801oOo00ooO c3801oOo00ooO2 = c3243oO00oOO4.OoooOo0[i].OooO0o;
                if (c3801oOo00ooO2 != null && c3801oOo00ooO2.OooO0Oo == c3243oO00oOO0) {
                    c3243oO00oOO2 = c3243oO00oOO4;
                }
            }
            if (c3243oO00oOO2 == null) {
                c3243oO00oOO2 = c3243oO00oOO0;
                z = true;
            }
            c3243oO00oOO1 = c3243oO00oOO0;
            c3243oO00oOO0 = c3243oO00oOO2;
        }
        C3243oO00oOO0 c3243oO00oOO5 = this.OooO0O0;
        if (c3243oO00oOO5 != null) {
            this.OooOOO0 -= c3243oO00oOO5.OoooOo0[i].OooO0oO();
        }
        C3243oO00oOO0 c3243oO00oOO6 = this.OooO0Oo;
        if (c3243oO00oOO6 != null) {
            this.OooOOO0 -= c3243oO00oOO6.OoooOo0[i + 1].OooO0oO();
        }
        this.OooO0OO = c3243oO00oOO0;
        if (this.OooOOOo == 0 && this.OooOOo0) {
            this.OooO0o0 = c3243oO00oOO0;
        } else {
            this.OooO0o0 = this.OooO00o;
        }
        this.OooOo00 = this.OooOOoo && this.OooOOo;
    }

    public C3243oO00oOO0 OooO0OO() {
        return this.OooO00o;
    }

    public C3243oO00oOO0 OooO0Oo() {
        return this.OooO0o;
    }

    public C3243oO00oOO0 OooO0o() {
        return this.OooO0o0;
    }

    public C3243oO00oOO0 OooO0o0() {
        return this.OooO0O0;
    }

    public C3243oO00oOO0 OooO0oO() {
        return this.OooO0OO;
    }

    public C3243oO00oOO0 OooO0oo() {
        return this.OooO0oO;
    }

    public float OooOO0() {
        return this.OooOO0O;
    }
}
