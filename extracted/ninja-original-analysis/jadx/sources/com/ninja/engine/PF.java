package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PF {
    public static final int OooO0Oo = 20;
    public static final int OooO0o = 100;
    public static final int OooO0o0 = 40;
    public long[] OooO00o;
    public float[] OooO0O0 = new float[20];
    public int OooO0OO = 0;

    public PF() {
        long[] jArr = new long[20];
        this.OooO00o = jArr;
        Arrays.fill(jArr, Long.MIN_VALUE);
    }

    public void OooO00o(long j, float f) {
        int i = (this.OooO0OO + 1) % 20;
        this.OooO0OO = i;
        this.OooO00o[i] = j;
        this.OooO0O0[i] = f;
    }

    public float OooO0O0() {
        float fOooO0OO;
        int i = this.OooO0OO;
        if (i == 0 && this.OooO00o[i] == Long.MIN_VALUE) {
            return 0.0f;
        }
        long j = this.OooO00o[i];
        int i2 = 0;
        long j2 = j;
        while (true) {
            long j3 = this.OooO00o[i];
            if (j3 == Long.MIN_VALUE) {
                break;
            }
            float f = j - j3;
            float fAbs = Math.abs(j3 - j2);
            if (f > 100.0f || fAbs > 40.0f) {
                break;
            }
            if (i == 0) {
                i = 20;
            }
            i--;
            i2++;
            if (i2 >= 20) {
                break;
            }
            j2 = j3;
        }
        if (i2 < 2) {
            return 0.0f;
        }
        if (i2 == 2) {
            int i3 = this.OooO0OO;
            int i4 = i3 == 0 ? 19 : i3 - 1;
            long[] jArr = this.OooO00o;
            float f2 = jArr[i3] - jArr[i4];
            if (f2 == 0.0f) {
                return 0.0f;
            }
            float[] fArr = this.OooO0O0;
            fOooO0OO = (fArr[i3] - fArr[i4]) / f2;
        } else {
            int i5 = this.OooO0OO;
            int i6 = ((i5 - i2) + 21) % 20;
            int i7 = (i5 + 21) % 20;
            long j4 = this.OooO00o[i6];
            float f3 = this.OooO0O0[i6];
            int i8 = i6 + 1;
            float fOooO0OO2 = 0.0f;
            for (int i9 = i8 % 20; i9 != i7; i9 = (i9 + 1) % 20) {
                long j5 = this.OooO00o[i9];
                float f4 = j5 - j4;
                if (f4 != 0.0f) {
                    float f5 = this.OooO0O0[i9];
                    float f6 = (f5 - f3) / f4;
                    fOooO0OO2 += (f6 - OooO0OO(fOooO0OO2)) * Math.abs(f6);
                    if (i9 == i8) {
                        fOooO0OO2 *= 0.5f;
                    }
                    f3 = f5;
                    j4 = j5;
                }
            }
            fOooO0OO = OooO0OO(fOooO0OO2);
        }
        return fOooO0OO * 1000.0f;
    }

    public final float OooO0OO(float f) {
        return (float) (((double) Math.signum(f)) * Math.sqrt(Math.abs(f) * 2.0f));
    }

    public void OooO0Oo() {
        this.OooO0OO = 0;
        Arrays.fill(this.OooO00o, Long.MIN_VALUE);
        Arrays.fill(this.OooO0O0, 0.0f);
    }
}
