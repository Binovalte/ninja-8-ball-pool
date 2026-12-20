package com.ninja.engine;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4378oo0ooOO {
    public static final int OooOO0o = 1;
    public static final int OooOOO = 50;
    public static final int OooOOO0 = 0;
    public static final int OooOOOO = 50;
    public static final int OooOOOo = 3;
    public int OooO = 0;
    public int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public String OooO0o;
    public int OooO0o0;
    public String OooO0oO;
    public int OooO0oo;
    public boolean[][] OooOO0;
    public int[][] OooOO0O;

    public C4378oo0ooOO() {
    }

    public final void OooO(int[][] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            int iOooO0oO = OooO0oO(iArr[i][0]);
            int iOooO0o0 = OooO0o0(iArr[i][0]);
            int[] iArr2 = iArr[i];
            if (!OooOO0O(iOooO0oO, iOooO0o0, iArr2[1], iArr2[2])) {
                return;
            }
            int[] iArr3 = iArr[i];
            OooO0O0(i, iOooO0oO, iOooO0o0, iArr3[1], iArr3[2]);
        }
    }

    public final void OooO00o() {
        for (int i = 0; i < this.OooO0OO; i++) {
            if (OooOOO0(i) == -1) {
                int iOooO0o = OooO0o();
                int iOooO0oO = OooO0oO(iOooO0o);
                int iOooO0o0 = OooO0o0(iOooO0o);
                if (iOooO0o == -1) {
                    return;
                } else {
                    OooO0O0(i, iOooO0oO, iOooO0o0, 1, 1);
                }
            }
        }
    }

    public final void OooO0O0(int i, int i2, int i3, int i4, int i5) {
        int[] iArr = this.OooOO0O[i];
        iArr[0] = i3;
        iArr[1] = i2;
        iArr[2] = (i3 + i5) - 1;
        iArr[3] = (i2 + i4) - 1;
    }

    public int OooO0OO(int i) {
        int[][] iArr = this.OooOO0O;
        if (iArr == null || i >= iArr.length) {
            return 0;
        }
        return iArr[i][3];
    }

    public final void OooO0Oo(boolean z) {
        int[][] iArrOooOOO;
        int[][] iArrOooOOO2;
        if (z) {
            for (int i = 0; i < this.OooOO0.length; i++) {
                int i2 = 0;
                while (true) {
                    boolean[][] zArr = this.OooOO0;
                    if (i2 < zArr[0].length) {
                        zArr[i][i2] = true;
                        i2++;
                    }
                }
            }
            for (int i3 = 0; i3 < this.OooOO0O.length; i3++) {
                int i4 = 0;
                while (true) {
                    int[][] iArr = this.OooOO0O;
                    if (i4 < iArr[0].length) {
                        iArr[i3][i4] = -1;
                        i4++;
                    }
                }
            }
        }
        this.OooO = 0;
        String str = this.OooO0oO;
        if (str != null && !str.trim().isEmpty() && (iArrOooOOO2 = OooOOO(this.OooO0oO)) != null) {
            OooO0oo(iArrOooOOO2);
        }
        String str2 = this.OooO0o;
        if (str2 != null && !str2.trim().isEmpty() && (iArrOooOOO = OooOOO(this.OooO0o)) != null) {
            OooO(iArrOooOOO);
        }
        OooO00o();
    }

    public final int OooO0o() {
        boolean z = false;
        int i = 0;
        while (!z) {
            i = this.OooO;
            if (i >= this.OooO00o * this.OooO0Oo) {
                return -1;
            }
            int iOooO0oO = OooO0oO(i);
            int iOooO0o0 = OooO0o0(this.OooO);
            boolean[] zArr = this.OooOO0[iOooO0oO];
            if (zArr[iOooO0o0]) {
                zArr[iOooO0o0] = false;
                z = true;
            }
            this.OooO++;
        }
        return i;
    }

    public final int OooO0o0(int i) {
        return this.OooO0oo == 1 ? i / this.OooO00o : i % this.OooO0Oo;
    }

    public final int OooO0oO(int i) {
        return this.OooO0oo == 1 ? i % this.OooO00o : i / this.OooO0Oo;
    }

    public final void OooO0oo(int[][] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            int iOooO0oO = OooO0oO(iArr[i][0]);
            int iOooO0o0 = OooO0o0(iArr[i][0]);
            int[] iArr2 = iArr[i];
            if (!OooOO0O(iOooO0oO, iOooO0o0, iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    public final void OooOO0() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.OooO00o, this.OooO0Oo);
        this.OooOO0 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i = this.OooO0OO;
        if (i > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i, 4);
            this.OooOO0O = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    public final boolean OooOO0O(int i, int i2, int i3, int i4) {
        for (int i5 = i; i5 < i + i3; i5++) {
            for (int i6 = i2; i6 < i2 + i4; i6++) {
                boolean[][] zArr = this.OooOO0;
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

    public final boolean OooOO0o(CharSequence charSequence) {
        return charSequence != null;
    }

    public final int[][] OooOOO(String str) {
        if (!OooOO0o(str)) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split(":");
            String[] strArrSplit3 = strArrSplit2[1].split("x");
            iArr[i][0] = Integer.parseInt(strArrSplit2[0]);
            iArr[i][1] = Integer.parseInt(strArrSplit3[0]);
            iArr[i][2] = Integer.parseInt(strArrSplit3[1]);
        }
        return iArr;
    }

    public int OooOOO0(int i) {
        int[][] iArr = this.OooOO0O;
        if (iArr == null || i >= iArr.length) {
            return 0;
        }
        return iArr[i][0];
    }

    public int OooOOOO(int i) {
        int[][] iArr = this.OooOO0O;
        if (iArr == null || i >= iArr.length) {
            return 0;
        }
        return iArr[i][2];
    }

    public void OooOOOo(int i) {
        if (i <= 50 && this.OooO0o0 != i) {
            this.OooO0o0 = i;
            OooOo();
        }
    }

    public void OooOOo(int i) {
        if ((i == 0 || i == 1) && this.OooO0oo != i) {
            this.OooO0oo = i;
        }
    }

    public void OooOOo0(int i) {
        if (i > this.OooO00o * this.OooO0Oo) {
            return;
        }
        this.OooO0OO = i;
    }

    public void OooOOoo(int i) {
        if (i <= 50 && this.OooO0O0 != i) {
            this.OooO0O0 = i;
            OooOo();
        }
    }

    public final void OooOo() {
        int i;
        int iSqrt = this.OooO0O0;
        if (iSqrt == 0 || (i = this.OooO0o0) == 0) {
            int i2 = this.OooO0o0;
            if (i2 > 0) {
                this.OooO0Oo = i2;
                this.OooO00o = ((this.OooO0OO + i2) - 1) / i2;
                return;
            } else {
                if (iSqrt <= 0) {
                    iSqrt = (int) (Math.sqrt(this.OooO0OO) + 1.5d);
                }
                this.OooO00o = iSqrt;
                i = ((this.OooO0OO + iSqrt) - 1) / iSqrt;
            }
        } else {
            this.OooO00o = iSqrt;
        }
        this.OooO0Oo = i;
    }

    public void OooOo0(CharSequence charSequence) {
        String str = this.OooO0o;
        if (str == null || !str.equals(charSequence.toString())) {
            this.OooO0o = charSequence.toString();
        }
    }

    public void OooOo00(String str) {
        String str2 = this.OooO0oO;
        if (str2 == null || !str2.equals(str)) {
            this.OooO0oO = str;
        }
    }

    public void OooOo0O() {
        boolean[][] zArr;
        int[][] iArr = this.OooOO0O;
        boolean z = false;
        if (iArr != null && iArr.length == this.OooO0OO && (zArr = this.OooOO0) != null && zArr.length == this.OooO00o && zArr[0].length == this.OooO0Oo) {
            z = true;
        }
        if (!z) {
            OooOO0();
        }
        OooO0Oo(z);
    }

    public int OooOo0o(int i) {
        int[][] iArr = this.OooOO0O;
        if (iArr == null || i >= iArr.length) {
            return 0;
        }
        return iArr[i][1];
    }

    public C4378oo0ooOO(int i, int i2) {
        this.OooO0O0 = i;
        this.OooO0o0 = i2;
        if (i > 50) {
            this.OooO0O0 = 3;
        }
        if (i2 > 50) {
            this.OooO0o0 = 3;
        }
        OooOo();
        OooOO0();
    }

    public C4378oo0ooOO(int i, int i2, int i3) {
        this.OooO0O0 = i;
        this.OooO0o0 = i2;
        this.OooO0OO = i3;
        if (i > 50) {
            this.OooO0O0 = 3;
        }
        if (i2 > 50) {
            this.OooO0o0 = 3;
        }
        OooOo();
        int i4 = this.OooO00o;
        int i5 = this.OooO0Oo;
        if (i3 > i4 * i5 || i3 < 1) {
            this.OooO0OO = i4 * i5;
        }
        OooOO0();
        OooO0Oo(false);
    }
}
