package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2929o0o0OOo0 extends EI {
    public ArrayList<EI> OooOO0O;
    public int OooOO0o;

    public C2929o0o0OOo0(C3243oO00oOO0 c3243oO00oOO0, int i) {
        super(c3243oO00oOO0);
        this.OooOO0O = new ArrayList<>();
        this.OooO0o = i;
        OooOo0();
    }

    /* JADX WARN: Code duplicated, block: B:302:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x014d  */
    @Override // com.ninja.engine.EI, com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f2;
        if (this.OooO0oo.OooOO0 && this.OooO.OooOO0) {
            C3243oO00oOO0 c3243oO00oOO0OoooOO0 = this.OooO0O0.OoooOO0();
            boolean zO00O0OO = c3243oO00oOO0OoooOO0 instanceof C3242oO00oOO ? ((C3242oO00oOO) c3243oO00oOO0OoooOO0).o00O0OO() : false;
            int i13 = this.OooO.OooO0oO - this.OooO0oo.OooO0oO;
            int size = this.OooOO0O.size();
            int i14 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i14 >= size) {
                    i14 = -1;
                    break;
                } else if (this.OooOO0O.get(i14).OooO0O0.ooOO() != 8) {
                    break;
                } else {
                    i14++;
                }
            }
            int i15 = size - 1;
            for (int i16 = i15; i16 >= 0; i16--) {
                if (this.OooOO0O.get(i16).OooO0O0.ooOO() != 8) {
                    i = i16;
                    break;
                }
            }
            int i17 = 0;
            while (true) {
                if (i17 >= 2) {
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    f = 0.0f;
                    break;
                }
                int i18 = 0;
                i4 = 0;
                i5 = 0;
                int i19 = 0;
                f = 0.0f;
                while (i18 < size) {
                    EI ei = this.OooOO0O.get(i18);
                    if (ei.OooO0O0.ooOO() != i2) {
                        i19++;
                        if (i18 > 0 && i18 >= i14) {
                            i4 += ei.OooO0oo.OooO0o;
                        }
                        C3526oOO0oO0O c3526oOO0oO0O = ei.OooO0o0;
                        int i20 = c3526oOO0oO0O.OooO0oO;
                        boolean z2 = ei.OooO0Oo != C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                        if (z2) {
                            int i21 = this.OooO0o;
                            if (i21 == 0 && !ei.OooO0O0.OooO0o0.OooO0o0.OooOO0) {
                                return;
                            }
                            if (i21 == 1 && !ei.OooO0O0.OooO0o.OooO0o0.OooOO0) {
                                return;
                            } else {
                                i11 = i20;
                            }
                        } else {
                            i11 = i20;
                            if (ei.OooO00o == 1 && i17 == 0) {
                                i12 = c3526oOO0oO0O.OooOOO0;
                                i5++;
                            } else {
                                if (c3526oOO0oO0O.OooOO0) {
                                    i12 = i11;
                                }
                                if (z2) {
                                    i4 += i12;
                                } else {
                                    i5++;
                                    f2 = ei.OooO0O0.o00000oO[this.OooO0o];
                                    if (f2 >= 0.0f) {
                                        f += f2;
                                    }
                                }
                                if (i18 >= i15 && i18 < i) {
                                    i4 += -ei.OooO.OooO0o;
                                }
                            }
                            z2 = true;
                            if (z2) {
                                i5++;
                                f2 = ei.OooO0O0.o00000oO[this.OooO0o];
                                if (f2 >= 0.0f) {
                                    f += f2;
                                }
                            } else {
                                i4 += i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i12 = i11;
                        if (z2) {
                            i5++;
                            f2 = ei.OooO0O0.o00000oO[this.OooO0o];
                            if (f2 >= 0.0f) {
                                f += f2;
                            }
                        } else {
                            i4 += i12;
                        }
                        if (i18 >= i15) {
                        }
                    }
                    i18++;
                    i2 = 8;
                }
                if (i4 < i13 || i5 == 0) {
                    i3 = i19;
                    break;
                } else {
                    i17++;
                    i2 = 8;
                }
            }
            int i22 = this.OooO0oo.OooO0oO;
            if (zO00O0OO) {
                i22 = this.OooO.OooO0oO;
            }
            if (i4 > i13) {
                int i23 = (int) (((i4 - i13) / 2.0f) + 0.5f);
                i22 = zO00O0OO ? i22 + i23 : i22 - i23;
            }
            if (i5 > 0) {
                float f3 = i13 - i4;
                int i24 = (int) ((f3 / i5) + 0.5f);
                int i25 = 0;
                int i26 = 0;
                while (i25 < size) {
                    EI ei2 = this.OooOO0O.get(i25);
                    int i27 = i24;
                    int i28 = i4;
                    if (ei2.OooO0O0.ooOO() != 8 && ei2.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT) {
                        C3526oOO0oO0O c3526oOO0oO0O2 = ei2.OooO0o0;
                        if (c3526oOO0oO0O2.OooOO0) {
                            zO00O0OO = zO00O0OO;
                            i22 = i22;
                            f3 = f3;
                        } else {
                            int i29 = f > 0.0f ? (int) (((ei2.OooO0O0.o00000oO[this.OooO0o] * f3) / f) + 0.5f) : i27;
                            if (this.OooO0o == 0) {
                                C3243oO00oOO0 c3243oO00oOO0 = ei2.OooO0O0;
                                i10 = c3243oO00oOO0.OooOoOO;
                                i9 = c3243oO00oOO0.OooOoO;
                            } else {
                                C3243oO00oOO0 c3243oO00oOO1 = ei2.OooO0O0;
                                int i30 = c3243oO00oOO1.OooOooO;
                                i9 = c3243oO00oOO1.OooOoo;
                                i10 = i30;
                            }
                            int iMax = Math.max(i9, ei2.OooO00o == 1 ? Math.min(i29, c3526oOO0oO0O2.OooOOO0) : i29);
                            if (i10 > 0) {
                                iMax = Math.min(i10, iMax);
                            }
                            if (iMax != i29) {
                                i26++;
                                i29 = iMax;
                            }
                            ei2.OooO0o0.OooO0o0(i29);
                        }
                    } else {
                        zO00O0OO = zO00O0OO;
                        i22 = i22;
                        f3 = f3;
                    }
                    i25++;
                    i24 = i27;
                    i4 = i28;
                    i22 = i22;
                    f3 = f3;
                    zO00O0OO = zO00O0OO;
                    i3 = i3;
                }
                z = zO00O0OO;
                i6 = i3;
                i7 = i22;
                int i31 = i4;
                if (i26 > 0) {
                    i5 -= i26;
                    i4 = 0;
                    for (int i32 = 0; i32 < size; i32++) {
                        EI ei3 = this.OooOO0O.get(i32);
                        if (ei3.OooO0O0.ooOO() != 8) {
                            if (i32 > 0 && i32 >= i14) {
                                i4 += ei3.OooO0oo.OooO0o;
                            }
                            i4 += ei3.OooO0o0.OooO0oO;
                            if (i32 < i15 && i32 < i) {
                                i4 += -ei3.OooO.OooO0o;
                            }
                        }
                    }
                } else {
                    i4 = i31;
                }
                i8 = 2;
                if (this.OooOO0o == 2 && i26 == 0) {
                    this.OooOO0o = 0;
                }
            } else {
                z = zO00O0OO;
                i6 = i3;
                i7 = i22;
                i8 = 2;
            }
            if (i4 > i13) {
                this.OooOO0o = i8;
            }
            if (i6 > 0 && i5 == 0 && i14 == i) {
                this.OooOO0o = i8;
            }
            int i33 = this.OooOO0o;
            int i34 = i6;
            if (i33 == 1) {
                int i35 = i34 > 1 ? (i13 - i4) / (i34 - 1) : i34 == 1 ? (i13 - i4) / 2 : 0;
                if (i5 > 0) {
                    i35 = 0;
                }
                int i36 = i7;
                for (int i37 = 0; i37 < size; i37++) {
                    EI ei4 = this.OooOO0O.get(z ? size - (i37 + 1) : i37);
                    if (ei4.OooO0O0.ooOO() == 8) {
                        ei4.OooO0oo.OooO0o0(i36);
                        ei4.OooO.OooO0o0(i36);
                    } else {
                        if (i37 > 0) {
                            i36 = z ? i36 - i35 : i36 + i35;
                        }
                        if (i37 > 0 && i37 >= i14) {
                            int i38 = ei4.OooO0oo.OooO0o;
                            i36 = z ? i36 - i38 : i36 + i38;
                        }
                        (z ? ei4.OooO : ei4.OooO0oo).OooO0o0(i36);
                        C3526oOO0oO0O c3526oOO0oO0O3 = ei4.OooO0o0;
                        int i39 = c3526oOO0oO0O3.OooO0oO;
                        if (ei4.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ei4.OooO00o == 1) {
                            i39 = c3526oOO0oO0O3.OooOOO0;
                        }
                        i36 = z ? i36 - i39 : i36 + i39;
                        (z ? ei4.OooO0oo : ei4.OooO).OooO0o0(i36);
                        ei4.OooO0oO = true;
                        if (i37 < i15 && i37 < i) {
                            int i40 = -ei4.OooO.OooO0o;
                            i36 = z ? i36 - i40 : i36 + i40;
                        }
                    }
                }
                return;
            }
            if (i33 == 0) {
                int i41 = (i13 - i4) / (i34 + 1);
                if (i5 > 0) {
                    i41 = 0;
                }
                int i42 = i7;
                for (int i43 = 0; i43 < size; i43++) {
                    EI ei5 = this.OooOO0O.get(z ? size - (i43 + 1) : i43);
                    if (ei5.OooO0O0.ooOO() == 8) {
                        ei5.OooO0oo.OooO0o0(i42);
                        ei5.OooO.OooO0o0(i42);
                    } else {
                        int i44 = z ? i42 - i41 : i42 + i41;
                        if (i43 > 0 && i43 >= i14) {
                            int i45 = ei5.OooO0oo.OooO0o;
                            i44 = z ? i44 - i45 : i44 + i45;
                        }
                        (z ? ei5.OooO : ei5.OooO0oo).OooO0o0(i44);
                        C3526oOO0oO0O c3526oOO0oO0O4 = ei5.OooO0o0;
                        int iMin = c3526oOO0oO0O4.OooO0oO;
                        if (ei5.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ei5.OooO00o == 1) {
                            iMin = Math.min(iMin, c3526oOO0oO0O4.OooOOO0);
                        }
                        i42 = z ? i44 - iMin : i44 + iMin;
                        (z ? ei5.OooO0oo : ei5.OooO).OooO0o0(i42);
                        if (i43 < i15 && i43 < i) {
                            int i46 = -ei5.OooO.OooO0o;
                            i42 = z ? i42 - i46 : i42 + i46;
                        }
                    }
                }
                return;
            }
            if (i33 == 2) {
                float fOooOooo = this.OooO0o == 0 ? this.OooO0O0.OooOooo() : this.OooO0O0.Oooooo0();
                if (z) {
                    fOooOooo = 1.0f - fOooOooo;
                }
                int i47 = (int) (((i13 - i4) * fOooOooo) + 0.5f);
                if (i47 < 0 || i5 > 0) {
                    i47 = 0;
                }
                int i48 = z ? i7 - i47 : i7 + i47;
                for (int i49 = 0; i49 < size; i49++) {
                    EI ei6 = this.OooOO0O.get(z ? size - (i49 + 1) : i49);
                    if (ei6.OooO0O0.ooOO() == 8) {
                        ei6.OooO0oo.OooO0o0(i48);
                        ei6.OooO.OooO0o0(i48);
                    } else {
                        if (i49 > 0 && i49 >= i14) {
                            int i50 = ei6.OooO0oo.OooO0o;
                            i48 = z ? i48 - i50 : i48 + i50;
                        }
                        (z ? ei6.OooO : ei6.OooO0oo).OooO0o0(i48);
                        C3526oOO0oO0O c3526oOO0oO0O5 = ei6.OooO0o0;
                        int i51 = c3526oOO0oO0O5.OooO0oO;
                        if (ei6.OooO0Oo == C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT && ei6.OooO00o == 1) {
                            i51 = c3526oOO0oO0O5.OooOOO0;
                        }
                        i48 = z ? i48 - i51 : i48 + i51;
                        (z ? ei6.OooO0oo : ei6.OooO).OooO0o0(i48);
                        if (i49 < i15 && i49 < i) {
                            int i52 = -ei6.OooO.OooO0o;
                            i48 = z ? i48 - i52 : i48 + i52;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[PHI: r0 r1
      0x00a5: PHI (r0v13 int) = (r0v10 int), (r0v19 int) binds: [B:29:0x00a3, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r1v3 com.ninja.engine.oOO0O0o0) = (r1v2 com.ninja.engine.oOO0O0o0), (r1v7 com.ninja.engine.oOO0O0o0) binds: [B:29:0x00a3, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ninja.engine.EI
    public void OooO0Oo() {
        C3496oOO0O0o0 c3496oOO0O0o0OooO;
        int iOooO0oO;
        Iterator<EI> it = this.OooOO0O.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo();
        }
        int size = this.OooOO0O.size();
        if (size < 1) {
            return;
        }
        C3243oO00oOO0 c3243oO00oOO0 = this.OooOO0O.get(0).OooO0O0;
        C3243oO00oOO0 c3243oO00oOO1 = this.OooOO0O.get(size - 1).OooO0O0;
        if (this.OooO0o == 0) {
            C3801oOo00ooO c3801oOo00ooO = c3243oO00oOO0.OoooO00;
            C3801oOo00ooO c3801oOo00ooO2 = c3243oO00oOO1.OoooO0O;
            C3496oOO0O0o0 c3496oOO0O0o0OooO2 = OooO(c3801oOo00ooO, 0);
            int iOooO0oO2 = c3801oOo00ooO.OooO0oO();
            C3243oO00oOO0 c3243oO00oOO0OooOo0O = OooOo0O();
            if (c3243oO00oOO0OooOo0O != null) {
                iOooO0oO2 = c3243oO00oOO0OooOo0O.OoooO00.OooO0oO();
            }
            if (c3496oOO0O0o0OooO2 != null) {
                OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO2, iOooO0oO2);
            }
            c3496oOO0O0o0OooO = OooO(c3801oOo00ooO2, 0);
            iOooO0oO = c3801oOo00ooO2.OooO0oO();
            C3243oO00oOO0 c3243oO00oOO0OooOo0o = OooOo0o();
            if (c3243oO00oOO0OooOo0o != null) {
                iOooO0oO = c3243oO00oOO0OooOo0o.OoooO0O.OooO0oO();
            }
            if (c3496oOO0O0o0OooO != null) {
                OooO0O0(this.OooO, c3496oOO0O0o0OooO, -iOooO0oO);
            }
        } else {
            C3801oOo00ooO c3801oOo00ooO3 = c3243oO00oOO0.OoooO0;
            C3801oOo00ooO c3801oOo00ooO4 = c3243oO00oOO1.OoooO;
            C3496oOO0O0o0 c3496oOO0O0o0OooO3 = OooO(c3801oOo00ooO3, 1);
            int iOooO0oO3 = c3801oOo00ooO3.OooO0oO();
            C3243oO00oOO0 c3243oO00oOO0OooOo0O2 = OooOo0O();
            if (c3243oO00oOO0OooOo0O2 != null) {
                iOooO0oO3 = c3243oO00oOO0OooOo0O2.OoooO0.OooO0oO();
            }
            if (c3496oOO0O0o0OooO3 != null) {
                OooO0O0(this.OooO0oo, c3496oOO0O0o0OooO3, iOooO0oO3);
            }
            c3496oOO0O0o0OooO = OooO(c3801oOo00ooO4, 1);
            iOooO0oO = c3801oOo00ooO4.OooO0oO();
            C3243oO00oOO0 c3243oO00oOO0OooOo0o2 = OooOo0o();
            if (c3243oO00oOO0OooOo0o2 != null) {
                iOooO0oO = c3243oO00oOO0OooOo0o2.OoooO.OooO0oO();
            }
            if (c3496oOO0O0o0OooO != null) {
                OooO0O0(this.OooO, c3496oOO0O0o0OooO, -iOooO0oO);
            }
        }
        this.OooO0oo.OooO00o = this;
        this.OooO.OooO00o = this;
    }

    @Override // com.ninja.engine.EI
    public void OooO0o() {
        this.OooO0OO = null;
        Iterator<EI> it = this.OooOO0O.iterator();
        while (it.hasNext()) {
            it.next().OooO0o();
        }
    }

    @Override // com.ninja.engine.EI
    public void OooO0o0() {
        for (int i = 0; i < this.OooOO0O.size(); i++) {
            this.OooOO0O.get(i).OooO0o0();
        }
    }

    @Override // com.ninja.engine.EI
    public long OooOO0() {
        int size = this.OooOO0O.size();
        long jOooOO0 = 0;
        for (int i = 0; i < size; i++) {
            EI ei = this.OooOO0O.get(i);
            jOooOO0 = jOooOO0 + ((long) ei.OooO0oo.OooO0o) + ei.OooOO0() + ((long) ei.OooO.OooO0o);
        }
        return jOooOO0;
    }

    @Override // com.ninja.engine.EI
    public void OooOOO() {
        this.OooO0oo.OooOO0 = false;
        this.OooO.OooOO0 = false;
    }

    @Override // com.ninja.engine.EI
    public boolean OooOOOo() {
        int size = this.OooOO0O.size();
        for (int i = 0; i < size; i++) {
            if (!this.OooOO0O.get(i).OooOOOo()) {
                return false;
            }
        }
        return true;
    }

    public final void OooOo0() {
        C3243oO00oOO0 c3243oO00oOO0;
        C3243oO00oOO0 c3243oO00oOO0O000oOoO = this.OooO0O0;
        do {
            c3243oO00oOO0 = c3243oO00oOO0O000oOoO;
            c3243oO00oOO0O000oOoO = c3243oO00oOO0O000oOoO.o000oOoO(this.OooO0o);
        } while (c3243oO00oOO0O000oOoO != null);
        this.OooO0O0 = c3243oO00oOO0;
        this.OooOO0O.add(c3243oO00oOO0.OoooOoo(this.OooO0o));
        C3243oO00oOO0 c3243oO00oOO0OoooO0 = c3243oO00oOO0.OoooO0(this.OooO0o);
        while (c3243oO00oOO0OoooO0 != null) {
            this.OooOO0O.add(c3243oO00oOO0OoooO0.OoooOoo(this.OooO0o));
            c3243oO00oOO0OoooO0 = c3243oO00oOO0OoooO0.OoooO0(this.OooO0o);
        }
        for (EI ei : this.OooOO0O) {
            int i = this.OooO0o;
            if (i == 0) {
                ei.OooO0O0.OooO0OO = this;
            } else if (i == 1) {
                ei.OooO0O0.OooO0Oo = this;
            }
        }
        if (this.OooO0o == 0 && ((C3242oO00oOO) this.OooO0O0.OoooOO0()).o00O0OO() && this.OooOO0O.size() > 1) {
            ArrayList<EI> arrayList = this.OooOO0O;
            this.OooO0O0 = arrayList.get(arrayList.size() - 1).OooO0O0;
        }
        this.OooOO0o = this.OooO0o == 0 ? this.OooO0O0.Oooo00O() : this.OooO0O0.OoooooO();
    }

    public final C3243oO00oOO0 OooOo0O() {
        for (int i = 0; i < this.OooOO0O.size(); i++) {
            EI ei = this.OooOO0O.get(i);
            if (ei.OooO0O0.ooOO() != 8) {
                return ei.OooO0O0;
            }
        }
        return null;
    }

    public final C3243oO00oOO0 OooOo0o() {
        for (int size = this.OooOO0O.size() - 1; size >= 0; size--) {
            EI ei = this.OooOO0O.get(size);
            if (ei.OooO0O0.ooOO() != 8) {
                return ei.OooO0O0;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.OooO0o == 0 ? "horizontal : " : "vertical : ");
        for (EI ei : this.OooOO0O) {
            sb.append("<");
            sb.append(ei);
            sb.append("> ");
        }
        return sb.toString();
    }
}
