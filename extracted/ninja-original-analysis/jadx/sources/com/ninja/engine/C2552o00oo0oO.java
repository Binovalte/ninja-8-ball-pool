package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o00oo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2552o00oo0oO {
    public static final float OooO = 0.1f;
    public final int OooO00o;
    public float OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public float OooO0o;
    public float OooO0o0;
    public final int OooO0oO;
    public final float OooO0oo;

    public C2552o00oo0oO(int i, float f, float f2, float f3, int i2, float f4, int i3, float f5, int i4, float f6) {
        this.OooO00o = i;
        this.OooO0O0 = B5.OooO0Oo(f, f2, f3);
        this.OooO0OO = i2;
        this.OooO0o0 = f4;
        this.OooO0Oo = i3;
        this.OooO0o = f5;
        this.OooO0oO = i4;
        OooO0Oo(f6, f2, f3, f5);
        this.OooO0oo = OooO0O0(f5);
    }

    public static C2552o00oo0oO OooO0OO(float f, float f2, float f3, float f4, int[] iArr, float f5, int[] iArr2, float f6, int[] iArr3) {
        C2552o00oo0oO c2552o00oo0oO = null;
        int i = 1;
        for (int i2 : iArr3) {
            int length = iArr2.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArr2[i3];
                int length2 = iArr.length;
                int i5 = 0;
                while (i5 < length2) {
                    int i6 = i5;
                    int i7 = length2;
                    int i8 = i3;
                    int i9 = length;
                    C2552o00oo0oO c2552o00oo0oO2 = new C2552o00oo0oO(i, f2, f3, f4, iArr[i5], f5, i4, f6, i2, f);
                    if (c2552o00oo0oO == null || c2552o00oo0oO2.OooO0oo < c2552o00oo0oO.OooO0oo) {
                        if (c2552o00oo0oO2.OooO0oo == 0.0f) {
                            return c2552o00oo0oO2;
                        }
                        c2552o00oo0oO = c2552o00oo0oO2;
                    }
                    i++;
                    i5 = i6 + 1;
                    length2 = i7;
                    i3 = i8;
                    length = i9;
                }
                i3++;
            }
        }
        return c2552o00oo0oO;
    }

    public final float OooO00o(float f, int i, float f2, int i2, int i3) {
        if (i <= 0) {
            f2 = 0.0f;
        }
        float f3 = i2 / 2.0f;
        return (f - ((i + f3) * f2)) / (i3 + f3);
    }

    public final float OooO0O0(float f) {
        if (OooO0oO()) {
            return Math.abs(f - this.OooO0o) * this.OooO00o;
        }
        return Float.MAX_VALUE;
    }

    public final void OooO0Oo(float f, float f2, float f3, float f4) {
        float f5;
        float fOooO0o = f - OooO0o();
        int i = this.OooO0OO;
        if (i > 0 && fOooO0o > 0.0f) {
            float f6 = this.OooO0O0;
            this.OooO0O0 = f6 + Math.min(fOooO0o / i, f3 - f6);
        } else if (i > 0 && fOooO0o < 0.0f) {
            float f7 = this.OooO0O0;
            this.OooO0O0 = f7 + Math.max(fOooO0o / i, f2 - f7);
        }
        int i2 = this.OooO0OO;
        float f8 = i2 > 0 ? this.OooO0O0 : 0.0f;
        this.OooO0O0 = f8;
        float fOooO00o = OooO00o(f, i2, f8, this.OooO0Oo, this.OooO0oO);
        this.OooO0o = fOooO00o;
        float f9 = (this.OooO0O0 + fOooO00o) / 2.0f;
        this.OooO0o0 = f9;
        int i3 = this.OooO0Oo;
        if (i3 <= 0 || fOooO00o == f4) {
            return;
        }
        float f10 = (f4 - fOooO00o) * this.OooO0oO;
        float fMin = Math.min(Math.abs(f10), f9 * 0.1f * i3);
        if (f10 > 0.0f) {
            this.OooO0o0 -= fMin / this.OooO0Oo;
            f5 = this.OooO0o + (fMin / this.OooO0oO);
        } else {
            this.OooO0o0 += fMin / this.OooO0Oo;
            f5 = this.OooO0o - (fMin / this.OooO0oO);
        }
        this.OooO0o = f5;
    }

    public final float OooO0o() {
        return (this.OooO0o * this.OooO0oO) + (this.OooO0o0 * this.OooO0Oo) + (this.OooO0O0 * this.OooO0OO);
    }

    public int OooO0o0() {
        return this.OooO0OO + this.OooO0Oo + this.OooO0oO;
    }

    public final boolean OooO0oO() {
        int i = this.OooO0oO;
        if (i <= 0 || this.OooO0OO <= 0 || this.OooO0Oo <= 0) {
            return i <= 0 || this.OooO0OO <= 0 || this.OooO0o > this.OooO0O0;
        }
        float f = this.OooO0o;
        float f2 = this.OooO0o0;
        return f > f2 && f2 > this.OooO0O0;
    }

    @InterfaceC1485da
    public String toString() {
        return "Arrangement [priority=" + this.OooO00o + ", smallCount=" + this.OooO0OO + ", smallSize=" + this.OooO0O0 + ", mediumCount=" + this.OooO0Oo + ", mediumSize=" + this.OooO0o0 + ", largeCount=" + this.OooO0oO + ", largeSize=" + this.OooO0o + ", cost=" + this.OooO0oo + "]";
    }
}
