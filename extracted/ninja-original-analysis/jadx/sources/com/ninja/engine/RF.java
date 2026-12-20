package com.ninja.engine;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class RF {
    public static final long OooO0o = 100;
    public static final int OooO0oO = 20;
    public static final long OooO0oo = 40;
    public final float[] OooO00o = new float[20];
    public final long[] OooO0O0 = new long[20];
    public float OooO0OO = 0.0f;
    public int OooO0Oo = 0;
    public int OooO0o0 = 0;

    public static float OooO0oO(float f) {
        return (f < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f) * 2.0f));
    }

    public void OooO00o(@InterfaceC1485da MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.OooO0Oo != 0 && eventTime - this.OooO0O0[this.OooO0o0] > 40) {
            OooO0O0();
        }
        int i = (this.OooO0o0 + 1) % 20;
        this.OooO0o0 = i;
        int i2 = this.OooO0Oo;
        if (i2 != 20) {
            this.OooO0Oo = i2 + 1;
        }
        this.OooO00o[i] = motionEvent.getAxisValue(26);
        this.OooO0O0[this.OooO0o0] = eventTime;
    }

    public final void OooO0O0() {
        this.OooO0Oo = 0;
        this.OooO0OO = 0.0f;
    }

    public void OooO0OO(int i) {
        OooO0Oo(i, Float.MAX_VALUE);
    }

    public void OooO0Oo(int i, float f) {
        float fAbs;
        float fOooO0o = OooO0o() * i;
        this.OooO0OO = fOooO0o;
        if (fOooO0o < (-Math.abs(f))) {
            fAbs = -Math.abs(f);
        } else if (this.OooO0OO <= Math.abs(f)) {
            return;
        } else {
            fAbs = Math.abs(f);
        }
        this.OooO0OO = fAbs;
    }

    public final float OooO0o() {
        long[] jArr;
        long j;
        int i = this.OooO0Oo;
        if (i < 2) {
            return 0.0f;
        }
        int i2 = this.OooO0o0;
        int i3 = ((i2 + 20) - (i - 1)) % 20;
        long j2 = this.OooO0O0[i2];
        while (true) {
            jArr = this.OooO0O0;
            j = jArr[i3];
            if (j2 - j <= 100) {
                break;
            }
            this.OooO0Oo--;
            i3 = (i3 + 1) % 20;
        }
        int i4 = this.OooO0Oo;
        if (i4 < 2) {
            return 0.0f;
        }
        if (i4 == 2) {
            int i5 = (i3 + 1) % 20;
            long j3 = jArr[i5];
            if (j == j3) {
                return 0.0f;
            }
            return this.OooO00o[i5] / (j3 - j);
        }
        int i6 = 0;
        float fAbs = 0.0f;
        for (int i7 = 0; i7 < this.OooO0Oo - 1; i7++) {
            int i8 = i7 + i3;
            long[] jArr2 = this.OooO0O0;
            long j4 = jArr2[i8 % 20];
            int i9 = (i8 + 1) % 20;
            if (jArr2[i9] != j4) {
                i6++;
                float fOooO0oO = OooO0oO(fAbs);
                float f = this.OooO00o[i9] / (this.OooO0O0[i9] - j4);
                fAbs += (f - fOooO0oO) * Math.abs(f);
                if (i6 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return OooO0oO(fAbs);
    }

    public float OooO0o0(int i) {
        if (i != 26) {
            return 0.0f;
        }
        return this.OooO0OO;
    }
}
