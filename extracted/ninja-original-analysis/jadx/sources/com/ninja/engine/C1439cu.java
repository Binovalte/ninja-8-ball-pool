package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.cu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1439cu implements C2577o00ooooO.OooO00o {
    public static final boolean OooOOO = false;
    public static final boolean OooOOOO = true;
    public static float OooOOOo = 0.001f;
    public final C2577o00ooooO OooOO0o;
    public final C2872o0o0000 OooOOO0;
    public final int OooO00o = -1;
    public int OooO0O0 = 16;
    public int OooO0OO = 16;
    public int[] OooO0Oo = new int[16];
    public int[] OooO0o0 = new int[16];
    public int[] OooO0o = new int[16];
    public float[] OooO0oO = new float[16];
    public int[] OooO0oo = new int[16];
    public int[] OooO = new int[16];
    public int OooOO0 = 0;
    public int OooOO0O = -1;

    public C1439cu(C2577o00ooooO c2577o00ooooO, C2872o0o0000 c2872o0o0000) {
        this.OooOO0o = c2577o00ooooO;
        this.OooOOO0 = c2872o0o0000;
        clear();
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public C1371bu OooO(int i) {
        int i2 = this.OooOO0;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.OooOO0O;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.OooOOO0.OooO0Oo[this.OooO0o[i3]];
            }
            i3 = this.OooO[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    public final void OooO00o(C1371bu c1371bu, int i) {
        int[] iArr;
        int i2 = c1371bu.OooOo0 % this.OooO0OO;
        int[] iArr2 = this.OooO0Oo;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.OooO0o0;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.OooO0o0[i] = -1;
    }

    public final void OooO0O0(int i, C1371bu c1371bu, float f) {
        this.OooO0o[i] = c1371bu.OooOo0;
        this.OooO0oO[i] = f;
        this.OooO0oo[i] = -1;
        this.OooO[i] = -1;
        c1371bu.OooO0OO(this.OooOO0o);
        c1371bu.OooOooo++;
        this.OooOO0++;
    }

    public final void OooO0OO() {
        for (int i = 0; i < this.OooO0OO; i++) {
            if (this.OooO0Oo[i] != -1) {
                String str = hashCode() + " hash [" + i + "] => ";
                int i2 = this.OooO0Oo[i];
                boolean z = false;
                while (!z) {
                    str = str + " " + this.OooO0o[i2];
                    int i3 = this.OooO0o0[i2];
                    if (i3 != -1) {
                        i2 = i3;
                    } else {
                        z = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooO0Oo() {
        return this.OooOO0;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooO0o(C2577o00ooooO c2577o00ooooO, boolean z) {
        float fOooOOO0 = OooOOO0(c2577o00ooooO.OooO00o);
        OooOOO(c2577o00ooooO.OooO00o, z);
        C1439cu c1439cu = (C1439cu) c2577o00ooooO.OooO0o0;
        int iOooO0Oo = c1439cu.OooO0Oo();
        int i = 0;
        int i2 = 0;
        while (i < iOooO0Oo) {
            int i3 = c1439cu.OooO0o[i2];
            if (i3 != -1) {
                OooO0oo(this.OooOOO0.OooO0Oo[i3], c1439cu.OooO0oO[i2] * fOooOOO0, z);
                i++;
            }
            i2++;
        }
        return fOooOOO0;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooO0o0() {
        int i = this.OooOO0;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            C1371bu c1371buOooO = OooO(i2);
            if (c1371buOooO != null) {
                System.out.print(c1371buOooO + " = " + OooOO0o(i2) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooO0oO(C1371bu c1371bu, float f) {
        float f2 = OooOOOo;
        if (f > (-f2) && f < f2) {
            OooOOO(c1371bu, true);
            return;
        }
        if (this.OooOO0 == 0) {
            OooO0O0(0, c1371bu, f);
            OooO00o(c1371bu, 0);
            this.OooOO0O = 0;
            return;
        }
        int iOooOO0 = OooOO0(c1371bu);
        if (iOooOO0 != -1) {
            this.OooO0oO[iOooOO0] = f;
            return;
        }
        if (this.OooOO0 + 1 >= this.OooO0O0) {
            OooOOoo();
        }
        int i = this.OooOO0;
        int i2 = this.OooOO0O;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.OooO0o[i2];
            int i6 = c1371bu.OooOo0;
            if (i5 == i6) {
                this.OooO0oO[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.OooO[i2];
            if (i2 == -1) {
                break;
            }
        }
        OooOo00(i3, c1371bu, f);
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooO0oo(C1371bu c1371bu, float f, boolean z) {
        float f2 = OooOOOo;
        if (f <= (-f2) || f >= f2) {
            int iOooOO0 = OooOO0(c1371bu);
            if (iOooOO0 == -1) {
                OooO0oO(c1371bu, f);
                return;
            }
            float[] fArr = this.OooO0oO;
            float f3 = fArr[iOooOO0] + f;
            fArr[iOooOO0] = f3;
            float f4 = OooOOOo;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iOooOO0] = 0.0f;
            OooOOO(c1371bu, z);
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooOO0(C1371bu c1371bu) {
        if (this.OooOO0 != 0 && c1371bu != null) {
            int i = c1371bu.OooOo0;
            int i2 = this.OooO0Oo[i % this.OooO0OO];
            if (i2 == -1) {
                return -1;
            }
            if (this.OooO0o[i2] == i) {
                return i2;
            }
            do {
                i2 = this.OooO0o0[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.OooO0o[i2] != i);
            if (i2 != -1 && this.OooO0o[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooOO0O() {
        int i = this.OooOO0;
        int i2 = this.OooOO0O;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.OooO0oO;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.OooO[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooOO0o(int i) {
        int i2 = this.OooOO0;
        int i3 = this.OooOO0O;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.OooO0oO[i3];
            }
            i3 = this.OooO[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooOOO(C1371bu c1371bu, boolean z) {
        int iOooOO0 = OooOO0(c1371bu);
        if (iOooOO0 == -1) {
            return 0.0f;
        }
        OooOo0(c1371bu);
        float f = this.OooO0oO[iOooOO0];
        if (this.OooOO0O == iOooOO0) {
            this.OooOO0O = this.OooO[iOooOO0];
        }
        this.OooO0o[iOooOO0] = -1;
        int[] iArr = this.OooO0oo;
        int i = iArr[iOooOO0];
        if (i != -1) {
            int[] iArr2 = this.OooO;
            iArr2[i] = iArr2[iOooOO0];
        }
        int i2 = this.OooO[iOooOO0];
        if (i2 != -1) {
            iArr[i2] = iArr[iOooOO0];
        }
        this.OooOO0--;
        c1371bu.OooOooo--;
        if (z) {
            c1371bu.OooOO0O(this.OooOO0o);
        }
        return f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooOOO0(C1371bu c1371bu) {
        int iOooOO0 = OooOO0(c1371bu);
        if (iOooOO0 != -1) {
            return this.OooO0oO[iOooOO0];
        }
        return 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooOOOO() {
        return 0;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooOOOo(float f) {
        int i = this.OooOO0;
        int i2 = this.OooOO0O;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.OooO0oO;
            fArr[i2] = fArr[i2] / f;
            i2 = this.OooO[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    public final int OooOOo() {
        for (int i = 0; i < this.OooO0O0; i++) {
            if (this.OooO0o[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public boolean OooOOo0(C1371bu c1371bu) {
        return OooOO0(c1371bu) != -1;
    }

    public final void OooOOoo() {
        int i = this.OooO0O0 * 2;
        this.OooO0o = Arrays.copyOf(this.OooO0o, i);
        this.OooO0oO = Arrays.copyOf(this.OooO0oO, i);
        this.OooO0oo = Arrays.copyOf(this.OooO0oo, i);
        this.OooO = Arrays.copyOf(this.OooO, i);
        this.OooO0o0 = Arrays.copyOf(this.OooO0o0, i);
        for (int i2 = this.OooO0O0; i2 < i; i2++) {
            this.OooO0o[i2] = -1;
            this.OooO0o0[i2] = -1;
        }
        this.OooO0O0 = i;
    }

    public final void OooOo0(C1371bu c1371bu) {
        int[] iArr;
        int i;
        int i2 = c1371bu.OooOo0;
        int i3 = i2 % this.OooO0OO;
        int[] iArr2 = this.OooO0Oo;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.OooO0o[i4] == i2) {
            int[] iArr3 = this.OooO0o0;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.OooO0o0;
            i = iArr[i4];
            if (i == -1 || this.OooO0o[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.OooO0o[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    public final void OooOo00(int i, C1371bu c1371bu, float f) {
        int iOooOOo = OooOOo();
        OooO0O0(iOooOOo, c1371bu, f);
        if (i != -1) {
            this.OooO0oo[iOooOOo] = i;
            int[] iArr = this.OooO;
            iArr[iOooOOo] = iArr[i];
            iArr[i] = iOooOOo;
        } else {
            this.OooO0oo[iOooOOo] = -1;
            if (this.OooOO0 > 0) {
                this.OooO[iOooOOo] = this.OooOO0O;
                this.OooOO0O = iOooOOo;
            } else {
                this.OooO[iOooOOo] = -1;
            }
        }
        int i2 = this.OooO[iOooOOo];
        if (i2 != -1) {
            this.OooO0oo[i2] = iOooOOo;
        }
        OooO00o(c1371bu, iOooOOo);
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void clear() {
        int i = this.OooOO0;
        for (int i2 = 0; i2 < i; i2++) {
            C1371bu c1371buOooO = OooO(i2);
            if (c1371buOooO != null) {
                c1371buOooO.OooOO0O(this.OooOO0o);
            }
        }
        for (int i3 = 0; i3 < this.OooO0O0; i3++) {
            this.OooO0o[i3] = -1;
            this.OooO0o0[i3] = -1;
        }
        for (int i4 = 0; i4 < this.OooO0OO; i4++) {
            this.OooO0Oo[i4] = -1;
        }
        this.OooOO0 = 0;
        this.OooOO0O = -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i = this.OooOO0;
        for (int i2 = 0; i2 < i; i2++) {
            C1371bu c1371buOooO = OooO(i2);
            if (c1371buOooO != null) {
                String str2 = str + c1371buOooO + " = " + OooOO0o(i2) + " ";
                int iOooOO0 = OooOO0(c1371buOooO);
                String str3 = str2 + "[p: ";
                if (this.OooO0oo[iOooOO0] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.OooOOO0.OooO0Oo[this.OooO0o[this.OooO0oo[iOooOO0]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("none");
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.OooO[iOooOO0] != -1 ? str4 + this.OooOOO0.OooO0Oo[this.OooO0o[this.OooO[iOooOO0]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
