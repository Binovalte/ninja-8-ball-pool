package com.ninja.engine;

import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2673o0O0oOoo extends C4447ooO0OOO0 {
    public static final int o000OOO = 0;
    public static final int o000OOo0 = 1;
    public static final int o000OOoO = 2;
    public static final int o000Oo00 = 3;
    public static final boolean o000Oo0O = true;
    public static final boolean o000Oo0o = false;
    public int o000O = 0;
    public boolean o000OO00 = true;
    public int o0OoO0o = 0;
    public boolean o000OO0o = false;

    public C2673o0O0oOoo() {
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        C3801oOo00ooO[] c3801oOo00ooOArr;
        boolean z2;
        C1371bu c1371bu;
        C3801oOo00ooO c3801oOo00ooO;
        int i;
        int i2;
        int i3;
        C1371bu c1371bu2;
        int i4;
        C3801oOo00ooO[] c3801oOo00ooOArr2 = this.OoooOo0;
        c3801oOo00ooOArr2[0] = this.OoooO00;
        c3801oOo00ooOArr2[2] = this.OoooO0;
        c3801oOo00ooOArr2[1] = this.OoooO0O;
        c3801oOo00ooOArr2[3] = this.OoooO;
        int i5 = 0;
        while (true) {
            c3801oOo00ooOArr = this.OoooOo0;
            if (i5 >= c3801oOo00ooOArr.length) {
                break;
            }
            C3801oOo00ooO c3801oOo00ooO2 = c3801oOo00ooOArr[i5];
            c3801oOo00ooO2.OooO = c2635o0O0OOo0.OooOOoo(c3801oOo00ooO2);
            i5++;
        }
        int i6 = this.o000O;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        C3801oOo00ooO c3801oOo00ooO3 = c3801oOo00ooOArr[i6];
        if (!this.o000OO0o) {
            o000ooO();
        }
        if (this.o000OO0o) {
            this.o000OO0o = false;
            int i7 = this.o000O;
            if (i7 == 0 || i7 == 1) {
                c2635o0O0OOo0.OooO0o(this.OoooO00.OooO, this.Oooooo);
                c1371bu2 = this.OoooO0O.OooO;
                i4 = this.Oooooo;
            } else {
                if (i7 != 2 && i7 != 3) {
                    return;
                }
                c2635o0O0OOo0.OooO0o(this.OoooO0.OooO, this.OoooooO);
                c1371bu2 = this.OoooO.OooO;
                i4 = this.OoooooO;
            }
            c2635o0O0OOo0.OooO0o(c1371bu2, i4);
            return;
        }
        int i8 = 0;
        while (true) {
            if (i8 >= this.o000O0oo) {
                z2 = false;
                break;
            }
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i8];
            if ((this.o000OO00 || c3243oO00oOO0.OooO0oo()) && ((((i2 = this.o000O) == 0 || i2 == 1) && c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && c3243oO00oOO0.OoooO00.OooO0o != null && c3243oO00oOO0.OoooO0O.OooO0o != null) || (((i3 = this.o000O) == 2 || i3 == 3) && c3243oO00oOO0.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && c3243oO00oOO0.OoooO0.OooO0o != null && c3243oO00oOO0.OoooO.OooO0o != null))) {
                z2 = true;
                break;
            }
            i8++;
        }
        boolean z3 = this.OoooO00.OooOOO0() || this.OoooO0O.OooOOO0();
        boolean z4 = this.OoooO0.OooOOO0() || this.OoooO.OooOOO0();
        int i9 = !(!z2 && (((i = this.o000O) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i10 = 0; i10 < this.o000O0oo; i10++) {
            C3243oO00oOO0 c3243oO00oOO1 = this.o000O0oO[i10];
            if (this.o000OO00 || c3243oO00oOO1.OooO0oo()) {
                C1371bu c1371buOooOOoo = c2635o0O0OOo0.OooOOoo(c3243oO00oOO1.OoooOo0[this.o000O]);
                C3801oOo00ooO[] c3801oOo00ooOArr3 = c3243oO00oOO1.OoooOo0;
                int i11 = this.o000O;
                C3801oOo00ooO c3801oOo00ooO4 = c3801oOo00ooOArr3[i11];
                c3801oOo00ooO4.OooO = c1371buOooOOoo;
                C3801oOo00ooO c3801oOo00ooO5 = c3801oOo00ooO4.OooO0o;
                int i12 = (c3801oOo00ooO5 == null || c3801oOo00ooO5.OooO0Oo != this) ? 0 : c3801oOo00ooO4.OooO0oO;
                if (i11 == 0 || i11 == 2) {
                    c2635o0O0OOo0.OooO(c3801oOo00ooO3.OooO, c1371buOooOOoo, this.o0OoO0o - i12, z2);
                } else {
                    c2635o0O0OOo0.OooO0oO(c3801oOo00ooO3.OooO, c1371buOooOOoo, this.o0OoO0o + i12, z2);
                }
                c2635o0O0OOo0.OooO0o0(c3801oOo00ooO3.OooO, c1371buOooOOoo, this.o0OoO0o + i12, i9);
            }
        }
        int i13 = this.o000O;
        if (i13 == 0) {
            c2635o0O0OOo0.OooO0o0(this.OoooO0O.OooO, this.OoooO00.OooO, 0, 8);
            c2635o0O0OOo0.OooO0o0(this.OoooO00.OooO, this.Ooooo0o.OoooO0O.OooO, 0, 4);
            c1371bu = this.OoooO00.OooO;
            c3801oOo00ooO = this.Ooooo0o.OoooO00;
        } else if (i13 == 1) {
            c2635o0O0OOo0.OooO0o0(this.OoooO00.OooO, this.OoooO0O.OooO, 0, 8);
            c2635o0O0OOo0.OooO0o0(this.OoooO00.OooO, this.Ooooo0o.OoooO00.OooO, 0, 4);
            c1371bu = this.OoooO00.OooO;
            c3801oOo00ooO = this.Ooooo0o.OoooO0O;
        } else if (i13 == 2) {
            c2635o0O0OOo0.OooO0o0(this.OoooO.OooO, this.OoooO0.OooO, 0, 8);
            c2635o0O0OOo0.OooO0o0(this.OoooO0.OooO, this.Ooooo0o.OoooO.OooO, 0, 4);
            c1371bu = this.OoooO0.OooO;
            c3801oOo00ooO = this.Ooooo0o.OoooO0;
        } else {
            if (i13 != 3) {
                return;
            }
            c2635o0O0OOo0.OooO0o0(this.OoooO0.OooO, this.OoooO.OooO, 0, 8);
            c2635o0O0OOo0.OooO0o0(this.OoooO0.OooO, this.Ooooo0o.OoooO0.OooO, 0, 4);
            c1371bu = this.OoooO0.OooO;
            c3801oOo00ooO = this.Ooooo0o.OoooO;
        }
        c2635o0O0OOo0.OooO0o0(c1371bu, c3801oOo00ooO.OooO, 0, 0);
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean OooO0oo() {
        return true;
    }

    @Override // com.ninja.engine.C4447ooO0OOO0, com.ninja.engine.C3243oO00oOO0
    public void OooOOO(C3243oO00oOO0 c3243oO00oOO0, HashMap<C3243oO00oOO0, C3243oO00oOO0> map) {
        super.OooOOO(c3243oO00oOO0, map);
        C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) c3243oO00oOO0;
        this.o000O = c2673o0O0oOoo.o000O;
        this.o000OO00 = c2673o0O0oOoo.o000OO00;
        this.o0OoO0o = c2673o0O0oOoo.o0OoO0o;
    }

    public void o00() {
        for (int i = 0; i < this.o000O0oo; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i];
            if (this.o000OO00 || c3243oO00oOO0.OooO0oo()) {
                int i2 = this.o000O;
                if (i2 == 0 || i2 == 1) {
                    c3243oO00oOO0.o000OOO(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    c3243oO00oOO0.o000OOO(1, true);
                }
            }
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean o00000() {
        return this.o000OO0o;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public boolean o00000O0() {
        return this.o000OO0o;
    }

    public boolean o000ooO() {
        int i;
        C3801oOo00ooO.OooO00o oooO00o;
        C3801oOo00ooO.OooO00o oooO00o2;
        C3801oOo00ooO.OooO00o oooO00o3;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.o000O0oo;
            if (i4 >= i) {
                break;
            }
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i4];
            if ((this.o000OO00 || c3243oO00oOO0.OooO0oo()) && ((((i2 = this.o000O) == 0 || i2 == 1) && !c3243oO00oOO0.o00000()) || (((i3 = this.o000O) == 2 || i3 == 3) && !c3243oO00oOO0.o00000O0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.o000O0oo; i5++) {
            C3243oO00oOO0 c3243oO00oOO1 = this.o000O0oO[i5];
            if (this.o000OO00 || c3243oO00oOO1.OooO0oo()) {
                if (!z2) {
                    int i6 = this.o000O;
                    if (i6 == 0) {
                        oooO00o3 = C3801oOo00ooO.OooO00o.LEFT;
                    } else if (i6 == 1) {
                        oooO00o3 = C3801oOo00ooO.OooO00o.RIGHT;
                    } else if (i6 == 2) {
                        oooO00o3 = C3801oOo00ooO.OooO00o.TOP;
                    } else {
                        if (i6 == 3) {
                            oooO00o3 = C3801oOo00ooO.OooO00o.BOTTOM;
                        }
                        z2 = true;
                    }
                    iMax = c3243oO00oOO1.OooOOo(oooO00o3).OooO0o();
                    z2 = true;
                }
                int i7 = this.o000O;
                if (i7 == 0) {
                    oooO00o2 = C3801oOo00ooO.OooO00o.LEFT;
                } else {
                    if (i7 == 1) {
                        oooO00o = C3801oOo00ooO.OooO00o.RIGHT;
                    } else if (i7 == 2) {
                        oooO00o2 = C3801oOo00ooO.OooO00o.TOP;
                    } else if (i7 == 3) {
                        oooO00o = C3801oOo00ooO.OooO00o.BOTTOM;
                    }
                    iMax = Math.max(iMax, c3243oO00oOO1.OooOOo(oooO00o).OooO0o());
                }
                iMax = Math.min(iMax, c3243oO00oOO1.OooOOo(oooO00o2).OooO0o());
            }
        }
        int i8 = iMax + this.o0OoO0o;
        int i9 = this.o000O;
        if (i9 == 0 || i9 == 1) {
            o000Ooo(i8, i8);
        } else {
            o000O00(i8, i8);
        }
        this.o000OO0o = true;
        return true;
    }

    @Deprecated
    public boolean o000ooOO() {
        return this.o000OO00;
    }

    public int o000ooo() {
        return this.o000O;
    }

    public boolean o000ooo0() {
        return this.o000OO00;
    }

    public int o000oooO() {
        return this.o0OoO0o;
    }

    public int o000oooo() {
        int i = this.o000O;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public void o00O0000(boolean z) {
        this.o000OO00 = z;
    }

    public void o00oOoo(int i) {
        this.o0OoO0o = i;
    }

    public void o0O0ooO(int i) {
        this.o000O = i;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public String toString() {
        String str = "[Barrier] " + OooOoO0() + " {";
        for (int i = 0; i < this.o000O0oo; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + c3243oO00oOO0.OooOoO0();
        }
        return str + "}";
    }

    public C2673o0O0oOoo(String str) {
        o0000oOo(str);
    }
}
