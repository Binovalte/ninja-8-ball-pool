package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.ninja.engine.Ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class InterpolatorC0547Ed implements Interpolator {
    public static final float OooO0OO = 0.002f;
    public final float[] OooO00o;
    public final float[] OooO0O0;

    public InterpolatorC0547Ed(float f, float f2) {
        this(OooO0O0(f, f2));
    }

    public static Path OooO00o(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }

    public static Path OooO0O0(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.OooO00o.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.OooO00o[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.OooO00o;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.OooO0O0[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.OooO0O0;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }

    public InterpolatorC0547Ed(float f, float f2, float f3, float f4) {
        this(OooO00o(f, f2, f3, f4));
    }

    public InterpolatorC0547Ed(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = (int) (length / 0.002f);
        int i2 = i + 1;
        this.OooO00o = new float[i2];
        this.OooO0O0 = new float[i2];
        float[] fArr = new float[2];
        for (int i3 = 0; i3 < i2; i3++) {
            pathMeasure.getPosTan((i3 * length) / i, fArr, null);
            this.OooO00o[i3] = fArr[0];
            this.OooO0O0[i3] = fArr[1];
        }
    }
}
