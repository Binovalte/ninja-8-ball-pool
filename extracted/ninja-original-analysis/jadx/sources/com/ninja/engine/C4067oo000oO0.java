package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oo000oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4067oo000oO0 extends JH {
    public static final int o00 = 1;
    public static final int o000ooo = 1;
    public static final int o000ooo0 = 0;
    public static final int o000oooO = 2;
    public static final int o000oooo = 0;
    public static final int o00O00 = 3;
    public static final int o00O000 = 1;
    public static final int o00O0000 = 2;
    public static final int o00O000o = 2;
    public static final int o00oOoo = 0;
    public static final int o0O0ooO = 3;
    public C3243oO00oOO0[] o000ooO;
    public int o000Ooo0 = -1;
    public int o000OooO = -1;
    public int o000Oooo = -1;
    public int o000o000 = -1;
    public int o000o00 = -1;
    public int o000o00O = -1;
    public float o000o00o = 0.5f;
    public float oooo00o = 0.5f;
    public float o000o0O0 = 0.5f;
    public float o000o0O = 0.5f;
    public float o000o0OO = 0.5f;
    public float o000o0Oo = 0.5f;
    public int o000o0o0 = 0;
    public int o000o0o = 0;
    public int o000o0oO = 2;
    public int o000o0oo = 2;
    public int o000oOoo = 0;
    public int o000oo00 = -1;
    public int o000oo0 = 0;
    public ArrayList<OooO00o> o000oo0O = new ArrayList<>();
    public C3243oO00oOO0[] o000oo0o = null;
    public C3243oO00oOO0[] o000oo = null;
    public int[] o000ooO0 = null;
    public int o000ooOO = 0;

    /* JADX INFO: renamed from: com.ninja.engine.oo000oO0$OooO00o */
    public class OooO00o {
        public int OooO;
        public int OooO00o;
        public C3801oOo00ooO OooO0Oo;
        public C3801oOo00ooO OooO0o;
        public C3801oOo00ooO OooO0o0;
        public C3801oOo00ooO OooO0oO;
        public int OooO0oo;
        public int OooOO0;
        public int OooOO0O;
        public int OooOOo0;
        public C3243oO00oOO0 OooO0O0 = null;
        public int OooO0OO = 0;
        public int OooOO0o = 0;
        public int OooOOO0 = 0;
        public int OooOOO = 0;
        public int OooOOOO = 0;
        public int OooOOOo = 0;

        public OooO00o(int i, C3801oOo00ooO c3801oOo00ooO, C3801oOo00ooO c3801oOo00ooO2, C3801oOo00ooO c3801oOo00ooO3, C3801oOo00ooO c3801oOo00ooO4, int i2) {
            this.OooO0oo = 0;
            this.OooO = 0;
            this.OooOO0 = 0;
            this.OooOO0O = 0;
            this.OooOOo0 = 0;
            this.OooO00o = i;
            this.OooO0Oo = c3801oOo00ooO;
            this.OooO0o0 = c3801oOo00ooO2;
            this.OooO0o = c3801oOo00ooO3;
            this.OooO0oO = c3801oOo00ooO4;
            this.OooO0oo = C4067oo000oO0.this.o00();
            this.OooO = C4067oo000oO0.this.o0O0ooO();
            this.OooOO0 = C4067oo000oO0.this.o00O0000();
            this.OooOO0O = C4067oo000oO0.this.o000oooo();
            this.OooOOo0 = i2;
        }

        public void OooO(int i) {
            this.OooOOO = i;
        }

        public void OooO0O0(C3243oO00oOO0 c3243oO00oOO0) {
            if (this.OooO00o == 0) {
                int iO00O0oo0 = C4067oo000oO0.this.o00O0oo0(c3243oO00oOO0, this.OooOOo0);
                if (c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    this.OooOOOo++;
                    iO00O0oo0 = 0;
                }
                this.OooOO0o += iO00O0oo0 + (c3243oO00oOO0.ooOO() != 8 ? C4067oo000oO0.this.o000o0o0 : 0);
                int iO00O0oOo = C4067oo000oO0.this.o00O0oOo(c3243oO00oOO0, this.OooOOo0);
                if (this.OooO0O0 == null || this.OooO0OO < iO00O0oOo) {
                    this.OooO0O0 = c3243oO00oOO0;
                    this.OooO0OO = iO00O0oOo;
                    this.OooOOO0 = iO00O0oOo;
                }
            } else {
                int iO00O0oo1 = C4067oo000oO0.this.o00O0oo0(c3243oO00oOO0, this.OooOOo0);
                int iO00O0oOo2 = C4067oo000oO0.this.o00O0oOo(c3243oO00oOO0, this.OooOOo0);
                if (c3243oO00oOO0.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    this.OooOOOo++;
                    iO00O0oOo2 = 0;
                }
                this.OooOOO0 += iO00O0oOo2 + (c3243oO00oOO0.ooOO() != 8 ? C4067oo000oO0.this.o000o0o : 0);
                if (this.OooO0O0 == null || this.OooO0OO < iO00O0oo1) {
                    this.OooO0O0 = c3243oO00oOO0;
                    this.OooO0OO = iO00O0oo1;
                    this.OooOO0o = iO00O0oo1;
                }
            }
            this.OooOOOO++;
        }

        public void OooO0OO() {
            this.OooO0OO = 0;
            this.OooO0O0 = null;
            this.OooOO0o = 0;
            this.OooOOO0 = 0;
            this.OooOOO = 0;
            this.OooOOOO = 0;
            this.OooOOOo = 0;
        }

        public void OooO0Oo(boolean z, int i, boolean z2) {
            C3801oOo00ooO c3801oOo00ooO;
            C3801oOo00ooO c3801oOo00ooO2;
            C3801oOo00ooO c3801oOo00ooO3;
            C3801oOo00ooO c3801oOo00ooO4;
            C3801oOo00ooO c3801oOo00ooO5;
            C3801oOo00ooO c3801oOo00ooO6;
            C3243oO00oOO0 c3243oO00oOO0;
            C3801oOo00ooO c3801oOo00ooO7;
            C3801oOo00ooO c3801oOo00ooO8;
            float f;
            float f2;
            int i2 = this.OooOOOO;
            for (int i3 = 0; i3 < i2 && this.OooOOO + i3 < C4067oo000oO0.this.o000ooOO; i3++) {
                C3243oO00oOO0 c3243oO00oOO1 = C4067oo000oO0.this.o000ooO[this.OooOOO + i3];
                if (c3243oO00oOO1 != null) {
                    c3243oO00oOO1.o0000O0O();
                }
            }
            if (i2 == 0 || this.OooO0O0 == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i4 = -1;
            int i5 = -1;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = z ? (i2 - 1) - i6 : i6;
                if (this.OooOOO + i7 >= C4067oo000oO0.this.o000ooOO) {
                    break;
                }
                C3243oO00oOO0 c3243oO00oOO2 = C4067oo000oO0.this.o000ooO[this.OooOOO + i7];
                if (c3243oO00oOO2 != null && c3243oO00oOO2.ooOO() == 0) {
                    if (i4 == -1) {
                        i4 = i6;
                    }
                    i5 = i6;
                }
            }
            C3243oO00oOO0 c3243oO00oOO3 = null;
            if (this.OooO00o != 0) {
                C3243oO00oOO0 c3243oO00oOO4 = this.OooO0O0;
                c3243oO00oOO4.o000O0oo(C4067oo000oO0.this.o000Ooo0);
                int i8 = this.OooO0oo;
                if (i > 0) {
                    i8 += C4067oo000oO0.this.o000o0o0;
                }
                if (z) {
                    c3243oO00oOO4.OoooO0O.OooO00o(this.OooO0o, i8);
                    if (z2) {
                        c3243oO00oOO4.OoooO00.OooO00o(this.OooO0Oo, this.OooOO0);
                    }
                    if (i > 0) {
                        c3801oOo00ooO = this.OooO0o.OooO0Oo.OoooO00;
                        c3801oOo00ooO2 = c3243oO00oOO4.OoooO0O;
                        c3801oOo00ooO.OooO00o(c3801oOo00ooO2, 0);
                    }
                } else {
                    c3243oO00oOO4.OoooO00.OooO00o(this.OooO0Oo, i8);
                    if (z2) {
                        c3243oO00oOO4.OoooO0O.OooO00o(this.OooO0o, this.OooOO0);
                    }
                    if (i > 0) {
                        c3801oOo00ooO = this.OooO0Oo.OooO0Oo.OoooO0O;
                        c3801oOo00ooO2 = c3243oO00oOO4.OoooO00;
                        c3801oOo00ooO.OooO00o(c3801oOo00ooO2, 0);
                    }
                }
                for (int i9 = 0; i9 < i2 && this.OooOOO + i9 < C4067oo000oO0.this.o000ooOO; i9++) {
                    C3243oO00oOO0 c3243oO00oOO5 = C4067oo000oO0.this.o000ooO[this.OooOOO + i9];
                    if (c3243oO00oOO5 != null) {
                        if (i9 == 0) {
                            c3243oO00oOO5.OooOO0o(c3243oO00oOO5.OoooO0, this.OooO0o0, this.OooO);
                            int i10 = C4067oo000oO0.this.o000OooO;
                            float f3 = C4067oo000oO0.this.oooo00o;
                            if (this.OooOOO == 0 && C4067oo000oO0.this.o000o000 != -1) {
                                i10 = C4067oo000oO0.this.o000o000;
                                f3 = C4067oo000oO0.this.o000o0O;
                            } else if (z2 && C4067oo000oO0.this.o000o00O != -1) {
                                i10 = C4067oo000oO0.this.o000o00O;
                                f3 = C4067oo000oO0.this.o000o0Oo;
                            }
                            c3243oO00oOO5.oooo00o(i10);
                            c3243oO00oOO5.o000o00o(f3);
                        }
                        if (i9 == i2 - 1) {
                            c3243oO00oOO5.OooOO0o(c3243oO00oOO5.OoooO, this.OooO0oO, this.OooOO0O);
                        }
                        if (c3243oO00oOO3 != null) {
                            c3243oO00oOO5.OoooO0.OooO00o(c3243oO00oOO3.OoooO, C4067oo000oO0.this.o000o0o);
                            if (i9 == i4) {
                                c3243oO00oOO5.OoooO0.OooOoo0(this.OooO);
                            }
                            c3243oO00oOO3.OoooO.OooO00o(c3243oO00oOO5.OoooO0, 0);
                            if (i9 == i5 + 1) {
                                c3243oO00oOO3.OoooO.OooOoo0(this.OooOO0O);
                            }
                        }
                        if (c3243oO00oOO5 != c3243oO00oOO4) {
                            int i11 = C4067oo000oO0.this.o000o0oO;
                            if (!z) {
                                if (i11 != 0) {
                                    if (i11 != 1) {
                                        if (i11 == 2) {
                                            C3801oOo00ooO c3801oOo00ooO9 = c3243oO00oOO5.OoooO00;
                                            if (z3) {
                                                c3801oOo00ooO9.OooO00o(this.OooO0Oo, this.OooO0oo);
                                                c3243oO00oOO5.OoooO0O.OooO00o(this.OooO0o, this.OooOO0);
                                            } else {
                                                c3801oOo00ooO9.OooO00o(c3243oO00oOO4.OoooO00, 0);
                                            }
                                        }
                                    }
                                    c3801oOo00ooO3 = c3243oO00oOO5.OoooO0O;
                                    c3801oOo00ooO4 = c3243oO00oOO4.OoooO0O;
                                } else {
                                    c3801oOo00ooO3 = c3243oO00oOO5.OoooO00;
                                    c3801oOo00ooO4 = c3243oO00oOO4.OoooO00;
                                }
                                c3801oOo00ooO3.OooO00o(c3801oOo00ooO4, 0);
                            } else if (i11 == 0) {
                                c3801oOo00ooO5 = c3243oO00oOO5.OoooO0O;
                                c3801oOo00ooO6 = c3243oO00oOO4.OoooO0O;
                                c3801oOo00ooO5.OooO00o(c3801oOo00ooO6, 0);
                            } else if (i11 == 1) {
                                c3801oOo00ooO5 = c3243oO00oOO5.OoooO00;
                                c3801oOo00ooO6 = c3243oO00oOO4.OoooO00;
                                c3801oOo00ooO5.OooO00o(c3801oOo00ooO6, 0);
                            } else if (i11 == 2) {
                                c3243oO00oOO5.OoooO00.OooO00o(c3243oO00oOO4.OoooO00, 0);
                                c3801oOo00ooO5 = c3243oO00oOO5.OoooO0O;
                                c3801oOo00ooO6 = c3243oO00oOO4.OoooO0O;
                                c3801oOo00ooO5.OooO00o(c3801oOo00ooO6, 0);
                            }
                        }
                        c3243oO00oOO3 = c3243oO00oOO5;
                    }
                }
                return;
            }
            C3243oO00oOO0 c3243oO00oOO6 = this.OooO0O0;
            c3243oO00oOO6.oooo00o(C4067oo000oO0.this.o000OooO);
            int i12 = this.OooO;
            if (i > 0) {
                i12 += C4067oo000oO0.this.o000o0o;
            }
            c3243oO00oOO6.OoooO0.OooO00o(this.OooO0o0, i12);
            if (z2) {
                c3243oO00oOO6.OoooO.OooO00o(this.OooO0oO, this.OooOO0O);
            }
            if (i > 0) {
                this.OooO0o0.OooO0Oo.OoooO.OooO00o(c3243oO00oOO6.OoooO0, 0);
            }
            if (C4067oo000oO0.this.o000o0oo != 3 || c3243oO00oOO6.o00ooo()) {
                c3243oO00oOO0 = c3243oO00oOO6;
                break;
            }
            int i13 = 0;
            while (true) {
                if (i13 < i2) {
                    int i14 = z ? (i2 - 1) - i13 : i13;
                    if (this.OooOOO + i14 < C4067oo000oO0.this.o000ooOO) {
                        c3243oO00oOO0 = C4067oo000oO0.this.o000ooO[this.OooOOO + i14];
                        if (c3243oO00oOO0.o00ooo()) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                c3243oO00oOO0 = c3243oO00oOO6;
                break;
            }
            int i15 = 0;
            while (i15 < i2) {
                int i16 = z ? (i2 - 1) - i15 : i15;
                if (this.OooOOO + i16 >= C4067oo000oO0.this.o000ooOO) {
                    return;
                }
                C3243oO00oOO0 c3243oO00oOO7 = C4067oo000oO0.this.o000ooO[this.OooOOO + i16];
                if (c3243oO00oOO7 == null) {
                    c3243oO00oOO7 = c3243oO00oOO3;
                } else {
                    if (i15 == 0) {
                        c3243oO00oOO7.OooOO0o(c3243oO00oOO7.OoooO00, this.OooO0Oo, this.OooO0oo);
                    }
                    if (i16 == 0) {
                        int i17 = C4067oo000oO0.this.o000Ooo0;
                        float f4 = C4067oo000oO0.this.o000o00o;
                        if (z) {
                            f4 = 1.0f - f4;
                        }
                        if (this.OooOOO == 0 && C4067oo000oO0.this.o000Oooo != -1) {
                            i17 = C4067oo000oO0.this.o000Oooo;
                            if (z) {
                                f2 = C4067oo000oO0.this.o000o0O0;
                                f = 1.0f - f2;
                            } else {
                                f = C4067oo000oO0.this.o000o0O0;
                            }
                            f4 = f;
                        } else if (z2 && C4067oo000oO0.this.o000o00 != -1) {
                            i17 = C4067oo000oO0.this.o000o00;
                            if (z) {
                                f2 = C4067oo000oO0.this.o000o0OO;
                                f = 1.0f - f2;
                            } else {
                                f = C4067oo000oO0.this.o000o0OO;
                            }
                            f4 = f;
                        }
                        c3243oO00oOO7.o000O0oo(i17);
                        c3243oO00oOO7.o000O0oO(f4);
                    }
                    if (i15 == i2 - 1) {
                        c3243oO00oOO7.OooOO0o(c3243oO00oOO7.OoooO0O, this.OooO0o, this.OooOO0);
                    }
                    if (c3243oO00oOO3 != null) {
                        c3243oO00oOO7.OoooO00.OooO00o(c3243oO00oOO3.OoooO0O, C4067oo000oO0.this.o000o0o0);
                        if (i15 == i4) {
                            c3243oO00oOO7.OoooO00.OooOoo0(this.OooO0oo);
                        }
                        c3243oO00oOO3.OoooO0O.OooO00o(c3243oO00oOO7.OoooO00, 0);
                        if (i15 == i5 + 1) {
                            c3243oO00oOO3.OoooO0O.OooOoo0(this.OooOO0);
                        }
                    }
                    if (c3243oO00oOO7 != c3243oO00oOO6) {
                        if (C4067oo000oO0.this.o000o0oo == 3 && c3243oO00oOO0.o00ooo() && c3243oO00oOO7 != c3243oO00oOO0 && c3243oO00oOO7.o00ooo()) {
                            c3801oOo00ooO7 = c3243oO00oOO7.OoooOO0;
                            c3801oOo00ooO8 = c3243oO00oOO0.OoooOO0;
                        } else {
                            int i18 = C4067oo000oO0.this.o000o0oo;
                            if (i18 != 0) {
                                if (i18 != 1) {
                                    C3801oOo00ooO c3801oOo00ooO10 = c3243oO00oOO7.OoooO0;
                                    if (z3) {
                                        c3801oOo00ooO10.OooO00o(this.OooO0o0, this.OooO);
                                        c3243oO00oOO7.OoooO.OooO00o(this.OooO0oO, this.OooOO0O);
                                    } else {
                                        c3801oOo00ooO10.OooO00o(c3243oO00oOO6.OoooO0, 0);
                                    }
                                }
                                c3801oOo00ooO7 = c3243oO00oOO7.OoooO;
                                c3801oOo00ooO8 = c3243oO00oOO6.OoooO;
                            } else {
                                c3801oOo00ooO7 = c3243oO00oOO7.OoooO0;
                                c3801oOo00ooO8 = c3243oO00oOO6.OoooO0;
                            }
                        }
                        c3801oOo00ooO7.OooO00o(c3801oOo00ooO8, 0);
                    }
                    i15++;
                    c3243oO00oOO3 = c3243oO00oOO7;
                }
                i15++;
                c3243oO00oOO3 = c3243oO00oOO7;
            }
        }

        public int OooO0o() {
            return this.OooO00o == 0 ? this.OooOO0o - C4067oo000oO0.this.o000o0o0 : this.OooOO0o;
        }

        public int OooO0o0() {
            return this.OooO00o == 1 ? this.OooOOO0 - C4067oo000oO0.this.o000o0o : this.OooOOO0;
        }

        public void OooO0oO(int i) {
            C4067oo000oO0 c4067oo000oO0;
            C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o;
            int iO00O0O;
            C3243oO00oOO0.OooO0O0 oooO0O0Ooooooo;
            int iOooOooO;
            int i2 = this.OooOOOo;
            if (i2 == 0) {
                return;
            }
            int i3 = this.OooOOOO;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.OooOOO + i5 < C4067oo000oO0.this.o000ooOO; i5++) {
                C3243oO00oOO0 c3243oO00oOO0 = C4067oo000oO0.this.o000ooO[this.OooOOO + i5];
                if (this.OooO00o == 0) {
                    if (c3243oO00oOO0 != null && c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && c3243oO00oOO0.OooOo0o == 0) {
                        c4067oo000oO0 = C4067oo000oO0.this;
                        oooO0O0Oooo00o = C3243oO00oOO0.OooO0O0.FIXED;
                        oooO0O0Ooooooo = c3243oO00oOO0.Ooooooo();
                        iOooOooO = c3243oO00oOO0.OooOooO();
                        iO00O0O = i4;
                        c4067oo000oO0.o00O000(c3243oO00oOO0, oooO0O0Oooo00o, iO00O0O, oooO0O0Ooooooo, iOooOooO);
                    }
                } else if (c3243oO00oOO0 != null && c3243oO00oOO0.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && c3243oO00oOO0.OooOo == 0) {
                    c4067oo000oO0 = C4067oo000oO0.this;
                    oooO0O0Oooo00o = c3243oO00oOO0.Oooo00o();
                    iO00O0O = c3243oO00oOO0.o00O0O();
                    oooO0O0Ooooooo = C3243oO00oOO0.OooO0O0.FIXED;
                    iOooOooO = i4;
                    c4067oo000oO0.o00O000(c3243oO00oOO0, oooO0O0Oooo00o, iO00O0O, oooO0O0Ooooooo, iOooOooO);
                }
            }
            OooO0oo();
        }

        public final void OooO0oo() {
            this.OooOO0o = 0;
            this.OooOOO0 = 0;
            this.OooO0O0 = null;
            this.OooO0OO = 0;
            int i = this.OooOOOO;
            for (int i2 = 0; i2 < i && this.OooOOO + i2 < C4067oo000oO0.this.o000ooOO; i2++) {
                C3243oO00oOO0 c3243oO00oOO0 = C4067oo000oO0.this.o000ooO[this.OooOOO + i2];
                if (this.OooO00o == 0) {
                    int iO00O0O = c3243oO00oOO0.o00O0O();
                    int i3 = C4067oo000oO0.this.o000o0o0;
                    if (c3243oO00oOO0.ooOO() == 8) {
                        i3 = 0;
                    }
                    this.OooOO0o += iO00O0O + i3;
                    int iO00O0oOo = C4067oo000oO0.this.o00O0oOo(c3243oO00oOO0, this.OooOOo0);
                    if (this.OooO0O0 == null || this.OooO0OO < iO00O0oOo) {
                        this.OooO0O0 = c3243oO00oOO0;
                        this.OooO0OO = iO00O0oOo;
                        this.OooOOO0 = iO00O0oOo;
                    }
                } else {
                    int iO00O0oo0 = C4067oo000oO0.this.o00O0oo0(c3243oO00oOO0, this.OooOOo0);
                    int iO00O0oOo2 = C4067oo000oO0.this.o00O0oOo(c3243oO00oOO0, this.OooOOo0);
                    int i4 = C4067oo000oO0.this.o000o0o;
                    if (c3243oO00oOO0.ooOO() == 8) {
                        i4 = 0;
                    }
                    this.OooOOO0 += iO00O0oOo2 + i4;
                    if (this.OooO0O0 == null || this.OooO0OO < iO00O0oo0) {
                        this.OooO0O0 = c3243oO00oOO0;
                        this.OooO0OO = iO00O0oo0;
                        this.OooOO0o = iO00O0oo0;
                    }
                }
            }
        }

        public void OooOO0(int i, C3801oOo00ooO c3801oOo00ooO, C3801oOo00ooO c3801oOo00ooO2, C3801oOo00ooO c3801oOo00ooO3, C3801oOo00ooO c3801oOo00ooO4, int i2, int i3, int i4, int i5, int i6) {
            this.OooO00o = i;
            this.OooO0Oo = c3801oOo00ooO;
            this.OooO0o0 = c3801oOo00ooO2;
            this.OooO0o = c3801oOo00ooO3;
            this.OooO0oO = c3801oOo00ooO4;
            this.OooO0oo = i2;
            this.OooO = i3;
            this.OooOO0 = i4;
            this.OooOO0O = i5;
            this.OooOOo0 = i6;
        }
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        super.OooO0oO(c2635o0O0OOo0, z);
        boolean z2 = OoooOO0() != null && ((C3242oO00oOO) OoooOO0()).o00O0OO();
        int i = this.o000oOoo;
        if (i != 0) {
            if (i == 1) {
                int size = this.o000oo0O.size();
                int i2 = 0;
                while (i2 < size) {
                    this.o000oo0O.get(i2).OooO0Oo(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                o00O0oO(z2);
            } else if (i == 3) {
                int size2 = this.o000oo0O.size();
                int i3 = 0;
                while (i3 < size2) {
                    this.o000oo0O.get(i3).OooO0Oo(z2, i3, i3 == size2 + (-1));
                    i3++;
                }
            }
        } else if (this.o000oo0O.size() > 0) {
            this.o000oo0O.get(0).OooO0Oo(z2, 0, true);
        }
        o00O00O(false);
    }

    @Override // com.ninja.engine.C4447ooO0OOO0, com.ninja.engine.C3243oO00oOO0
    public void OooOOO(C3243oO00oOO0 c3243oO00oOO0, HashMap<C3243oO00oOO0, C3243oO00oOO0> map) {
        super.OooOOO(c3243oO00oOO0, map);
        C4067oo000oO0 c4067oo000oO0 = (C4067oo000oO0) c3243oO00oOO0;
        this.o000Ooo0 = c4067oo000oO0.o000Ooo0;
        this.o000OooO = c4067oo000oO0.o000OooO;
        this.o000Oooo = c4067oo000oO0.o000Oooo;
        this.o000o000 = c4067oo000oO0.o000o000;
        this.o000o00 = c4067oo000oO0.o000o00;
        this.o000o00O = c4067oo000oO0.o000o00O;
        this.o000o00o = c4067oo000oO0.o000o00o;
        this.oooo00o = c4067oo000oO0.oooo00o;
        this.o000o0O0 = c4067oo000oO0.o000o0O0;
        this.o000o0O = c4067oo000oO0.o000o0O;
        this.o000o0OO = c4067oo000oO0.o000o0OO;
        this.o000o0Oo = c4067oo000oO0.o000o0Oo;
        this.o000o0o0 = c4067oo000oO0.o000o0o0;
        this.o000o0o = c4067oo000oO0.o000o0o;
        this.o000o0oO = c4067oo000oO0.o000o0oO;
        this.o000o0oo = c4067oo000oO0.o000o0oo;
        this.o000oOoo = c4067oo000oO0.o000oOoo;
        this.o000oo00 = c4067oo000oO0.o000oo00;
        this.o000oo0 = c4067oo000oO0.o000oo0;
    }

    public final void o00O(C3243oO00oOO0[] c3243oO00oOO0Arr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        C3801oOo00ooO c3801oOo00ooO;
        int iO00O0000;
        C3801oOo00ooO c3801oOo00ooO2;
        int iO000oooo;
        int i6;
        if (i == 0) {
            return;
        }
        this.o000oo0O.clear();
        OooO00o oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
        this.o000oo0O.add(oooO00o);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        if (i2 == 0) {
            while (i10 < i) {
                i7++;
                C3243oO00oOO0 c3243oO00oOO0 = c3243oO00oOO0Arr[i10];
                int iO00O0oo0 = o00O0oo0(c3243oO00oOO0, i3);
                if (c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    i8++;
                }
                int i11 = i8;
                boolean z = (i9 == i3 || (this.o000o0o0 + i9) + iO00O0oo0 > i3) && oooO00o.OooO0O0 != null;
                if (!z && i10 > 0 && (i6 = this.o000oo00) > 0 && i7 > i6) {
                    z = true;
                }
                if (z) {
                    oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
                    oooO00o.OooO(i10);
                    this.o000oo0O.add(oooO00o);
                    i9 = iO00O0oo0;
                    i7 = 1;
                } else {
                    i9 = i10 > 0 ? i9 + this.o000o0o0 + iO00O0oo0 : iO00O0oo0;
                }
                oooO00o.OooO0O0(c3243oO00oOO0);
                i10++;
                i8 = i11;
            }
        } else {
            while (i10 < i) {
                i7++;
                C3243oO00oOO0 c3243oO00oOO1 = c3243oO00oOO0Arr[i10];
                int iO00O0oOo = o00O0oOo(c3243oO00oOO1, i3);
                if (c3243oO00oOO1.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    i8++;
                }
                int i12 = i8;
                boolean z2 = (i9 == i3 || (this.o000o0o + i9) + iO00O0oOo > i3) && oooO00o.OooO0O0 != null;
                if (!z2 && i10 > 0 && (i4 = this.o000oo00) > 0 && i7 > i4) {
                    z2 = true;
                }
                if (z2) {
                    oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
                    oooO00o.OooO(i10);
                    this.o000oo0O.add(oooO00o);
                    i9 = iO00O0oOo;
                    i7 = 1;
                } else {
                    i9 = i10 > 0 ? i9 + this.o000o0o + iO00O0oOo : iO00O0oOo;
                }
                oooO00o.OooO0O0(c3243oO00oOO1);
                i10++;
                i8 = i12;
            }
        }
        int size = this.o000oo0O.size();
        C3801oOo00ooO c3801oOo00ooO3 = this.OoooO00;
        C3801oOo00ooO c3801oOo00ooO4 = this.OoooO0;
        C3801oOo00ooO c3801oOo00ooO5 = this.OoooO0O;
        C3801oOo00ooO c3801oOo00ooO6 = this.OoooO;
        int iO00 = o00();
        int iO0O0ooO = o0O0ooO();
        int iO00O0001 = o00O0000();
        int iO000oooo2 = o000oooo();
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        boolean z3 = oooO0O0Oooo00o == oooO0O0 || Ooooooo() == oooO0O0;
        if (i8 > 0 && z3) {
            for (int i13 = 0; i13 < size; i13++) {
                OooO00o oooO00o2 = this.o000oo0O.get(i13);
                oooO00o2.OooO0oO(i3 - (i2 == 0 ? oooO00o2.OooO0o() : oooO00o2.OooO0o0()));
            }
        }
        int i14 = iO0O0ooO;
        int i15 = iO00O0001;
        int iOooO0o0 = 0;
        int iOooO0o = 0;
        int i16 = 0;
        int i17 = iO00;
        C3801oOo00ooO c3801oOo00ooO7 = c3801oOo00ooO4;
        C3801oOo00ooO c3801oOo00ooO8 = c3801oOo00ooO3;
        int i18 = iO000oooo2;
        while (i16 < size) {
            OooO00o oooO00o3 = this.o000oo0O.get(i16);
            if (i2 == 0) {
                if (i16 < size - 1) {
                    c3801oOo00ooO2 = this.o000oo0O.get(i16 + 1).OooO0O0.OoooO0;
                    iO000oooo = 0;
                } else {
                    c3801oOo00ooO2 = this.OoooO;
                    iO000oooo = o000oooo();
                }
                C3801oOo00ooO c3801oOo00ooO9 = oooO00o3.OooO0O0.OoooO;
                C3801oOo00ooO c3801oOo00ooO10 = c3801oOo00ooO8;
                C3801oOo00ooO c3801oOo00ooO11 = c3801oOo00ooO8;
                int i19 = iOooO0o0;
                C3801oOo00ooO c3801oOo00ooO12 = c3801oOo00ooO7;
                int i20 = iOooO0o;
                C3801oOo00ooO c3801oOo00ooO13 = c3801oOo00ooO5;
                C3801oOo00ooO c3801oOo00ooO14 = c3801oOo00ooO5;
                i5 = i16;
                oooO00o3.OooOO0(i2, c3801oOo00ooO10, c3801oOo00ooO12, c3801oOo00ooO13, c3801oOo00ooO2, i17, i14, i15, iO000oooo, i3);
                int iMax = Math.max(i20, oooO00o3.OooO0o());
                iOooO0o0 = i19 + oooO00o3.OooO0o0();
                if (i5 > 0) {
                    iOooO0o0 += this.o000o0o;
                }
                c3801oOo00ooO8 = c3801oOo00ooO11;
                iOooO0o = iMax;
                c3801oOo00ooO7 = c3801oOo00ooO9;
                i14 = 0;
                c3801oOo00ooO = c3801oOo00ooO14;
                int i21 = iO000oooo;
                c3801oOo00ooO6 = c3801oOo00ooO2;
                i18 = i21;
            } else {
                C3801oOo00ooO c3801oOo00ooO15 = c3801oOo00ooO8;
                int i22 = iOooO0o0;
                int i23 = iOooO0o;
                i5 = i16;
                if (i5 < size - 1) {
                    c3801oOo00ooO = this.o000oo0O.get(i5 + 1).OooO0O0.OoooO00;
                    iO00O0000 = 0;
                } else {
                    c3801oOo00ooO = this.OoooO0O;
                    iO00O0000 = o00O0000();
                }
                C3801oOo00ooO c3801oOo00ooO16 = oooO00o3.OooO0O0.OoooO0O;
                oooO00o3.OooOO0(i2, c3801oOo00ooO15, c3801oOo00ooO7, c3801oOo00ooO, c3801oOo00ooO6, i17, i14, iO00O0000, i18, i3);
                iOooO0o = i23 + oooO00o3.OooO0o();
                int iMax2 = Math.max(i22, oooO00o3.OooO0o0());
                if (i5 > 0) {
                    iOooO0o += this.o000o0o0;
                }
                iOooO0o0 = iMax2;
                i15 = iO00O0000;
                c3801oOo00ooO8 = c3801oOo00ooO16;
                i17 = 0;
            }
            i16 = i5 + 1;
            c3801oOo00ooO5 = c3801oOo00ooO;
        }
        iArr[0] = iOooO0o;
        iArr[1] = iOooO0o0;
    }

    public final void o00O0oO(boolean z) {
        C3243oO00oOO0 c3243oO00oOO0;
        float f;
        int i;
        if (this.o000ooO0 == null || this.o000oo == null || this.o000oo0o == null) {
            return;
        }
        for (int i2 = 0; i2 < this.o000ooOO; i2++) {
            this.o000ooO[i2].o0000O0O();
        }
        int[] iArr = this.o000ooO0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.o000o00o;
        C3243oO00oOO0 c3243oO00oOO1 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.o000o00o;
            } else {
                f = f2;
                i = i5;
            }
            C3243oO00oOO0 c3243oO00oOO2 = this.o000oo[i];
            if (c3243oO00oOO2 != null && c3243oO00oOO2.ooOO() != 8) {
                if (i5 == 0) {
                    c3243oO00oOO2.OooOO0o(c3243oO00oOO2.OoooO00, this.OoooO00, o00());
                    c3243oO00oOO2.o000O0oo(this.o000Ooo0);
                    c3243oO00oOO2.o000O0oO(f);
                }
                if (i5 == i3 - 1) {
                    c3243oO00oOO2.OooOO0o(c3243oO00oOO2.OoooO0O, this.OoooO0O, o00O0000());
                }
                if (i5 > 0 && c3243oO00oOO1 != null) {
                    c3243oO00oOO2.OooOO0o(c3243oO00oOO2.OoooO00, c3243oO00oOO1.OoooO0O, this.o000o0o0);
                    c3243oO00oOO1.OooOO0o(c3243oO00oOO1.OoooO0O, c3243oO00oOO2.OoooO00, 0);
                }
                c3243oO00oOO1 = c3243oO00oOO2;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            C3243oO00oOO0 c3243oO00oOO3 = this.o000oo0o[i6];
            if (c3243oO00oOO3 != null && c3243oO00oOO3.ooOO() != 8) {
                if (i6 == 0) {
                    c3243oO00oOO3.OooOO0o(c3243oO00oOO3.OoooO0, this.OoooO0, o0O0ooO());
                    c3243oO00oOO3.oooo00o(this.o000OooO);
                    c3243oO00oOO3.o000o00o(this.oooo00o);
                }
                if (i6 == i4 - 1) {
                    c3243oO00oOO3.OooOO0o(c3243oO00oOO3.OoooO, this.OoooO, o000oooo());
                }
                if (i6 > 0 && c3243oO00oOO1 != null) {
                    c3243oO00oOO3.OooOO0o(c3243oO00oOO3.OoooO0, c3243oO00oOO1.OoooO, this.o000o0o);
                    c3243oO00oOO1.OooOO0o(c3243oO00oOO1.OoooO, c3243oO00oOO3.OoooO0, 0);
                }
                c3243oO00oOO1 = c3243oO00oOO3;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.o000oo0 == 1) {
                    i9 = (i7 * i4) + i8;
                }
                C3243oO00oOO0[] c3243oO00oOO0Arr = this.o000ooO;
                if (i9 < c3243oO00oOO0Arr.length && (c3243oO00oOO0 = c3243oO00oOO0Arr[i9]) != null && c3243oO00oOO0.ooOO() != 8) {
                    C3243oO00oOO0 c3243oO00oOO4 = this.o000oo[i7];
                    C3243oO00oOO0 c3243oO00oOO5 = this.o000oo0o[i8];
                    if (c3243oO00oOO0 != c3243oO00oOO4) {
                        c3243oO00oOO0.OooOO0o(c3243oO00oOO0.OoooO00, c3243oO00oOO4.OoooO00, 0);
                        c3243oO00oOO0.OooOO0o(c3243oO00oOO0.OoooO0O, c3243oO00oOO4.OoooO0O, 0);
                    }
                    if (c3243oO00oOO0 != c3243oO00oOO5) {
                        c3243oO00oOO0.OooOO0o(c3243oO00oOO0.OoooO0, c3243oO00oOO5.OoooO0, 0);
                        c3243oO00oOO0.OooOO0o(c3243oO00oOO0.OoooO, c3243oO00oOO5.OoooO, 0);
                    }
                }
            }
        }
    }

    public float o00O0oOO() {
        return this.o000oo00;
    }

    public final int o00O0oOo(C3243oO00oOO0 c3243oO00oOO0, int i) {
        if (c3243oO00oOO0 == null) {
            return 0;
        }
        if (c3243oO00oOO0.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            int i2 = c3243oO00oOO0.OooOo;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c3243oO00oOO0.OooOooo * i);
                if (i3 != c3243oO00oOO0.OooOooO()) {
                    c3243oO00oOO0.o000OoOO(true);
                    o00O000(c3243oO00oOO0, c3243oO00oOO0.Oooo00o(), c3243oO00oOO0.o00O0O(), C3243oO00oOO0.OooO0O0.FIXED, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return c3243oO00oOO0.OooOooO();
            }
            if (i2 == 3) {
                return (int) ((c3243oO00oOO0.o00O0O() * c3243oO00oOO0.OooooOo) + 0.5f);
            }
        }
        return c3243oO00oOO0.OooOooO();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0057 A[ADDED_TO_REGION, EDGE_INSN: B:117:0x0057->B:40:0x0057 BREAK  A[LOOP:1: B:42:0x005a->B:122:0x005a], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0057 A[ADDED_TO_REGION, EDGE_INSN: B:120:0x0057->B:40:0x0057 BREAK  A[LOOP:1: B:42:0x005a->B:122:0x005a], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00d1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x005e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0068  */
    /* JADX WARN: Code duplicated, block: B:48:0x0076  */
    /* JADX WARN: Code duplicated, block: B:52:0x007e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0086  */
    /* JADX WARN: Code duplicated, block: B:59:0x008e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0095  */
    /* JADX WARN: Code duplicated, block: B:64:0x0098  */
    /* JADX WARN: Code duplicated, block: B:66:0x009d  */
    /* JADX WARN: Code duplicated, block: B:70:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x00db  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x00fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x010b -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x010d -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0113 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0115 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:97:0x00f8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void o00O0oo(com.ninja.engine.C3243oO00oOO0[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4067oo000oO0.o00O0oo(com.ninja.engine.oO00oOO0[], int, int, int, int[]):void");
    }

    public final int o00O0oo0(C3243oO00oOO0 c3243oO00oOO0, int i) {
        if (c3243oO00oOO0 == null) {
            return 0;
        }
        if (c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
            int i2 = c3243oO00oOO0.OooOo0o;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c3243oO00oOO0.OooOoo0 * i);
                if (i3 != c3243oO00oOO0.o00O0O()) {
                    c3243oO00oOO0.o000OoOO(true);
                    o00O000(c3243oO00oOO0, C3243oO00oOO0.OooO0O0.FIXED, i3, c3243oO00oOO0.Ooooooo(), c3243oO00oOO0.OooOooO());
                }
                return i3;
            }
            if (i2 == 1) {
                return c3243oO00oOO0.o00O0O();
            }
            if (i2 == 3) {
                return (int) ((c3243oO00oOO0.OooOooO() * c3243oO00oOO0.OooooOo) + 0.5f);
            }
        }
        return c3243oO00oOO0.o00O0O();
    }

    public final void o00O0ooo(C3243oO00oOO0[] c3243oO00oOO0Arr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        C3801oOo00ooO c3801oOo00ooO;
        int iO00O0000;
        C3801oOo00ooO c3801oOo00ooO2;
        int iO000oooo;
        int i6;
        if (i == 0) {
            return;
        }
        this.o000oo0O.clear();
        OooO00o oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
        this.o000oo0O.add(oooO00o);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        if (i2 == 0) {
            while (i9 < i) {
                C3243oO00oOO0 c3243oO00oOO0 = c3243oO00oOO0Arr[i9];
                int iO00O0oo0 = o00O0oo0(c3243oO00oOO0, i3);
                if (c3243oO00oOO0.Oooo00o() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i10 = i7;
                boolean z = (i8 == i3 || (this.o000o0o0 + i8) + iO00O0oo0 > i3) && oooO00o.OooO0O0 != null;
                if (!z && i9 > 0 && (i6 = this.o000oo00) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
                    oooO00o.OooO(i9);
                    this.o000oo0O.add(oooO00o);
                } else {
                    if (i9 > 0) {
                        i8 += this.o000o0o0 + iO00O0oo0;
                    }
                    oooO00o.OooO0O0(c3243oO00oOO0);
                    i9++;
                    i7 = i10;
                }
                i8 = iO00O0oo0;
                oooO00o.OooO0O0(c3243oO00oOO0);
                i9++;
                i7 = i10;
            }
        } else {
            while (i9 < i) {
                C3243oO00oOO0 c3243oO00oOO1 = c3243oO00oOO0Arr[i9];
                int iO00O0oOo = o00O0oOo(c3243oO00oOO1, i3);
                if (c3243oO00oOO1.Ooooooo() == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i11 = i7;
                boolean z2 = (i8 == i3 || (this.o000o0o + i8) + iO00O0oOo > i3) && oooO00o.OooO0O0 != null;
                if (!z2 && i9 > 0 && (i4 = this.o000oo00) > 0 && i9 % i4 == 0) {
                    z2 = true;
                }
                if (z2) {
                    oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
                    oooO00o.OooO(i9);
                    this.o000oo0O.add(oooO00o);
                } else {
                    if (i9 > 0) {
                        i8 += this.o000o0o + iO00O0oOo;
                    }
                    oooO00o.OooO0O0(c3243oO00oOO1);
                    i9++;
                    i7 = i11;
                }
                i8 = iO00O0oOo;
                oooO00o.OooO0O0(c3243oO00oOO1);
                i9++;
                i7 = i11;
            }
        }
        int size = this.o000oo0O.size();
        C3801oOo00ooO c3801oOo00ooO3 = this.OoooO00;
        C3801oOo00ooO c3801oOo00ooO4 = this.OoooO0;
        C3801oOo00ooO c3801oOo00ooO5 = this.OoooO0O;
        C3801oOo00ooO c3801oOo00ooO6 = this.OoooO;
        int iO00 = o00();
        int iO0O0ooO = o0O0ooO();
        int iO00O0001 = o00O0000();
        int iO000oooo2 = o000oooo();
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        boolean z3 = oooO0O0Oooo00o == oooO0O0 || Ooooooo() == oooO0O0;
        if (i7 > 0 && z3) {
            for (int i12 = 0; i12 < size; i12++) {
                OooO00o oooO00o2 = this.o000oo0O.get(i12);
                oooO00o2.OooO0oO(i3 - (i2 == 0 ? oooO00o2.OooO0o() : oooO00o2.OooO0o0()));
            }
        }
        int i13 = iO0O0ooO;
        int i14 = iO00O0001;
        int iOooO0o0 = 0;
        int iOooO0o = 0;
        int i15 = 0;
        int i16 = iO00;
        C3801oOo00ooO c3801oOo00ooO7 = c3801oOo00ooO4;
        C3801oOo00ooO c3801oOo00ooO8 = c3801oOo00ooO3;
        int i17 = iO000oooo2;
        while (i15 < size) {
            OooO00o oooO00o3 = this.o000oo0O.get(i15);
            if (i2 == 0) {
                if (i15 < size - 1) {
                    c3801oOo00ooO2 = this.o000oo0O.get(i15 + 1).OooO0O0.OoooO0;
                    iO000oooo = 0;
                } else {
                    c3801oOo00ooO2 = this.OoooO;
                    iO000oooo = o000oooo();
                }
                C3801oOo00ooO c3801oOo00ooO9 = oooO00o3.OooO0O0.OoooO;
                C3801oOo00ooO c3801oOo00ooO10 = c3801oOo00ooO8;
                C3801oOo00ooO c3801oOo00ooO11 = c3801oOo00ooO8;
                int i18 = iOooO0o0;
                C3801oOo00ooO c3801oOo00ooO12 = c3801oOo00ooO7;
                int i19 = iOooO0o;
                C3801oOo00ooO c3801oOo00ooO13 = c3801oOo00ooO5;
                C3801oOo00ooO c3801oOo00ooO14 = c3801oOo00ooO5;
                i5 = i15;
                oooO00o3.OooOO0(i2, c3801oOo00ooO10, c3801oOo00ooO12, c3801oOo00ooO13, c3801oOo00ooO2, i16, i13, i14, iO000oooo, i3);
                int iMax = Math.max(i19, oooO00o3.OooO0o());
                iOooO0o0 = i18 + oooO00o3.OooO0o0();
                if (i5 > 0) {
                    iOooO0o0 += this.o000o0o;
                }
                c3801oOo00ooO8 = c3801oOo00ooO11;
                iOooO0o = iMax;
                c3801oOo00ooO7 = c3801oOo00ooO9;
                i13 = 0;
                c3801oOo00ooO = c3801oOo00ooO14;
                int i20 = iO000oooo;
                c3801oOo00ooO6 = c3801oOo00ooO2;
                i17 = i20;
            } else {
                C3801oOo00ooO c3801oOo00ooO15 = c3801oOo00ooO8;
                int i21 = iOooO0o0;
                int i22 = iOooO0o;
                i5 = i15;
                if (i5 < size - 1) {
                    c3801oOo00ooO = this.o000oo0O.get(i5 + 1).OooO0O0.OoooO00;
                    iO00O0000 = 0;
                } else {
                    c3801oOo00ooO = this.OoooO0O;
                    iO00O0000 = o00O0000();
                }
                C3801oOo00ooO c3801oOo00ooO16 = oooO00o3.OooO0O0.OoooO0O;
                oooO00o3.OooOO0(i2, c3801oOo00ooO15, c3801oOo00ooO7, c3801oOo00ooO, c3801oOo00ooO6, i16, i13, iO00O0000, i17, i3);
                iOooO0o = i22 + oooO00o3.OooO0o();
                int iMax2 = Math.max(i21, oooO00o3.OooO0o0());
                if (i5 > 0) {
                    iOooO0o += this.o000o0o0;
                }
                iOooO0o0 = iMax2;
                i14 = iO00O0000;
                c3801oOo00ooO8 = c3801oOo00ooO16;
                i16 = 0;
            }
            i15 = i5 + 1;
            c3801oOo00ooO5 = c3801oOo00ooO;
        }
        iArr[0] = iOooO0o;
        iArr[1] = iOooO0o0;
    }

    public void o00OO(int i) {
        this.o000o00O = i;
    }

    public void o00OO0(float f) {
        this.o000o0O = f;
    }

    public final void o00OO000(C3243oO00oOO0[] c3243oO00oOO0Arr, int i, int i2, int i3, int[] iArr) {
        OooO00o oooO00o;
        if (i == 0) {
            return;
        }
        if (this.o000oo0O.size() == 0) {
            oooO00o = new OooO00o(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, i3);
            this.o000oo0O.add(oooO00o);
        } else {
            OooO00o oooO00o2 = this.o000oo0O.get(0);
            oooO00o2.OooO0OO();
            oooO00o = oooO00o2;
            oooO00o.OooOO0(i2, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, o00(), o0O0ooO(), o00O0000(), o000oooo(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            oooO00o.OooO0O0(c3243oO00oOO0Arr[i4]);
        }
        iArr[0] = oooO00o.OooO0o();
        iArr[1] = oooO00o.OooO0o0();
    }

    public void o00OO00O(float f) {
        this.o000o0O0 = f;
    }

    public void o00OO00o(int i) {
        this.o000Oooo = i;
    }

    public void o00OO0O(int i) {
        this.o000o0oO = i;
    }

    public void o00OO0O0(int i) {
        this.o000o000 = i;
    }

    public void o00OO0OO(float f) {
        this.o000o00o = f;
    }

    public void o00OO0o(int i) {
        this.o000Ooo0 = i;
    }

    public void o00OO0o0(int i) {
        this.o000o0o0 = i;
    }

    public void o00OO0oO(float f) {
        this.o000o0OO = f;
    }

    public void o00OO0oo(int i) {
        this.o000o00 = i;
    }

    public void o00OOO(int i) {
        this.o000o0o = i;
    }

    public void o00OOO0(int i) {
        this.o000oo0 = i;
    }

    public void o00OOO00(int i) {
        this.o000oo00 = i;
    }

    public void o00OOO0O(int i) {
        this.o000o0oo = i;
    }

    public void o00OOOO(int i) {
        this.o000oOoo = i;
    }

    public void o00OOOO0(int i) {
        this.o000OooO = i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    @Override // com.ninja.engine.JH
    public void o00oOoo(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean z;
        char c;
        int iMin;
        int iMin2;
        if (this.o000O0oo > 0 && !o00O000o()) {
            oOO00O(0, 0);
            o00O00O(false);
            return;
        }
        int iO00 = o00();
        int iO00O0000 = o00O0000();
        int iO0O0ooO = o0O0ooO();
        int iO000oooo = o000oooo();
        int[] iArr = new int[2];
        int i7 = (i2 - iO00) - iO00O0000;
        int i8 = this.o000oo0;
        if (i8 == 1) {
            i7 = (i4 - iO0O0ooO) - iO000oooo;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.o000Ooo0 == -1) {
                this.o000Ooo0 = 0;
            }
            if (this.o000OooO == -1) {
                this.o000OooO = 0;
            }
        } else {
            if (this.o000Ooo0 == -1) {
                this.o000Ooo0 = 0;
            }
            if (this.o000OooO == -1) {
                this.o000OooO = 0;
            }
        }
        C3243oO00oOO0[] c3243oO00oOO0Arr = this.o000O0oO;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.o000O0oo;
            if (i10 >= i5) {
                break;
            }
            if (this.o000O0oO[i10].ooOO() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            c3243oO00oOO0Arr = new C3243oO00oOO0[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.o000O0oo; i13++) {
                C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i13];
                if (c3243oO00oOO0.ooOO() != 8) {
                    c3243oO00oOO0Arr[i12] = c3243oO00oOO0;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.o000ooO = c3243oO00oOO0Arr;
        this.o000ooOO = i6;
        int i14 = this.o000oOoo;
        if (i14 == 0) {
            z = true;
            o00OO000(c3243oO00oOO0Arr, i6, this.o000oo0, i9, iArr);
        } else if (i14 == 1) {
            z = true;
            o00O0ooo(c3243oO00oOO0Arr, i6, this.o000oo0, i9, iArr);
        } else {
            if (i14 != 2) {
                if (i14 != 3) {
                    iArr = iArr;
                    c = 0;
                    z = true;
                } else {
                    z = true;
                    o00O(c3243oO00oOO0Arr, i6, this.o000oo0, i9, iArr);
                }
                iMin = iArr[c] + iO00 + iO00O0000;
                iMin2 = iArr[z ? 1 : 0] + iO0O0ooO + iO000oooo;
                if (i == 1073741824) {
                    iMin = i2;
                } else if (i == Integer.MIN_VALUE) {
                    iMin = Math.min(iMin, i2);
                } else if (i != 0) {
                    iMin = 0;
                }
                if (i3 == 1073741824) {
                    iMin2 = i4;
                } else if (i3 == Integer.MIN_VALUE) {
                    iMin2 = Math.min(iMin2, i4);
                } else if (i3 != 0) {
                    iMin2 = 0;
                }
                oOO00O(iMin, iMin2);
                o000o0o(iMin);
                o000O0O0(iMin2);
                if (this.o000O0oo <= 0) {
                    z = false;
                }
                o00O00O(z);
            }
            z = true;
            o00O0oo(c3243oO00oOO0Arr, i6, this.o000oo0, i9, iArr);
        }
        c = 0;
        iMin = iArr[c] + iO00 + iO00O0000;
        iMin2 = iArr[z ? 1 : 0] + iO0O0ooO + iO000oooo;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = 0;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = 0;
        }
        oOO00O(iMin, iMin2);
        o000o0o(iMin);
        o000O0O0(iMin2);
        if (this.o000O0oo <= 0) {
            z = false;
        }
        o00O00O(z);
    }

    public void o0o0Oo(float f) {
        this.oooo00o = f;
    }

    public void oo0O(float f) {
        this.o000o0Oo = f;
    }
}
