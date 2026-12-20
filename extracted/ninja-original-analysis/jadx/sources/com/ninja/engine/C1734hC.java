package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.hC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1734hC {
    public static final int OooOOO = 10;
    public static final int OooOOO0 = 4;
    public static final int OooOOOO = 10;
    public static final int OooOOOo = 5;
    public int[] OooO00o = new int[10];
    public int[] OooO0O0 = new int[10];
    public int OooO0OO = 0;
    public int[] OooO0Oo = new int[10];
    public float[] OooO0o0 = new float[10];
    public int OooO0o = 0;
    public int[] OooO0oO = new int[5];
    public String[] OooO0oo = new String[5];
    public int OooO = 0;
    public int[] OooOO0 = new int[4];
    public boolean[] OooOO0O = new boolean[4];
    public int OooOO0o = 0;

    public int OooO(int i) {
        for (int i2 = 0; i2 < this.OooO0OO; i2++) {
            if (this.OooO00o[i2] == i) {
                return this.OooO0O0[i2];
            }
        }
        return -1;
    }

    public void OooO00o(int i, float f) {
        int i2 = this.OooO0o;
        int[] iArr = this.OooO0Oo;
        if (i2 >= iArr.length) {
            this.OooO0Oo = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.OooO0o0;
            this.OooO0o0 = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.OooO0Oo;
        int i3 = this.OooO0o;
        iArr2[i3] = i;
        float[] fArr2 = this.OooO0o0;
        this.OooO0o = i3 + 1;
        fArr2[i3] = f;
    }

    public void OooO0O0(int i, int i2) {
        int i3 = this.OooO0OO;
        int[] iArr = this.OooO00o;
        if (i3 >= iArr.length) {
            this.OooO00o = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.OooO0O0;
            this.OooO0O0 = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.OooO00o;
        int i4 = this.OooO0OO;
        iArr3[i4] = i;
        int[] iArr4 = this.OooO0O0;
        this.OooO0OO = i4 + 1;
        iArr4[i4] = i2;
    }

    public void OooO0OO(int i, String str) {
        int i2 = this.OooO;
        int[] iArr = this.OooO0oO;
        if (i2 >= iArr.length) {
            this.OooO0oO = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.OooO0oo;
            this.OooO0oo = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.OooO0oO;
        int i3 = this.OooO;
        iArr2[i3] = i;
        String[] strArr2 = this.OooO0oo;
        this.OooO = i3 + 1;
        strArr2[i3] = str;
    }

    public void OooO0Oo(int i, boolean z) {
        int i2 = this.OooOO0o;
        int[] iArr = this.OooOO0;
        if (i2 >= iArr.length) {
            this.OooOO0 = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.OooOO0O;
            this.OooOO0O = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.OooOO0;
        int i3 = this.OooOO0o;
        iArr2[i3] = i;
        boolean[] zArr2 = this.OooOO0O;
        this.OooOO0o = i3 + 1;
        zArr2[i3] = z;
    }

    public void OooO0o(C1734hC c1734hC) {
        for (int i = 0; i < this.OooO0OO; i++) {
            c1734hC.OooO0O0(this.OooO00o[i], this.OooO0O0[i]);
        }
        for (int i2 = 0; i2 < this.OooO0o; i2++) {
            c1734hC.OooO00o(this.OooO0Oo[i2], this.OooO0o0[i2]);
        }
        for (int i3 = 0; i3 < this.OooO; i3++) {
            c1734hC.OooO0OO(this.OooO0oO[i3], this.OooO0oo[i3]);
        }
        for (int i4 = 0; i4 < this.OooOO0o; i4++) {
            c1734hC.OooO0Oo(this.OooOO0[i4], this.OooOO0O[i4]);
        }
    }

    public void OooO0o0(int i, String str) {
        if (str != null) {
            OooO0OO(i, str);
        }
    }

    public void OooO0oO(InterfaceC1967kC interfaceC1967kC) {
        for (int i = 0; i < this.OooO0OO; i++) {
            interfaceC1967kC.OooO00o(this.OooO00o[i], this.OooO0O0[i]);
        }
        for (int i2 = 0; i2 < this.OooO0o; i2++) {
            interfaceC1967kC.OooO0O0(this.OooO0Oo[i2], this.OooO0o0[i2]);
        }
        for (int i3 = 0; i3 < this.OooO; i3++) {
            interfaceC1967kC.OooO0OO(this.OooO0oO[i3], this.OooO0oo[i3]);
        }
        for (int i4 = 0; i4 < this.OooOO0o; i4++) {
            interfaceC1967kC.OooO0Oo(this.OooOO0[i4], this.OooOO0O[i4]);
        }
    }

    public void OooO0oo() {
        this.OooOO0o = 0;
        this.OooO = 0;
        this.OooO0o = 0;
        this.OooO0OO = 0;
    }

    public String toString() {
        return "TypedBundle{mCountInt=" + this.OooO0OO + ", mCountFloat=" + this.OooO0o + ", mCountString=" + this.OooO + ", mCountBoolean=" + this.OooOO0o + '}';
    }
}
