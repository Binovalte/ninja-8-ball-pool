package com.ninja.engine;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.ninja.engine.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractInterpolatorC1251a implements Interpolator {
    public final float[] OooO00o;
    public final float OooO0O0;

    public AbstractInterpolatorC1251a(float[] fArr) {
        this.OooO00o = fArr;
        this.OooO0O0 = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.OooO00o;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.OooO0O0;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.OooO00o;
        float f4 = fArr2[iMin];
        return f4 + (f3 * (fArr2[iMin + 1] - f4));
    }
}
