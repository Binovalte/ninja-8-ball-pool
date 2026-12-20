package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4379oo0ooOO0 extends JH {
    public static final int o000oo = 0;
    public static final int o000ooO = 1;
    public static final int o000ooO0 = 1;
    public static final int o000ooOO = 2;
    public static final int o000ooo = 50;
    public static final int o000ooo0 = 3;
    public static final int o000oooO = 50;
    public C3242oO00oOO o000Ooo0;
    public C3243oO00oOO0[] o000OooO;
    public int o000o00;
    public int o000o000;
    public int o000o00O;
    public int o000o00o;
    public String o000o0O;
    public float o000o0O0;
    public String o000o0OO;
    public String o000o0Oo;
    public int o000o0o;
    public String o000o0o0;
    public boolean[][] o000o0oo;
    public int o000oo0;
    public int[][] o000oo00;
    public int[][] o000oo0O;
    public float oooo00o;
    public boolean o000Oooo = false;
    public int o000o0oO = 0;
    public Set<String> o000oOoo = new HashSet();
    public int o000oo0o = 0;

    public C4379oo0ooOO0() {
        o0o0Oo();
        o00O0oO();
    }

    public static /* synthetic */ int o00O0ooo(String str, String str2) {
        return Integer.parseInt(str.split(":")[0]) - Integer.parseInt(str2.split(":")[0]);
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(@InterfaceC0711Ka C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        super.OooO0oO(c2635o0O0OOo0, z);
        o00O0O0();
    }

    public final C3243oO00oOO0 o00O() {
        C3243oO00oOO0 c3243oO00oOO0 = new C3243oO00oOO0();
        C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3243oO00oOO0.Ooooo00;
        C3243oO00oOO0.OooO0O0 oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
        oooO0O0Arr[0] = oooO0O0;
        oooO0O0Arr[1] = oooO0O0;
        c3243oO00oOO0.OooOOOO = String.valueOf(c3243oO00oOO0.hashCode());
        return c3243oO00oOO0;
    }

    public final void o00O0O0() {
        o00OO0();
        o00OO00o();
        o00O0O0O();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    public final void o00O0O0O() {
        int[][] iArr;
        int i;
        for (int i2 = 0; i2 < this.o000O0oo; i2++) {
            if (!this.o000oOoo.contains(this.o000O0oO[i2].OooOOOO)) {
                int iO00O0Ooo = o00O0Ooo();
                int iO00oOOo = o00oOOo(iO00O0Ooo);
                int iO00O0OOo = o00O0OOo(iO00O0Ooo);
                if (iO00O0Ooo == -1) {
                    return;
                }
                if (!o00O0oo0() || (iArr = this.o000oo0O) == null || (i = this.o000oo0o) >= iArr.length) {
                    oo0o0O0(this.o000O0oO[i2], iO00oOOo, iO00O0OOo, 1, 1);
                } else {
                    int[] iArr2 = iArr[i];
                    if (iArr2[0] == iO00O0Ooo) {
                        this.o000o0oo[iO00oOOo][iO00O0OOo] = true;
                        if (o00O0oOo(iO00oOOo, iO00O0OOo, iArr2[1], iArr2[2])) {
                            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i2];
                            int[] iArr3 = this.o000oo0O[this.o000oo0o];
                            oo0o0O0(c3243oO00oOO0, iO00oOOo, iO00O0OOo, iArr3[1], iArr3[2]);
                            this.o000oo0o++;
                        }
                    } else {
                        oo0o0O0(this.o000O0oO[i2], iO00oOOo, iO00O0OOo, 1, 1);
                    }
                }
            }
        }
    }

    public final void o00O0O0o(C3243oO00oOO0 c3243oO00oOO0) {
        c3243oO00oOO0.o000OO0o(-1.0f);
        c3243oO00oOO0.OoooO00.OooOo();
        c3243oO00oOO0.OoooO0O.OooOo();
    }

    public final void o00O0OO() {
        int iMax = Math.max(this.o000o000, this.o000o00O);
        C3243oO00oOO0[] c3243oO00oOO0Arr = this.o000OooO;
        int i = 0;
        if (c3243oO00oOO0Arr == null) {
            this.o000OooO = new C3243oO00oOO0[iMax];
            while (true) {
                C3243oO00oOO0[] c3243oO00oOO0Arr2 = this.o000OooO;
                if (i >= c3243oO00oOO0Arr2.length) {
                    return;
                }
                c3243oO00oOO0Arr2[i] = o00O();
                i++;
            }
        } else {
            if (iMax == c3243oO00oOO0Arr.length) {
                return;
            }
            C3243oO00oOO0[] c3243oO00oOO0Arr3 = new C3243oO00oOO0[iMax];
            while (i < iMax) {
                C3243oO00oOO0[] c3243oO00oOO0Arr4 = this.o000OooO;
                if (i < c3243oO00oOO0Arr4.length) {
                    c3243oO00oOO0Arr3[i] = c3243oO00oOO0Arr4[i];
                } else {
                    c3243oO00oOO0Arr3[i] = o00O();
                }
                i++;
            }
            while (true) {
                C3243oO00oOO0[] c3243oO00oOO0Arr5 = this.o000OooO;
                if (iMax >= c3243oO00oOO0Arr5.length) {
                    this.o000OooO = c3243oO00oOO0Arr3;
                    return;
                } else {
                    this.o000Ooo0.o000ooo0(c3243oO00oOO0Arr5[iMax]);
                    iMax++;
                }
            }
        }
    }

    public final void o00O0OO0(C3243oO00oOO0 c3243oO00oOO0) {
        c3243oO00oOO0.o000o0Oo(-1.0f);
        c3243oO00oOO0.OoooO0.OooOo();
        c3243oO00oOO0.OoooO.OooOo();
        c3243oO00oOO0.OoooOO0.OooOo();
    }

    public final void o00O0OOO(boolean z) {
        int[][] iArrO00OO000;
        int[][] iArrO00OO001;
        if (z) {
            for (int i = 0; i < this.o000o0oo.length; i++) {
                int i2 = 0;
                while (true) {
                    boolean[][] zArr = this.o000o0oo;
                    if (i2 < zArr[0].length) {
                        zArr[i][i2] = true;
                        i2++;
                    }
                }
            }
            for (int i3 = 0; i3 < this.o000oo00.length; i3++) {
                int i4 = 0;
                while (true) {
                    int[][] iArr = this.o000oo00;
                    if (i4 < iArr[0].length) {
                        iArr[i3][i4] = -1;
                        i4++;
                    }
                }
            }
        }
        this.o000o0oO = 0;
        String str = this.o000o0o0;
        if (str != null && !str.trim().isEmpty() && (iArrO00OO001 = o00OO000(this.o000o0o0, false)) != null) {
            o00O0o0o(iArrO00OO001);
        }
        String str2 = this.o000o0Oo;
        if (str2 == null || str2.trim().isEmpty() || (iArrO00OO000 = o00OO000(this.o000o0Oo, true)) == null) {
            return;
        }
        o00O0o(iArrO00OO000);
    }

    public final int o00O0OOo(int i) {
        return this.o000o0o == 1 ? i / this.o000o000 : i % this.o000o00O;
    }

    public int o00O0Oo() {
        return this.o000oo0;
    }

    @InterfaceC0711Ka
    public String o00O0Oo0() {
        return this.o000o0OO;
    }

    public float o00O0OoO() {
        return this.oooo00o;
    }

    public final int o00O0Ooo() {
        boolean z = false;
        int i = 0;
        while (!z) {
            i = this.o000o0oO;
            if (i >= this.o000o000 * this.o000o00O) {
                return -1;
            }
            int iO00oOOo = o00oOOo(i);
            int iO00O0OOo = o00O0OOo(this.o000o0oO);
            boolean[] zArr = this.o000o0oo[iO00oOOo];
            if (zArr[iO00O0OOo]) {
                zArr[iO00O0OOo] = false;
                z = true;
            }
            this.o000o0oO++;
        }
        return i;
    }

    public final void o00O0o(int[][] iArr) {
        if (o00O0oo0()) {
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            int iO00oOOo = o00oOOo(iArr[i][0]);
            int iO00O0OOo = o00O0OOo(iArr[i][0]);
            int[] iArr2 = iArr[i];
            if (!o00O0oOo(iO00oOOo, iO00O0OOo, iArr2[1], iArr2[2])) {
                return;
            }
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[i];
            int[] iArr3 = iArr[i];
            oo0o0O0(c3243oO00oOO0, iO00oOOo, iO00O0OOo, iArr3[1], iArr3[2]);
            this.o000oOoo.add(this.o000O0oO[i].OooOOOO);
        }
    }

    @InterfaceC0711Ka
    public String o00O0o0() {
        return this.o000o0O;
    }

    public int o00O0o00() {
        return this.o000o0o;
    }

    public float o00O0o0O() {
        return this.o000o0O0;
    }

    public final void o00O0o0o(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!o00O0oOo(o00oOOo(iArr2[0]), o00O0OOo(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    public final void o00O0oO() {
        boolean[][] zArr;
        int[][] iArr = this.o000oo00;
        boolean z = false;
        if (iArr != null && iArr.length == this.o000O0oo && (zArr = this.o000o0oo) != null && zArr.length == this.o000o000 && zArr[0].length == this.o000o00O) {
            z = true;
        }
        if (!z) {
            o00O0oOO();
        }
        o00O0OOO(z);
    }

    public final void o00O0oOO() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.o000o000, this.o000o00O);
        this.o000o0oo = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i = this.o000O0oo;
        if (i > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i, 4);
            this.o000oo00 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    public final boolean o00O0oOo(int i, int i2, int i3, int i4) {
        for (int i5 = i; i5 < i + i3; i5++) {
            for (int i6 = i2; i6 < i2 + i4; i6++) {
                boolean[][] zArr = this.o000o0oo;
                if (i5 < zArr.length && i6 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i5];
                    if (zArr2[i6]) {
                        zArr2[i6] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean o00O0oo() {
        return (this.o000oo0 & 1) > 0;
    }

    public final boolean o00O0oo0() {
        return (this.o000oo0 & 2) > 0;
    }

    public void o00OO(@InterfaceC1485da String str) {
        String str2 = this.o000o0o0;
        if (str2 == null || !str2.equals(str)) {
            this.o000Oooo = false;
            this.o000o0o0 = str;
        }
    }

    public final void o00OO0() {
        int i;
        C3801oOo00ooO c3801oOo00ooO;
        C3801oOo00ooO c3801oOo00ooO2;
        int iMax = Math.max(this.o000o000, this.o000o00O);
        C3243oO00oOO0 c3243oO00oOO0 = this.o000OooO[0];
        float[] fArrO00OO00O = o00OO00O(this.o000o000, this.o000o0O);
        if (this.o000o000 == 1) {
            o00O0OO0(c3243oO00oOO0);
            c3243oO00oOO0.OoooO0.OooO00o(this.OoooO0, 0);
            c3243oO00oOO0.OoooO.OooO00o(this.OoooO, 0);
            return;
        }
        int i2 = 0;
        while (true) {
            i = this.o000o000;
            if (i2 >= i) {
                break;
            }
            C3243oO00oOO0 c3243oO00oOO1 = this.o000OooO[i2];
            o00O0OO0(c3243oO00oOO1);
            if (fArrO00OO00O != null) {
                c3243oO00oOO1.o000o0Oo(fArrO00OO00O[i2]);
            }
            c3243oO00oOO1.OoooO0.OooO00o(i2 > 0 ? this.o000OooO[i2 - 1].OoooO : this.OoooO0, 0);
            if (i2 < this.o000o000 - 1) {
                c3801oOo00ooO = c3243oO00oOO1.OoooO;
                c3801oOo00ooO2 = this.o000OooO[i2 + 1].OoooO0;
            } else {
                c3801oOo00ooO = c3243oO00oOO1.OoooO;
                c3801oOo00ooO2 = this.OoooO;
            }
            c3801oOo00ooO.OooO00o(c3801oOo00ooO2, 0);
            if (i2 > 0) {
                c3243oO00oOO1.OoooO0.OooO0oO = (int) this.o000o0O0;
            }
            i2++;
        }
        while (i < iMax) {
            C3243oO00oOO0 c3243oO00oOO2 = this.o000OooO[i];
            o00O0OO0(c3243oO00oOO2);
            c3243oO00oOO2.OoooO0.OooO00o(this.OoooO0, 0);
            c3243oO00oOO2.OoooO.OooO00o(this.OoooO, 0);
            i++;
        }
    }

    public final int[][] o00OO000(String str, boolean z) {
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new Comparator() { // from class: com.ninja.engine.oo0ooO0o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C4379oo0ooOO0.o00O0ooo((String) obj, (String) obj2);
                }
            });
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.o000o000 == 1 || this.o000o00O == 1) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    String[] strArrSplit2 = strArrSplit[i3].trim().split(":");
                    iArr[i3][0] = Integer.parseInt(strArrSplit2[0]);
                    int[] iArr2 = iArr[i3];
                    iArr2[1] = 1;
                    iArr2[2] = 1;
                    if (this.o000o00O == 1) {
                        iArr2[1] = Integer.parseInt(strArrSplit2[1]);
                        i += iArr[i3][1];
                        if (z) {
                            i--;
                        }
                    }
                    if (this.o000o000 == 1) {
                        iArr[i3][2] = Integer.parseInt(strArrSplit2[1]);
                        i2 += iArr[i3][2];
                        if (z) {
                            i2--;
                        }
                    }
                }
                if (i != 0 && !this.o000Oooo) {
                    oo0O(this.o000o000 + i);
                }
                if (i2 != 0 && !this.o000Oooo) {
                    o00OO0O(this.o000o00O + i2);
                }
                this.o000Oooo = true;
            } else {
                for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                    String[] strArrSplit3 = strArrSplit[i4].trim().split(":");
                    String[] strArrSplit4 = strArrSplit3[1].split("x");
                    iArr[i4][0] = Integer.parseInt(strArrSplit3[0]);
                    if (o00O0oo()) {
                        iArr[i4][1] = Integer.parseInt(strArrSplit4[1]);
                        iArr[i4][2] = Integer.parseInt(strArrSplit4[0]);
                    } else {
                        iArr[i4][1] = Integer.parseInt(strArrSplit4[0]);
                        iArr[i4][2] = Integer.parseInt(strArrSplit4[1]);
                    }
                }
            }
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public final float[] o00OO00O(int i, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < strArrSplit.length) {
                try {
                    fArr[i2] = Float.parseFloat(strArrSplit[i2]);
                } catch (Exception e) {
                    System.err.println("Error parsing `" + strArrSplit[i2] + "`: " + e.getMessage());
                    fArr[i2] = 1.0f;
                }
            } else {
                fArr[i2] = 1.0f;
            }
        }
        return fArr;
    }

    public final void o00OO00o() {
        int i;
        C3801oOo00ooO c3801oOo00ooO;
        C3801oOo00ooO c3801oOo00ooO2;
        int iMax = Math.max(this.o000o000, this.o000o00O);
        C3243oO00oOO0 c3243oO00oOO0 = this.o000OooO[0];
        float[] fArrO00OO00O = o00OO00O(this.o000o00O, this.o000o0OO);
        if (this.o000o00O == 1) {
            o00O0O0o(c3243oO00oOO0);
            c3243oO00oOO0.OoooO00.OooO00o(this.OoooO00, 0);
            c3243oO00oOO0.OoooO0O.OooO00o(this.OoooO0O, 0);
            return;
        }
        int i2 = 0;
        while (true) {
            i = this.o000o00O;
            if (i2 >= i) {
                break;
            }
            C3243oO00oOO0 c3243oO00oOO1 = this.o000OooO[i2];
            o00O0O0o(c3243oO00oOO1);
            if (fArrO00OO00O != null) {
                c3243oO00oOO1.o000OO0o(fArrO00OO00O[i2]);
            }
            c3243oO00oOO1.OoooO00.OooO00o(i2 > 0 ? this.o000OooO[i2 - 1].OoooO0O : this.OoooO00, 0);
            if (i2 < this.o000o00O - 1) {
                c3801oOo00ooO = c3243oO00oOO1.OoooO0O;
                c3801oOo00ooO2 = this.o000OooO[i2 + 1].OoooO00;
            } else {
                c3801oOo00ooO = c3243oO00oOO1.OoooO0O;
                c3801oOo00ooO2 = this.OoooO0O;
            }
            c3801oOo00ooO.OooO00o(c3801oOo00ooO2, 0);
            if (i2 > 0) {
                c3243oO00oOO1.OoooO00.OooO0oO = (int) this.oooo00o;
            }
            i2++;
        }
        while (i < iMax) {
            C3243oO00oOO0 c3243oO00oOO2 = this.o000OooO[i];
            o00O0O0o(c3243oO00oOO2);
            c3243oO00oOO2.OoooO00.OooO00o(this.OoooO00, 0);
            c3243oO00oOO2.OoooO0O.OooO00o(this.OoooO0O, 0);
            i++;
        }
    }

    public void o00OO0O(int i) {
        if (i <= 50 && this.o000o00o != i) {
            this.o000o00o = i;
            o0o0Oo();
            o00O0oOO();
        }
    }

    public void o00OO0O0(@InterfaceC1485da String str) {
        String str2 = this.o000o0OO;
        if (str2 == null || !str2.equals(str)) {
            this.o000o0OO = str;
        }
    }

    public void o00OO0OO(@InterfaceC1485da C3242oO00oOO c3242oO00oOO) {
        this.o000Ooo0 = c3242oO00oOO;
    }

    public void o00OO0o(float f) {
        if (f >= 0.0f && this.oooo00o != f) {
            this.oooo00o = f;
        }
    }

    public void o00OO0o0(int i) {
        this.o000oo0 = i;
    }

    public void o00OO0oO(int i) {
        if ((i == 0 || i == 1) && this.o000o0o != i) {
            this.o000o0o = i;
        }
    }

    public void o00OO0oo(@InterfaceC1485da String str) {
        String str2 = this.o000o0O;
        if (str2 == null || !str2.equals(str)) {
            this.o000o0O = str;
        }
    }

    public void o00OOO0(float f) {
        if (f >= 0.0f && this.o000o0O0 != f) {
            this.o000o0O0 = f;
        }
    }

    public void o00OOO00(@InterfaceC1485da CharSequence charSequence) {
        String str = this.o000o0Oo;
        if (str == null || !str.equals(charSequence.toString())) {
            this.o000Oooo = false;
            this.o000o0Oo = charSequence.toString();
        }
    }

    public final void o00OOO0O(boolean z) {
        int[][] iArrO00OO000;
        if (this.o000o000 < 1 || this.o000o00O < 1) {
            return;
        }
        if (z) {
            for (int i = 0; i < this.o000o0oo.length; i++) {
                int i2 = 0;
                while (true) {
                    boolean[][] zArr = this.o000o0oo;
                    if (i2 < zArr[0].length) {
                        zArr[i][i2] = true;
                        i2++;
                    }
                }
            }
            this.o000oOoo.clear();
        }
        this.o000o0oO = 0;
        String str = this.o000o0o0;
        if (str != null && !str.trim().isEmpty() && (iArrO00OO000 = o00OO000(this.o000o0o0, false)) != null) {
            o00O0o0o(iArrO00OO000);
        }
        String str2 = this.o000o0Oo;
        if (str2 != null && !str2.trim().isEmpty()) {
            this.o000oo0O = o00OO000(this.o000o0Oo, true);
        }
        o00O0OO();
        int[][] iArr = this.o000oo0O;
        if (iArr != null) {
            o00O0o(iArr);
        }
    }

    public final int o00oOOo(int i) {
        return this.o000o0o == 1 ? i % this.o000o000 : i / this.o000o00O;
    }

    @Override // com.ninja.engine.JH
    public void o00oOoo(int i, int i2, int i3, int i4) {
        super.o00oOoo(i, i2, i3, i4);
        this.o000Ooo0 = (C3242oO00oOO) OoooOO0();
        o00OOO0O(false);
        this.o000Ooo0.o000oo(this.o000OooO);
    }

    public final void o0o0Oo() {
        int i;
        int iSqrt = this.o000o00;
        if (iSqrt == 0 || (i = this.o000o00o) == 0) {
            int i2 = this.o000o00o;
            if (i2 > 0) {
                this.o000o00O = i2;
                this.o000o000 = ((this.o000O0oo + i2) - 1) / i2;
                return;
            } else {
                if (iSqrt <= 0) {
                    iSqrt = (int) (Math.sqrt(this.o000O0oo) + 1.5d);
                }
                this.o000o000 = iSqrt;
                i = ((this.o000O0oo + iSqrt) - 1) / iSqrt;
            }
        } else {
            this.o000o000 = iSqrt;
        }
        this.o000o00O = i;
    }

    public void oo0O(int i) {
        if (i <= 50 && this.o000o00 != i) {
            this.o000o00 = i;
            o0o0Oo();
            o00O0oOO();
        }
    }

    public final void oo0o0O0(C3243oO00oOO0 c3243oO00oOO0, int i, int i2, int i3, int i4) {
        c3243oO00oOO0.OoooO00.OooO00o(this.o000OooO[i2].OoooO00, 0);
        c3243oO00oOO0.OoooO0.OooO00o(this.o000OooO[i].OoooO0, 0);
        c3243oO00oOO0.OoooO0O.OooO00o(this.o000OooO[(i2 + i4) - 1].OoooO0O, 0);
        c3243oO00oOO0.OoooO.OooO00o(this.o000OooO[(i + i3) - 1].OoooO, 0);
    }

    @InterfaceC0711Ka
    public C3242oO00oOO oo0oOO0() {
        return this.o000Ooo0;
    }

    public C4379oo0ooOO0(int i, int i2) {
        this.o000o00 = i;
        this.o000o00o = i2;
        if (i > 50) {
            this.o000o00 = 3;
        }
        if (i2 > 50) {
            this.o000o00o = 3;
        }
        o0o0Oo();
        o00O0oO();
    }
}
