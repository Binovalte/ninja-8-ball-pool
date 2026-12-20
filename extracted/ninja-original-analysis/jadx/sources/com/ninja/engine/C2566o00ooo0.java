package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o00ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2566o00ooo0 implements C2577o00ooooO.OooO00o {
    public static final boolean OooOO0o = false;
    public static float OooOOO = 0.001f;
    public static final int OooOOO0 = -1;
    public final C2577o00ooooO OooO0O0;
    public final C2872o0o0000 OooO0OO;
    public int OooO00o = 0;
    public int OooO0Oo = 8;
    public C1371bu OooO0o0 = null;
    public int[] OooO0o = new int[8];
    public int[] OooO0oO = new int[8];
    public float[] OooO0oo = new float[8];
    public int OooO = -1;
    public int OooOO0 = -1;
    public boolean OooOO0O = false;

    public C2566o00ooo0(C2577o00ooooO c2577o00ooooO, C2872o0o0000 c2872o0o0000) {
        this.OooO0O0 = c2577o00ooooO;
        this.OooO0OO = c2872o0o0000;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public C1371bu OooO(int i) {
        int i2 = this.OooO;
        for (int i3 = 0; i2 != -1 && i3 < this.OooO00o; i3++) {
            if (i3 == i) {
                return this.OooO0OO.OooO0Oo[this.OooO0o[i2]];
            }
            i2 = this.OooO0oO[i2];
        }
        return null;
    }

    public int OooO00o() {
        return this.OooO;
    }

    public final int OooO0O0(int i) {
        return this.OooO0o[i];
    }

    public final int OooO0OO(int i) {
        return this.OooO0oO[i];
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooO0Oo() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooO0o(C2577o00ooooO c2577o00ooooO, boolean z) {
        float fOooOOO0 = OooOOO0(c2577o00ooooO.OooO00o);
        OooOOO(c2577o00ooooO.OooO00o, z);
        C2577o00ooooO.OooO00o oooO00o = c2577o00ooooO.OooO0o0;
        int iOooO0Oo = oooO00o.OooO0Oo();
        for (int i = 0; i < iOooO0Oo; i++) {
            C1371bu c1371buOooO = oooO00o.OooO(i);
            OooO0oo(c1371buOooO, oooO00o.OooOOO0(c1371buOooO) * fOooOOO0, z);
        }
        return fOooOOO0;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooO0o0() {
        int i = this.OooO00o;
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
    public final void OooO0oO(C1371bu c1371bu, float f) {
        if (f == 0.0f) {
            OooOOO(c1371bu, true);
            return;
        }
        int i = this.OooO;
        if (i == -1) {
            this.OooO = 0;
            this.OooO0oo[0] = f;
            this.OooO0o[0] = c1371bu.OooOo0;
            this.OooO0oO[0] = -1;
            c1371bu.OooOooo++;
            c1371bu.OooO0OO(this.OooO0O0);
            this.OooO00o++;
            if (this.OooOO0O) {
                return;
            }
            int i2 = this.OooOO0 + 1;
            this.OooOO0 = i2;
            int[] iArr = this.OooO0o;
            if (i2 >= iArr.length) {
                this.OooOO0O = true;
                this.OooOO0 = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.OooO00o; i4++) {
            int i5 = this.OooO0o[i];
            int i6 = c1371bu.OooOo0;
            if (i5 == i6) {
                this.OooO0oo[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.OooO0oO[i];
        }
        int length = this.OooOO0;
        int i7 = length + 1;
        if (this.OooOO0O) {
            int[] iArr2 = this.OooO0o;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.OooO0o;
        if (length >= iArr3.length && this.OooO00o < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.OooO0o;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.OooO0o;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.OooO0Oo * 2;
            this.OooO0Oo = i9;
            this.OooOO0O = false;
            this.OooOO0 = length - 1;
            this.OooO0oo = Arrays.copyOf(this.OooO0oo, i9);
            this.OooO0o = Arrays.copyOf(this.OooO0o, this.OooO0Oo);
            this.OooO0oO = Arrays.copyOf(this.OooO0oO, this.OooO0Oo);
        }
        this.OooO0o[length] = c1371bu.OooOo0;
        this.OooO0oo[length] = f;
        int[] iArr6 = this.OooO0oO;
        if (i3 != -1) {
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            iArr6[length] = this.OooO;
            this.OooO = length;
        }
        c1371bu.OooOooo++;
        c1371bu.OooO0OO(this.OooO0O0);
        int i10 = this.OooO00o + 1;
        this.OooO00o = i10;
        if (!this.OooOO0O) {
            this.OooOO0++;
        }
        int[] iArr7 = this.OooO0o;
        if (i10 >= iArr7.length) {
            this.OooOO0O = true;
        }
        if (this.OooOO0 >= iArr7.length) {
            this.OooOO0O = true;
            this.OooOO0 = iArr7.length - 1;
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooO0oo(C1371bu c1371bu, float f, boolean z) {
        float f2 = OooOOO;
        if (f <= (-f2) || f >= f2) {
            int i = this.OooO;
            if (i == -1) {
                this.OooO = 0;
                this.OooO0oo[0] = f;
                this.OooO0o[0] = c1371bu.OooOo0;
                this.OooO0oO[0] = -1;
                c1371bu.OooOooo++;
                c1371bu.OooO0OO(this.OooO0O0);
                this.OooO00o++;
                if (this.OooOO0O) {
                    return;
                }
                int i2 = this.OooOO0 + 1;
                this.OooOO0 = i2;
                int[] iArr = this.OooO0o;
                if (i2 >= iArr.length) {
                    this.OooOO0O = true;
                    this.OooOO0 = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.OooO00o; i4++) {
                int i5 = this.OooO0o[i];
                int i6 = c1371bu.OooOo0;
                if (i5 == i6) {
                    float[] fArr = this.OooO0oo;
                    float f3 = fArr[i] + f;
                    float f4 = OooOOO;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.OooO) {
                            this.OooO = this.OooO0oO[i];
                        } else {
                            int[] iArr2 = this.OooO0oO;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            c1371bu.OooOO0O(this.OooO0O0);
                        }
                        if (this.OooOO0O) {
                            this.OooOO0 = i;
                        }
                        c1371bu.OooOooo--;
                        this.OooO00o--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.OooO0oO[i];
            }
            int length = this.OooOO0;
            int i7 = length + 1;
            if (this.OooOO0O) {
                int[] iArr3 = this.OooO0o;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i7;
            }
            int[] iArr4 = this.OooO0o;
            if (length >= iArr4.length && this.OooO00o < iArr4.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr5 = this.OooO0o;
                    if (i8 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr6 = this.OooO0o;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i9 = this.OooO0Oo * 2;
                this.OooO0Oo = i9;
                this.OooOO0O = false;
                this.OooOO0 = length - 1;
                this.OooO0oo = Arrays.copyOf(this.OooO0oo, i9);
                this.OooO0o = Arrays.copyOf(this.OooO0o, this.OooO0Oo);
                this.OooO0oO = Arrays.copyOf(this.OooO0oO, this.OooO0Oo);
            }
            this.OooO0o[length] = c1371bu.OooOo0;
            this.OooO0oo[length] = f;
            int[] iArr7 = this.OooO0oO;
            if (i3 != -1) {
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                iArr7[length] = this.OooO;
                this.OooO = length;
            }
            c1371bu.OooOooo++;
            c1371bu.OooO0OO(this.OooO0O0);
            this.OooO00o++;
            if (!this.OooOO0O) {
                this.OooOO0++;
            }
            int i10 = this.OooOO0;
            int[] iArr8 = this.OooO0o;
            if (i10 >= iArr8.length) {
                this.OooOO0O = true;
                this.OooOO0 = iArr8.length - 1;
            }
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooOO0(C1371bu c1371bu) {
        int i = this.OooO;
        if (i == -1) {
            return -1;
        }
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            if (this.OooO0o[i] == c1371bu.OooOo0) {
                return i;
            }
            i = this.OooO0oO[i];
        }
        return -1;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooOO0O() {
        int i = this.OooO;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            float[] fArr = this.OooO0oo;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.OooO0oO[i];
        }
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public float OooOO0o(int i) {
        int i2 = this.OooO;
        for (int i3 = 0; i2 != -1 && i3 < this.OooO00o; i3++) {
            if (i3 == i) {
                return this.OooO0oo[i2];
            }
            i2 = this.OooO0oO[i2];
        }
        return 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public final float OooOOO(C1371bu c1371bu, boolean z) {
        if (this.OooO0o0 == c1371bu) {
            this.OooO0o0 = null;
        }
        int i = this.OooO;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.OooO00o) {
            if (this.OooO0o[i] == c1371bu.OooOo0) {
                if (i == this.OooO) {
                    this.OooO = this.OooO0oO[i];
                } else {
                    int[] iArr = this.OooO0oO;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c1371bu.OooOO0O(this.OooO0O0);
                }
                c1371bu.OooOooo--;
                this.OooO00o--;
                this.OooO0o[i] = -1;
                if (this.OooOO0O) {
                    this.OooOO0 = i;
                }
                return this.OooO0oo[i];
            }
            i2++;
            i3 = i;
            i = this.OooO0oO[i];
        }
        return 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public final float OooOOO0(C1371bu c1371bu) {
        int i = this.OooO;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            if (this.OooO0o[i] == c1371bu.OooOo0) {
                return this.OooO0oo[i];
            }
            i = this.OooO0oO[i];
        }
        return 0.0f;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public int OooOOOO() {
        return (this.OooO0o.length * 12) + 36;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public void OooOOOo(float f) {
        int i = this.OooO;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            float[] fArr = this.OooO0oo;
            fArr[i] = fArr[i] / f;
            i = this.OooO0oO[i];
        }
    }

    public C1371bu OooOOo() {
        C1371bu c1371bu = this.OooO0o0;
        if (c1371bu != null) {
            return c1371bu;
        }
        int i = this.OooO;
        C1371bu c1371bu2 = null;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            if (this.OooO0oo[i] < 0.0f) {
                C1371bu c1371bu3 = this.OooO0OO.OooO0Oo[this.OooO0o[i]];
                if (c1371bu2 == null || c1371bu2.OooOo0o < c1371bu3.OooOo0o) {
                    c1371bu2 = c1371bu3;
                }
            }
            i = this.OooO0oO[i];
        }
        return c1371bu2;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public boolean OooOOo0(C1371bu c1371bu) {
        int i = this.OooO;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            if (this.OooO0o[i] == c1371bu.OooOo0) {
                return true;
            }
            i = this.OooO0oO[i];
        }
        return false;
    }

    public final float OooOOoo(int i) {
        return this.OooO0oo[i];
    }

    public boolean OooOo00() {
        int i = this.OooO;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            if (this.OooO0oo[i] > 0.0f) {
                return true;
            }
            i = this.OooO0oO[i];
        }
        return false;
    }

    @Override // com.ninja.engine.C2577o00ooooO.OooO00o
    public final void clear() {
        int i = this.OooO;
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            C1371bu c1371bu = this.OooO0OO.OooO0Oo[this.OooO0o[i]];
            if (c1371bu != null) {
                c1371bu.OooOO0O(this.OooO0O0);
            }
            i = this.OooO0oO[i];
        }
        this.OooO = -1;
        this.OooOO0 = -1;
        this.OooOO0O = false;
        this.OooO00o = 0;
    }

    public String toString() {
        int i = this.OooO;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.OooO00o; i2++) {
            str = ((str + " -> ") + this.OooO0oo[i] + " : ") + this.OooO0OO.OooO0Oo[this.OooO0o[i]];
            i = this.OooO0oO[i];
        }
        return str;
    }
}
