package com.ninja.engine;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.app.framework.utils.ShellUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oO00oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3242oO00oOO extends BI {
    public static int o000oo = 0;
    public static final boolean o000oo0 = false;
    public static final int o000oo00 = 8;
    public static final boolean o000oo0O = false;
    public static final boolean o000oo0o = false;
    public C3494oOO0O0Oo o000O;
    public C2776o0OOoooO o000O0oo;
    public int o000OO00;
    public boolean o000OO0o;
    public C5450x6 o000OOO;
    public C2635o0O0OOo0 o000OOo0;
    public int o000OOoO;
    public int o000Oo;
    public int o000Oo00;
    public int o000Oo0O;
    public int o000Oo0o;
    public int o000OoOO;
    public C2927o0o0OOOO[] o000OoOo;
    public C2927o0o0OOOO[] o000Ooo0;
    public boolean o000OooO;
    public boolean o000Oooo;
    public int o000o00;
    public boolean o000o000;
    public int o000o00O;
    public int o000o00o;
    public boolean o000o0O;
    public boolean o000o0O0;
    public int o000o0OO;
    public WeakReference<C3801oOo00ooO> o000o0Oo;
    public WeakReference<C3801oOo00ooO> o000o0o;
    public WeakReference<C3801oOo00ooO> o000o0o0;
    public WeakReference<C3801oOo00ooO> o000o0oO;
    public HashSet<C3243oO00oOO0> o000o0oo;
    public C2776o0OOoooO.OooO00o o000oOoo;
    public C2776o0OOoooO.OooO0O0 o0OoO0o;
    public boolean oooo00o;

    public C3242oO00oOO() {
        this.o000O0oo = new C2776o0OOoooO(this);
        this.o000O = new C3494oOO0O0Oo(this);
        this.o0OoO0o = null;
        this.o000OO0o = false;
        this.o000OOo0 = new C2635o0O0OOo0();
        this.o000Oo = 0;
        this.o000OoOO = 0;
        this.o000OoOo = new C2927o0o0OOOO[4];
        this.o000Ooo0 = new C2927o0o0OOOO[4];
        this.o000OooO = false;
        this.o000Oooo = false;
        this.o000o000 = false;
        this.o000o00 = 0;
        this.o000o00O = 0;
        this.o000o00o = 257;
        this.oooo00o = false;
        this.o000o0O0 = false;
        this.o000o0O = false;
        this.o000o0OO = 0;
        this.o000o0Oo = null;
        this.o000o0o0 = null;
        this.o000o0o = null;
        this.o000o0oO = null;
        this.o000o0oo = new HashSet<>();
        this.o000oOoo = new C2776o0OOoooO.OooO00o();
    }

    public static boolean o00O0Oo0(int i, C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO0O0 oooO0O0, C2776o0OOoooO.OooO00o oooO00o, int i2) {
        int i3;
        int i4;
        if (oooO0O0 == null) {
            return false;
        }
        if (c3243oO00oOO0.ooOO() == 8 || (c3243oO00oOO0 instanceof C4394oo0oooOO) || (c3243oO00oOO0 instanceof C2673o0O0oOoo)) {
            oooO00o.OooO0o0 = 0;
            oooO00o.OooO0o = 0;
            return false;
        }
        oooO00o.OooO00o = c3243oO00oOO0.Oooo00o();
        oooO00o.OooO0O0 = c3243oO00oOO0.Ooooooo();
        oooO00o.OooO0OO = c3243oO00oOO0.o00O0O();
        oooO00o.OooO0Oo = c3243oO00oOO0.OooOooO();
        oooO00o.OooO = false;
        oooO00o.OooOO0 = i2;
        C3243oO00oOO0.OooO0O0 oooO0O1 = oooO00o.OooO00o;
        C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
        boolean z = oooO0O1 == oooO0O2;
        boolean z2 = oooO00o.OooO0O0 == oooO0O2;
        boolean z3 = z && c3243oO00oOO0.OooooOo > 0.0f;
        boolean z4 = z2 && c3243oO00oOO0.OooooOo > 0.0f;
        if (z && c3243oO00oOO0.oo000o(0) && c3243oO00oOO0.OooOo0o == 0 && !z3) {
            oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
            if (z2 && c3243oO00oOO0.OooOo == 0) {
                oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.FIXED;
            }
            z = false;
        }
        if (z2 && c3243oO00oOO0.oo000o(1) && c3243oO00oOO0.OooOo == 0 && !z4) {
            oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
            if (z && c3243oO00oOO0.OooOo0o == 0) {
                oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.FIXED;
            }
            z2 = false;
        }
        if (c3243oO00oOO0.o00000()) {
            oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.FIXED;
            z = false;
        }
        if (c3243oO00oOO0.o00000O0()) {
            oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.FIXED;
            z2 = false;
        }
        if (z3) {
            if (c3243oO00oOO0.OooOoO0[0] == 4) {
                oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.FIXED;
            } else if (!z2) {
                C3243oO00oOO0.OooO0O0 oooO0O3 = oooO00o.OooO0O0;
                C3243oO00oOO0.OooO0O0 oooO0O4 = C3243oO00oOO0.OooO0O0.FIXED;
                if (oooO0O3 == oooO0O4) {
                    i4 = oooO00o.OooO0Oo;
                } else {
                    oooO00o.OooO00o = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    oooO0O0.OooO0O0(c3243oO00oOO0, oooO00o);
                    i4 = oooO00o.OooO0o;
                }
                oooO00o.OooO00o = oooO0O4;
                oooO00o.OooO0OO = (int) (c3243oO00oOO0.OooOoOO() * i4);
            }
        }
        if (z4) {
            if (c3243oO00oOO0.OooOoO0[1] == 4) {
                oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.FIXED;
            } else if (!z) {
                C3243oO00oOO0.OooO0O0 oooO0O5 = oooO00o.OooO00o;
                C3243oO00oOO0.OooO0O0 oooO0O6 = C3243oO00oOO0.OooO0O0.FIXED;
                if (oooO0O5 == oooO0O6) {
                    i3 = oooO00o.OooO0OO;
                } else {
                    oooO00o.OooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    oooO0O0.OooO0O0(c3243oO00oOO0, oooO00o);
                    i3 = oooO00o.OooO0o0;
                }
                oooO00o.OooO0O0 = oooO0O6;
                oooO00o.OooO0Oo = c3243oO00oOO0.OooOoo0() == -1 ? (int) (i3 / c3243oO00oOO0.OooOoOO()) : (int) (c3243oO00oOO0.OooOoOO() * i3);
            }
        }
        oooO0O0.OooO0O0(c3243oO00oOO0, oooO00o);
        c3243oO00oOO0.o000o0o(oooO00o.OooO0o0);
        c3243oO00oOO0.o000O0O0(oooO00o.OooO0o);
        c3243oO00oOO0.o000OO0O(oooO00o.OooO0oo);
        c3243oO00oOO0.o0000o(oooO00o.OooO0oO);
        oooO00o.OooOO0 = C2776o0OOoooO.OooO00o.OooOO0O;
        return oooO00o.OooO;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void Ooooo00(StringBuilder sb) {
        sb.append(this.OooOOOO + ":{\n");
        sb.append("  actualWidth:" + this.OooooO0);
        sb.append(ShellUtils.COMMAND_LINE_END);
        sb.append("  actualHeight:" + this.OooooOO);
        sb.append(ShellUtils.COMMAND_LINE_END);
        Iterator<C3243oO00oOO0> it = o000ooO0().iterator();
        while (it.hasNext()) {
            it.next().Ooooo00(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public String OooooOo() {
        return ConstraintLayout.OoooO0O;
    }

    public final void o00(C3243oO00oOO0 c3243oO00oOO0) {
        int i = this.o000Oo + 1;
        C2927o0o0OOOO[] c2927o0o0OOOOArr = this.o000Ooo0;
        if (i >= c2927o0o0OOOOArr.length) {
            this.o000Ooo0 = (C2927o0o0OOOO[]) Arrays.copyOf(c2927o0o0OOOOArr, c2927o0o0OOOOArr.length * 2);
        }
        this.o000Ooo0[this.o000Oo] = new C2927o0o0OOOO(c3243oO00oOO0, 0, o00O0OO());
        this.o000Oo++;
    }

    @Override // com.ninja.engine.BI, com.ninja.engine.C3243oO00oOO0
    public void o0000oo() {
        this.o000OOo0.OoooOOO();
        this.o000OOoO = 0;
        this.o000Oo0O = 0;
        this.o000Oo00 = 0;
        this.o000Oo0o = 0;
        this.oooo00o = false;
        super.o0000oo();
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void o000oo0O(boolean z, boolean z2) {
        super.o000oo0O(z, z2);
        int size = this.o000O0oO.size();
        for (int i = 0; i < size; i++) {
            this.o000O0oO.get(i).o000oo0O(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0310 A[PHI: r2 r16
      0x0310: PHI (r2v14 boolean) = (r2v13 boolean), (r2v18 boolean), (r2v18 boolean), (r2v18 boolean) binds: [B:142:0x02d1, B:150:0x02f6, B:151:0x02f8, B:153:0x02fe] A[DONT_GENERATE, DONT_INLINE]
      0x0310: PHI (r16v4 boolean) = (r16v3 boolean), (r16v5 boolean), (r16v5 boolean), (r16v5 boolean) binds: [B:142:0x02d1, B:150:0x02f6, B:151:0x02f8, B:153:0x02fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // com.ninja.engine.BI
    public void o000ooOO() {
        int i;
        int i2;
        boolean z;
        boolean zO00O0o0O;
        boolean z2;
        ?? r6;
        boolean z3;
        boolean z4;
        int i3;
        C3243oO00oOO0.OooO0O0 oooO0O0;
        this.Oooooo = 0;
        this.OoooooO = 0;
        this.o000o0O0 = false;
        this.o000o0O = false;
        int size = this.o000O0oO.size();
        int iMax = Math.max(0, o00O0O());
        int iMax2 = Math.max(0, OooOooO());
        C3243oO00oOO0.OooO0O0[] oooO0O0Arr = this.Ooooo00;
        C3243oO00oOO0.OooO0O0 oooO0O1 = oooO0O0Arr[1];
        C3243oO00oOO0.OooO0O0 oooO0O2 = oooO0O0Arr[0];
        C5450x6 c5450x6 = this.o000OOO;
        if (c5450x6 != null) {
            c5450x6.Oooo0OO++;
        }
        if (this.o000OO00 == 0 && C5235tc.OooO0O0(this.o000o00o, 1)) {
            C3527oOO0oO0o.OooOO0(this, oo00o());
            for (int i4 = 0; i4 < size; i4++) {
                C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i4);
                if (c3243oO00oOO0.o000000o() && !(c3243oO00oOO0 instanceof C4394oo0oooOO) && !(c3243oO00oOO0 instanceof C2673o0O0oOoo) && !(c3243oO00oOO0 instanceof JH) && !c3243oO00oOO0.o000000O()) {
                    C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = c3243oO00oOO0.OooOoO(0);
                    C3243oO00oOO0.OooO0O0 oooO0O0OooOoO2 = c3243oO00oOO0.OooOoO(1);
                    C3243oO00oOO0.OooO0O0 oooO0O3 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                    if (oooO0O0OooOoO != oooO0O3 || c3243oO00oOO0.OooOo0o == 1 || oooO0O0OooOoO2 != oooO0O3 || c3243oO00oOO0.OooOo == 1) {
                        o00O0Oo0(0, c3243oO00oOO0, this.o0OoO0o, new C2776o0OOoooO.OooO00o(), C2776o0OOoooO.OooO00o.OooOO0O);
                    }
                }
            }
        }
        if (size <= 2 || !((oooO0O2 == (oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || oooO0O1 == oooO0O0) && C5235tc.OooO0O0(this.o000o00o, 1024) && C4381oo0ooOOo.OooO0OO(this, oo00o()))) {
            i = iMax2;
            i2 = iMax;
            z = false;
        } else {
            if (oooO0O2 == oooO0O0) {
                if (iMax >= o00O0O() || iMax <= 0) {
                    iMax = o00O0O();
                } else {
                    o000o0o(iMax);
                    this.o000o0O0 = true;
                }
            }
            if (oooO0O1 == oooO0O0) {
                if (iMax2 >= OooOooO() || iMax2 <= 0) {
                    iMax2 = OooOooO();
                } else {
                    o000O0O0(iMax2);
                    this.o000o0O = true;
                }
            }
            i = iMax2;
            i2 = iMax;
            z = true;
        }
        boolean z5 = oo0oOO0(64) || oo0oOO0(128);
        C2635o0O0OOo0 c2635o0O0OOo0 = this.o000OOo0;
        c2635o0O0OOo0.OooO = false;
        c2635o0O0OOo0.OooOO0 = false;
        if (this.o000o00o != 0 && z5) {
            c2635o0O0OOo0.OooOO0 = true;
        }
        ArrayList<C3243oO00oOO0> arrayList = this.o000O0oO;
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O4 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        boolean z6 = oooO0O0Oooo00o == oooO0O4 || Ooooooo() == oooO0O4;
        o00O0Oo();
        for (int i5 = 0; i5 < size; i5++) {
            C3243oO00oOO0 c3243oO00oOO1 = this.o000O0oO.get(i5);
            if (c3243oO00oOO1 instanceof BI) {
                ((BI) c3243oO00oOO1).o000ooOO();
            }
        }
        boolean zOo0oOO0 = oo0oOO0(64);
        boolean z7 = z;
        int i6 = 0;
        boolean zO000oooo = true;
        while (zO000oooo) {
            int i7 = i6 + 1;
            try {
                this.o000OOo0.OoooOOO();
                o00O0Oo();
                OooOOOO(this.o000OOo0);
                for (int i8 = 0; i8 < size; i8++) {
                    this.o000O0oO.get(i8).OooOOOO(this.o000OOo0);
                }
                zO000oooo = o000oooo(this.o000OOo0);
                WeakReference<C3801oOo00ooO> weakReference = this.o000o0Oo;
                if (weakReference != null && weakReference.get() != null) {
                    o00O000(this.o000o0Oo.get(), this.o000OOo0.OooOOoo(this.OoooO0));
                    this.o000o0Oo = null;
                }
                WeakReference<C3801oOo00ooO> weakReference2 = this.o000o0o;
                if (weakReference2 != null && weakReference2.get() != null) {
                    o00oOoo(this.o000o0o.get(), this.o000OOo0.OooOOoo(this.OoooO));
                    this.o000o0o = null;
                }
                WeakReference<C3801oOo00ooO> weakReference3 = this.o000o0o0;
                if (weakReference3 != null && weakReference3.get() != null) {
                    o00O000(this.o000o0o0.get(), this.o000OOo0.OooOOoo(this.OoooO00));
                    this.o000o0o0 = null;
                }
                WeakReference<C3801oOo00ooO> weakReference4 = this.o000o0oO;
                if (weakReference4 != null && weakReference4.get() != null) {
                    o00oOoo(this.o000o0oO.get(), this.o000OOo0.OooOOoo(this.OoooO0O));
                    this.o000o0oO = null;
                }
                if (zO000oooo) {
                    this.o000OOo0.OoooO0();
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("EXCEPTION : " + e);
            }
            C2635o0O0OOo0 c2635o0O0OOo1 = this.o000OOo0;
            if (zO000oooo) {
                zO00O0o0O = o00O0o0O(c2635o0O0OOo1, C5235tc.OooOOO);
            } else {
                o000oo0o(c2635o0O0OOo1, zOo0oOO0);
                for (int i9 = 0; i9 < size; i9++) {
                    this.o000O0oO.get(i9).o000oo0o(this.o000OOo0, zOo0oOO0);
                }
                zO00O0o0O = false;
            }
            if (z6 && i7 < 8 && C5235tc.OooOOO[2]) {
                int i10 = 0;
                int iMax3 = 0;
                int iMax4 = 0;
                while (i10 < size) {
                    C3243oO00oOO0 c3243oO00oOO2 = this.o000O0oO.get(i10);
                    iMax4 = Math.max(iMax4, c3243oO00oOO2.Oooooo + c3243oO00oOO2.o00O0O());
                    iMax3 = Math.max(iMax3, c3243oO00oOO2.OoooooO + c3243oO00oOO2.OooOooO());
                    i10++;
                    zO00O0o0O = zO00O0o0O;
                }
                z2 = zO00O0o0O;
                int iMax5 = Math.max(this.o00Ooo, iMax4);
                int iMax6 = Math.max(this.o00o0O, iMax3);
                C3243oO00oOO0.OooO0O0 oooO0O5 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                if (oooO0O2 == oooO0O5 && o00O0O() < iMax5) {
                    o000o0o(iMax5);
                    this.Ooooo00[0] = oooO0O5;
                    z7 = true;
                    z2 = true;
                }
                if (oooO0O1 == oooO0O5 && OooOooO() < iMax6) {
                    o000O0O0(iMax6);
                    this.Ooooo00[1] = oooO0O5;
                    z7 = true;
                    z2 = true;
                }
            } else {
                z2 = zO00O0o0O;
            }
            int iMax7 = Math.max(this.o00Ooo, o00O0O());
            if (iMax7 > o00O0O()) {
                o000o0o(iMax7);
                this.Ooooo00[0] = C3243oO00oOO0.OooO0O0.FIXED;
                z7 = true;
                z2 = true;
            }
            int iMax8 = Math.max(this.o00o0O, OooOooO());
            if (iMax8 > OooOooO()) {
                o000O0O0(iMax8);
                r6 = 1;
                this.Ooooo00[1] = C3243oO00oOO0.OooO0O0.FIXED;
                z3 = true;
                z2 = true;
            } else {
                r6 = 1;
                z3 = z7;
            }
            if (z3) {
                z7 = z3;
                z4 = z2;
                i3 = 8;
            } else {
                C3243oO00oOO0.OooO0O0 oooO0O6 = this.Ooooo00[0];
                C3243oO00oOO0.OooO0O0 oooO0O7 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                if (oooO0O6 == oooO0O7 && i2 > 0 && o00O0O() > i2) {
                    this.o000o0O0 = r6;
                    this.Ooooo00[0] = C3243oO00oOO0.OooO0O0.FIXED;
                    o000o0o(i2);
                    z3 = true;
                    z2 = true;
                }
                if (this.Ooooo00[r6] != oooO0O7 || i <= 0 || OooOooO() <= i) {
                    z7 = z3;
                    z4 = z2;
                    i3 = 8;
                } else {
                    this.o000o0O = r6;
                    this.Ooooo00[r6] = C3243oO00oOO0.OooO0O0.FIXED;
                    o000O0O0(i);
                    i3 = 8;
                    z4 = true;
                    z7 = true;
                }
            }
            zO000oooo = i7 > i3 ? false : z4;
            i6 = i7;
        }
        this.o000O0oO = arrayList;
        if (z7) {
            C3243oO00oOO0.OooO0O0[] oooO0O0Arr2 = this.Ooooo00;
            oooO0O0Arr2[0] = oooO0O2;
            oooO0O0Arr2[1] = oooO0O1;
        }
        o0000O(this.o000OOo0.OooOooo());
    }

    public void o000oooO(C3243oO00oOO0 c3243oO00oOO0, int i) {
        if (i == 0) {
            o00(c3243oO00oOO0);
        } else if (i == 1) {
            o00O000o(c3243oO00oOO0);
        }
    }

    public boolean o000oooo(C2635o0O0OOo0 c2635o0O0OOo0) {
        boolean zOo0oOO0 = oo0oOO0(64);
        OooO0oO(c2635o0O0OOo0, zOo0oOO0);
        int size = this.o000O0oO.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i);
            c3243oO00oOO0.o000OOO(0, false);
            c3243oO00oOO0.o000OOO(1, false);
            if (c3243oO00oOO0 instanceof C2673o0O0oOoo) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C3243oO00oOO0 c3243oO00oOO1 = this.o000O0oO.get(i2);
                if (c3243oO00oOO1 instanceof C2673o0O0oOoo) {
                    ((C2673o0O0oOoo) c3243oO00oOO1).o00();
                }
            }
        }
        this.o000o0oo.clear();
        for (int i3 = 0; i3 < size; i3++) {
            C3243oO00oOO0 c3243oO00oOO2 = this.o000O0oO.get(i3);
            if (c3243oO00oOO2.OooO0o()) {
                if (c3243oO00oOO2 instanceof JH) {
                    this.o000o0oo.add(c3243oO00oOO2);
                } else {
                    c3243oO00oOO2.OooO0oO(c2635o0O0OOo0, zOo0oOO0);
                }
            }
        }
        while (this.o000o0oo.size() > 0) {
            int size2 = this.o000o0oo.size();
            Iterator<C3243oO00oOO0> it = this.o000o0oo.iterator();
            while (it.hasNext()) {
                JH jh = (JH) it.next();
                if (jh.o000ooo0(this.o000o0oo)) {
                    jh.OooO0oO(c2635o0O0OOo0, zOo0oOO0);
                    this.o000o0oo.remove(jh);
                    break;
                }
            }
            if (size2 == this.o000o0oo.size()) {
                Iterator<C3243oO00oOO0> it2 = this.o000o0oo.iterator();
                while (it2.hasNext()) {
                    it2.next().OooO0oO(c2635o0O0OOo0, zOo0oOO0);
                }
                this.o000o0oo.clear();
            }
        }
        if (C2635o0O0OOo0.OooOo0o) {
            HashSet<C3243oO00oOO0> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                C3243oO00oOO0 c3243oO00oOO3 = this.o000O0oO.get(i4);
                if (!c3243oO00oOO3.OooO0o()) {
                    hashSet.add(c3243oO00oOO3);
                }
            }
            OooO0o0(this, c2635o0O0OOo0, hashSet, Oooo00o() == C3243oO00oOO0.OooO0O0.WRAP_CONTENT ? 0 : 1, false);
            for (C3243oO00oOO0 c3243oO00oOO4 : hashSet) {
                C5235tc.OooO00o(this, c2635o0O0OOo0, c3243oO00oOO4);
                c3243oO00oOO4.OooO0oO(c2635o0O0OOo0, zOo0oOO0);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                C3243oO00oOO0 c3243oO00oOO5 = this.o000O0oO.get(i5);
                if (c3243oO00oOO5 instanceof C3242oO00oOO) {
                    C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3243oO00oOO5.Ooooo00;
                    C3243oO00oOO0.OooO0O0 oooO0O0 = oooO0O0Arr[0];
                    C3243oO00oOO0.OooO0O0 oooO0O1 = oooO0O0Arr[1];
                    C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                    if (oooO0O0 == oooO0O2) {
                        c3243oO00oOO5.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
                    }
                    if (oooO0O1 == oooO0O2) {
                        c3243oO00oOO5.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
                    }
                    c3243oO00oOO5.OooO0oO(c2635o0O0OOo0, zOo0oOO0);
                    if (oooO0O0 == oooO0O2) {
                        c3243oO00oOO5.o000OO00(oooO0O0);
                    }
                    if (oooO0O1 == oooO0O2) {
                        c3243oO00oOO5.o000o0O(oooO0O1);
                    }
                } else {
                    C5235tc.OooO00o(this, c2635o0O0OOo0, c3243oO00oOO5);
                    if (!c3243oO00oOO5.OooO0o()) {
                        c3243oO00oOO5.OooO0oO(c2635o0O0OOo0, zOo0oOO0);
                    }
                }
            }
        }
        if (this.o000Oo > 0) {
            C2925o0o0OOO.OooO0O0(this, c2635o0O0OOo0, null, 0);
        }
        if (this.o000OoOO > 0) {
            C2925o0o0OOO.OooO0O0(this, c2635o0O0OOo0, null, 1);
        }
        return true;
    }

    public int o00O0() {
        return this.o000o00o;
    }

    public void o00O00(C3801oOo00ooO c3801oOo00ooO) {
        WeakReference<C3801oOo00ooO> weakReference = this.o000o0o;
        if (weakReference == null || weakReference.get() == null || c3801oOo00ooO.OooO0o() > this.o000o0o.get().OooO0o()) {
            this.o000o0o = new WeakReference<>(c3801oOo00ooO);
        }
    }

    public final void o00O000(C3801oOo00ooO c3801oOo00ooO, C1371bu c1371bu) {
        this.o000OOo0.OooO0oo(this.o000OOo0.OooOOoo(c3801oOo00ooO), c1371bu, 0, 5);
    }

    public void o00O0000(C3801oOo00ooO c3801oOo00ooO) {
        WeakReference<C3801oOo00ooO> weakReference = this.o000o0oO;
        if (weakReference == null || weakReference.get() == null || c3801oOo00ooO.OooO0o() > this.o000o0oO.get().OooO0o()) {
            this.o000o0oO = new WeakReference<>(c3801oOo00ooO);
        }
    }

    public final void o00O000o(C3243oO00oOO0 c3243oO00oOO0) {
        int i = this.o000OoOO + 1;
        C2927o0o0OOOO[] c2927o0o0OOOOArr = this.o000OoOo;
        if (i >= c2927o0o0OOOOArr.length) {
            this.o000OoOo = (C2927o0o0OOOO[]) Arrays.copyOf(c2927o0o0OOOOArr, c2927o0o0OOOOArr.length * 2);
        }
        this.o000OoOo[this.o000OoOO] = new C2927o0o0OOOO(c3243oO00oOO0, 1, o00O0OO());
        this.o000OoOO++;
    }

    public void o00O00O(C3801oOo00ooO c3801oOo00ooO) {
        WeakReference<C3801oOo00ooO> weakReference = this.o000o0Oo;
        if (weakReference == null || weakReference.get() == null || c3801oOo00ooO.OooO0o() > this.o000o0Oo.get().OooO0o()) {
            this.o000o0Oo = new WeakReference<>(c3801oOo00ooO);
        }
    }

    public boolean o00O00OO(boolean z) {
        return this.o000O.OooO0oO(z);
    }

    public boolean o00O00Oo(boolean z) {
        return this.o000O.OooO0oo(z);
    }

    public void o00O00o(C5450x6 c5450x6) {
        this.o000OOO = c5450x6;
        this.o000OOo0.OooOooO(c5450x6);
    }

    public boolean o00O00o0(boolean z, int i) {
        return this.o000O.OooO(z, i);
    }

    public ArrayList<C4394oo0oooOO> o00O00oO() {
        ArrayList<C4394oo0oooOO> arrayList = new ArrayList<>();
        int size = this.o000O0oO.size();
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i);
            if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
                if (c4394oo0oooOO.o000ooOO() == 0) {
                    arrayList.add(c4394oo0oooOO);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<C4394oo0oooOO> o00O0O0() {
        ArrayList<C4394oo0oooOO> arrayList = new ArrayList<>();
        int size = this.o000O0oO.size();
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i);
            if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
                if (c4394oo0oooOO.o000ooOO() == 1) {
                    arrayList.add(c4394oo0oooOO);
                }
            }
        }
        return arrayList;
    }

    public C2635o0O0OOo0 o00O0O00() {
        return this.o000OOo0;
    }

    public boolean o00O0O0O() {
        return false;
    }

    public void o00O0O0o() {
        this.o000O.OooOOOO();
    }

    public boolean o00O0OO() {
        return this.o000OO0o;
    }

    public void o00O0OO0() {
        this.o000O.OooOOOo();
    }

    public boolean o00O0OOO() {
        return this.o000o0O0;
    }

    public long o00O0OOo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.o000OOoO = i8;
        this.o000Oo00 = i9;
        return this.o000O0oo.OooO0Oo(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    public final void o00O0Oo() {
        this.o000Oo = 0;
        this.o000OoOO = 0;
    }

    public void o00O0OoO(C2776o0OOoooO.OooO0O0 oooO0O0) {
        this.o0OoO0o = oooO0O0;
        this.o000O.OooOo0(oooO0O0);
    }

    public void o00O0Ooo(int i) {
        this.o000o00o = i;
        C2635o0O0OOo0.OooOo0o = oo0oOO0(512);
    }

    public void o00O0o0(boolean z) {
        this.o000OO0o = z;
    }

    public void o00O0o00(int i, int i2, int i3, int i4) {
        this.o000OOoO = i;
        this.o000Oo00 = i2;
        this.o000Oo0O = i3;
        this.o000Oo0o = i4;
    }

    public boolean o00O0o0O(C2635o0O0OOo0 c2635o0O0OOo0, boolean[] zArr) {
        zArr[2] = false;
        boolean zOo0oOO0 = oo0oOO0(64);
        o000oo0o(c2635o0O0OOo0, zOo0oOO0);
        int size = this.o000O0oO.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO.get(i);
            c3243oO00oOO0.o000oo0o(c2635o0O0OOo0, zOo0oOO0);
            if (c3243oO00oOO0.o00oO0O()) {
                z = true;
            }
        }
        return z;
    }

    public void o00O0o0o() {
        this.o000O0oo.OooO0o0(this);
    }

    public void o00oOOo(int i) {
        this.o000OO00 = i;
    }

    public final void o00oOoo(C3801oOo00ooO c3801oOo00ooO, C1371bu c1371bu) {
        this.o000OOo0.OooO0oo(c1371bu, this.o000OOo0.OooOOoo(c3801oOo00ooO), 0, 5);
    }

    public void o0O0ooO(C3801oOo00ooO c3801oOo00ooO) {
        WeakReference<C3801oOo00ooO> weakReference = this.o000o0o0;
        if (weakReference == null || weakReference.get() == null || c3801oOo00ooO.OooO0o() > this.o000o0o0.get().OooO0o()) {
            this.o000o0o0 = new WeakReference<>(c3801oOo00ooO);
        }
    }

    public void oOO00O() {
        this.o000O.OooO0o(Oooo00o(), Ooooooo());
    }

    public C2776o0OOoooO.OooO0O0 oo00o() {
        return this.o0OoO0o;
    }

    public boolean oo0o0O0() {
        return this.o000o0O;
    }

    public boolean oo0oOO0(int i) {
        return (this.o000o00o & i) == i;
    }

    public C3242oO00oOO(int i, int i2) {
        super(i, i2);
        this.o000O0oo = new C2776o0OOoooO(this);
        this.o000O = new C3494oOO0O0Oo(this);
        this.o0OoO0o = null;
        this.o000OO0o = false;
        this.o000OOo0 = new C2635o0O0OOo0();
        this.o000Oo = 0;
        this.o000OoOO = 0;
        this.o000OoOo = new C2927o0o0OOOO[4];
        this.o000Ooo0 = new C2927o0o0OOOO[4];
        this.o000OooO = false;
        this.o000Oooo = false;
        this.o000o000 = false;
        this.o000o00 = 0;
        this.o000o00O = 0;
        this.o000o00o = 257;
        this.oooo00o = false;
        this.o000o0O0 = false;
        this.o000o0O = false;
        this.o000o0OO = 0;
        this.o000o0Oo = null;
        this.o000o0o0 = null;
        this.o000o0o = null;
        this.o000o0oO = null;
        this.o000o0oo = new HashSet<>();
        this.o000oOoo = new C2776o0OOoooO.OooO00o();
    }

    public C3242oO00oOO(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.o000O0oo = new C2776o0OOoooO(this);
        this.o000O = new C3494oOO0O0Oo(this);
        this.o0OoO0o = null;
        this.o000OO0o = false;
        this.o000OOo0 = new C2635o0O0OOo0();
        this.o000Oo = 0;
        this.o000OoOO = 0;
        this.o000OoOo = new C2927o0o0OOOO[4];
        this.o000Ooo0 = new C2927o0o0OOOO[4];
        this.o000OooO = false;
        this.o000Oooo = false;
        this.o000o000 = false;
        this.o000o00 = 0;
        this.o000o00O = 0;
        this.o000o00o = 257;
        this.oooo00o = false;
        this.o000o0O0 = false;
        this.o000o0O = false;
        this.o000o0OO = 0;
        this.o000o0Oo = null;
        this.o000o0o0 = null;
        this.o000o0o = null;
        this.o000o0oO = null;
        this.o000o0oo = new HashSet<>();
        this.o000oOoo = new C2776o0OOoooO.OooO00o();
    }

    public C3242oO00oOO(String str, int i, int i2) {
        super(i, i2);
        this.o000O0oo = new C2776o0OOoooO(this);
        this.o000O = new C3494oOO0O0Oo(this);
        this.o0OoO0o = null;
        this.o000OO0o = false;
        this.o000OOo0 = new C2635o0O0OOo0();
        this.o000Oo = 0;
        this.o000OoOO = 0;
        this.o000OoOo = new C2927o0o0OOOO[4];
        this.o000Ooo0 = new C2927o0o0OOOO[4];
        this.o000OooO = false;
        this.o000Oooo = false;
        this.o000o000 = false;
        this.o000o00 = 0;
        this.o000o00O = 0;
        this.o000o00o = 257;
        this.oooo00o = false;
        this.o000o0O0 = false;
        this.o000o0O = false;
        this.o000o0OO = 0;
        this.o000o0Oo = null;
        this.o000o0o0 = null;
        this.o000o0o = null;
        this.o000o0oO = null;
        this.o000o0oo = new HashSet<>();
        this.o000oOoo = new C2776o0OOoooO.OooO00o();
        o0000oOo(str);
    }
}
