package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2776o0OOoooO {
    public static final int OooO = Integer.MIN_VALUE;
    public static final boolean OooO0Oo = false;
    public static final int OooO0o = 30;
    public static final boolean OooO0o0 = false;
    public static final int OooO0oO = 0;
    public static final int OooO0oo = 1073741824;
    public static final int OooOO0 = -1;
    public static final int OooOO0O = -2;
    public static final int OooOO0o = -3;
    public final ArrayList<C3243oO00oOO0> OooO00o = new ArrayList<>();
    public OooO00o OooO0O0 = new OooO00o();
    public C3242oO00oOO OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoooO$OooO00o */
    public static class OooO00o {
        public static int OooOO0O = 0;
        public static int OooOO0o = 1;
        public static int OooOOO0 = 2;
        public boolean OooO;
        public C3243oO00oOO0.OooO0O0 OooO00o;
        public C3243oO00oOO0.OooO0O0 OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public boolean OooO0oo;
        public int OooOO0;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoooO$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o();

        void OooO0O0(C3243oO00oOO0 c3243oO00oOO0, OooO00o oooO00o);
    }

    public C2776o0OOoooO(C3242oO00oOO c3242oO00oOO) {
        this.OooO0OO = c3242oO00oOO;
    }

    public final boolean OooO00o(OooO0O0 oooO0O0, C3243oO00oOO0 c3243oO00oOO0, int i) {
        this.OooO0O0.OooO00o = c3243oO00oOO0.Oooo00o();
        this.OooO0O0.OooO0O0 = c3243oO00oOO0.Ooooooo();
        this.OooO0O0.OooO0OO = c3243oO00oOO0.o00O0O();
        this.OooO0O0.OooO0Oo = c3243oO00oOO0.OooOooO();
        OooO00o oooO00o = this.OooO0O0;
        oooO00o.OooO = false;
        oooO00o.OooOO0 = i;
        C3243oO00oOO0.OooO0O0 oooO0O1 = oooO00o.OooO00o;
        C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
        boolean z = oooO0O1 == oooO0O2;
        boolean z2 = oooO00o.OooO0O0 == oooO0O2;
        boolean z3 = z && c3243oO00oOO0.OooooOo > 0.0f;
        boolean z4 = z2 && c3243oO00oOO0.OooooOo > 0.0f;
        if (z3 && c3243oO00oOO0.OooOoO0[0] == 4) {
            oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.FIXED;
        }
        if (z4 && c3243oO00oOO0.OooOoO0[1] == 4) {
            oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.FIXED;
        }
        oooO0O0.OooO0O0(c3243oO00oOO0, oooO00o);
        c3243oO00oOO0.o000o0o(this.OooO0O0.OooO0o0);
        c3243oO00oOO0.o000O0O0(this.OooO0O0.OooO0o);
        c3243oO00oOO0.o000OO0O(this.OooO0O0.OooO0oo);
        c3243oO00oOO0.o0000o(this.OooO0O0.OooO0oO);
        OooO00o oooO00o2 = this.OooO0O0;
        oooO00o2.OooOO0 = OooO00o.OooOO0O;
        return oooO00o2.OooO;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void OooO0O0(C3242oO00oOO c3242oO00oOO) {
        boolean z;
        C4502ooOO00O0 c4502ooOO00O0;
        C1268aG c1268aG;
        int size = c3242oO00oOO.o000O0oO.size();
        boolean zOo0oOO0 = c3242oO00oOO.oo0oOO0(64);
        OooO0O0 oooO0O0Oo00o = c3242oO00oOO.oo00o();
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = c3242oO00oOO.o000O0oO.get(i);
            if (!(c3243oO00oOO0 instanceof C4394oo0oooOO) && !(c3243oO00oOO0 instanceof C2673o0O0oOoo) && !c3243oO00oOO0.o000000O() && (!zOo0oOO0 || (c4502ooOO00O0 = c3243oO00oOO0.OooO0o0) == null || (c1268aG = c3243oO00oOO0.OooO0o) == null || !c4502ooOO00O0.OooO0o0.OooOO0 || !c1268aG.OooO0o0.OooOO0)) {
                C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = c3243oO00oOO0.OooOoO(0);
                C3243oO00oOO0.OooO0O0 oooO0O0OooOoO2 = c3243oO00oOO0.OooOoO(1);
                C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                boolean z2 = oooO0O0OooOoO == oooO0O0 && c3243oO00oOO0.OooOo0o != 1 && oooO0O0OooOoO2 == oooO0O0 && c3243oO00oOO0.OooOo != 1;
                if (!z2 && c3242oO00oOO.oo0oOO0(1) && !(c3243oO00oOO0 instanceof JH)) {
                    if (oooO0O0OooOoO == oooO0O0 && c3243oO00oOO0.OooOo0o == 0 && oooO0O0OooOoO2 != oooO0O0 && !c3243oO00oOO0.o0O0O00()) {
                        z2 = true;
                    }
                    if (oooO0O0OooOoO2 == oooO0O0 && c3243oO00oOO0.OooOo == 0 && oooO0O0OooOoO != oooO0O0 && !c3243oO00oOO0.o0O0O00()) {
                        z2 = true;
                    }
                    z = (!(oooO0O0OooOoO == oooO0O0 || oooO0O0OooOoO2 == oooO0O0) || c3243oO00oOO0.OooooOo <= 0.0f) ? z2 : true;
                }
                if (!z) {
                    OooO00o(oooO0O0Oo00o, c3243oO00oOO0, OooO00o.OooOO0O);
                    C5450x6 c5450x6 = c3242oO00oOO.o000OOO;
                    if (c5450x6 != null) {
                        c5450x6.OooO0OO++;
                    }
                }
            }
        }
        oooO0O0Oo00o.OooO00o();
    }

    public final void OooO0OO(C3242oO00oOO c3242oO00oOO, String str, int i, int i2, int i3) {
        long jNanoTime = c3242oO00oOO.o000OOO != null ? System.nanoTime() : 0L;
        int iOoooO00 = c3242oO00oOO.OoooO00();
        int iOooo = c3242oO00oOO.Oooo();
        c3242oO00oOO.o000Ooo0(0);
        c3242oO00oOO.o000OoOo(0);
        c3242oO00oOO.o000o0o(i2);
        c3242oO00oOO.o000O0O0(i3);
        c3242oO00oOO.o000Ooo0(iOoooO00);
        c3242oO00oOO.o000OoOo(iOooo);
        this.OooO0OO.o00oOOo(i);
        this.OooO0OO.o000ooOO();
        if (c3242oO00oOO.o000OOO != null) {
            long jNanoTime2 = System.nanoTime();
            C5450x6 c5450x6 = c3242oO00oOO.o000OOO;
            c5450x6.OoooO0++;
            c5450x6.OooO0O0 += jNanoTime2 - jNanoTime;
        }
    }

    public long OooO0Oo(C3242oO00oOO c3242oO00oOO, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean zO00O00o0;
        int i10;
        long j;
        int i11;
        boolean z;
        boolean z2;
        boolean z3;
        C5450x6 c5450x6;
        C2776o0OOoooO c2776o0OOoooO = this;
        OooO0O0 oooO0O0Oo00o = c3242oO00oOO.oo00o();
        int size = c3242oO00oOO.o000O0oO.size();
        int iO00O0O = c3242oO00oOO.o00O0O();
        int iOooOooO = c3242oO00oOO.OooOooO();
        boolean zOooO0O0 = C5235tc.OooO0O0(i, 128);
        boolean z4 = zOooO0O0 || C5235tc.OooO0O0(i, 64);
        if (z4) {
            for (int i12 = 0; i12 < size; i12++) {
                C3243oO00oOO0 c3243oO00oOO0 = c3242oO00oOO.o000O0oO.get(i12);
                C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = c3243oO00oOO0.Oooo00o();
                C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                boolean z5 = (oooO0O0Oooo00o == oooO0O0) && (c3243oO00oOO0.Ooooooo() == oooO0O0) && c3243oO00oOO0.OooOoOO() > 0.0f;
                if ((c3243oO00oOO0.o0O0O00() && z5) || ((c3243oO00oOO0.o000000() && z5) || (c3243oO00oOO0 instanceof JH) || c3243oO00oOO0.o0O0O00() || c3243oO00oOO0.o000000())) {
                    z4 = false;
                    break;
                }
            }
        }
        if (z4 && (c5450x6 = C2635o0O0OOo0.OooOoo) != null) {
            c5450x6.OooO0o0++;
        }
        boolean z6 = z4 & ((i4 == 1073741824 && i6 == 1073741824) || zOooO0O0);
        if (z6) {
            int iMin = Math.min(c3242oO00oOO.Oooo0oo(), i5);
            int iMin2 = Math.min(c3242oO00oOO.Oooo0oO(), i7);
            if (i4 == 1073741824 && c3242oO00oOO.o00O0O() != iMin) {
                c3242oO00oOO.o000o0o(iMin);
                c3242oO00oOO.o00O0O0o();
            }
            if (i6 == 1073741824 && c3242oO00oOO.OooOooO() != iMin2) {
                c3242oO00oOO.o000O0O0(iMin2);
                c3242oO00oOO.o00O0O0o();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zO00O00o0 = c3242oO00oOO.o00O00OO(zOooO0O0);
                i10 = 2;
            } else {
                boolean zO00O00Oo = c3242oO00oOO.o00O00Oo(zOooO0O0);
                if (i4 == 1073741824) {
                    zO00O00Oo &= c3242oO00oOO.o00O00o0(zOooO0O0, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zO00O00o0 = c3242oO00oOO.o00O00o0(zOooO0O0, 1) & zO00O00Oo;
                    i10++;
                } else {
                    zO00O00o0 = zO00O00Oo;
                }
            }
            if (zO00O00o0) {
                c3242oO00oOO.o000oo0O(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            zO00O00o0 = false;
            i10 = 0;
        }
        long jNanoTime = 0;
        if (!zO00O00o0 || i10 != 2) {
            int iO00O0 = c3242oO00oOO.o00O0();
            if (size > 0) {
                OooO0O0(c3242oO00oOO);
            }
            jNanoTime = c3242oO00oOO.o000OOO != null ? System.nanoTime() : 0L;
            OooO0o0(c3242oO00oOO);
            int size2 = c2776o0OOoooO.OooO00o.size();
            if (size > 0) {
                OooO0OO(c3242oO00oOO, "First pass", 0, iO00O0O, iOooOooO);
            }
            if (size2 > 0) {
                C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o2 = c3242oO00oOO.Oooo00o();
                C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                boolean z7 = oooO0O0Oooo00o2 == oooO0O1;
                boolean z8 = c3242oO00oOO.Ooooooo() == oooO0O1;
                int iMax = Math.max(c3242oO00oOO.o00O0O(), c2776o0OOoooO.OooO0OO.OoooO00());
                int iMax2 = Math.max(c3242oO00oOO.OooOooO(), c2776o0OOoooO.OooO0OO.Oooo());
                int i13 = 0;
                boolean zO00O00 = false;
                while (i13 < size2) {
                    C3243oO00oOO0 c3243oO00oOO1 = c2776o0OOoooO.OooO00o.get(i13);
                    long j2 = jNanoTime;
                    if (c3243oO00oOO1 instanceof JH) {
                        int iO00O0O2 = c3243oO00oOO1.o00O0O();
                        int iOooOooO2 = c3243oO00oOO1.OooOooO();
                        boolean zOooO00o = zO00O00 | c2776o0OOoooO.OooO00o(oooO0O0Oo00o, c3243oO00oOO1, OooO00o.OooOO0o);
                        C5450x6 c5450x7 = c3242oO00oOO.o000OOO;
                        if (c5450x7 != null) {
                            c5450x7.OooO0Oo++;
                        }
                        int iO00O0O3 = c3243oO00oOO1.o00O0O();
                        int iOooOooO3 = c3243oO00oOO1.OooOooO();
                        if (iO00O0O3 != iO00O0O2) {
                            c3243oO00oOO1.o000o0o(iO00O0O3);
                            if (z7 && c3243oO00oOO1.OoooOOo() > iMax) {
                                iMax = Math.max(iMax, c3243oO00oOO1.OoooOOo() + c3243oO00oOO1.OooOOo(C3801oOo00ooO.OooO00o.RIGHT).OooO0oO());
                            }
                            z3 = true;
                        } else {
                            z3 = zOooO00o;
                        }
                        if (iOooOooO3 != iOooOooO2) {
                            c3243oO00oOO1.o000O0O0(iOooOooO3);
                            if (z8 && c3243oO00oOO1.OooOo0O() > iMax2) {
                                iMax2 = Math.max(iMax2, c3243oO00oOO1.OooOo0O() + c3243oO00oOO1.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM).OooO0oO());
                            }
                            z3 = true;
                        }
                        zO00O00 = z3 | ((JH) c3243oO00oOO1).o00O00();
                    }
                    i13++;
                    iO00O0 = iO00O0;
                    jNanoTime = j2;
                    iO00O0O = iO00O0O;
                    iOooOooO = iOooOooO;
                }
                j = jNanoTime;
                int i14 = iO00O0O;
                int i15 = iOooOooO;
                int i16 = iO00O0;
                int i17 = 2;
                int i18 = 0;
                while (i18 < i17) {
                    int i19 = 0;
                    while (i19 < size2) {
                        C3243oO00oOO0 c3243oO00oOO2 = c2776o0OOoooO.OooO00o.get(i19);
                        if (((c3243oO00oOO2 instanceof InterfaceC4444ooO0OO0O) && !(c3243oO00oOO2 instanceof JH)) || (c3243oO00oOO2 instanceof C4394oo0oooOO) || c3243oO00oOO2.ooOO() == 8 || ((z6 && c3243oO00oOO2.OooO0o0.OooO0o0.OooOO0 && c3243oO00oOO2.OooO0o.OooO0o0.OooOO0) || (c3243oO00oOO2 instanceof JH))) {
                            z = z6;
                        } else {
                            int iO00O0O4 = c3243oO00oOO2.o00O0O();
                            int iOooOooO4 = c3243oO00oOO2.OooOooO();
                            int iOooOo00 = c3243oO00oOO2.OooOo00();
                            int i20 = OooO00o.OooOO0o;
                            if (i18 == 1) {
                                i20 = OooO00o.OooOOO0;
                            }
                            boolean zOooO00o2 = zO00O00 | c2776o0OOoooO.OooO00o(oooO0O0Oo00o, c3243oO00oOO2, i20);
                            C5450x6 c5450x8 = c3242oO00oOO.o000OOO;
                            z = z6;
                            if (c5450x8 != null) {
                                c5450x8.OooO0Oo++;
                            }
                            int iO00O0O5 = c3243oO00oOO2.o00O0O();
                            int iOooOooO5 = c3243oO00oOO2.OooOooO();
                            if (iO00O0O5 != iO00O0O4) {
                                c3243oO00oOO2.o000o0o(iO00O0O5);
                                if (z7 && c3243oO00oOO2.OoooOOo() > iMax) {
                                    iMax = Math.max(iMax, c3243oO00oOO2.OoooOOo() + c3243oO00oOO2.OooOOo(C3801oOo00ooO.OooO00o.RIGHT).OooO0oO());
                                }
                                z2 = true;
                            } else {
                                z2 = zOooO00o2;
                            }
                            if (iOooOooO5 != iOooOooO4) {
                                c3243oO00oOO2.o000O0O0(iOooOooO5);
                                if (z8 && c3243oO00oOO2.OooOo0O() > iMax2) {
                                    iMax2 = Math.max(iMax2, c3243oO00oOO2.OooOo0O() + c3243oO00oOO2.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM).OooO0oO());
                                }
                                z2 = true;
                            }
                            zO00O00 = (!c3243oO00oOO2.o00ooo() || iOooOo00 == c3243oO00oOO2.OooOo00()) ? z2 : true;
                        }
                        i19++;
                        c2776o0OOoooO = this;
                        z6 = z;
                    }
                    boolean z9 = z6;
                    if (!zO00O00) {
                        break;
                    }
                    i18++;
                    OooO0OO(c3242oO00oOO, "intermediate pass", i18, i14, i15);
                    i17 = 2;
                    zO00O00 = false;
                    c2776o0OOoooO = this;
                    z6 = z9;
                }
                i11 = i16;
            } else {
                j = jNanoTime;
                i11 = iO00O0;
            }
            c3242oO00oOO.o00O0Ooo(i11);
            jNanoTime = j;
        }
        return c3242oO00oOO.o000OOO != null ? System.nanoTime() - jNanoTime : jNanoTime;
    }

    public void OooO0o0(C3242oO00oOO c3242oO00oOO) {
        this.OooO00o.clear();
        int size = c3242oO00oOO.o000O0oO.size();
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = c3242oO00oOO.o000O0oO.get(i);
            C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = c3243oO00oOO0.Oooo00o();
            C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
            if (oooO0O0Oooo00o == oooO0O0 || c3243oO00oOO0.Ooooooo() == oooO0O0) {
                this.OooO00o.add(c3243oO00oOO0);
            }
        }
        c3242oO00oOO.o00O0O0o();
    }
}
