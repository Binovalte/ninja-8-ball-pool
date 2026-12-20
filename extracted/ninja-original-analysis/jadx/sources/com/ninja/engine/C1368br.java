package com.ninja.engine;

import android.graphics.Path;

/* JADX INFO: renamed from: com.ninja.engine.br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1368br {
    public static final C1368br OooO00o = new C1368br();

    @InterfaceC1993ka
    public final Path OooO00o(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        Path path = new Path();
        float f9 = 0;
        if (f5 < f9) {
            f5 = 0.0f;
        }
        if (f6 < f9) {
            f6 = 0.0f;
        }
        if (f7 < f9) {
            f7 = 0.0f;
        }
        if (f8 < f9) {
            f8 = 0.0f;
        }
        float f10 = f3 - f;
        float f11 = f4 - f2;
        float fMin = Math.min(f10, f11);
        float f12 = fMin / 2;
        if (f5 > f12) {
            f5 = f12;
        }
        if (f6 > f12) {
            f6 = f12;
        }
        if (f7 > f12) {
            f7 = f12;
        }
        if (f8 > f12) {
            f8 = f12;
        }
        if (f5 == f6 && f6 == f7 && f7 == f8 && f5 == f12) {
            float f13 = fMin / 2.0f;
            path.addCircle(f + f13, f2 + f13, f13, Path.Direction.CW);
            return path;
        }
        path.moveTo(f3, f2 + f6);
        if (f6 > f9) {
            float f14 = -f6;
            path.rQuadTo(0.0f, f14, f14, f14);
        } else {
            float f15 = -f6;
            path.rLineTo(0.0f, f15);
            path.rLineTo(f15, 0.0f);
        }
        path.rLineTo(-((f10 - f6) - f5), 0.0f);
        if (f5 > f9) {
            float f16 = -f5;
            path.rQuadTo(f16, 0.0f, f16, f5);
        } else {
            path.rLineTo(-f5, 0.0f);
            path.rLineTo(0.0f, f5);
        }
        path.rLineTo(0.0f, (f11 - f5) - f8);
        if (f8 > f9) {
            path.rQuadTo(0.0f, f8, f8, f8);
        } else {
            path.rLineTo(0.0f, f8);
            path.rLineTo(f8, 0.0f);
        }
        path.rLineTo((f10 - f8) - f7, 0.0f);
        if (f7 > f9) {
            path.rQuadTo(f7, 0.0f, f7, -f7);
        } else {
            path.rLineTo(f7, 0.0f);
            path.rLineTo(0.0f, -f7);
        }
        path.rLineTo(0.0f, -((f11 - f7) - f6));
        path.close();
        return path;
    }

    @InterfaceC1993ka
    public final Path OooO0O0(float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, boolean z3, boolean z4) {
        Path path = new Path();
        float f7 = 0;
        if (f5 < f7) {
            f5 = 0.0f;
        }
        if (f6 < f7) {
            f6 = 0.0f;
        }
        float f8 = f3 - f;
        float f9 = f4 - f2;
        float f10 = 2;
        float f11 = f8 / f10;
        if (f5 > f11) {
            f5 = f11;
        }
        float f12 = f9 / f10;
        if (f6 > f12) {
            f6 = f12;
        }
        float f13 = f8 - (f10 * f5);
        float f14 = f9 - (f10 * f6);
        path.moveTo(f3, f2 + f6);
        float f15 = -f6;
        if (z2) {
            path.rQuadTo(0.0f, f15, -f5, f15);
        } else {
            path.rLineTo(0.0f, f15);
            path.rLineTo(-f5, 0.0f);
        }
        path.rLineTo(-f13, 0.0f);
        float f16 = -f5;
        if (z) {
            path.rQuadTo(f16, 0.0f, f16, f6);
        } else {
            path.rLineTo(f16, 0.0f);
            path.rLineTo(0.0f, f6);
        }
        path.rLineTo(0.0f, f14);
        if (z4) {
            path.rQuadTo(0.0f, f6, f5, f6);
        } else {
            path.rLineTo(0.0f, f6);
            path.rLineTo(f5, 0.0f);
        }
        path.rLineTo(f13, 0.0f);
        if (z3) {
            path.rQuadTo(f5, 0.0f, f5, -f6);
        } else {
            path.rLineTo(f5, 0.0f);
            path.rLineTo(0.0f, -f6);
        }
        path.rLineTo(0.0f, -f14);
        path.close();
        return path;
    }
}
